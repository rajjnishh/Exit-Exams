with open('app/src/main/java/com/example/Database.kt', 'r') as f:
    db_content = f.read()

quiz_dao_methods = """
    @Query("DELETE FROM question_sets")
    suspend fun deleteAllSets()

    @Query("DELETE FROM questions")
    suspend fun deleteAllQuestions()
"""
db_content = db_content.replace('suspend fun getSetCount(): Int', 'suspend fun getSetCount(): Int' + quiz_dao_methods)

with open('app/src/main/java/com/example/Database.kt', 'w') as f:
    f.write(db_content)

with open('app/src/main/java/com/example/QuizRepository.kt', 'r') as f:
    repo_content = f.read()

repo_init = """        if (quizDao.getSetCount() < 3) {
            quizDao.deleteAllSets()
            quizDao.deleteAllQuestions()
"""
repo_content = repo_content.replace('        if (quizDao.getSetCount() < 3) {\n', repo_init)

with open('app/src/main/java/com/example/QuizRepository.kt', 'w') as f:
    f.write(repo_content)
