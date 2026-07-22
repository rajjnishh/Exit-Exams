with open('app/src/main/java/com/example/MainActivity.kt', 'r') as f:
    content = f.read()

import_statement = """import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
"""

if "import androidx.lifecycle.viewmodel.compose.viewModel" not in content:
    content = content.replace("import android.os.Bundle", "import android.os.Bundle\n" + import_statement)

# Replace QuizScreen signature and logic
old_quiz_screen_sig = "fun QuizScreen(modifier: Modifier = Modifier) {"
new_quiz_screen_sig = "fun QuizScreen(questions: List<QuestionEntity>, onBack: () -> Unit, modifier: Modifier = Modifier) {"

content = content.replace(old_quiz_screen_sig, new_quiz_screen_sig)

# Replace occurrences of maritimeQuestions with questions
content = content.replace("val currentQuestion = maritimeQuestions[currentQuestionIndex]", "val currentQuestion = questions.getOrNull(currentQuestionIndex) ?: return")
content = content.replace("val totalQuestions = maritimeQuestions.size", "val totalQuestions = questions.size")
content = content.replace("val displayedQuestion = maritimeQuestions[targetIndex]", "val displayedQuestion = questions[targetIndex]")

# We need to handle the App Navigation in setContent
old_set_content = """    setContent {
      MyApplicationTheme {
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
          QuizScreen(modifier = Modifier.padding(innerPadding))
        }
      }
    }"""

new_set_content = """    setContent {
      MyApplicationTheme {
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
          val viewModel: QuizViewModel = viewModel()
          val availableSets by viewModel.availableSets.collectAsState()
          val currentQuestions by viewModel.currentQuestions.collectAsState()
          
          var selectedSetId by remember { mutableStateOf<String?>(null) }
          
          if (selectedSetId == null || currentQuestions.isEmpty()) {
              SetSelectionScreen(
                  sets = availableSets,
                  onSetSelected = { setId ->
                      selectedSetId = setId
                      viewModel.loadQuestionsForSet(setId)
                  },
                  modifier = Modifier.padding(innerPadding)
              )
          } else {
              QuizScreen(
                  questions = currentQuestions,
                  onBack = { 
                      selectedSetId = null 
                      viewModel.loadQuestionsForSet("") // Clear current
                  },
                  modifier = Modifier.padding(innerPadding)
              )
          }
        }
      }
    }"""

content = content.replace(old_set_content, new_set_content)

# We need to add SetSelectionScreen
set_selection_screen = """

@Composable
fun SetSelectionScreen(
    sets: List<QuestionSetEntity>,
    onSetSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Select a Question Set",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(32.dp))
        
        sets.forEach { set ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .clickable { onSetSelected(set.id) },
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Row(
                    modifier = Modifier.padding(24.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = set.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Medium
                    )
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Select",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}
"""

content = content + set_selection_screen

# Also add a back button to the QuizScreen top bar
top_bar_old = """        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          Surface("""
          
top_bar_new = """        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.SpaceBetween,
          verticalAlignment = Alignment.CenterVertically
        ) {
          IconButton(onClick = onBack) {
              Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
          }
          Surface("""

content = content.replace(top_bar_old, top_bar_new)

# write it back
with open('app/src/main/java/com/example/MainActivity.kt', 'w') as f:
    f.write(content)

