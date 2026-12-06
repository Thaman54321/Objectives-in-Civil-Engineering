package com.thamankhadka.civilobjectives.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AssignmentTurnedIn
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thamankhadka.civilobjectives.model.CivilSubject
import com.thamankhadka.civilobjectives.model.ExamPhase
import com.thamankhadka.civilobjectives.ui.screens.ConcreteMockTestScreen
import com.thamankhadka.civilobjectives.ui.screens.HomeScreen
import com.thamankhadka.civilobjectives.ui.screens.QuotesScreen
import com.thamankhadka.civilobjectives.ui.screens.SubjectsScreen
import com.thamankhadka.civilobjectives.ui.theme.BluePrimary
import com.thamankhadka.civilobjectives.ui.theme.BlueSurfaceTint
import com.thamankhadka.civilobjectives.ui.theme.SlateBackground
import com.thamankhadka.civilobjectives.ui.theme.SlateMuted
import com.thamankhadka.civilobjectives.ui.theme.SlateText
import com.thamankhadka.civilobjectives.viewmodel.ExamViewModel

enum class AppTab(val label: String) {
    HOME("Home"),
    SUBJECTS("Subjects"),
    MOCK_TEST("Mock Test"),
    QUOTES("Quotes")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CivilObjectivesApp(viewModel: ExamViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()
    var activeTab by remember { mutableStateOf(AppTab.HOME) }
    var upcomingSubjectDialog by remember { mutableStateOf<CivilSubject?>(null) }

    val hideBottomBar = activeTab == AppTab.MOCK_TEST && uiState.phase == ExamPhase.ACTIVE

    Scaffold(
        containerColor = SlateBackground,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Objectives in Civil Engineering",
                        fontWeight = FontWeight.Bold,
                        color = BluePrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        bottomBar = {
            if (!hideBottomBar) {
                NavigationBar(containerColor = Color.White) {
                    NavigationBarItem(
                        selected = activeTab == AppTab.HOME,
                        onClick = { activeTab = AppTab.HOME },
                        icon = { Icon(Icons.Rounded.Home, contentDescription = null) },
                        label = { Text(AppTab.HOME.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BluePrimary,
                            selectedTextColor = BluePrimary,
                            indicatorColor = BlueSurfaceTint,
                            unselectedIconColor = SlateMuted,
                            unselectedTextColor = SlateMuted
                        )
                    )
                    NavigationBarItem(
                        selected = activeTab == AppTab.SUBJECTS,
                        onClick = { activeTab = AppTab.SUBJECTS },
                        icon = { Icon(Icons.Rounded.MenuBook, contentDescription = null) },
                        label = { Text(AppTab.SUBJECTS.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BluePrimary,
                            selectedTextColor = BluePrimary,
                            indicatorColor = BlueSurfaceTint,
                            unselectedIconColor = SlateMuted,
                            unselectedTextColor = SlateMuted
                        )
                    )
                    NavigationBarItem(
                        selected = activeTab == AppTab.MOCK_TEST,
                        onClick = { activeTab = AppTab.MOCK_TEST },
                        icon = { Icon(Icons.Rounded.AssignmentTurnedIn, contentDescription = null) },
                        label = { Text(AppTab.MOCK_TEST.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BluePrimary,
                            selectedTextColor = BluePrimary,
                            indicatorColor = BlueSurfaceTint,
                            unselectedIconColor = SlateMuted,
                            unselectedTextColor = SlateMuted
                        )
                    )
                    NavigationBarItem(
                        selected = activeTab == AppTab.QUOTES,
                        onClick = { activeTab = AppTab.QUOTES },
                        icon = { Icon(Icons.Rounded.FormatQuote, contentDescription = null) },
                        label = { Text(AppTab.QUOTES.label) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = BluePrimary,
                            selectedTextColor = BluePrimary,
                            indicatorColor = BlueSurfaceTint,
                            unselectedIconColor = SlateMuted,
                            unselectedTextColor = SlateMuted
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (activeTab) {
                AppTab.HOME -> HomeScreen(
                    activeQuoteIndex = uiState.activeQuoteIndex,
                    onPrevQuote = viewModel::prevQuote,
                    onNextQuote = viewModel::nextQuote,
                    onRandomQuote = viewModel::randomQuote,
                    onStartConcreteTest = {
                        activeTab = AppTab.MOCK_TEST
                        viewModel.startNewMockTest()
                    },
                    onOpenSubjects = { activeTab = AppTab.SUBJECTS },
                    onOpenQuotes = { activeTab = AppTab.QUOTES },
                    onSelectSubject = { subject ->
                        if (subject.isAvailable) {
                            activeTab = AppTab.MOCK_TEST
                        } else {
                            upcomingSubjectDialog = subject
                        }
                    }
                )
                AppTab.SUBJECTS -> SubjectsScreen(
                    onOpenConcrete = { activeTab = AppTab.MOCK_TEST },
                    onSelectUpcoming = { upcomingSubjectDialog = it }
                )
                AppTab.MOCK_TEST -> ConcreteMockTestScreen(
                    uiState = uiState,
                    evaluatedResults = viewModel.evaluateResults(),
                    onStartNewTest = viewModel::startNewMockTest,
                    onExitToHub = viewModel::exitToHub,
                    onSelectOption = viewModel::selectOption,
                    onGoToQuestion = viewModel::goToQuestion,
                    onPrevQuestion = viewModel::previousQuestion,
                    onNextQuestion = viewModel::nextQuestion,
                    onRequestSubmit = viewModel::requestSubmit,
                    onJumpUnanswered = viewModel::jumpToFirstUnanswered,
                    onFinalizeExam = viewModel::finalizeExam
                )
                AppTab.QUOTES -> QuotesScreen(
                    activeQuoteIndex = uiState.activeQuoteIndex,
                    onPrevQuote = viewModel::prevQuote,
                    onNextQuote = viewModel::nextQuote,
                    onRandomQuote = viewModel::randomQuote,
                    onSelectQuote = viewModel::selectQuote
                )
            }
        }
    }

    upcomingSubjectDialog?.let { subject ->
        AlertDialog(
            onDismissRequest = { upcomingSubjectDialog = null },
            containerColor = Color.White,
            title = { Text(subject.title, color = SlateText, fontWeight = FontWeight.Bold) },
            text = {
                Column {
                    Text(subject.description, style = MaterialTheme.typography.bodyMedium, color = SlateMuted)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Planned Topics: ${subject.topics.joinToString(" · ")}",
                        style = MaterialTheme.typography.labelMedium,
                        color = BluePrimary
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        upcomingSubjectDialog = null
                        activeTab = AppTab.MOCK_TEST
                        viewModel.startNewMockTest()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                ) {
                    Text("Practice Concrete Now")
                }
            },
            dismissButton = {
                TextButton(onClick = { upcomingSubjectDialog = null }) {
                    Text("Close", color = SlateMuted)
                }
            }
        )
    }
}
