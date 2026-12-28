package com.codamusic.core.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.codamusic.core.database.entities.SessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {
    @Query("SELECT * FROM sessions WHERE isDeleted = 0 ORDER BY created DESC")
    fun getPracticeSessions(): Flow<List<SessionEntity>>

    @Query("SELECT * FROM sessions WHERE updated >= :date AND isDeleted = 0")
    fun getPracticeSessionsFromDate(date: String): Flow<List<SessionEntity>>

    @Query("SELECT * FROM sessions WHERE id = :id AND isDeleted = 0")
    fun getPracticeSession(id: String): Flow<SessionEntity?>

    @Upsert
    suspend fun upsertSession(session: SessionEntity)

    @Upsert
    suspend fun upsertSessions(sessions: List<SessionEntity>)

    @Query("UPDATE sessions SET isDeleted = 1, updated = :timestamp WHERE id = :id")
    suspend fun softDeleteSession(id: String, timestamp: String)

    @Query("UPDATE sessions SET isDeleted = 1, updated = :timestamp")
    suspend fun softDeleteAll(timestamp: String)

    @Query("DELETE FROM sessions")
    suspend fun hardDeleteAllSessions()

    @Query("SELECT * FROM sessions WHERE updated > :lastSyncTimestamp")
    suspend fun getDirtySessions(lastSyncTimestamp: String): List<SessionEntity>

    @Query("SELECT * FROM sessions")
    suspend fun exportSessions(): List<SessionEntity>
}
