package com.codamusic.core.backup

import androidx.room.immediateTransaction
import androidx.room.useWriterConnection
import com.codamusic.core.database.CoreDatabase
import com.codamusic.core.database.DefaultTags
import com.codamusic.core.database.entities.asDomainModel
import com.codamusic.core.database.entities.asEntityModel
import com.codamusic.core.database.entities.toEntity
import kotlinx.serialization.json.Json

data class BackupExportData(
    val manifestJson: String,
    val payloadJson: String
)

data class BackupImportResult(
    val manifest: ExportManifest,
    val sessionCount: Int,
    val libraryItemCount: Int
)

class BackupManager(
    private val db: CoreDatabase
) {
    private val exportJson = Json {
        prettyPrint = false
        encodeDefaults = true
    }

    private val importJson = Json {
        ignoreUnknownKeys = true
    }

    suspend fun exportBackup(appVersionName: String, createdUtcIso: String): BackupExportData {
        val sessionDomain = db.sessionDao.exportSessions().asDomainModel()
        val libraryDomain = db.libraryDao.exportLibraryItems().asDomainModel()
        val tagDomain = db.tagDao.exportTags().asDomainModel().filter { !it.isDeleted }
        val folderDomain = db.folderDao.exportFolders().asDomainModel()

        val payload = ExportPayloadV2(
            sessions = sessionDomain.map { it.toDto() },
            libraryItems = libraryDomain.map { it.toDto() },
            tagItems = tagDomain.map { it.toDto() },
            folders = folderDomain.map { it.toDto() }
        )

        val manifest = ExportManifest(
            schemaVersion = EXPORT_SCHEMA_VERSION,
            appVersionName = appVersionName,
            createdUtcIso = createdUtcIso
        )

        return BackupExportData(
            manifestJson = exportJson.encodeToString(ExportManifest.serializer(), manifest),
            payloadJson = exportJson.encodeToString(ExportPayloadV2.serializer(), payload)
        )
    }

    suspend fun importBackup(manifestJson: String, payloadJson: String): BackupImportResult {
        val manifest = importJson.decodeFromString(ExportManifest.serializer(), manifestJson)
        val payload = importJson.decodeFromString(ExportPayloadV2.serializer(), payloadJson)

        val folderEntities = payload.folders.map { it.toDomain().toEntity() }
        val libraryEntities = payload.libraryItems
            .filterNot { it.isDeleted == true }
            .map { it.toDomain().asEntityModel() }
        val sessionEntities = payload.sessions.map { it.toDomain().asEntityModel() }
        val tagEntities = payload.tagItems
            .filter { it.isDeleted != true }
            .map { it.toDomain().asEntityModel() }

        db.useWriterConnection { transactor ->
            transactor.immediateTransaction {
                db.folderDao.hardDeleteAll()
                db.libraryDao.hardDeleteAll()
                db.tagDao.hardDeleteAll()
                db.sessionDao.hardDeleteAllSessions()

                if (tagEntities.isNotEmpty()) db.tagDao.upsertTags(tagEntities)
                if (db.tagDao.countDefaultTags() == 0) {
                    db.tagDao.upsertTags(DefaultTags.ALL.map { it.asEntityModel() })
                }

                if (folderEntities.isNotEmpty()) db.folderDao.upsertAll(folderEntities)
                if (libraryEntities.isNotEmpty()) db.libraryDao.upsertAll(libraryEntities)
                if (sessionEntities.isNotEmpty()) db.sessionDao.upsertSessions(sessionEntities)
            }
        }

        return BackupImportResult(
            manifest = manifest,
            sessionCount = payload.sessions.size,
            libraryItemCount = payload.libraryItems.size
        )
    }

    suspend fun clearAllData() {
        db.useWriterConnection { transactor ->
            transactor.immediateTransaction {
                db.folderDao.hardDeleteAll()
                db.libraryDao.hardDeleteAll()
                db.tagDao.hardDeleteAll()
                db.sessionDao.hardDeleteAllSessions()
                db.tagDao.upsertTags(DefaultTags.ALL.map { it.asEntityModel() })
            }
        }
    }
}
