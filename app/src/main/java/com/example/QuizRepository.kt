package com.example

import kotlinx.coroutines.flow.Flow

class QuizRepository(private val quizDao: QuizDao) {
    val allSets: Flow<List<QuestionSetEntity>> = quizDao.getAllSets()

    suspend fun getQuestionsForSet(setId: String): List<QuestionEntity> {
        return quizDao.getQuestionsForSet(setId)
    }

    suspend fun initializeDataIfNeeded() {
        val targetQuestionCount = maritimeQuestions.size
        val targetSetCount = 17
        if (quizDao.getSetCount() != targetSetCount || quizDao.getQuestionCount() != targetQuestionCount) {
            quizDao.deleteAllSets()
            quizDao.deleteAllQuestions()
            
            val setList = listOf(
                QuestionSetEntity("SET_1", "SET 1"),
                QuestionSetEntity("SET_2", "SET 2"),
                QuestionSetEntity("SET_3", "SET 3"),
                QuestionSetEntity("SET_4", "SET 4"),
                QuestionSetEntity("SET_5", "SET 5"),
                QuestionSetEntity("SET_6", "SET 6"),
                QuestionSetEntity("SET_7", "SET 7"),
                QuestionSetEntity("SET_8", "SET 8"),
                QuestionSetEntity("SET_9", "SET 9"),
                QuestionSetEntity("SET_10", "SET 10"),
                QuestionSetEntity("SET_11", "SET 11"),
                QuestionSetEntity("SET_12", "SET 12"),
                QuestionSetEntity("SET_13", "SET 13"),
                QuestionSetEntity("SET_14", "SET 14"),
                QuestionSetEntity("SET_15", "SET 15"),
                QuestionSetEntity("SET_16", "SET 16"),
                QuestionSetEntity("SET_17", "SET 17")
            )
            quizDao.insertSets(setList)

            val questions = maritimeQuestions.map { q ->
                val setId = when (q.category) {
                    "SET 2" -> "SET_2"
                    "SET 3" -> "SET_3"
                    "SET 4" -> "SET_4"
                    "SET 5" -> "SET_5"
                    "SET 6" -> "SET_6"
                    "SET 7" -> "SET_7"
                    "SET 8" -> "SET_8"
                    "SET 9" -> "SET_9"
                    "SET 10" -> "SET_10"
                    "SET 11" -> "SET_11"
                    "SET 12" -> "SET_12"
                    "SET 13" -> "SET_13"
                    "SET 14" -> "SET_14"
                    "SET 15" -> "SET_15"
                    "SET 16" -> "SET_16"
                    "SET 17" -> "SET_17"
                    else -> "SET_1"
                }
                QuestionEntity(
                    setId = setId,
                    text = q.text,
                    optionA = q.options.getOrElse(0) { "" },
                    optionB = q.options.getOrElse(1) { "" },
                    optionC = q.options.getOrElse(2) { "" },
                    optionD = q.options.getOrElse(3) { "" },
                    correctAnswerIndex = q.correctAnswerIndex
                )
            }
            quizDao.insertQuestions(questions)
        }
    }
}
