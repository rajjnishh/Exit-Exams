package com.example

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class QuizUiState(
    val selectedSetId: String? = null,
    val selectedSetName: String = "",
    val questions: List<QuestionEntity> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val userAnswers: Map<Int, Int> = emptyMap(), // questionIndex -> selectedOptionIndex
    val submittedQuestions: Set<Int> = emptySet(), // questionIndices that are submitted
    val isQuizFinished: Boolean = false,
    val score: Int = 0,
    val answeredCount: Int = 0
) {
    val totalQuestions: Int get() = questions.size
    val progress: Float get() = if (totalQuestions > 0) (currentQuestionIndex + 1).toFloat() / totalQuestions else 0f
    val currentQuestion: QuestionEntity? get() = questions.getOrNull(currentQuestionIndex)
    val percentage: Float get() = if (totalQuestions > 0) (score.toFloat() / totalQuestions) * 100f else 0f
    val isPassed: Boolean get() = percentage >= 70f
}

class QuizViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: QuizRepository

    init {
        val database = AppDatabase.getDatabase(application)
        repository = QuizRepository(database.quizDao())
        
        viewModelScope.launch {
            repository.initializeDataIfNeeded()
        }
    }

    val availableSets: StateFlow<List<QuestionSetEntity>> = repository.allSets
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun loadQuestionsForSet(setId: String, setName: String = "") {
        if (setId.isEmpty()) {
            _uiState.value = QuizUiState()
            return
        }
        viewModelScope.launch {
            val questions = repository.getQuestionsForSet(setId)
            _uiState.value = QuizUiState(
                selectedSetId = setId,
                selectedSetName = if (setName.isNotEmpty()) setName else "Quiz $setId",
                questions = questions,
                currentQuestionIndex = 0,
                userAnswers = emptyMap(),
                submittedQuestions = emptySet(),
                isQuizFinished = false,
                score = 0,
                answeredCount = 0
            )
        }
    }

    fun selectAnswer(questionIndex: Int, optionIndex: Int) {
        val currentState = _uiState.value
        if (currentState.submittedQuestions.contains(questionIndex)) return
        val newAnswers = currentState.userAnswers.toMutableMap()
        newAnswers[questionIndex] = optionIndex
        _uiState.value = currentState.copy(
            userAnswers = newAnswers,
            answeredCount = newAnswers.size
        )
    }

    fun submitAnswer(questionIndex: Int) {
        val currentState = _uiState.value
        if (currentState.submittedQuestions.contains(questionIndex)) return
        val selectedOption = currentState.userAnswers[questionIndex] ?: return
        val question = currentState.questions.getOrNull(questionIndex) ?: return
        val isCorrect = selectedOption == question.correctAnswerIndex

        val newSubmitted = currentState.submittedQuestions.toMutableSet()
        newSubmitted.add(questionIndex)

        val newScore = if (isCorrect) currentState.score + 1 else currentState.score

        _uiState.value = currentState.copy(
            submittedQuestions = newSubmitted,
            score = newScore
        )
    }

    fun nextQuestion() {
        val currentState = _uiState.value
        if (currentState.currentQuestionIndex < currentState.totalQuestions - 1) {
            _uiState.value = currentState.copy(
                currentQuestionIndex = currentState.currentQuestionIndex + 1
            )
        }
    }

    fun previousQuestion() {
        val currentState = _uiState.value
        if (currentState.currentQuestionIndex > 0) {
            _uiState.value = currentState.copy(
                currentQuestionIndex = currentState.currentQuestionIndex - 1
            )
        }
    }

    fun jumpToQuestion(index: Int) {
        val currentState = _uiState.value
        if (index in 0 until currentState.totalQuestions) {
            _uiState.value = currentState.copy(
                currentQuestionIndex = index
            )
        }
    }

    fun finishQuiz() {
        _uiState.value = _uiState.value.copy(isQuizFinished = true)
    }

    fun restartQuiz() {
        val currentState = _uiState.value
        _uiState.value = currentState.copy(
            currentQuestionIndex = 0,
            userAnswers = emptyMap(),
            submittedQuestions = emptySet(),
            isQuizFinished = false,
            score = 0,
            answeredCount = 0
        )
    }

    fun exitQuiz() {
        _uiState.value = QuizUiState()
    }
}
