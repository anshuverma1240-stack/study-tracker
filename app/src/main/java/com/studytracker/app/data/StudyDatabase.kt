package com.studytracker.app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        Subject::class,
        StudyPlan::class,
        StudySession::class,
        DailyReview::class
    ],
    version = 1,
    exportSchema = false
)
abstract class StudyDatabase : RoomDatabase() {
    abstract fun subjectDao(): SubjectDao
    abstract fun studyPlanDao(): StudyPlanDao
    abstract fun studySessionDao(): StudySessionDao
    abstract fun dailyReviewDao(): DailyReviewDao

    companion object {
        @Volatile
        private var INSTANCE: StudyDatabase? = null

        fun getDatabase(context: Context): StudyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    StudyDatabase::class.java,
                    "study_tracker_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
