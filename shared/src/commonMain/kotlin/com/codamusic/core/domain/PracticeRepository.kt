package com.codamusic.core.domain

import com.codamusic.core.domain.models.Session
import kotlinx.coroutines.flow.Flow

interface PracticeRepository {
    suspend fun getPracticeSessions(): Flow<List<Session>>

    suspend fun getPracticeSessionsFromDate(date: String): Flow<List<Session>>

    suspend fun getPracticeSession(id: String): Flow<Session?>

    suspend fun insertPracticeSession(session: Session)

    suspend fun insertPracticeSessions(sessions: List<Session>)

    suspend fun updatePracticeSession(session: Session)

    suspend fun deletePracticeSession(id: String, timestamp: String)
}
