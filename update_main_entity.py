with open('app/src/main/java/com/example/MainActivity.kt', 'r') as f:
    content = f.read()

# Replace category with something else, like "Question" or pass the set name
content = content.replace("text = displayedQuestion.category.uppercase(),", 'text = "QUESTION",')
content = content.replace("text = currentQuestion.category.uppercase(),", 'text = "QUESTION",')

# Replace options.forEachIndexed
options_forEach_old = """displayedQuestion.options.forEachIndexed { index, option ->"""

options_forEach_new = """val options = listOf(displayedQuestion.optionA, displayedQuestion.optionB, displayedQuestion.optionC, displayedQuestion.optionD)
            options.forEachIndexed { index, option ->"""

content = content.replace(options_forEach_old, options_forEach_new)

# Replace displayedQuestion.options[displayedQuestion.correctAnswerIndex]
content = content.replace("text = displayedQuestion.options[displayedQuestion.correctAnswerIndex],", """text = listOf(displayedQuestion.optionA, displayedQuestion.optionB, displayedQuestion.optionC, displayedQuestion.optionD)[displayedQuestion.correctAnswerIndex],""")

with open('app/src/main/java/com/example/MainActivity.kt', 'w') as f:
    f.write(content)
