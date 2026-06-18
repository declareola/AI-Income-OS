package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.example.ui.*
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.data.FirestoreService

class MainActivity : ComponentActivity() {
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Initialize Firebase Firestore safe sandbox flow
        FirestoreService.init(applicationContext)
        enableEdgeToEdge()
        setContent {
            val isDark = viewModel.isDarkTheme
            MyApplicationTheme(darkTheme = isDark) {
                val currentScreen by viewModel.currentScreen.collectAsState()

                when (currentScreen) {
                    is Screen.LoginSignup -> LoginSignupScreen(viewModel = viewModel)
                    is Screen.OnboardingIntro -> OnboardingIntro(viewModel = viewModel)
                    is Screen.SelectPersona -> SelectPersona(viewModel = viewModel)
                    is Screen.ImportData -> ImportData(viewModel = viewModel)
                    is Screen.IncomeGoal -> IncomeGoal(viewModel = viewModel)
                    else -> {
                        // Standard Hub screens with bottom bar & top header
                        MainHubContainer(viewModel = viewModel) { innerPadding ->
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(innerPadding)
                            ) {
                                when (val screen = currentScreen) {
                                    is Screen.DashboardHome -> DashboardHomeScreen(viewModel = viewModel)
                                    is Screen.OpportunityFeed -> OpportunityFeedScreen(viewModel = viewModel)
                                    is Screen.OpportunityDetail -> OpportunityDetailScreen(viewModel = viewModel, oppId = screen.oppId)
                                    is Screen.CVOptimizer -> CVOptimizerScreen(viewModel = viewModel)
                                    is Screen.SkillAssessment -> SkillAssessmentScreen(viewModel = viewModel, topic = screen.topic)
                                    is Screen.ApplicationTracker -> ApplicationTrackerScreen(viewModel = viewModel)
                                    is Screen.AnalyticsStats -> AnalyticsStatsScreen(viewModel = viewModel)
                                    is Screen.ProfileSettings -> ProfileAndSettingsScreen(viewModel = viewModel)
                                    is Screen.BusinessDiagnostics -> BusinessDiagnosticsScreen(viewModel = viewModel)
                                    is Screen.SkillsGapAnalyzer -> SkillsGapAnalyzerScreen(viewModel = viewModel)
                                    is Screen.JobMatchAlignment -> JobMatchAlignmentScreen(viewModel = viewModel)
                                    is Screen.NotificationCenter -> NotificationCenterScreen(viewModel = viewModel)
                                    is Screen.RecommendationFeed -> RecommendationFeedScreen(viewModel = viewModel)
                                    is Screen.OpportunityScraperConsole -> OpportunityScraperConsoleScreen(viewModel = viewModel)
                                    is Screen.WalletDashboard -> WalletDashboardScreen(viewModel = viewModel)
                                    else -> {}
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
