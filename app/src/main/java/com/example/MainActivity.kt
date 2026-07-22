package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          containerColor = MaterialTheme.colorScheme.background
        ) { innerPadding ->
          val viewModel: QuizViewModel = viewModel()
          val availableSets by viewModel.availableSets.collectAsState()
          val uiState by viewModel.uiState.collectAsState()

          when {
            uiState.selectedSetId == null || uiState.questions.isEmpty() -> {
              SetSelectionScreen(
                sets = availableSets,
                onSetSelected = { setId, setName ->
                  viewModel.loadQuestionsForSet(setId, setName)
                },
                modifier = Modifier.padding(innerPadding)
              )
            }
            uiState.isQuizFinished -> {
              QuizResultsScreen(
                uiState = uiState,
                onReviewAnswers = {
                  // User returns to review questions
                  viewModel.jumpToQuestion(0)
                  viewModel.loadQuestionsForSet(uiState.selectedSetId ?: "", uiState.selectedSetName)
                },
                onRetakeQuiz = {
                  viewModel.restartQuiz()
                },
                onSelectSet = {
                  viewModel.exitQuiz()
                },
                modifier = Modifier.padding(innerPadding)
              )
            }
            else -> {
              QuizScreen(
                viewModel = viewModel,
                uiState = uiState,
                modifier = Modifier.padding(innerPadding)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * Visual Progress Bar Component that dynamically tracks navigation, completion percentage,
 * score preview, and provides a quick-jump grid sheet for the maritime exam.
 */
@Composable
fun QuizProgressBar(
    uiState: QuizUiState,
    onOpenQuestionGrid: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalQuestions = uiState.totalQuestions
    val currentIndex = uiState.currentQuestionIndex
    val progress = if (totalQuestions > 0) (currentIndex + 1).toFloat() / totalQuestions else 0f
    
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween<Float>(durationMillis = 400, easing = LinearOutSlowInEasing),
        label = "quiz_progress"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Question ${currentIndex + 1} of $totalQuestions",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${uiState.answeredCount} of $totalQuestions Answered",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = "${(progress * 100).toInt()}%",
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }

                    IconButton(
                        onClick = onOpenQuestionGrid,
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                MaterialTheme.colorScheme.secondaryContainer,
                                CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.GridView,
                            contentDescription = "Question Grid",
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape),
                color = MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    uiState: QuizUiState,
    modifier: Modifier = Modifier
) {
    val currentQuestionIndex = uiState.currentQuestionIndex
    val totalQuestions = uiState.totalQuestions
    val displayedQuestion = uiState.currentQuestion ?: return

    var showQuestionSheet by remember { mutableStateOf(false) }
    var timeLeftSeconds by remember { mutableIntStateOf(30 * 60) }

    LaunchedEffect(uiState.selectedSetId) {
        timeLeftSeconds = 30 * 60
        while (timeLeftSeconds > 0) {
            delay(1000L)
            timeLeftSeconds--
        }
    }

    val minutesLeft = timeLeftSeconds / 60
    val secondsLeft = timeLeftSeconds % 60
    val timeString = String.format(java.util.Locale.US, "%02d:%02d", minutesLeft, secondsLeft)
    val isNearingEnd = timeLeftSeconds <= 300

    val timerColor = if (isNearingEnd) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.secondaryContainer
    val timerTextColor = if (isNearingEnd) MaterialTheme.colorScheme.onErrorContainer else MaterialTheme.colorScheme.onSecondaryContainer

    val isSubmitted = uiState.submittedQuestions.contains(currentQuestionIndex)
    val selectedAnswerIndex = uiState.userAnswers[currentQuestionIndex]

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Top App Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { viewModel.exitQuiz() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Exit Quiz",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "STSDSD Maritime Exam",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = uiState.selectedSetName,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    shape = CircleShape,
                    color = timerColor
                ) {
                    Text(
                        text = "⏱ $timeString",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = timerTextColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Visual Progress Engine Bar
            QuizProgressBar(
                uiState = uiState,
                onOpenQuestionGrid = { showQuestionSheet = true }
            )

            // Main Question Content Area
            Card(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                AnimatedContent(
                    targetState = currentQuestionIndex,
                    transitionSpec = {
                        if (targetState > initialState) {
                            (slideInHorizontally { width -> width } + fadeIn()).togetherWith(slideOutHorizontally { width -> -width } + fadeOut())
                        } else {
                            (slideInHorizontally { width -> -width } + fadeIn()).togetherWith(slideOutHorizontally { width -> width } + fadeOut())
                        }
                    },
                    label = "question_transition"
                ) { targetIndex ->
                    val question = uiState.questions.getOrNull(targetIndex) ?: return@AnimatedContent
                    val questionSubmitted = uiState.submittedQuestions.contains(targetIndex)
                    val questionSelectedOpt = uiState.userAnswers[targetIndex]

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "QUESTION ${targetIndex + 1}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.2.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = question.text,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = 28.sp
                        )
                        Spacer(modifier = Modifier.height(20.dp))

                        // Options List
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            val labels = listOf("A", "B", "C", "D")
                            val options = listOf(question.optionA, question.optionB, question.optionC, question.optionD)

                            options.forEachIndexed { index, option ->
                                val isSelected = questionSelectedOpt == index
                                val isCorrect = index == question.correctAnswerIndex

                                val targetContainerColor = if (questionSubmitted) {
                                    if (isSelected && isCorrect) Color(0xFFE8F5E9)
                                    else if (isSelected && !isCorrect) MaterialTheme.colorScheme.errorContainer
                                    else if (!isSelected && isCorrect) Color(0xFFE8F5E9)
                                    else MaterialTheme.colorScheme.surface
                                } else {
                                    if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface
                                }
                                val containerColor by animateColorAsState(targetContainerColor, label = "container")

                                val targetBorderColor = if (questionSubmitted) {
                                    if (isCorrect) Color(0xFF2E7D32)
                                    else if (isSelected && !isCorrect) MaterialTheme.colorScheme.error
                                    else MaterialTheme.colorScheme.outlineVariant
                                } else {
                                    if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                                }
                                val borderColor by animateColorAsState(targetBorderColor, label = "border")

                                val textColor = if (questionSubmitted) {
                                    if (isCorrect) Color(0xFF1B5E20)
                                    else if (isSelected && !isCorrect) MaterialTheme.colorScheme.onErrorContainer
                                    else MaterialTheme.colorScheme.onSurface
                                } else {
                                    if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                }

                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = !questionSubmitted) {
                                            viewModel.selectAnswer(targetIndex, index)
                                        },
                                    shape = RoundedCornerShape(14.dp),
                                    color = containerColor,
                                    border = BorderStroke(if (isSelected || (questionSubmitted && isCorrect)) 2.dp else 1.dp, borderColor)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(28.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (questionSubmitted && isCorrect) Color(0xFF2E7D32)
                                                    else if (questionSubmitted && isSelected && !isCorrect) MaterialTheme.colorScheme.error
                                                    else if (isSelected) MaterialTheme.colorScheme.primary
                                                    else MaterialTheme.colorScheme.surfaceVariant
                                                ),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            if (questionSubmitted && isCorrect) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = "Correct",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            } else if (questionSubmitted && isSelected && !isCorrect) {
                                                Icon(
                                                    imageVector = Icons.Default.Close,
                                                    contentDescription = "Incorrect",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            } else {
                                                Text(
                                                    text = labels[index],
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(14.dp))
                                        Text(
                                            text = option,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = textColor,
                                            fontWeight = if (isSelected || (questionSubmitted && isCorrect)) FontWeight.Bold else FontWeight.Normal,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                        }

                        // Explanation / Feedback Box
                        AnimatedVisibility(
                            visible = questionSubmitted && questionSelectedOpt != question.correctAnswerIndex,
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column {
                                Spacer(modifier = Modifier.height(16.dp))
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = MaterialTheme.colorScheme.errorContainer,
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(
                                            text = "Correct Answer",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.error,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        val correctOptionText = listOf(question.optionA, question.optionB, question.optionC, question.optionD)[question.correctAnswerIndex]
                                        Text(
                                            text = "${listOf("A", "B", "C", "D")[question.correctAnswerIndex]}) $correctOptionText",
                                            color = MaterialTheme.colorScheme.onErrorContainer,
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Bottom Navigation Action Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { viewModel.previousQuestion() },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp),
                    enabled = currentQuestionIndex > 0
                ) {
                    Text("Previous")
                }

                if (!isSubmitted) {
                    Button(
                        onClick = { viewModel.submitAnswer(currentQuestionIndex) },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp),
                        enabled = selectedAnswerIndex != null
                    ) {
                        Text("Submit")
                    }
                } else {
                    if (currentQuestionIndex < totalQuestions - 1) {
                        Button(
                            onClick = { viewModel.nextQuestion() },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                        ) {
                            Text("Next")
                        }
                    }
                }

                if (currentQuestionIndex == totalQuestions - 1) {
                    Button(
                        onClick = { viewModel.finishQuiz() },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text("Finish")
                    }
                }
            }
        }

        // Question Matrix Grid Modal Bottom Sheet
        if (showQuestionSheet) {
            ModalBottomSheet(
                onDismissRequest = { showQuestionSheet = false },
                sheetState = rememberModalBottomSheetState()
            ) {
                QuestionGridSheetContent(
                    uiState = uiState,
                    onSelectQuestion = { index ->
                        viewModel.jumpToQuestion(index)
                        showQuestionSheet = false
                    }
                )
            }
        }
    }
}

@Composable
fun QuestionGridSheetContent(
    uiState: QuizUiState,
    onSelectQuestion: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            text = "Question Navigator",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Tap any question number to jump directly.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Legend Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            LegendItem(color = Color(0xFF2E7D32), label = "Correct")
            LegendItem(color = MaterialTheme.colorScheme.error, label = "Incorrect")
            LegendItem(color = MaterialTheme.colorScheme.primaryContainer, label = "Selected")
            LegendItem(color = MaterialTheme.colorScheme.surfaceVariant, label = "Unanswered")
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(5),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 380.dp)
        ) {
            itemsIndexed(uiState.questions) { index, question ->
                val isCurrent = index == uiState.currentQuestionIndex
                val isSubmitted = uiState.submittedQuestions.contains(index)
                val userOpt = uiState.userAnswers[index]

                val containerColor = when {
                    isSubmitted && userOpt == question.correctAnswerIndex -> Color(0xFF2E7D32)
                    isSubmitted && userOpt != question.correctAnswerIndex -> MaterialTheme.colorScheme.error
                    userOpt != null -> MaterialTheme.colorScheme.primaryContainer
                    else -> MaterialTheme.colorScheme.surfaceVariant
                }

                val textColor = when {
                    isSubmitted -> Color.White
                    userOpt != null -> MaterialTheme.colorScheme.onPrimaryContainer
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                }

                Surface(
                    modifier = Modifier
                        .size(48.dp)
                        .clickable { onSelectQuestion(index) },
                    shape = RoundedCornerShape(12.dp),
                    color = containerColor,
                    border = if (isCurrent) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                            color = textColor
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun QuizResultsScreen(
    uiState: QuizUiState,
    onReviewAnswers: () -> Unit,
    onRetakeQuiz: () -> Unit,
    onSelectSet: () -> Unit,
    modifier: Modifier = Modifier
) {
    val total = uiState.totalQuestions
    val score = uiState.score
    val percentage = uiState.percentage
    val isPassed = uiState.isPassed

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = if (isPassed) Icons.Default.CheckCircle else Icons.Default.Close,
            contentDescription = null,
            tint = if (isPassed) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
            modifier = Modifier.size(72.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (isPassed) "Congratulations! You Passed!" else "Exam Review Required",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )

        Text(
            text = uiState.selectedSetName,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Score Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${percentage.toInt()}%",
                    style = MaterialTheme.typography.displayMedium,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isPassed) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error
                )
                Text(
                    text = "$score out of $total questions answered correctly",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    StatBox(label = "Correct", value = "$score", color = Color(0xFF2E7D32))
                    StatBox(label = "Submitted", value = "${uiState.submittedQuestions.size}", color = MaterialTheme.colorScheme.primary)
                    StatBox(label = "Total", value = "$total", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Action Buttons
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onReviewAnswers,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(imageVector = Icons.Default.Visibility, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Review Questions & Answers")
            }

            OutlinedButton(
                onClick = onRetakeQuiz,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(imageVector = Icons.Default.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Retake Quiz")
            }

            OutlinedButton(
                onClick = onSelectSet,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Icon(imageVector = Icons.Default.Home, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Select Another Question Set")
            }
        }
    }
}

@Composable
fun StatBox(label: String, value: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun SetSelectionScreen(
    sets: List<QuestionSetEntity>,
    onSetSelected: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Ensure sets are ordered numerically (SET 1, SET 2 ... SET 10)
    val sortedSets = remember(sets) {
        sets.sortedBy { set ->
            val digits = set.name.filter { it.isDigit() }
            digits.toIntOrNull() ?: 0
        }
    }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    var selectedChipIndex by remember { mutableIntStateOf(-1) }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(top = 24.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.padding(bottom = 12.dp)
                    ) {
                        Text(
                            text = "⚓ MARITIME EXAMINATION",
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Text(
                        text = "STSDSD Test Simulator",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Select a question set to begin your examination practice (${sortedSets.size} Sets Available)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp, bottom = 16.dp)
                    )

                    // Quick Jump Chips Bar
                    Text(
                        text = "Quick Jump to Set:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .align(Alignment.Start)
                            .padding(bottom = 8.dp)
                    )

                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        items(sortedSets.size) { idx ->
                            val set = sortedSets[idx]
                            val isSelected = selectedChipIndex == idx
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    selectedChipIndex = idx
                                    coroutineScope.launch {
                                        // Item 0 is the header block, so set index 'idx' is item 'idx + 1'
                                        listState.animateScrollToItem(idx + 1)
                                    }
                                },
                                label = {
                                    Text(
                                        text = set.name,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                )
                            )
                        }
                    }
                }
            }

            items(sortedSets, key = { it.id }) { set ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSetSelected(set.id, set.name) },
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = set.name,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "30 Examination Questions",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Start ${set.name}",
                                tint = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(20.dp)
                            )
                        }
                    }
                }
            }
        }

        // Scroll to Top Floating Action Button
        if (listState.firstVisibleItemIndex > 2) {
            FloatingActionButton(
                onClick = {
                    selectedChipIndex = -1
                    coroutineScope.launch {
                        listState.animateScrollToItem(0)
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(24.dp),
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = "Scroll to top"
                )
            }
        }
    }
}
