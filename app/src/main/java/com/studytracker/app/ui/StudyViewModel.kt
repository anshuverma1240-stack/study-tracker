package com.studytracker.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.studytracker.app.data.DailyReview
import com.studytracker.app.data.StudyDatabase
import com.studytracker.app.data.StudyPlan
import com.studytracker.app.data.StudyRepository
import com.studytracker.app.data.StudySession
import com.studytracker.app.data.Subject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudyViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = StudyRepository(StudyDatabase.getDatabase(application))

    val subjects: StateFlow<List<Subject>> = repository.subjects
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val plans: StateFlow<List<StudyPlan>> = repository.plans
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val sessions: StateFlow<List<StudySession>> = repository.sessions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val reviews: StateFlow<List<DailyReview>> = repository.reviews
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addSubject(name: String, targetHoursPerWeek: Float, colorHex: Long, notes: String) {
        viewModelScope.launch {
            repository.insertSubject(
                Subject(
                    name = name.trim(),
                    targetHoursPerWeek = targetHoursPerWeek,
                    colorHex = colorHex,
                    notes = notes.trim()
                )
            )
        }
    }

    fun deleteSubject(subject: Subject) {
        viewModelScope.launch { repository.deleteSubject(subject) }
    }

    fun addPlan(subjectId: Long, title: String, targetDate: String, plannedMinutes: Int) {
        viewModelScope.launch {
            repository.insertPlan(
                StudyPlan(
                    subjectId = subjectId,
                    title = title.trim(),
                    targetDate = targetDate.trim(),
                    plannedMinutes = plannedMinutes
                )
            )
        }
    }

    fun togglePlanCompleted(plan: StudyPlan) {
        viewModelScope.launch {
            repository.updatePlan(plan.copy(isCompleted = !plan.isCompleted))
        }
    }

    fun deletePlan(plan: StudyPlan) {
        viewModelScope.launch { repository.deletePlan(plan) }
    }

    fun logManualSession(
        subjectId: Long,
        date: String,
        durationMinutes: Int,
        topicCovered: String,
        focusRating: Int
    ) {
        viewModelScope.launch {
            repository.insertSession(
                StudySession(
                    subjectId = subjectId,
                    date = date.trim(),
                    durationMinutes = durationMinutes,
                    topicCovered = topicCovered.trim(),
                    focusRating = focusRating.coerceIn(1, 5)
                )
            )
        }
    }

    fun deleteSession(session: StudySession) {
        viewModelScope.launch { repository.deleteSession(session) }
    }

    fun addDailyReview(
        date: String,
        mood: String,
        blockers: String,
        wins: String,
        tomorrowPriority: String
    ) {
        viewModelScope.launch {
            repository.insertReview(
                DailyReview(
                    date = date.trim(),
                    mood = mood,
                    blockers = blockers.trim(),
                    wins = wins.trim(),
                    tomorrowPriority = tomorrowPriority.trim()
                )
            )
        }
    }

    fun deleteReview(review: DailyReview) {
        viewModelScope.launch { repository.deleteReview(review) }
    }
}
