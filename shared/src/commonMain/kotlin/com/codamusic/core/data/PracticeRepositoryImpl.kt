package com.codamusic.core.data

import com.codamusic.core.database.CoreDatabase
import com.codamusic.core.database.entities.asDomainModel
import com.codamusic.core.database.entities.asEntityModel
import com.codamusic.core.domain.PracticeRepository
import com.codamusic.core.domain.models.Session
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PracticeRepositoryImpl(
    private val coreDatabase: CoreDatabase
) : PracticeRepository {
    override suspend fun getPracticeSessions(): Flow<List<Session>> = coreDatabase.sessionDao
        .getPracticeSessions()
        .map { it.asDomainModel() }

    override suspend fun getPracticeSessionsFromDate(date: String): Flow<List<Session>> = coreDatabase.sessionDao
        .getPracticeSessionsFromDate(date)
        .map { it.asDomainModel() }

    override suspend fun getPracticeSession(id: String): Flow<Session?> = coreDatabase.sessionDao
        .getPracticeSession(id)
        .map { it?.asDomainModel() }

    override suspend fun insertPracticeSession(session: Session) {
        coreDatabase.sessionDao.upsertSession(session.asEntityModel())
    }

    override suspend fun insertPracticeSessions(sessions: List<Session>) {
        coreDatabase.sessionDao.upsertSessions(sessions.asEntityModel())
    }

    override suspend fun updatePracticeSession(session: Session) {
        coreDatabase.sessionDao.upsertSession(session.asEntityModel())
    }

    override suspend fun deletePracticeSession(id: String, timestamp: String) {
        coreDatabase.sessionDao.softDeleteSession(id, timestamp)
    }
}
