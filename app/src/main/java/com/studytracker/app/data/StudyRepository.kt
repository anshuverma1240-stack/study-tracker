package com.studytracker.app.data

import kotlinx.coroutines.flow.Flow

class StudyRepository(private val db: StudyDatabase) {
    val subjects: Flow<List<Subject>> = db.subjectDao().getAll()
    val plans: Flow<List<StudyPlan>> = db.studyPlanDao().getAll()
    val sessions: Flow<List<StudySession>> = db.studySessionDao().getAll()
    val reviews: Flow<List<DailyReview>> = db.dailyReviewDao().getAll()

    suspend fun insertSubject(subject: Subject) = db.subjectDao().insert(subject)
    suspend fun deleteSubject(subject: Subject) = db.subjectDao().delete(subject)

    suspend fun insertPlan(plan: StudyPlan) = db.studyPlanDao().insert(plan)
    suspend fun updatePlan(plan: StudyPlan) = db.studyPlanDao().update(plan)
    suspend fun deletePlan(plan: StudyPlan) = db.studyPlanDao().delete(plan)

    suspend fun insertSession(session: StudySession) = db.studySessionDao().insert(session)
    suspend fun deleteSession(session: StudySession) = db.studySessionDao().delete(session)

    suspend fun insertReview(review: DailyReview) = db.dailyReviewDao().insert(review)
    suspend fun deleteReview(review: DailyReview) = db.dailyReviewDao().delete(review)
}
