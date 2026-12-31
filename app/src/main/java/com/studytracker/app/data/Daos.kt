package com.studytracker.app.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SubjectDao {
    @Query("SELECT * FROM subjects ORDER BY name ASC")
    fun getAll(): Flow<List<Subject>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(subject: Subject)

    @Delete
    suspend fun delete(subject: Subject)
}

@Dao
interface StudyPlanDao {
    @Query("SELECT * FROM study_plans ORDER BY isCompleted ASC, targetDate ASC, id DESC")
    fun getAll(): Flow<List<StudyPlan>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(plan: StudyPlan)

    @Update
    suspend fun update(plan: StudyPlan)

    @Delete
    suspend fun delete(plan: StudyPlan)
}

@Dao
interface StudySessionDao {
    @Query("SELECT * FROM study_sessions ORDER BY date DESC, id DESC")
    fun getAll(): Flow<List<StudySession>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: StudySession)

    @Delete
    suspend fun delete(session: StudySession)
}

@Dao
interface DailyReviewDao {
    @Query("SELECT * FROM daily_reviews ORDER BY date DESC, id DESC")
    fun getAll(): Flow<List<DailyReview>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(review: DailyReview)

    @Delete
    suspend fun delete(review: DailyReview)
}
