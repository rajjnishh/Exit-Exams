with open('app/src/main/java/com/example/Database.kt', 'r') as f:
    db_content = f.read()

db_content = db_content.replace('version = 1', 'version = 2')
db_content = db_content.replace('.build()', '.fallbackToDestructiveMigration().build()')

with open('app/src/main/java/com/example/Database.kt', 'w') as f:
    f.write(db_content)

with open('app/src/main/java/com/example/QuizRepository.kt', 'r') as f:
    repo_content = f.read()

repo_content = repo_content.replace('quizDao.getSetCount() == 0', 'quizDao.getSetCount() < 3')

sets_insert_old = """val set1 = QuestionSetEntity("SET_1", "SET 1")
            val set2 = QuestionSetEntity("SET_2", "SET 2")
            quizDao.insertSets(listOf(set1, set2))"""
sets_insert_new = """val set1 = QuestionSetEntity("SET_1", "SET 1")
            val set2 = QuestionSetEntity("SET_2", "SET 2")
            val set3 = QuestionSetEntity("SET_3", "SET 3")
            quizDao.insertSets(listOf(set1, set2, set3))"""
repo_content = repo_content.replace(sets_insert_old, sets_insert_new)

cat_logic_old = """val setId = if (q.category == "SET 2") "SET_2" else "SET_1\""""
cat_logic_new = """val setId = when (q.category) {
                    "SET 2" -> "SET_2"
                    "SET 3" -> "SET_3"
                    else -> "SET_1"
                }"""
repo_content = repo_content.replace(cat_logic_old, cat_logic_new)

with open('app/src/main/java/com/example/QuizRepository.kt', 'w') as f:
    f.write(repo_content)
