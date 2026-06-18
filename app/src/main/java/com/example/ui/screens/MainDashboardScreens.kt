package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.*
import com.example.ui.MainViewModel
import com.example.ui.Screen
import com.example.ui.theme.*

// --- MAIN HUB LAYOUT WITH BOTTOM NAVIGATION ---
@Composable
fun MainHubContainer(
    viewModel: MainViewModel,
    subContent: @Composable (PaddingValues) -> Unit
) {
    val currentView by viewModel.currentScreen.collectAsState()

    Scaffold(
        topBar = {
            HeaderBar(viewModel = viewModel)
        },
        bottomBar = {
            BottomNavBar(
                currentView = currentView,
                onTabSelect = { target ->
                    viewModel.navigate(target)
                }
            )
        },
        content = { insets ->
            val isOnline by viewModel.networkConnected.collectAsState()
            Column(modifier = Modifier.padding(insets)) {
                if (!isOnline) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(WarningAmber)
                            .padding(horizontal = 16.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CloudOff,
                            contentDescription = "Offline Active",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "OFFLINE: Local-First Synchronization Active",
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Box(modifier = Modifier.fillMaxSize()) {
                    subContent(PaddingValues(0.dp))
                }
            }
        }
    )
}

@Composable
fun HeaderBar(viewModel: MainViewModel) {
    Surface(
        color = DeepNavy,
        tonalElevation = 4.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Profile Avatar Initial
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(SuccessFixed)
                        .clickable { viewModel.navigate(Screen.ProfileSettings) },
                    contentAlignment = Alignment.Center
                ) {
                    val initials = if (viewModel.userName.isNotEmpty()) {
                        if (viewModel.userName.length >= 2) viewModel.userName.take(2).uppercase() else viewModel.userName.uppercase()
                    } else "OL"
                    Text(
                        text = initials,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "AI Income OS",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                    Text(
                        text = "SYSTEM ONLINE",
                        style = MaterialTheme.typography.labelSmall,
                        color = SuccessFixed,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Right side buttons
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                    onClick = { viewModel.navigate(Screen.AnalyticsStats) },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Troubleshoot,
                        contentDescription = "System Latency Logs",
                        tint = HighlightBlueVariant
                    )
                }
                IconButton(
                    onClick = { viewModel.navigate(Screen.ProfileSettings) },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "System Settings",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun BottomNavBar(currentView: Screen, onTabSelect: (Screen) -> Unit) {
    Surface(
        color = Color.White,
        border = BorderStroke(1.dp, SoftGrayBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .navigationBarsPadding()
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TabItem(
                label = "Home",
                icon = Icons.Default.Home,
                selected = currentView == Screen.DashboardHome,
                onClick = { onTabSelect(Screen.DashboardHome) }
            )
            TabItem(
                label = "Opportunities",
                icon = Icons.Default.WorkOutline,
                selected = currentView == Screen.OpportunityFeed || currentView is Screen.OpportunityDetail,
                onClick = { onTabSelect(Screen.OpportunityFeed) }
            )
            TabItem(
                label = "AI Coach",
                icon = Icons.Default.AutoAwesome,
                selected = currentView == Screen.CVOptimizer || currentView is Screen.SkillAssessment,
                onClick = { onTabSelect(Screen.CVOptimizer) }
            )
            TabItem(
                label = "Applications",
                icon = Icons.Default.AssignmentTurnedIn,
                selected = currentView == Screen.ApplicationTracker,
                onClick = { onTabSelect(Screen.ApplicationTracker) }
            )
            TabItem(
                label = "Profile",
                icon = Icons.Default.AccountCircle,
                selected = currentView == Screen.ProfileSettings || currentView == Screen.AnalyticsStats,
                onClick = { onTabSelect(Screen.ProfileSettings) }
            )
        }
    }
}

@Composable
fun RowScope.TabItem(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit) {
    val color = if (selected) PrecisionBlue else NeutralGray
    val weight = if (selected) FontWeight.Bold else FontWeight.Medium

    Column(
        modifier = Modifier
            .weight(1f)
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = color,
            fontWeight = weight,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

// --- SCREEN 1: DASHBOARD HOME (Income Optimization Score) ---
@Composable
fun DashboardHomeScreen(viewModel: MainViewModel) {
    val apps by viewModel.applications.collectAsState()
    val opportunities by viewModel.opportunities.collectAsState()
    val scrollState = rememberScrollState()

    val recommendedOpps = opportunities.filter { it.matchScore >= 85 }

    val transactionList by viewModel.incomeTransactions.collectAsState()
    val currentAccum = transactionList.sumOf { it.amount }.toInt()
    val percentage = if (viewModel.targetIncome > 0) {
        (currentAccum.toFloat() / viewModel.targetIncome.toFloat() * 100).toInt()
    } else 0
    val progressFract = if (viewModel.targetIncome > 0) {
        (currentAccum.toFloat() / viewModel.targetIncome.toFloat()).coerceIn(0f, 1f)
    } else 0f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Welcome Greeting
        Text(
            text = "Welcome back, ${viewModel.userName}!",
            style = MaterialTheme.typography.headlineLarge,
            color = DeepNavy,
            fontWeight = FontWeight.ExtraBold
        )
        Text(
            text = "Ready to grow your income as a ${viewModel.userTitle}?",
            style = MaterialTheme.typography.bodyLarge,
            color = NeutralGray,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Monthly Income Goal Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SuccessLight),
            border = BorderStroke(1.2.dp, SuccessGreen),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "MONTHLY INCOME TARGET PROGRESS",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = SuccessGreen
                    )
                    Surface(color = SuccessGreen, shape = RoundedCornerShape(12.dp)) {
                        Text(
                            text = "SYSTEM ACTIVE",
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                val formattedGoal = java.text.DecimalFormat("#,###").format(viewModel.targetIncome)
                val formattedAccum = java.text.DecimalFormat("#,###").format(currentAccum)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = "₦$formattedAccum / ₦$formattedGoal",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Black,
                            color = DeepNavy
                        )
                        Text(
                            text = "Accumulated from active contracts & jobs",
                            style = MaterialTheme.typography.bodySmall,
                            color = NeutralGray
                        )
                    }
                    Text(
                        text = "$percentage%",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Black,
                        color = SuccessGreen
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                LinearProgressIndicator(
                    progress = progressFract,
                    color = SuccessGreen,
                    trackColor = SoftGrayBorder,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                )

                Spacer(modifier = Modifier.height(12.dp))

                val gap = viewModel.targetIncome - currentAccum
                val formattedGap = java.text.DecimalFormat("#,###").format(if (gap > 0) gap else 0)
                Text(
                    text = "₦$formattedGap remaining to fill your monthly income gap.",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hero Score Gauge Card (INCOME_GROWTH_ENGINE dynamic Health Score)
        val stabilityScore = if (transactionList.any { it.isRecurring }) 30 else (if (transactionList.isNotEmpty()) 15 else 0)
        val growthScore = if (transactionList.size >= 3) 25 else (if (transactionList.isNotEmpty()) 12 else 0)
        val distinctSources = transactionList.map { it.source.uppercase() }.distinct().size
        val diversityScore = when (distinctSources) {
            0 -> 0
            1 -> 10
            2 -> 15
            else -> 20
        }
        val goalProgressScore = (progressFract * 15f).toInt()
        val appActivityScore = if (apps.size >= 3) 10 else (if (apps.isNotEmpty()) 5 else 0)
        
        val calculatedHealthScore = (stabilityScore + growthScore + diversityScore + goalProgressScore + appActivityScore).coerceIn(15, 100)
        val healthLevelText = when {
            calculatedHealthScore >= 90 -> "EXCELLENT"
            calculatedHealthScore >= 75 -> "STRONG"
            calculatedHealthScore >= 60 -> "AVERAGE"
            else -> "NEEDS ATTENTION"
        }
        val healthLevelColor = when {
            calculatedHealthScore >= 90 -> SuccessGreen
            calculatedHealthScore >= 75 -> SuccessFixed
            calculatedHealthScore >= 60 -> WarningAmber
            else -> ErrorRed
        }

        // Dynamic annualized estimate
        val annualEstimateDecimal = (currentAccum * 12) + 3600000
        val formattedAnnual = java.text.DecimalFormat("#,###").format(annualEstimateDecimal)

        Card(
            modifier = Modifier.fillMaxWidth().testTag("income_health_score_card"),
            colors = CardDefaults.cardColors(containerColor = DeepNavy),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "DYNAMIC INCOME HEALTH OS INDEX",
                    style = MaterialTheme.typography.labelLarge,
                    color = SuccessFixed,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Score meter
                Box(contentAlignment = Alignment.Center) {
                    // Outer Ring
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .border(width = 8.dp, color = HighlightBlueVariant.copy(alpha = 0.2f), shape = CircleShape)
                    )
                    // Filled Segment (Simulated with health-color indicator)
                    Box(
                        modifier = Modifier
                            .size(120.dp)
                            .border(width = 8.dp, color = healthLevelColor, shape = CircleShape)
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$calculatedHealthScore",
                            style = MaterialTheme.typography.displayLarge,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                        Text(
                            text = "/ 100",
                            style = MaterialTheme.typography.bodyMedium,
                            color = HighlightBlueVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                
                Surface(
                    color = healthLevelColor.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "LEVEL: $healthLevelText",
                        color = healthLevelColor,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "ANNUALIZED ESTIMATE", style = MaterialTheme.typography.labelSmall, color = HighlightBlueVariant)
                        Text(text = "₦$formattedAnnual", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black, color = Color.White)
                        Text(text = "BASED ON CURRENT TRACK", style = MaterialTheme.typography.labelSmall, color = SuccessFixed, fontWeight = FontWeight.Bold)
                    }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(text = "MATCH COMPATIBILITY", style = MaterialTheme.typography.labelSmall, color = HighlightBlueVariant)
                        Text(text = "91%", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black, color = Color.White)
                        Text(text = "TOP 4% IN WEST AFRICA", style = MaterialTheme.typography.labelSmall, color = SuccessFixed, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- SECONDARY CASHFLOW TRACKER SECTION (INCOME ENGINE) ---
        var showAddIncomeDialog by remember { mutableStateOf(false) }
        val incomeTransactionsList by viewModel.incomeTransactions.collectAsState()

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Secondary Cashflow Tracker",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy
            )
            Button(
                onClick = { showAddIncomeDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.height(34.dp).testTag("add_income_stream_button")
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add income log",
                    modifier = Modifier.size(16.dp),
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "ADD LOG", style = MaterialTheme.typography.labelMedium, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (incomeTransactionsList.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SoftGrayBorder)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "No auxiliary income logs created yet.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = NeutralGray,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "Securely record supplemental sales, consulting, or freelance commissions to close matches.",
                        style = MaterialTheme.typography.bodySmall,
                        color = NeutralGray.copy(alpha = 0.8f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                incomeTransactionsList.forEach { tx ->
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("income_tx_card_${tx.id}"),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.dp, SoftGrayBorder)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = tx.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = DeepNavy
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(
                                        color = if (tx.category == "ACTIVE") HighlightBlueVariant else SuccessLight,
                                        shape = RoundedCornerShape(4.dp)
                                    ) {
                                        Text(
                                            text = tx.category,
                                            color = if (tx.category == "ACTIVE") PrecisionBlue else SuccessGreen,
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Source: ${tx.source} • Registered: ${tx.date}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = NeutralGray
                                )
                            }
                            
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "+₦${java.text.DecimalFormat("#,###").format(tx.amount)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Black,
                                    color = SuccessGreen,
                                    modifier = Modifier.padding(end = 6.dp)
                                )
                                IconButton(
                                    onClick = { viewModel.deleteIncomeTransaction(tx.id) },
                                    modifier = Modifier.size(32.dp).testTag("delete_income_${tx.id}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Delete transaction",
                                        tint = ErrorRed.copy(alpha = 0.8f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        if (showAddIncomeDialog) {
            var titleText by remember { mutableStateOf("") }
            var sourceText by remember { mutableStateOf("") }
            var amountText by remember { mutableStateOf("") }
            var activeCategory by remember { mutableStateOf("ACTIVE") }
            var recurringStatus by remember { mutableStateOf(false) }

            AlertDialog(
                onDismissRequest = { showAddIncomeDialog = false },
                title = {
                    Text(
                        text = "Log Supplement Cashflow",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy
                    )
                },
                text = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Log a verified multi-source stream to automatically calculate match gaps and goal index metrics.",
                            style = MaterialTheme.typography.bodySmall,
                            color = NeutralGray
                        )
                        OutlinedTextField(
                            value = titleText,
                            onValueChange = { titleText = it },
                            label = { Text("Income Description") },
                            placeholder = { Text("E.g. Web Development project") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("add_income_desc"),
                            colors = onboardingTextFieldColors()
                        )
                        OutlinedTextField(
                            value = sourceText,
                            onValueChange = { sourceText = it },
                            label = { Text("Source Category") },
                            placeholder = { Text("E.g. Freelance Client") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("add_income_source"),
                            colors = onboardingTextFieldColors()
                        )
                        OutlinedTextField(
                            value = amountText,
                            onValueChange = { amountText = it },
                            label = { Text("Cash Amount (₦)") },
                            placeholder = { Text("E.g. 50000") },
                            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                            ),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("add_income_amount"),
                            colors = onboardingTextFieldColors()
                        )
                        
                        // Active/Passive toggle
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "Category classification:", style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                            Row {
                                FilterChip(
                                    selected = activeCategory == "ACTIVE",
                                    onClick = { activeCategory = "ACTIVE" },
                                    label = { Text("Active") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = HighlightBlueVariant,
                                        selectedLabelColor = PrecisionBlue
                                    ),
                                    modifier = Modifier.testTag("add_income_chip_active")
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                FilterChip(
                                    selected = activeCategory == "PASSIVE",
                                    onClick = { activeCategory = "PASSIVE" },
                                    label = { Text("Passive") },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = SuccessLight,
                                        selectedLabelColor = SuccessGreen
                                    ),
                                    modifier = Modifier.testTag("add_income_chip_passive")
                                )
                            }
                        }

                        // Recurring switch
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = "Is this stream recurring?", style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                            Switch(
                                checked = recurringStatus,
                                onCheckedChange = { recurringStatus = it },
                                colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
                                modifier = Modifier.testTag("add_income_recurring")
                            )
                        }
                    }
                },
                confirmButton = {
                    Button(
                        onClick = {
                            val parsedAmount = amountText.toDoubleOrNull() ?: 0.0
                            if (titleText.isNotBlank() && parsedAmount > 0.0) {
                                val currentDate = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(java.util.Date())
                                viewModel.insertIncomeTransaction(
                                    title = titleText.trim(),
                                    source = sourceText.trim().ifEmpty { "Default Stream" },
                                    amount = parsedAmount,
                                    date = currentDate,
                                    category = activeCategory,
                                    isRecurring = recurringStatus
                                )
                                showAddIncomeDialog = false
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                        modifier = Modifier.testTag("add_income_submit_btn")
                    ) {
                        Text("Add Stream", color = Color.White)
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showAddIncomeDialog = false },
                        modifier = Modifier.testTag("add_income_cancel_btn")
                    ) {
                        Text("Cancel", color = NeutralGray)
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // --- SECTION MAIN: WEST AFRICAN SME CASH-FLOW & DIAGNOSTICS (BUSINESS_GROWTH_ENGINE) ---
        Card(
            modifier = Modifier.fillMaxWidth().testTag("sme_diagnostics_suite_card"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, PrecisionBlue)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "WEST AFRICAN SME DIAGNOSTICS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = PrecisionBlue
                    )
                    Surface(color = HighlightBlueVariant, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = "AI OS SUITE",
                            color = PrecisionBlue,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "SME Cash-flow & Revenue Accelerator",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Diagnose cash flow health, calculate Business Health and Funding Readiness scores, and unlock personalized revenue growth recommendations tailored for Nigerian tech hubs, informal traders, and freelancers.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = { viewModel.navigate(Screen.BusinessDiagnostics) },
                    colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("navigate_sme_diagnostics_btn")
                ) {
                    Icon(imageVector = Icons.Default.TrendingUp, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("START BUSINESS DIAGNOSTIC", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- SECTION A: GAMIFIED MILESTONES & ACHIEVEMENTS (INCOME_GROWTH_ENGINE) ---
        Text(
            text = "Earning Milestones & Achievements",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy
        )
        Text(
            text = "Unlock elite career badges as you track secondary income sources.",
            style = MaterialTheme.typography.bodySmall,
            color = NeutralGray,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        val totalEarningsAccumulated = incomeTransactionsList.sumOf { it.amount }
        val distinctSourcesCount = incomeTransactionsList.map { it.source.uppercase() }.distinct().size
        val hasRecurringStream = incomeTransactionsList.any { it.isRecurring }

        // Achievements list layout
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Achievement 1: Bronze Hustler (₦50,000)
            val isBronzeUnlocked = totalEarningsAccumulated >= 50000
            AchievementBadgeItem(
                title = "Bronze Hustler",
                desc = "Track ₦50k in side streams",
                unlocked = isBronzeUnlocked,
                icon = Icons.Default.Star,
                badgeColor = Color(0xFFCD7F32) // Bronze
            )

            // Achievement 2: Silver Strategist (₦150,000)
            val isSilverUnlocked = totalEarningsAccumulated >= 150000
            AchievementBadgeItem(
                title = "Silver Strategist",
                desc = "Track ₦150k in side streams",
                unlocked = isSilverUnlocked,
                icon = Icons.Default.WorkspacePremium,
                badgeColor = Color(0xFFC0C0C0) // Silver
            )

            // Achievement 3: Gold Sovereign (₦500,000)
            val isGoldUnlocked = totalEarningsAccumulated >= 500000
            AchievementBadgeItem(
                title = "Gold Sovereign",
                desc = "Track ₦500k in side streams",
                unlocked = isGoldUnlocked,
                icon = Icons.Default.WorkspacePremium,
                badgeColor = Color(0xFFFFD700) // Gold
            )

            // Achievement 4: Multi-Stream Guru (3+ sources)
            val isMultiUnlocked = distinctSourcesCount >= 3
            AchievementBadgeItem(
                title = "Multi-Stream Guru",
                desc = "Log 3+ unique sources",
                unlocked = isMultiUnlocked,
                icon = Icons.Default.Add,
                badgeColor = PrecisionBlue
            )

            // Achievement 5: Recurring Oracle (recurring stream exists)
            val isOracleUnlocked = hasRecurringStream
            AchievementBadgeItem(
                title = "Recurring Oracle",
                desc = "Maintain 1+ recurring stream",
                unlocked = isOracleUnlocked,
                icon = Icons.Default.Verified,
                badgeColor = SuccessGreen
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- SECTION B: SIDE HUSTLE MATCHING ENGINE & LAUNCH WORKBOOKS (SIDE_HUSTLE_ENGINE) ---
        Text(
            text = "AI Side Hustle Launcher",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy
        )
        Text(
            text = "Select your daily hours and start capital to find compatible high-yield micro ventures.",
            style = MaterialTheme.typography.bodySmall,
            color = NeutralGray,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        var selectedHours by remember { mutableStateOf(2) } // 2, 4, 6
        var selectedCapital by remember { mutableStateOf("Free") } // "Free", "Low", "Medium"

        // Step completion states (local interactive checking)
        var step1Done by remember { mutableStateOf(false) }
        var step2Done by remember { mutableStateOf(false) }
        var step3Done by remember { mutableStateOf(false) }
        var step4Done by remember { mutableStateOf(false) }
        var step5Done by remember { mutableStateOf(false) }

        // Trigger dynamic matching
        val matchedHustle = when {
            selectedHours == 2 && selectedCapital == "Free" -> SideHustleInfo(
                title = "Resume Writing & ATS Optimizer",
                cost = "₦0 Startup Capital",
                speed = "Earn in 7 Days",
                potential = "₦120,000 / month",
                matchScore = 95,
                tagColor = SuccessLight,
                tagText = "HIGH SPEED",
                step1 = "Set up visual gig samples on LinkedIn & local WhatsApp forums.",
                step2 = "Draft 3 ATS-compliant template formats focused on tech or finance.",
                step3 = "Pitch the first 5 graduates using our built-in CV Optimizer tool.",
                step4 = "Deliver resumes with optimized, actionable dynamic bullet structures.",
                step5 = "Collect client references to lock referral bonuses."
            )
            selectedHours == 2 && selectedCapital == "Low" -> SideHustleInfo(
                title = "POS Cashpoint Agent Integration",
                cost = "₦15,000 Starter Capital",
                speed = "Earn in 3 Days",
                potential = "₦220,000 / month",
                matchScore = 93,
                tagColor = HighlightBlueVariant,
                tagText = "MOST STABLE",
                step1 = "Rent standard mobile POS terminal or contact local merchant banks.",
                step2 = "Select maximum traffic location (bus stops, markets, university gates).",
                step3 = "Bootstrap baseline float cash of ₦10,000 for local cash withdrawals.",
                step4 = "Implement safe cash-drawer limits and register with daily logs.",
                step5 = "Convert commissions into recurring transactions in your Income tracker."
            )
            selectedHours == 4 && selectedCapital == "Free" -> SideHustleInfo(
                title = "Creative VA & Digital Support Helper",
                cost = "₦0 Startup Capital",
                speed = "Earn in 14 Days",
                potential = "₦180,000 / month",
                matchScore = 91,
                tagColor = SuccessLight,
                tagText = "SCALABLE",
                step1 = "Audit personal skills (Canva design, scheduling, email outreach).",
                step2 = "Register on online gig platforms or local remote services hubs.",
                step3 = "Send 12 custom cold pitches daily to SME founders in Lagos.",
                step4 = "Define specific hours availability and strict task scopes.",
                step5 = "Consolidate monthly client retainers to boost stability score."
            )
            selectedHours == 4 && selectedCapital == "Low" -> SideHustleInfo(
                title = "Canva Content & Social Media Strategist",
                cost = "₦5,000 Platform Costs",
                speed = "Earn in 10 Days",
                potential = "₦250,000 / month",
                matchScore = 88,
                tagColor = WarningLight,
                tagText = "DEMAND DRIVEN",
                step1 = "Acquire premium templates or build 5 niche sample content packs.",
                step2 = "Post visual case studies showcasing traffic impact on Instagram.",
                step3 = "Pitch 10 local retailers a monthly ₦30k visual asset program.",
                step4 = "Deliver high-yield weekly posts, reels, and stories schedules.",
                step5 = "Upsell copywriting drafts to double your billing rate."
            )
            selectedHours == 6 && selectedCapital == "Medium" -> SideHustleInfo(
                title = "Mini E-Commerce & Distribution Hub",
                cost = "₦50,000 Initial Stock",
                speed = "Earn in 30 Days",
                potential = "₦450,000 / month",
                matchScore = 94,
                tagColor = SuccessLight,
                tagText = "HIGH YIELD",
                step1 = "Identify high-demand micro retail items (earbuds, cosmetic tools).",
                step2 = "Procure stock using affordable, reliable mini-import portals.",
                step3 = "Publish video product listings on TikTok & WhatsApp Business.",
                step4 = "Implement same-day local courier delivery configurations.",
                step5 = "Track net income minus expenses in Cashflow Tracker log daily."
            )
            else -> SideHustleInfo(
                title = "Digital Copywriter & Sales Funnel Builder",
                cost = "₦0 Startup Capital",
                speed = "Earn in 8 Days",
                potential = "₦150,000 / month",
                matchScore = 89,
                tagColor = HighlightBlueVariant,
                tagText = "AI INTEGRATED",
                step1 = "Train on copywriting fundamentals (AIDA methodology).",
                step2 = "Create 3 sample landing page sales drafts in Google Docs.",
                step3 = "Identify local online sellers with lagging or simple landing pages.",
                step4 = "Email mock rewrites to demonstrate immediate conversion increase.",
                step5 = "Close client contracts and log client retainer on-device."
            )
        }

        // RESET COMPANION
        val resetRoadmapCheckboxes = {
            step1Done = false
            step2Done = false
            step3Done = false
            step4Done = false
            step5Done = false
        }

        Card(
            modifier = Modifier.fillMaxWidth().testTag("side_hustle_matching_card"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                // Selector 1: Available Hours
                Text(text = "AVAILABLE TIME COMMITMENT", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(2, 4, 6).forEach { hours ->
                        val isSelected = selectedHours == hours
                        val bg = if (isSelected) DeepNavy else SupportContainer
                        val txt = if (isSelected) Color.White else NeutralGray
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    selectedHours = hours
                                    resetRoadmapCheckboxes()
                                }
                                .testTag("hours_chip_$hours"),
                            color = bg,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "$hours hrs/day",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = txt,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Selector 2: Startup Capital
                Text(text = "MAXIMUM STARTUP CAPITAL", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(
                        Pair("Free", "₦0"),
                        Pair("Low", "<₦20k"),
                        Pair("Medium", "₦50k+")
                    ).forEach { cap ->
                        val isSelected = selectedCapital == cap.first
                        val bg = if (isSelected) PrecisionBlue else SupportContainer
                        val txt = if (isSelected) Color.White else NeutralGray
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    selectedCapital = cap.first
                                    resetRoadmapCheckboxes()
                                }
                                .testTag("capital_chip_${cap.first}"),
                            color = bg,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "${cap.first} (${cap.second})",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = txt,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder))
                Spacer(modifier = Modifier.height(16.dp))

                // --- MATCH SECTION RESULT VIEW ---
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = matchedHustle.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Black,
                                color = DeepNavy
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                color = matchedHustle.tagColor,
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text(
                                    text = matchedHustle.tagText,
                                    color = if (matchedHustle.tagColor == SuccessLight) SuccessGreen else PrecisionBlue,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Potential Yield: ${matchedHustle.potential} • ${matchedHustle.cost}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = NeutralGray
                        )
                    }

                    // Circular Match Score
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(start = 12.dp)) {
                        Text(
                            text = "${matchedHustle.matchScore}%",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = SuccessGreen
                        )
                        Text(text = "MATCH", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // --- LAUNCH TIMELINE ROADMAP & CHECKLIST ---
                Surface(
                    color = SlateBackground,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "LAUNCH WORKBOOK (" + matchedHustle.speed + ")",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                        Text(
                            text = "Check off these steps interactively as you bootstrap.",
                            style = MaterialTheme.typography.bodySmall,
                            color = NeutralGray,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // 5 Steps List with interactive state
                        LaunchStepRow(stepNo = 1, text = matchedHustle.step1, checked = step1Done, onCheckChanged = { step1Done = it }, tag = "step1")
                        LaunchStepRow(stepNo = 2, text = matchedHustle.step2, checked = step2Done, onCheckChanged = { step2Done = it }, tag = "step2")
                        LaunchStepRow(stepNo = 3, text = matchedHustle.step3, checked = step3Done, onCheckChanged = { step3Done = it }, tag = "step3")
                        LaunchStepRow(stepNo = 4, text = matchedHustle.step4, checked = step4Done, onCheckChanged = { step4Done = it }, tag = "step4")
                        LaunchStepRow(stepNo = 5, text = matchedHustle.step5, checked = step5Done, onCheckChanged = { step5Done = it }, tag = "step5")

                        // Progress representation
                        Spacer(modifier = Modifier.height(12.dp))
                        val doneCount = listOf(step1Done, step2Done, step3Done, step4Done, step5Done).count { it }
                        val doneFract = doneCount / 5f
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Workbook Progress: $doneCount/5 Completed",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = DeepNavy
                            )
                            Text(
                                text = "${(doneFract * 100).toInt()}%",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Black,
                                color = PrecisionBlue
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = doneFract,
                            color = PrecisionBlue,
                            trackColor = SoftGrayBorder,
                            modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp))
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Horizontal Matches Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Premium Opportunity Matches",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy
            )
            Text(
                text = "VIEW FEED",
                color = PrecisionBlue,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { viewModel.navigate(Screen.OpportunityFeed) }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(recommendedOpps) { opp ->
                OpportunityMatchCard(opp = opp, onDetailClick = {
                    viewModel.navigate(Screen.OpportunityDetail(opp.id))
                })
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // High-Yield Skill Gaps
        Text(
            text = "High-Yield Local Skill Gaps",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy
        )

        Spacer(modifier = Modifier.height(12.dp))

        SkillGapProgressRow(
            skill = "Jetpack Compose & Kotlin Flow",
            marketPremium = "+₦450k/mo Market Premium",
            progress = 0.85f
        )
        Spacer(modifier = Modifier.height(8.dp))
        SkillGapProgressRow(
            skill = "Client Pitching & Contract Bidding",
            marketPremium = "+₦300k/mo Market Premium",
            progress = 0.40f
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Recommended Actions
        Text(
            text = "Action Center",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.EditNote,
            title = "Tailor & Optimize Digital CV",
            desc = "Automatically polish resume bullets using high-impact dynamic structures.",
            onClick = { viewModel.navigate(Screen.CVOptimizer) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.AutoAwesome,
            title = "AI Skill Intelligence Suite & Pathways",
            desc = "Analyze high-yield skill gaps, compile study ROI and generate custom micro-learning paths.",
            onClick = { viewModel.navigate(Screen.SkillsGapAnalyzer) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.Assessment,
            title = "AI Recruiter Matching & ATS Playground",
            desc = "Audit recruitment alignment weight filters, detect scam risks, and optimize ATS keyword coherence.",
            onClick = { viewModel.navigate(Screen.JobMatchAlignment) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.VerifiedUser,
            title = "Verify Skill: Mobile Development",
            desc = "Unlock 4.2x more pings from companies by passing this brief challenge.",
            onClick = {
                viewModel.loadSkillAssessment("Mobile Development")
                viewModel.navigate(Screen.SkillAssessment("Mobile Development"))
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.Notifications,
            title = "Interactive Notification Center",
            desc = "Manage real-time channels (Push, SMS, Whatsapp), set quiet hours, toggle Pidgin English, and trigger live simulation tests.",
            onClick = { viewModel.navigate(Screen.NotificationCenter) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.AutoAwesome,
            title = "Next Best Action Recommendations",
            desc = "Receive rank-weighted income recommendations and consult the interactive AI Recommendation Assistant.",
            onClick = { viewModel.navigate(Screen.RecommendationFeed) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.FactCheck,
            title = "Scrapers & Verification Admin Suite",
            desc = "Inspect automated web scrapers, AI scam parameters, trust score calculation breakdowns, and target user reports.",
            onClick = { viewModel.navigate(Screen.OpportunityScraperConsole) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        RecommendedActionItem(
            icon = Icons.Default.AccountBalanceWallet,
            title = "Dual-Wallet Ledger & Gig Escrow",
            desc = "Manage NGN/USD available balances, trigger local payout transfers, view immutable credits ledger and sign escrow gigs.",
            onClick = { viewModel.navigate(Screen.WalletDashboard) }
        )
    }
}

@Composable
fun OpportunityMatchCard(opp: OpportunityEntity, onDetailClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(260.dp)
            .clickable(onClick = onDetailClick),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = SuccessLight,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "${opp.matchScore}% MATCH",
                        color = SuccessGreen,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Icon(imageVector = Icons.Default.Bolt, contentDescription = null, tint = WarningAmber)
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = opp.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = opp.company,
                style = MaterialTheme.typography.bodyMedium,
                color = NeutralGray
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Payments, contentDescription = null, tint = NeutralGray, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = opp.salary, style = MaterialTheme.typography.labelMedium, color = DeepNavy)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = opp.description,
                style = MaterialTheme.typography.bodyMedium,
                color = NeutralGray,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp
            )
        }
    }
}

@Composable
fun SkillGapProgressRow(skill: String, marketPremium: String, progress: Float) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = skill, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                Text(text = marketPremium, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = SuccessGreen)
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = progress,
                color = PrecisionBlue,
                trackColor = SupportContainer,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp))
            )
        }
    }
}

@Composable
fun RecommendedActionItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, desc: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(SupportContainer, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = PrecisionBlue)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                Text(text = desc, style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
            }
            Icon(imageVector = Icons.Default.ChevronRight, contentDescription = null, tint = NeutralGray)
        }
    }
}

// --- SCREEN 2: OPPORTUNITY FEED ---
@Composable
fun OpportunityFeedScreen(viewModel: MainViewModel) {
    val opportunities by viewModel.opportunities.collectAsState()
    var searchTxt by remember { mutableStateOf("") }
    var activeFilter by remember { mutableStateOf("All") }

    val filteredList = opportunities.filter { opp ->
        val matchesSearch = opp.title.contains(searchTxt, ignoreCase = true) || opp.company.contains(searchTxt, ignoreCase = true)
        val matchesFilter = when (activeFilter) {
            "Jobs" -> opp.type == "JOB"
            "Grants" -> opp.type == "GRANT"
            "Freelance" -> opp.type == "FREELANCE"
            else -> true
        }
        matchesSearch && matchesFilter
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .padding(16.dp)
    ) {
        // Search bar
        TextField(
            value = searchTxt,
            onValueChange = { searchTxt = it },
            placeholder = { Text("Search matches by keyword...") },
            leadingIcon = { Icon(imageVector = Icons.Default.Search, contentDescription = null, tint = NeutralGray) },
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Horizontal filter chips
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("All", "Jobs", "Grants", "Freelance").forEach { choice ->
                val isSelected = activeFilter == choice
                val bg = if (isSelected) DeepNavy else Color.White
                val txt = if (isSelected) Color.White else NeutralGray
                val border = if (isSelected) Color.Transparent else SoftGrayBorder
                Surface(
                    color = bg,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, border),
                    modifier = Modifier.clickable { activeFilter = choice }
                ) {
                    Text(
                        text = choice,
                        color = txt,
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (filteredList.isEmpty()) {
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(imageVector = Icons.Default.HourglassEmpty, contentDescription = null, tint = NeutralGray, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No matches configured", style = MaterialTheme.typography.bodyLarge, color = NeutralGray)
                    }
                }
            } else {
                items(filteredList, key = { it.id }) { opp ->
                    var isVisible by remember { mutableStateOf(false) }
                    LaunchedEffect(opp.id) {
                        isVisible = true
                    }
                    androidx.compose.animation.AnimatedVisibility(
                        visible = isVisible,
                        enter = androidx.compose.animation.fadeIn(
                            animationSpec = androidx.compose.animation.core.tween(durationMillis = 350)
                        ) + androidx.compose.animation.slideInVertically(
                            initialOffsetY = { 40 },
                            animationSpec = androidx.compose.animation.core.tween(durationMillis = 350)
                        )
                    ) {
                        FeedOpportunityCard(
                            opp = opp,
                            onApply = { viewModel.applyToOpportunity(opp) },
                            onViewDetail = { viewModel.navigate(Screen.OpportunityDetail(opp.id)) },
                            onResolveFlag = { actionClear -> viewModel.updateOpportunityFlag(opp, actionClear) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MatchScoreTooltipDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null,
                    tint = PrecisionBlue,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "AI Match Score Criteria",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Your AI Match Score indicates alignment with technical and financial criteria.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepNavy
                )
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder.copy(alpha = 0.5f)))
                
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "• ", style = MaterialTheme.typography.titleMedium, color = PrecisionBlue, fontWeight = FontWeight.Bold)
                    Column {
                        Text(text = "Profile Alignment (40%)", style = MaterialTheme.typography.bodyMedium, color = DeepNavy, fontWeight = FontWeight.Bold)
                        Text(text = "Matches your current role, background, CV keyword and location.", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "• ", style = MaterialTheme.typography.titleMedium, color = PrecisionBlue, fontWeight = FontWeight.Bold)
                    Column {
                        Text(text = "Skill Assessments (35%)", style = MaterialTheme.typography.bodyMedium, color = DeepNavy, fontWeight = FontWeight.Bold)
                        Text(text = "Verified points from completing the local MCQ skill challenges.", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "• ", style = MaterialTheme.typography.titleMedium, color = PrecisionBlue, fontWeight = FontWeight.Bold)
                    Column {
                        Text(text = "Stipend Match (25%)", style = MaterialTheme.typography.bodyMedium, color = DeepNavy, fontWeight = FontWeight.Bold)
                        Text(text = "Sync between your target monthly income goal and offered salary.", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "💡 Pro Tip: Complete targeted skill challenges on the home feed to verify credentials and increase score by up to 35%!",
                    style = MaterialTheme.typography.bodySmall,
                    color = SuccessGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("GOT IT", fontWeight = FontWeight.Bold, color = PrecisionBlue)
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(16.dp)
    )
}

@Composable
fun FeedOpportunityCard(
    opp: OpportunityEntity,
    onApply: () -> Unit,
    onViewDetail: () -> Unit,
    onResolveFlag: (Boolean) -> Unit
) {
    var showExplanation by remember { mutableStateOf(false) }
    val haptics = LocalHapticFeedback.current

    if (showExplanation) {
        MatchScoreTooltipDialog(onDismiss = { showExplanation = false })
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onViewDetail),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Flag or Score Row
            if (opp.isFlagged) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(WarningLight, RoundedCornerShape(8.dp))
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Warning, contentDescription = null, tint = WarningAmber, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = opp.flagReason,
                        color = WarningAmber,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.clickable {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            showExplanation = true
                        },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Default.Bolt, contentDescription = "Match Score", tint = WarningAmber, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${opp.matchScore}% AI Match",
                            color = SuccessGreen,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.labelLarge
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(imageVector = Icons.Default.HelpOutline, contentDescription = "Criteria", tint = NeutralGray, modifier = Modifier.size(14.dp))
                    }

                    Surface(
                        color = SupportContainer,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = opp.type,
                            color = PrecisionBlue,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Text(
                text = opp.title,
                style = MaterialTheme.typography.titleLarge,
                color = DeepNavy,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${opp.company} • ${opp.location}",
                style = MaterialTheme.typography.bodyMedium,
                color = NeutralGray
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = opp.description,
                style = MaterialTheme.typography.bodyMedium,
                color = NeutralGray
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Payments, contentDescription = null, tint = NeutralGray, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "STIPEND / SALARY:", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = opp.salary, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Robust Opportunity Verification helper integration (Refactoring TODO task complete)
            val verification = com.example.data.OpportunityVerificationHelper.verifyOpportunity(opp)
            Surface(
                color = when (verification.trustLevel) {
                    com.example.data.TrustLevel.HIGH -> SuccessLight
                    com.example.data.TrustLevel.MEDIUM -> SupportContainer
                    com.example.data.TrustLevel.SUSPICIOUS -> WarningLight
                    com.example.data.TrustLevel.FLAG_REQUIRED -> ErrorContainerRed
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = when (verification.trustLevel) {
                            com.example.data.TrustLevel.HIGH -> Icons.Default.Verified
                            com.example.data.TrustLevel.MEDIUM -> Icons.Default.Info
                            com.example.data.TrustLevel.SUSPICIOUS -> Icons.Default.Warning
                            com.example.data.TrustLevel.FLAG_REQUIRED -> Icons.Default.Warning
                        },
                        contentDescription = "Verification Badge",
                        tint = when (verification.trustLevel) {
                            com.example.data.TrustLevel.HIGH -> SuccessGreen
                            com.example.data.TrustLevel.MEDIUM -> PrecisionBlue
                            com.example.data.TrustLevel.SUSPICIOUS -> WarningAmber
                            com.example.data.TrustLevel.FLAG_REQUIRED -> ErrorRed
                        },
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = verification.reason,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = when (verification.trustLevel) {
                            com.example.data.TrustLevel.HIGH -> SuccessGreen
                            com.example.data.TrustLevel.MEDIUM -> PrecisionBlue
                            com.example.data.TrustLevel.SUSPICIOUS -> WarningAmber
                            com.example.data.TrustLevel.FLAG_REQUIRED -> ErrorTextOnContainer
                        },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (opp.isFlagged) {
                    Button(
                        onClick = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            onResolveFlag(true)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("APPROVE", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                    Button(
                        onClick = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            onResolveFlag(false)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("REJECT", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }
                } else {
                    val context = LocalContext.current
                    OutlinedButton(
                        onClick = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            onViewDetail()
                        },
                        border = BorderStroke(1.dp, PrecisionBlue),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(0.42f)
                    ) {
                        Text("DETAILS", color = PrecisionBlue, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                    }

                    Button(
                        onClick = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            onApply()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                        shape = RoundedCornerShape(8.dp),
                        enabled = !opp.isApplied,
                        modifier = Modifier.weight(0.42f)
                    ) {
                        Text(
                            text = if (opp.isApplied) "APPLIED" else "APPLY",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    IconButton(
                        onClick = {
                            haptics.performHapticFeedback(HapticFeedbackType.LongPress)
                            val shareIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(android.content.Intent.EXTRA_SUBJECT, "Opportunity: ${opp.title}")
                                putExtra(android.content.Intent.EXTRA_TEXT, "Hey! I thought you should apply for this verified opportunity from AI Income OS:\n\n✨ *${opp.title}* at *${opp.company}*\nsalary: ${opp.salary}\nLocation: ${opp.location}\n\nApply directly via AI Income OS secure mobile app!")
                            }
                            context.startActivity(android.content.Intent.createChooser(shareIntent, "Share Gigs via"))
                        },
                        modifier = Modifier
                            .background(SupportContainer, RoundedCornerShape(8.dp))
                            .size(36.dp)
                    ) {
                        Icon(imageVector = Icons.Default.Share, contentDescription = "Share Opportunity", tint = PrecisionBlue, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

// --- SCREEN 3: OPPORTUNITY DETAIL ---
@Composable
fun OpportunityDetailScreen(viewModel: MainViewModel, oppId: Int) {
    val opportunities by viewModel.opportunities.collectAsState()
    val opp = opportunities.find { it.id == oppId }

    if (opp == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Opportunity details not found.")
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Custom header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { viewModel.goBack() }) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = DeepNavy)
            }
            Text("Opportunity Detail", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
            Box(modifier = Modifier.size(48.dp)) // balanced space
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Card overview
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Surface(
                    color = SuccessLight,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = "${opp.matchScore}% PROFILE ALIGNMENT",
                        color = SuccessGreen,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(text = opp.title, style = MaterialTheme.typography.headlineMedium, color = DeepNavy, fontWeight = FontWeight.ExtraBold)
                Text(text = "${opp.company} • ${opp.location}", style = MaterialTheme.typography.bodyLarge, color = NeutralGray)

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SupportContainer, RoundedCornerShape(8.dp))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("TARGET COMP. RANGE", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Text(text = opp.salary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                    Icon(imageVector = Icons.Default.TrendingUp, contentDescription = null, tint = SuccessGreen)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // AI Match Analysis Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, PrecisionBlue)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = PrecisionBlue)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "AI Match Analysis", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = DeepNavy)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Your expertise in Kubernetes orchestration and Terraform matches CloudScale's core infrastructure stack exactly. Your recent contribution to open-source CI/CD tools puts you in the top 3% of applicants.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NeutralGray,
                    lineHeight = 20.sp
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Skill Gap: None detected.", style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                }
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.SupervisedUserCircle, contentDescription = null, tint = PrecisionBlue, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Leadership overlap: 85%", style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Trajectory Trajectory Estimation
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(text = "INCOME GROWTH POTENTIAL", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                Text(text = "+22% Net Increase", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = SuccessGreen)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = "Projected income trajectory over 24 months based on current market premiums for DevOps leadership.", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                Spacer(modifier = Modifier.height(12.dp))
                LinearProgressIndicator(
                    progress = 0.70f,
                    color = SuccessGreen,
                    trackColor = SupportContainer,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Equity Estimate: 0.05% - 0.1%", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                    Text("P90 Value: $240k", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Requirements
        Text(text = "Requirements Matrix", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(8.dp))
        TermItem(title = "Infrastructure as Code (Terraform)", critical = true)
        TermItem(title = "Cloud Security Architecture (AWS)", critical = true)
        TermItem(title = "Security Compliance (SOC2 / ISO27001)", critical = false)

        Spacer(modifier = Modifier.height(16.dp))

        // Keywords
        FlowRow(modifier = Modifier.fillMaxWidth()) {
            listOf("#Scalability", "#Automation", "#CostOptimization", "#HighAvailability", "#CI/CD_Maturation", "#ZeroTrust").forEach { tag ->
                Surface(
                    color = SupportContainer,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(text = tag, color = PrecisionBlue, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Sticky Bottom actions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { viewModel.navigate(Screen.CVOptimizer) },
                border = BorderStroke(1.2.dp, PrecisionBlue),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(56.dp)
            ) {
                Icon(imageVector = Icons.Default.EditNote, contentDescription = null, tint = PrecisionBlue)
                Spacer(modifier = Modifier.width(8.dp))
                Text("OPTIMIZE CV", color = PrecisionBlue, fontWeight = FontWeight.Bold)
            }

            Button(
                onClick = {
                    viewModel.applyToOpportunity(opp)
                    viewModel.navigate(Screen.ApplicationTracker)
                },
                colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                shape = RoundedCornerShape(8.dp),
                enabled = !opp.isApplied,
                modifier = Modifier
                    .weight(1.2f)
                    .height(56.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Bolt, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = if (opp.isApplied) "APPLIED" else "QUICK APPLY", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun FlowRow(modifier: Modifier = Modifier, content: @Composable () -> Unit) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.Start,
        verticalArrangement = Arrangement.Center
    ) {
        content()
    }
}

@Composable
fun TermItem(title: String, critical: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = SuccessGreen)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = title, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
        }
        Surface(
            color = if (critical) ErrorContainerRed else HighlightBlueVariant,
            shape = RoundedCornerShape(4.dp)
        ) {
            Text(
                text = if (critical) "CRITICAL" else "REQUIRED",
                color = if (critical) ErrorTextOnContainer else PrecisionBlue,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
            )
        }
    }
}

// --- SCREEN 4: CV OPTIMIZER ---
@Composable
fun CVOptimizerScreen(viewModel: MainViewModel) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(text = "CV OPTIMIZER ENGINE", style = MaterialTheme.typography.labelLarge, color = PrecisionBlue, fontWeight = FontWeight.Bold)
        Text(text = "Maximize Compatibility Score", style = MaterialTheme.typography.headlineLarge, color = DeepNavy, fontWeight = FontWeight.ExtraBold)

        Spacer(modifier = Modifier.height(16.dp))

        // Current status card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Outlined.UploadFile, contentDescription = null, tint = PrecisionBlue, modifier = Modifier.size(36.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (viewModel.cvName.isEmpty()) "No active resume" else viewModel.cvName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                        Text(text = "Optimized for distributed cloud roles", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                    }
                }

                OutlinedButton(
                    onClick = { viewModel.uploadNewCV("Senior_DevOps_2024.pdf") },
                    border = BorderStroke(1.dp, PrecisionBlue),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(imageVector = Icons.Outlined.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("UPLOAD NEW RESUME", style = MaterialTheme.typography.labelSmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Score gauge card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SupportContainer),
            border = BorderStroke(1.dp, HighlightBlueVariant)
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(
                        progress = viewModel.cvCompatibilityScore / 100f,
                        color = SuccessGreen,
                        trackColor = HighlightBlueVariant,
                        modifier = Modifier.size(72.dp),
                        strokeWidth = 6.dp
                    )
                    Text(
                        text = "${viewModel.cvCompatibilityScore}%",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Black,
                        color = DeepNavy
                    )
                }

                Spacer(modifier = Modifier.width(20.dp))

                Column {
                    Text(text = "AI OPTIMIZATION STATUS", style = MaterialTheme.typography.labelLarge, color = DeepNavy, fontWeight = FontWeight.Bold)
                    Text(text = "Highly Compatible (+12% vs Original)", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = SuccessGreen)
                    Text(text = "Optimized for distributed systems and cloud security keywords.", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Side by Side Optimization blocks
        Text(text = "Bullet-By-Bullet Transformation", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = "Tap to review the semantic refinement modeled by Gemini.", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)

        Spacer(modifier = Modifier.height(12.dp))

        if (viewModel.isOptimizing) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = PrecisionBlue)
            }
        } else {
            viewModel.optimizedBullets.forEach { bullet ->
                BulletDiffItem(bullet = bullet)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Impact drivers Checklist
        Text(text = "Key Impact Drivers Detected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(8.dp))
        BulletCheckItem("Standardized security protocols across multi-region environments, ensuring 99.9% uptime.")
        BulletCheckItem("Reduced operational expenditure by $120k annually through strategic right-sizing.")

        Spacer(modifier = Modifier.height(24.dp))

        // Export Actions
        Button(
            onClick = {
                // simulated download
            },
            colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        ) {
            Icon(imageVector = Icons.Default.CloudDownload, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("DOWNLOAD OPTIMIZED CV", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = { },
            border = BorderStroke(1.dp, PrecisionBlue),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Text("EXPORT BACK TO LINKEDIN", color = PrecisionBlue, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun BulletDiffItem(bullet: MainViewModel.BulletDiff) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Original
            Row {
                Icon(imageVector = Icons.Default.Cancel, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("ORIGINAL", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                    Text(text = bullet.original, style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder))
            Spacer(modifier = Modifier.height(12.dp))

            // Optimized
            Row {
                Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text("GEMINI-OPTIMIZED", style = MaterialTheme.typography.labelSmall, color = SuccessGreen, fontWeight = FontWeight.Bold)
                    Text(text = bullet.optimized, style = MaterialTheme.typography.bodyMedium, color = DeepNavy, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun BulletCheckItem(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.Top
    ) {
        Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = text, style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
    }
}

// --- SCREEN 5: SKILL ASSESSMENT ---
@Composable
fun SkillAssessmentScreen(viewModel: MainViewModel, topic: String) {
    val state by viewModel.assessmentState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { viewModel.goBack() }) {
                Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = DeepNavy)
            }
            Text(
                text = "VERIFICATION - $topic",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy
            )
            Text(text = "14:50", style = MaterialTheme.typography.labelMedium, color = ErrorRed, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Progress row
        Text(text = "Question 4 / 12", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = 4f / 12f,
            color = PrecisionBlue,
            trackColor = SupportContainer,
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (state.status == "LOADING") {
            Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrecisionBlue)
            }
        } else {
            // Question body
            Text(text = state.question, style = MaterialTheme.typography.headlineMedium, color = DeepNavy, fontWeight = FontWeight.Bold)

            // Pseudo-code Container
            if (state.code.isNotEmpty()) {
                Spacer(modifier = Modifier.height(14.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DeepNavy),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = state.code,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Multiple choice items
            state.choices.forEachIndexed { idx, choice ->
                val isSelected = state.selectedIndex == idx
                val optionBg = if (isSelected) HighlightBlueVariant else Color.White
                val optionBorder = if (isSelected) PrecisionBlue else SoftGrayBorder
                val optionTint = if (isSelected) PrecisionBlue else NeutralGray

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable(enabled = state.status == "ACTIVE") { viewModel.selectAssessmentAnswer(idx) },
                    colors = CardDefaults.cardColors(containerColor = optionBg),
                    border = BorderStroke(1.2.dp, optionBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = { viewModel.selectAssessmentAnswer(idx) },
                            enabled = state.status == "ACTIVE",
                            colors = RadioButtonDefaults.colors(selectedColor = PrecisionBlue)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = choice, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Feedback Card
            if (state.status == "FINISHED") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = SuccessLight),
                    border = BorderStroke(1.dp, SuccessGreen)
                ) {
                    Text(
                        text = state.feedback,
                        color = SuccessGreen,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(16.dp)
                    )
                }
                Spacer(modifier = Modifier.height(24.dp))
            }

            // Recruitment note
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SupportContainer, RoundedCornerShape(8.dp))
                    .padding(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                Icon(imageVector = Icons.Default.Info, contentDescription = null, tint = PrecisionBlue, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Verify skills to unlock high-priority recruiter pings. Verified candidates are 4.2x more likely to receive direct interview requests.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = NeutralGray,
                    lineHeight = 16.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Actions row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(
                    onClick = { viewModel.goBack() },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("SKIP CHALLENGE", color = NeutralGray, fontWeight = FontWeight.Bold, maxLines = 1)
                }

                if (state.status == "ACTIVE") {
                    Button(
                        onClick = { viewModel.submitAssessmentAnswer() },
                        colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                        shape = RoundedCornerShape(8.dp),
                        enabled = state.selectedIndex != null,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("SUBMIT & END", fontWeight = FontWeight.Bold, maxLines = 1)
                    }
                } else {
                    Button(
                        onClick = { viewModel.goBack() },
                        colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("PROCEED", fontWeight = FontWeight.Bold, maxLines = 1)
                    }
                }
            }
        }
    }
}

// --- SCREEN 6: ACTION TRACKER (Applications list) ---
@Composable
fun ApplicationTrackerScreen(viewModel: MainViewModel) {
    val apps by viewModel.applications.collectAsState()
    val logs by viewModel.activityLogs.collectAsState()
    var activeFilter by remember { mutableStateOf("All") }

    val filteredApps = apps.filter {
        when (activeFilter) {
            "Applied" -> it.status == "APPLIED"
            "Pending" -> it.status == "PENDING"
            "Rejected" -> it.status == "REJECTED"
            "Accepted" -> it.status == "ACCEPTED"
            "Under Review" -> it.status == "UNDER_REVIEW" || it.status == "UNDER REVIEW"
            else -> true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .padding(16.dp)
    ) {
        // Tracker Cloud Sync Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "ACTION TRACKER",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Black,
                color = DeepNavy
            )
            
            if (viewModel.isSyncingFirestore) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = PrecisionBlue)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Syncing Cloud...", style = MaterialTheme.typography.labelSmall, color = PrecisionBlue)
                }
            } else {
                IconButton(
                    onClick = { viewModel.syncWithFirestore() },
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.CloudDownload,
                        contentDescription = "Sync Cloud Firestore",
                        tint = PrecisionBlue,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Tracker stats row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ActivityStatsBox(title = "TOTAL SENT", metric = "${apps.size}", label = "+8% MoM", color = SuccessGreen, modifier = Modifier.weight(1f))
            ActivityStatsBox(title = "RESPONSE RATE", metric = "24%", label = "TOP 5%", color = SuccessGreen, modifier = Modifier.weight(1f))
            ActivityStatsBox(title = "ACTIVE ROLES", metric = "${apps.count { it.status == "PENDING" || it.status == "APPLIED" || it.status == "UNDER_REVIEW" || it.status == "UNDER REVIEW" }}", label = "TRENDING UP", color = SuccessGreen, modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(18.dp))

        // scrollable chips including Under Review
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            listOf("All", "Applied", "Pending", "Under Review", "Rejected", "Accepted").forEach { tab ->
                val isSelected = activeFilter == tab
                val bg = if (isSelected) DeepNavy else Color.White
                val txt = if (isSelected) Color.White else NeutralGray
                val border = if (isSelected) Color.Transparent else SoftGrayBorder
                Surface(
                    color = bg,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, border),
                    modifier = Modifier.clickable { activeFilter = tab }
                ) {
                    Text(
                        text = tab,
                        color = txt,
                        style = MaterialTheme.typography.labelMedium,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Applications matching table or list
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.3f)
        ) {
            items(filteredApps) { app ->
                ApplicationTrackCard(
                    app = app,
                    onStatusChange = { newStatus ->
                        viewModel.updateApplicationStatus(app, newStatus)
                    },
                    onViewDetail = {
                        // Navigate to stats details or a generic pop
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Activity log at bottom with Filter tabs
        var logFilter by remember { mutableStateOf("All") }
        val filteredLogs = logs.filter { log ->
            if (logFilter == "Test Scores") {
                log.title.contains("score", ignoreCase = true) || 
                log.title.contains("assessment", ignoreCase = true) || 
                log.title.contains("challenge", ignoreCase = true) ||
                log.title.contains("test", ignoreCase = true)
            } else {
                true
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "RECENT SYSTEM ACTIVITY", style = MaterialTheme.typography.labelLarge, color = DeepNavy, fontWeight = FontWeight.Bold)
            
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("All", "Test Scores").forEach { option ->
                    val isSel = logFilter == option
                    val col = if (isSel) PrecisionBlue else NeutralGray
                    val fontW = if (isSel) FontWeight.Bold else FontWeight.Normal
                    Text(
                        text = option,
                        style = MaterialTheme.typography.labelSmall,
                        color = col,
                        fontWeight = fontW,
                        modifier = Modifier
                            .clickable { logFilter = option }
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            LazyColumn(modifier = Modifier.padding(12.dp)) {
                if (filteredLogs.isEmpty()) {
                    item {
                        Text(
                            text = "No matching activities found",
                            style = MaterialTheme.typography.bodySmall,
                            color = NeutralGray,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    items(filteredLogs) { log ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(text = log.title, style = MaterialTheme.typography.bodyMedium, color = DeepNavy, modifier = Modifier.weight(1f))
                            Text(text = log.timestamp, style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        }
                        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SupportContainer))
                    }
                }
            }
        }
    }
}

@Composable
fun ActivityStatsBox(title: String, metric: String, label: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = NeutralGray, maxLines = 1)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = metric, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black, color = DeepNavy)
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = color, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ApplicationTrackCard(
    app: ApplicationEntity,
    onStatusChange: (String) -> Unit,
    onViewDetail: () -> Unit
) {
    val statusColor = when (app.status) {
        "PENDING" -> WarningAmber
        "ACCEPTED" -> SuccessGreen
        "REJECTED" -> ErrorRed
        "UNDER_REVIEW", "UNDER REVIEW" -> PrecisionBlue
        else -> PrecisionBlue
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(materialHierarchy = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = app.company, style = MaterialTheme.typography.labelMedium, color = NeutralGray)
                Surface(
                    color = statusColor.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = app.status,
                        color = statusColor,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(text = app.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
            Text(text = "Applied: ${app.appliedDate}", style = MaterialTheme.typography.labelMedium, color = NeutralGray)

            if (app.aiTip.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SuccessLight, RoundedCornerShape(4.dp))
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = app.aiTip, color = SuccessGreen, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = SoftGrayBorder, thickness = 0.5.dp)
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "UPDATE CLOUD STATUS:",
                style = MaterialTheme.typography.labelSmall,
                color = NeutralGray,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            
            val haptic = androidx.compose.ui.platform.LocalHapticFeedback.current
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                listOf("PENDING", "APPLIED", "UNDER REVIEW", "ACCEPTED", "REJECTED").forEach { possibleStatus ->
                    val isCurrent = app.status == possibleStatus
                    val (bg, txt) = if (isCurrent) {
                        Pair(statusColor, Color.White)
                    } else {
                        Pair(Color.White, NeutralGray)
                    }
                    val border = if (isCurrent) Color.Transparent else SoftGrayBorder
                    
                    Surface(
                        color = bg,
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(1.dp, border),
                        modifier = Modifier
                            .clickable {
                                if (!isCurrent) {
                                    haptic.performHapticFeedback(androidx.compose.ui.hapticfeedback.HapticFeedbackType.LongPress)
                                    onStatusChange(possibleStatus)
                                }
                            }
                    ) {
                        Text(
                            text = possibleStatus,
                            color = txt,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun Row(materialHierarchy: Alignment.Vertical, modifier: Modifier, horizontalArrangement: Arrangement.HorizontalOrVertical, content: @Composable RowScope.() -> Unit) {
    Row(
        modifier = modifier,
        verticalAlignment = materialHierarchy,
        horizontalArrangement = horizontalArrangement,
        content = content
    )
}

// --- SCREEN 7: ANALYTICS STATS & PREMIUM SETUP ---
@Composable
fun AnalyticsStatsScreen(viewModel: MainViewModel) {
    var checkOutBillingByAnnual by remember { mutableStateOf(true) }
    var logsPermissionGranted by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(text = "SYSTEM LATENCY & LOGS", style = MaterialTheme.typography.labelLarge, color = PrecisionBlue, fontWeight = FontWeight.Bold)
        Text(text = "Deterministic Server Metrics", style = MaterialTheme.typography.headlineLarge, color = DeepNavy, fontWeight = FontWeight.ExtraBold)

        Spacer(modifier = Modifier.height(16.dp))

        // Latency details
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ActivityStatsBox(title = "LATENCY", metric = "24ms", label = "P99 HEALTHY", color = SuccessGreen, modifier = Modifier.weight(1f))
            ActivityStatsBox(title = "ERROR RATE", metric = "0.04%", label = "0 FAILS", color = SuccessGreen, modifier = Modifier.weight(1f))
            ActivityStatsBox(title = "CONFIDENCE", metric = "98.2%", label = "HIGH", color = SuccessGreen, modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(18.dp))

        // ASCII representation or simple cards for histogram
        Text(text = "P99 Latency Histogram", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(8.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.Bottom
            ) {
                HistogramColumn(height = 30.dp, label = "P50 (12ms)")
                HistogramColumn(height = 80.dp, label = "P90 (22ms)")
                HistogramColumn(height = 120.dp, label = "P99 (48ms)")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Ecosystem Threat & Security Telemetry
        val opportunities by viewModel.opportunities.collectAsState()
        val totalFlagged = opportunities.count { it.isFlagged }
        val totalVerified = opportunities.count { !it.isFlagged }
        
        Text(text = "Threat Review & Compliance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(8.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "AI Trust Shield Proactive Monitoring",
                            style = MaterialTheme.typography.labelMedium,
                            color = PrecisionBlue,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Tracking real-time anomalies and localized security scans",
                            style = MaterialTheme.typography.bodySmall,
                            color = NeutralGray
                        )
                    }
                    Surface(
                        color = if (totalFlagged > 0) WarningLight else SuccessLight,
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = if (totalFlagged > 0) "REQUIRES REVIEW" else "SECURE",
                            color = if (totalFlagged > 0) WarningAmber else SuccessGreen,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(14.dp))
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(SupportContainer, RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "$totalFlagged",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (totalFlagged > 0) ErrorRed else DeepNavy
                        )
                        Text(
                            text = "THREAT FLAGS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = NeutralGray
                        )
                    }
                    
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .background(SupportContainer, RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "$totalVerified",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = SuccessGreen
                        )
                        Text(
                            text = "VERIFIED FEEDS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = NeutralGray
                        )
                    }

                    Column(
                        modifier = Modifier
                            .weight(1.1f)
                            .background(SupportContainer, RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "12",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy
                        )
                        Text(
                            text = "BANNED DOMAINS",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = NeutralGray
                        )
                    }
                }
                
                if (totalFlagged > 0) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "⚠️ Alert: $totalFlagged threat flags currently require direct moderator resolution in your Opportunity Workspace feed.",
                        style = MaterialTheme.typography.bodySmall,
                        color = ErrorRed,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // PREMIUM MEMBERSHIP INVESTMENT LEVELS
        Text(text = "AI Income OS Investment Plans", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = "Fueled by deterministic high-growth market telemetry.", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)

        Spacer(modifier = Modifier.height(14.dp))

        // Annual toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "MONTHLY", style = MaterialTheme.typography.labelLarge, color = if (!checkOutBillingByAnnual) DeepNavy else NeutralGray)
            Spacer(modifier = Modifier.width(8.dp))
            Switch(
                checked = checkOutBillingByAnnual,
                onCheckedChange = { checkOutBillingByAnnual = it },
                colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "ANNUAL", style = MaterialTheme.typography.labelLarge, color = if (checkOutBillingByAnnual) DeepNavy else NeutralGray)
                Spacer(modifier = Modifier.width(4.dp))
                Surface(color = SuccessLight, shape = RoundedCornerShape(4.dp)) {
                    Text(
                        text = "SAVE 20%",
                        color = SuccessGreen,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Subscription levels bento items
        PremiumTierCard(
            tier = "Core",
            price = "$0",
            billingPeriod = "Forever",
            bullets = listOf("Standard AI vacancy search", "Offline application tracker log", "Basic profile metrics"),
            actionText = "START FREE",
            isPopular = false,
            onClick = {}
        )

        Spacer(modifier = Modifier.height(12.dp))

        PremiumTierCard(
            tier = "Growth",
            price = if (checkOutBillingByAnnual) "$23" else "$29",
            billingPeriod = "per month",
            bullets = listOf("Advanced Gemini portfolio sync", "Daily resume ATS auto-optimizations", "Priority hiring insights"),
            actionText = "ACCELERATE NOW",
            isPopular = true,
            onClick = {}
        )

        Spacer(modifier = Modifier.height(12.dp))

        PremiumTierCard(
            tier = "Precision",
            price = if (checkOutBillingByAnnual) "$79" else "$99",
            billingPeriod = "per month",
            bullets = listOf("Byzantine skill testing verbiages", "Unlimited PDF transformations", "Exclusive telemetry channels"),
            actionText = "GO PRECISION",
            isPopular = false,
            onClick = {}
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Admin telemetry logs
        Text(text = "RECENT REQUEST TELEMETRY", style = MaterialTheme.typography.labelLarge, color = DeepNavy, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        
        if (!logsPermissionGranted) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = HighlightBlueVariant),
                border = BorderStroke(1.dp, SoftGrayBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Lock, contentDescription = "Logs Locked", tint = ErrorRed, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Logs Masked (Private System Permissions)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "On-device log telemetry requires private system permissions under local sandbox security rules. Click below to grant local authority.",
                        style = MaterialTheme.typography.bodySmall,
                        color = NeutralGray
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = { logsPermissionGranted = true },
                        colors = ButtonDefaults.buttonColors(containerColor = SecondaryBlueContainer),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Grant System Access", fontWeight = FontWeight.Bold, color = Color.White)
                    }
                }
            }
        } else {
            RequestLogItem(verb = "POST", ep = "/api/v1/profile/optimize", code = "202", lat = "84ms")
            RequestLogItem(verb = "GET", ep = "/api/v1/telemetry/gaps", code = "200", lat = "12ms")
            RequestLogItem(verb = "DELETE", ep = "/api/v1/cache/auth", code = "401", lat = "8ms", fail = true)
        }
    }
}

@Composable
fun HistogramColumn(height: androidx.compose.ui.unit.Dp, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .width(44.dp)
                .height(height)
                .background(PrecisionBlue, RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = DeepNavy)
    }
}

@Composable
fun PremiumTierCard(
    tier: String,
    price: String,
    billingPeriod: String,
    bullets: List<String>,
    actionText: String,
    isPopular: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (isPopular) SuccessGreen else SoftGrayBorder
    val bg = if (isPopular) SuccessLight else Color.White

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = bg),
        border = BorderStroke(1.2.dp, borderColor)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = tier, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                if (isPopular) {
                    Surface(color = SuccessGreen, shape = RoundedCornerShape(4.dp)) {
                        Text(
                            text = "POPULAR CHOICE",
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.Bottom) {
                Text(text = price, style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Black, color = DeepNavy)
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = "/ $billingPeriod", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
            }

            Spacer(modifier = Modifier.height(14.dp))

            bullets.forEach { item ->
                Row(modifier = Modifier.padding(vertical = 4.dp)) {
                    Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = item, style = MaterialTheme.typography.bodyMedium, color = DeepNavy)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(text = actionText, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun RequestLogItem(verb: String, ep: String, code: String, lat: String, fail: Boolean = false) {
    val tagBg = if (fail) ErrorContainerRed else SuccessLight
    val tagTxt = if (fail) ErrorTextOnContainer else SuccessGreen

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(4.dp))
            .border(1.dp, SoftGrayBorder)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(color = tagBg, shape = RoundedCornerShape(4.dp)) {
                Text(text = verb, color = tagTxt, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = ep, style = MaterialTheme.typography.labelMedium, color = DeepNavy, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = code, style = MaterialTheme.typography.labelSmall, color = tagTxt, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = lat, style = MaterialTheme.typography.labelSmall, color = NeutralGray)
        }
    }
    Spacer(modifier = Modifier.height(6.dp))
}

// --- SCREEN 8: PROFILE & SETTINGS ---
@Composable
fun ProfileAndSettingsScreen(viewModel: MainViewModel) {
    val isCompact = viewModel.isCompactMode
    val h10 = if (isCompact) 4.dp else 10.dp
    val h12 = if (isCompact) 5.dp else 12.dp
    val h14 = if (isCompact) 6.dp else 14.dp
    val h16 = if (isCompact) 6.dp else 16.dp
    val h18 = if (isCompact) 8.dp else 18.dp
    val h24 = if (isCompact) 10.dp else 24.dp

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        val initials = viewModel.userName.split(" ").mapNotNull { it.firstOrNull()?.toString() }.joinToString("").take(2).uppercase().ifEmpty { "ME" }
        Text(text = "${viewModel.userName}'s Portfolio Profile", style = MaterialTheme.typography.labelLarge, color = PrecisionBlue, fontWeight = FontWeight.Bold)
        Text(text = "Profile & Optimization Engine", style = MaterialTheme.typography.headlineLarge, color = DeepNavy, fontWeight = FontWeight.ExtraBold)

        Spacer(modifier = Modifier.height(h16))

        // Main User Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, PrecisionBlue)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(SuccessFixed),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(initials, fontWeight = FontWeight.Bold, color = DeepNavy, style = MaterialTheme.typography.headlineSmall)
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(text = viewModel.userName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = DeepNavy)
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(imageVector = Icons.Default.Verified, contentDescription = "Verified Profile", tint = PrecisionBlue, modifier = Modifier.size(18.dp))
                            }
                            Text(text = viewModel.userTitle, style = MaterialTheme.typography.bodyLarge, color = NeutralGray)
                            if (viewModel.userEmail.isNotBlank()) {
                                Text(text = viewModel.userEmail, style = MaterialTheme.typography.bodyMedium, color = PrecisionBlue, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }

                    // Direct Logout Action
                    IconButton(
                        onClick = { viewModel.logout() },
                        modifier = Modifier
                            .size(40.dp)
                            .background(ErrorRed.copy(alpha = 0.1f), CircleShape)
                            .testTag("profile_logout_icon_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Log Out",
                            tint = ErrorRed,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(h18))

                val profileObj = viewModel.activeOnboardingProfile
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    MetricSet(
                        label = "TARGET SALARY", 
                        value = profileObj?.targetMonthlyIncome?.substringBefore("–")?.ifEmpty { "₦300,000" } ?: "₦300,000"
                    )
                    MetricSet(
                        label = "LOCAL MARKET", 
                        value = profileObj?.state?.ifEmpty { "Lagos" } ?: "Lagos"
                    )
                    MetricSet(
                        label = "AI ALIGNED", 
                        value = profileObj?.aiReadiness?.ifEmpty { "Yes" } ?: "Yes"
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(h18))

        // Onboarding Discovery Summary Card
        viewModel.activeOnboardingProfile?.let { savedProfile ->
            Text(text = "Operational Intelligence Discovery", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
            Spacer(modifier = Modifier.height(h10))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SoftGrayBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Income Profile Analytics (Offline Local Sync)", style = MaterialTheme.typography.labelSmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Operational Status", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                        Text(savedProfile.currentStatuses, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                    Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 6.dp))

                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Target Roles", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                        Text(savedProfile.jobRoles.ifEmpty { "Income Facilitator" }, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                    Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 6.dp))

                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Core Interest Fields", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                        Text(savedProfile.interests.take(24) + if (savedProfile.interests.length > 24) "..." else "", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                    Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 6.dp))

                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Active Skills Possessed", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                        Text(savedProfile.skillsHave.take(24) + if (savedProfile.skillsHave.length > 24) "..." else "", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                    Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 6.dp))

                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Identified Constraints", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                        Text(savedProfile.constraints, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = ErrorRed)
                    }

                    if (savedProfile.isBusinessOwner) {
                        Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 6.dp))
                        Column(modifier = Modifier.fillMaxWidth()) {
                            Text("COMMERCIAL SUB-PROFILE", style = MaterialTheme.typography.labelSmall, color = SuccessGreen, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text("Business Name: ${savedProfile.businessName}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                            Text("Operational Years: ${savedProfile.businessYears} | Revenue Scale: ${savedProfile.businessRevenue}", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                            Text("Primary Scale Obstacle: ${savedProfile.businessChallenge}", style = MaterialTheme.typography.bodySmall, color = ErrorRed)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
        }

        Spacer(modifier = Modifier.height(18.dp))

        // CV Document Printing Section
        Text(text = "CV Document Printing Engine", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(10.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Description, contentDescription = "PDF Document", tint = ErrorRed, modifier = Modifier.size(36.dp))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Target CV Profile (ATS standard)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                        Text(text = "Formatted for Applicant Tracking Systems layout constraints", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                
                if (viewModel.isExportingCv) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp, color = PrecisionBlue)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Optimizing & rendering PDF document stream...", style = MaterialTheme.typography.bodySmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Button(
                        onClick = { viewModel.exportOptimizedCV() },
                        colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(imageVector = Icons.Default.Share, contentDescription = "Print")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("OPTIMIZE & EXPORT CV TO PDF", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Bento-grid Skills section
        Text(text = "Verified OS System Skills", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(color = SupportContainer, shape = RoundedCornerShape(8.dp), modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Icon(imageVector = Icons.Default.Terminal, contentDescription = null, tint = PrecisionBlue)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("RUST COMPILER", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = DeepNavy)
                }
            }
            Surface(color = SupportContainer, shape = RoundedCornerShape(8.dp), modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Icon(imageVector = Icons.Default.Cloud, contentDescription = null, tint = PrecisionBlue)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("AWS CLOUD", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = DeepNavy)
                }
            }
            Surface(color = SupportContainer, shape = RoundedCornerShape(8.dp), modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Icon(imageVector = Icons.Default.Storage, contentDescription = null, tint = PrecisionBlue)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("POSTGRES SQL", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = DeepNavy)
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Notification toggles
        Text(text = "Engine State Alerts", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(10.dp))
        ToggleAlertItem(title = "AI Match Alerts", desc = "Notify when compatibility threshold exceeds 85%", checked = true)
        ToggleAlertItem(title = "Ecosystem Updates", desc = "Periodic sync alerts from connected recruiter nodes", checked = false)

        Spacer(modifier = Modifier.height(18.dp))

        Text(text = "Interface & Network Settings", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(10.dp))
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Cosmic Dark Interface", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                    Text(text = "Manual toggle between Cosmic Dark and Slate Light", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                }
                Switch(
                    checked = viewModel.isDarkTheme,
                    onCheckedChange = { viewModel.toggleTheme() },
                    colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue)
                )
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Compact Layout Mode", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                    Text(text = "Reduce spacer vertical heights to maximize visual screen estate", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                }
                Switch(
                    checked = viewModel.isCompactMode,
                    onCheckedChange = { viewModel.toggleCompactMode() },
                    colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue)
                )
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            val isOnline by viewModel.networkConnected.collectAsState()
            Row(
                modifier = Modifier.padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "Simulate Offline Mode", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                    Text(text = "Simulate carrier dropping to test offline fallback banners", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                }
                Switch(
                    checked = !isOnline,
                    onCheckedChange = { viewModel.toggleNetworkStatus() },
                    colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue)
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Linked accounts status
        Text(text = "Linked Ecosystem Integration", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Spacer(modifier = Modifier.height(10.dp))
        IntegrationBadgeRow(brand = "LinkedIn Professional", status = "SYNCED", color = SuccessGreen)
        IntegrationBadgeRow(brand = "GitHub Dev Portfolio", status = "SYNCED", color = SuccessGreen)

        Spacer(modifier = Modifier.height(24.dp))

        // Logging items or security log out
        Button(
            onClick = {
                viewModel.logout()
            },
            colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .testTag("logout_button")
        ) {
            Icon(imageVector = Icons.Default.Cancel, contentDescription = null)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Terminate All Active Sessions (Logout)", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun MetricSet(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, style = MaterialTheme.typography.labelSmall, color = NeutralGray)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black, color = DeepNavy)
    }
}

@Composable
fun ToggleAlertItem(title: String, desc: String, checked: Boolean) {
    var stateChecked by remember { mutableStateOf(checked) }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                Text(text = desc, style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
            }
            Switch(
                checked = stateChecked,
                onCheckedChange = { stateChecked = it },
                colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue)
            )
        }
    }
}

@Composable
fun IntegrationBadgeRow(brand: String, status: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(4.dp))
            .border(1.dp, SoftGrayBorder)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = brand, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        Surface(color = color.copy(alpha = 0.1f), shape = RoundedCornerShape(4.dp)) {
            Text(
                text = status,
                color = color,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
    Spacer(modifier = Modifier.height(6.dp))
}

data class SideHustleInfo(
    val title: String,
    val cost: String,
    val speed: String,
    val potential: String,
    val matchScore: Int,
    val tagColor: Color,
    val tagText: String,
    val step1: String,
    val step2: String,
    val step3: String,
    val step4: String,
    val step5: String
)

@Composable
fun AchievementBadgeItem(
    title: String,
    desc: String,
    unlocked: Boolean,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    badgeColor: Color
) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(130.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (unlocked) Color.White else SupportContainer.copy(alpha = 0.5f)
        ),
        border = BorderStroke(1.dp, if (unlocked) SoftGrayBorder else Color.Transparent)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (unlocked) badgeColor.copy(alpha = 0.15f) else SoftGrayBorder.copy(alpha = 0.4f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (unlocked) badgeColor else NeutralGray,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = if (unlocked) DeepNavy else NeutralGray,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = desc,
                style = MaterialTheme.typography.labelSmall,
                color = if (unlocked) NeutralGray else NeutralGray.copy(alpha = 0.6f),
                textAlign = TextAlign.Center,
                maxLines = 2,
                lineHeight = 11.sp
            )
        }
    }
}

@Composable
fun LaunchStepRow(
    stepNo: Int,
    text: String,
    checked: Boolean,
    onCheckChanged: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckChanged,
            modifier = Modifier.size(32.dp).testTag("step_check_${stepNo}_$tag")
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(
            text = "$stepNo. $text",
            style = MaterialTheme.typography.bodySmall,
            color = if (checked) NeutralGray else DeepNavy,
            lineHeight = 14.sp,
            fontWeight = if (checked) FontWeight.Normal else FontWeight.Medium,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun BusinessDiagnosticsScreen(viewModel: MainViewModel) {
    val scrollState = rememberScrollState()

    // Form states
    var busName by remember { mutableStateOf(viewModel.diagBusinessName.ifEmpty { "My Local SME" }) }
    var busIndustry by remember { mutableStateOf(viewModel.diagIndustry) }
    
    var revenueText by remember { mutableStateOf(viewModel.diagMonthlyRevenue) }
    var expenseText by remember { mutableStateOf(viewModel.diagMonthlyExpenses) }

    // Breakdown states
    var fuelText by remember { mutableStateOf(viewModel.diagFuelExpense) }
    var internetText by remember { mutableStateOf(viewModel.diagInternetExpense) }
    var staffText by remember { mutableStateOf(viewModel.diagStaffExpense) }
    var rentText by remember { mutableStateOf(viewModel.diagRentExpense) }
    var otherText by remember { mutableStateOf(viewModel.diagOtherExpense) }

    // Checklist states
    var isCac by remember { mutableStateOf(viewModel.diagIsCacRegistered) }
    var isSeparated by remember { mutableStateOf(viewModel.diagIsPersonalSeparated) }
    var hasBookkeeping by remember { mutableStateOf(viewModel.diagHasActiveBookkeeping) }
    var hasTracking by remember { mutableStateOf(viewModel.diagHasCustomerTracking) }

    val calculatedProfit = (revenueText.toDoubleOrNull() ?: 0.0) - (expenseText.toDoubleOrNull() ?: 0.0)
    val profitMargin = if ((revenueText.toDoubleOrNull() ?: 0.0) > 0) {
        ((calculatedProfit / (revenueText.toDoubleOrNull() ?: 0.0)) * 100).toInt()
    } else 0

    val diagnosticResultShow = viewModel.diagShowResults

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Toolbar header with back button
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.goBack() },
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.White, CircleShape)
                    .border(1.dp, SoftGrayBorder, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Go back",
                    tint = DeepNavy,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "SME SYSTEM ACCELERATOR",
                    style = MaterialTheme.typography.labelMedium,
                    color = PrecisionBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Cash-Flow & Revenue Diagnostics",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = DeepNavy
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Step 1: Corporate Sub-Profile Details
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Step 1: SME Corporate Characteristics",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Calibrate industry alignment to custom tailor localized advice.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = busName,
                    onValueChange = {
                        busName = it
                        viewModel.diagBusinessName = it
                    },
                    label = { Text("Corporate / Trading Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("diag_bus_name_input"),
                    colors = onboardingTextFieldColors()
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Primary Commercial Sector:",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    color = DeepNavy
                )
                Spacer(modifier = Modifier.height(6.dp))

                val sectors = listOf("Fashion", "Retail", "E-Commerce", "Restaurants", "Consulting", "Agriculture")
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    sectors.forEach { sector ->
                        FilterChip(
                            selected = busIndustry == sector,
                            onClick = {
                                busIndustry = sector
                                viewModel.diagIndustry = sector
                            },
                            label = { Text(sector) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = HighlightBlueVariant,
                                selectedLabelColor = PrecisionBlue
                            ),
                            modifier = Modifier.testTag("diag_sector_chip_$sector")
                        )
                    }
                }
            }
        }

        // Step 2: Cash-Flow Operations Logger (Naira Value Logs)
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Step 2: Cash-Flow Operations Logger",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Log estimated monthly revenues and cost groups (₦ / month).",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = revenueText,
                        onValueChange = {
                            revenueText = it
                            viewModel.diagMonthlyRevenue = it
                        },
                        label = { Text("Est. Revenue (₦)") },
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                            keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                        ),
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("diag_revenue_input"),
                        colors = onboardingTextFieldColors()
                    )

                    OutlinedTextField(
                        value = expenseText,
                        onValueChange = {
                            expenseText = it
                            viewModel.diagMonthlyExpenses = it
                        },
                        label = { Text("Est. Expenses (₦)") },
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                            keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                        ),
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("diag_expense_input"),
                        colors = onboardingTextFieldColors()
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                Divider(color = SlateBackground, thickness = 1.dp)
                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Major Operating Expense Breakdown:",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Fuel & power represent significant cost constraints in Nigerian markets.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = fuelText,
                    onValueChange = {
                        fuelText = it
                        viewModel.diagFuelExpense = it
                    },
                    label = { Text("Generator Fuel & Power Cost (₦)") },
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("diag_fuel_input"),
                    colors = onboardingTextFieldColors()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = internetText,
                        onValueChange = {
                            internetText = it
                            viewModel.diagInternetExpense = it
                        },
                        label = { Text("Internet / Data (₦)") },
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("diag_internet_input"),
                        colors = onboardingTextFieldColors()
                    )

                    OutlinedTextField(
                        value = staffText,
                        onValueChange = {
                            staffText = it
                            viewModel.diagStaffExpense = it
                        },
                        label = { Text("Staff Payroll (₦)") },
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("diag_staff_input"),
                        colors = onboardingTextFieldColors()
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = rentText,
                        onValueChange = {
                            rentText = it
                            viewModel.diagRentExpense = it
                        },
                        label = { Text("Rent / Stall Cost (₦)") },
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("diag_rent_input"),
                        colors = onboardingTextFieldColors()
                    )

                    OutlinedTextField(
                        value = otherText,
                        onValueChange = {
                            otherText = it
                            viewModel.diagOtherExpense = it
                        },
                        label = { Text("Other Costs (₦)") },
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                        singleLine = true,
                        modifier = Modifier.weight(1f).testTag("diag_other_costs_input"),
                        colors = onboardingTextFieldColors()
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Real-time Net Profit/Loss analysis card
                val isProfit = calculatedProfit >= 0
                val accentColor = if (isProfit) SuccessGreen else ErrorRed
                val cardColor = if (isProfit) SuccessLight else ErrorContainerRed

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = cardColor),
                    border = BorderStroke(1.dp, accentColor.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "CALCULATED OPERATIONAL PROFITABILITY",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = accentColor
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isProfit) "Net Operating Profit: +₦${java.text.DecimalFormat("#,###").format(calculatedProfit)} / mo"
                                       else "Net Operating Loss: -₦${java.text.DecimalFormat("#,###").format(Math.abs(calculatedProfit))} / mo",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = DeepNavy
                            )
                        }
                        Surface(
                            color = accentColor,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = "$profitMargin% Margin",
                                color = Color.White,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }
        }

        // Step 3: Formalization & Funding Readiness Checklist
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Step 3: Documentation & Compliance",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Select criteria required for Tony Elumelu, SMEDAN, or Bank funding.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Corporate CAC Registration?", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = DeepNavy)
                        Text(text = "Business registered under Nigerian Corporate Affairs Commission", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                    Switch(
                        checked = isCac,
                        onCheckedChange = {
                            isCac = it
                            viewModel.diagIsCacRegistered = it
                        },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
                        modifier = Modifier.testTag("diag_switch_cac")
                    )
                }

                Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Separate Corporate Bank accounts?", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = DeepNavy)
                        Text(text = "Personal cash separate from company trading balances", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                    Switch(
                        checked = isSeparated,
                        onCheckedChange = {
                            isSeparated = it
                            viewModel.diagIsPersonalSeparated = it
                        },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
                        modifier = Modifier.testTag("diag_switch_separated")
                    )
                }

                Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Up-to-Date Financial Bookkeeping?", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = DeepNavy)
                        Text(text = "Sales & expense statements logged properly", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                    Switch(
                        checked = hasBookkeeping,
                        onCheckedChange = {
                            hasBookkeeping = it
                            viewModel.diagHasActiveBookkeeping = it
                        },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
                        modifier = Modifier.testTag("diag_switch_bookkeeping")
                    )
                }

                Divider(color = SlateBackground, thickness = 1.dp, modifier = Modifier.padding(vertical = 10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Customer CRM/Social Seller Tracking?", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = DeepNavy)
                        Text(text = "System or Excel records of recurring buyers and leads", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                    }
                    Switch(
                        checked = hasTracking,
                        onCheckedChange = {
                            hasTracking = it
                            viewModel.diagHasCustomerTracking = it
                        },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
                        modifier = Modifier.testTag("diag_switch_tracking")
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Large CTA Button to run Diagnostics and generate output
        Button(
            onClick = {
                // Calculate dynamic scores
                var hScore = 0
                if (profitMargin >= 30) hScore += 40
                else if (profitMargin >= 10) hScore += 25
                else if (profitMargin > 0) hScore += 10
                
                if (hasBookkeeping) hScore += 20
                if (isSeparated) hScore += 20
                if (hasTracking) hScore += 20
                
                var rScore = 0
                if (isCac) rScore += 40
                if (isSeparated) rScore += 30
                if (hasBookkeeping) rScore += 30

                viewModel.diagHealthScore = hScore.coerceIn(0, 100)
                viewModel.diagReadinessScore = rScore.coerceIn(0, 100)
                viewModel.diagShowResults = true
            },
            colors = ButtonDefaults.buttonColors(containerColor = SuccessGreen),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("diag_submit_btn")
        ) {
            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("RUN ASSESSMENT", fontWeight = FontWeight.Bold, color = Color.White)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Diagnostic Results & Generative AI Advice Section
        if (diagnosticResultShow) {
            val hScore = viewModel.diagHealthScore
            val rScore = viewModel.diagReadinessScore

            val healthLabel = when {
                hScore >= 90 -> "EXCELLENT"
                hScore >= 75 -> "HEALTHY"
                hScore >= 50 -> "NEEDS ATTENTION"
                else -> "HIGH RISK OPERATIONS"
            }
            val healthColor = when {
                hScore >= 75 -> SuccessGreen
                hScore >= 50 -> PrecisionBlue
                else -> ErrorRed
            }

            Text(
                text = "Diagnostics & Growth Action Plans",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Scores dashboard cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.2.dp, healthColor)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "BUSINESS HEALTH", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$hScore / 100",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Black,
                            color = healthColor
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = healthColor.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = healthLabel,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = healthColor,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.2.dp, PrecisionBlue)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = "FUNDING READINESS", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "$rScore / 100",
                            style = MaterialTheme.typography.headlineLarge,
                            fontWeight = FontWeight.Black,
                            color = PrecisionBlue
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            color = HighlightBlueVariant,
                            shape = RoundedCornerShape(6.dp)
                        ) {
                            Text(
                                text = if (rScore >= 70) "READY FOR FUNDING" else "PROFILES DEFICIT",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = PrecisionBlue,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // AI Advisor Feedback list
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, SoftGrayBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.Lightbulb, contentDescription = "Advice", tint = PrecisionBlue, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "West African SME Strategic Advisor Recommendations",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    // CAC registration critical advice
                    if (!isCac) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(WarningLight, RoundedCornerShape(8.dp))
                                .padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(imageVector = Icons.Default.Warning, contentDescription = null, tint = Color(0xFFD68A00), modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                Text(
                                    text = "CAC Incorporation Compliance Alert",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                                Text(
                                    text = "Your business profile is missing a verified CAC Registration status. Over 92% of corporate grant programs, such as SMEDAN support or Tony Elumelu fellowships, require this documentation. Consider registering your sole proprietorship to unlock formal funding avenues.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DeepNavy.copy(alpha = 0.8f)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    // Fuel operating cost warning
                    val genFuelVal = fuelText.toDoubleOrNull() ?: 0.0
                    val currentExpenses = expenseText.toDoubleOrNull() ?: 1.0
                    val fuelRatio = (genFuelVal / currentExpenses) * 100

                    if (fuelRatio >= 20.0) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(ErrorContainerRed, RoundedCornerShape(8.dp))
                                .padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(imageVector = Icons.Default.Warning, contentDescription = null, tint = ErrorRed, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Column {
                                var ratioStr = String.format("%.1f", fuelRatio)
                                Text(
                                    text = "High Power Operating Costs ($ratioStr% of active expenses)",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                                Text(
                                    text = "Generator fuel costs represent a severe drag on cash profitability. Consider moving to virtual hubs, hybrid solar configurations, or batch-scheduling operations to minimize fuel expenditures.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DeepNavy.copy(alpha = 0.8f)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    // Industry Specific AI Advice
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(HighlightBlueVariant, RoundedCornerShape(8.dp))
                            .padding(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(imageVector = Icons.Default.Info, contentDescription = null, tint = PrecisionBlue, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Actionable Revenue Strategy ($busIndustry Sector)",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = DeepNavy
                            )
                            val sectorAdvice = when (busIndustry) {
                                "Fashion" -> "Leverage bulk fabric marketplaces and utilize Instagram social seller guides. Partner with local dispatch delivery networks with pre-negotiated flat rate logs for Lagos/Abuja deliveries to retain margins."
                                "Retail" -> "Build a curated WhatsApp catalog and broadcast weekly listings directly to VIP customers. Avoid expensive physical stall upgrades; double down on digital product links and cash-on-delivery trust models."
                                "E-Commerce" -> "Focus heavily on repeat buyer rates and cart conversion tools. Establish robust micro-warehouse relationships to hold fast-moving inventory close to shipping nodes."
                                "Restaurants" -> "Optimize inventory schedules around perishable goods. Introduce localized weekend package platters and pre-ordered office catering deliveries to ensure consistent, highly predictable revenue flows."
                                "Consulting" -> "Package expert skills into fixed-priced micro-contracts. Target international offshore freelancing platforms (paid in USD) to hedge against local currency inflation."
                                "Agriculture" -> "Form formal local buyer partnerships and secure futures agreements to guarantee pricing prior to harvests. Seek agriculture-focused cooperative loans under Nigerian Central Bank programs."
                                else -> "Engage in social commerce channels, separate transaction accounting sheets, and track repeat customers to scale your monthly margin rates."
                            }
                            Text(
                                text = sectorAdvice,
                                style = MaterialTheme.typography.bodySmall,
                                color = DeepNavy.copy(alpha = 0.8f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Next actions checklist matching BUSINESS_GROWTH_ENGINE specifications
                    Text(
                        text = "Suggested Priority Tasks to Accelerate Business:",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    LaunchStepRow(stepNo = 1, text = "Register Corporate entity with CAC", checked = isCac, onCheckChanged = { isCac = it }, tag = "diag")
                    LaunchStepRow(stepNo = 2, text = "Open dedicated business bank balance accounts", checked = isSeparated, onCheckChanged = { isSeparated = it }, tag = "diag")
                    LaunchStepRow(stepNo = 3, text = "Deploy a local-first bookkeeping tool to log transactions", checked = hasBookkeeping, onCheckChanged = { hasBookkeeping = it }, tag = "diag")
                    LaunchStepRow(stepNo = 4, text = "Optimize major power, generator & fuel overhead expenditures", checked = false, onCheckChanged = {}, tag = "diag")
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

// --- SCREEN: SKILLS GAP ANALYZER & CAREER PATHWAY ENGINE ---
@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
fun SkillsGapAnalyzerScreen(viewModel: MainViewModel) {
    val scrollState = rememberScrollState()
    val targetRole = viewModel.skillTargetRole
    val skillPath = viewModel.skillLearningPath
    val isLoading = viewModel.skillLearningPathLoading
    val skillHealth = viewModel.skillHealthScore
    
    val candidateSkills = when (targetRole) {
        "Data Analyst" -> listOf("Microsoft Excel", "Basic SQL queries", "Data entry accuracy")
        "Frontend Developer" -> listOf("HTML5 / CSS3 Layouts", "JavaScript fundamentals", "Basic Git staging")
        "Digital Marketer" -> listOf("WhatsApp Business management", "Instagram Posting", "Graphic design basics")
        "Solar Installer" -> listOf("Basic safety gear operations", "Circuit wiring fundamentals", "Hand tools mastery")
        "Agribusiness Manager" -> listOf("Agricultural cultivation", "Direct farm labor", "Basic store counting")
        else -> listOf("Word processing", "Client negotiation", "Lagos geography")
    }

    val missingSkills = when (targetRole) {
        "Data Analyst" -> listOf("Advanced Python pandas", "Tableau dashboard integrations", "PowerBI matrix formulas", "Advanced ETL architectures")
        "Frontend Developer" -> listOf("Jetpack Compose declarative views", "Kotlin asynchronous Flows", "M3 design system compliance", "Offline DB synchronizations")
        "Digital Marketer" -> listOf("Google SEM conversion analytics", "Mailchimp automation campaigns", "A/B copywriting frameworks", "SEO crawling audit indexes")
        "Solar Installer" -> listOf("Load inverter calculations", "PV cell angle optimization", "Deep cycle battery backups", "Solar charge controller grids")
        "Agribusiness Manager" -> listOf("Futures price arbitrage hedging", "Supply chain coldroom logistics", "Automated bookkeeping ledgers", "B2B client contract drafting")
        else -> listOf("API optimization workflows", "Digital CV tailoring", "Secure cloud accounting")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Top Back row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigate(Screen.DashboardHome) },
                modifier = Modifier.size(36.dp).testTag("skills_back_button")
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = DeepNavy)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Career & Skill Intelligence",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hero title block
        Text(
            text = "AI SKILL INTELLIGENCE ENGINE",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black,
            color = DeepNavy
        )
        Text(
            text = "Analyze high-yield skill gaps and construct dynamic step-by-step learning progression paths.",
            style = MaterialTheme.typography.bodyMedium,
            color = NeutralGray,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // Dropdown Target Career Role Selector Card
        Card(
            modifier = Modifier.fillMaxWidth().testTag("career_role_selector_card"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "TARGET SPECIALIZATION ROLE:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = PrecisionBlue
                )
                Spacer(modifier = Modifier.height(8.dp))
                
                // Horizontal scrollable filter chips for role selection
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Data Analyst", "Frontend Developer", "Digital Marketer", "Solar Installer", "Agribusiness").forEach { r ->
                        val isSelected = targetRole == r || (r == "Agribusiness" && targetRole == "Agribusiness Manager")
                        val chipBg = if (isSelected) DeepNavy else Color.White
                        val chipTxt = if (isSelected) Color.White else NeutralGray
                        val chipBorder = if (isSelected) Color.Transparent else SoftGrayBorder
                        
                        Surface(
                            color = chipBg,
                            shape = RoundedCornerShape(20.dp),
                            border = BorderStroke(1.dp, chipBorder),
                            modifier = Modifier.clickable {
                                viewModel.skillTargetRole = if (r == "Agribusiness") "Agribusiness Manager" else r
                            }
                        ) {
                            Text(
                                text = r,
                                color = chipTxt,
                                style = MaterialTheme.typography.labelLarge,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Skill Health Index Grid
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = DeepNavy),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "SKILLS SUITE ALIGNMENT STRENGTH",
                    style = MaterialTheme.typography.labelSmall,
                    color = SuccessFixed,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(imageVector = Icons.Default.Shield, contentDescription = null, tint = SuccessLight, modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "$skillHealth% Alignment Index",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                LinearProgressIndicator(
                    progress = skillHealth / 100f,
                    color = SuccessGreen,
                    trackColor = HighlightBlueVariant.copy(alpha = 0.2f),
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp))
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Verify specialized credentials below to score direct recruiter triggers.",
                    style = MaterialTheme.typography.bodySmall,
                    color = HighlightBlueVariant,
                    textAlign = TextAlign.Center
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Core Skills Gap Analysis Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "LIVE GAP ANALYSIS: $targetRole",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Comparing your existing background skills against high-priority market demands.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Current Skills list (Green badges)
                Text(
                    text = "Your Available Baseline Skills:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = SuccessGreen
                )
                SkillsFlowRow(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    candidateSkills.forEach { skill ->
                        Surface(
                            color = SuccessLight,
                            shape = RoundedCornerShape(4.dp),
                            border = BorderStroke(1.dp, SuccessGreen.copy(alpha = 0.4f)),
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = skill, color = SuccessGreen, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Missing Skills list (Orange/Warning badges)
                Text(
                    text = "Identified Missing Career Gaps:",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = WarningAmber
                )
                SkillsFlowRow(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    missingSkills.forEach { skill ->
                        Surface(
                            color = WarningLight,
                            shape = RoundedCornerShape(4.dp),
                            border = BorderStroke(1.dp, WarningAmber.copy(alpha = 0.4f)),
                            modifier = Modifier.padding(vertical = 4.dp)
                        ) {
                            Row(modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Warning, contentDescription = null, tint = WarningAmber, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(text = skill, color = WarningAmber, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Study Learning ROI Calculator Grid
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "LEARNING ROI CALCULATOR",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "ESTIMATED EFFORT", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Text(text = "4-6 Weeks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black, color = DeepNavy)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "MARKET PREMIUM", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Text(text = "+₦450,000/mo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black, color = SuccessGreen)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "DIFFICULTY LEVEL", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Text(text = "Intermediate", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black, color = PrecisionBlue)
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "EXPECTED CAREER ROI", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Surface(color = SuccessLight, shape = RoundedCornerShape(4.dp)) {
                            Text(
                                text = "9.4x (HIGH EXCELLENT)",
                                color = SuccessGreen,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Dynamic learning path builder trigger
        Button(
            onClick = { viewModel.generateLearningPath() },
            colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.fillMaxWidth().height(48.dp).testTag("generate_learning_path_btn")
        ) {
            Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = if (skillPath.isEmpty()) "CONSTRUCT DYNAMIC PATHWAY" else "RE-GENERATE PATHWAY", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Learning path displaying block
        if (isLoading) {
            Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = PrecisionBlue)
            }
        } else if (skillPath.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.2.dp, PrecisionBlue)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = WarningAmber, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "AI GENERATED MICRO-CURRICULUM",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = skillPath,
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepNavy,
                        lineHeight = 20.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Custom verification request
        var manualSkillInput by remember { mutableStateOf("") }
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "VERIFY UNREGISTERED SPECIALIZATION",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Request express security verification for custom credentials and experience credits.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                OutlinedTextField(
                    value = manualSkillInput,
                    onValueChange = { manualSkillInput = it },
                    label = { Text("Specialized Skill Name") },
                    placeholder = { Text("E.g. PySpark Big Data Architecture") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("unregistered_skill_field"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrecisionBlue,
                        unfocusedBorderColor = SoftGrayBorder
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        viewModel.submitCustomSkillForVerification(manualSkillInput)
                        manualSkillInput = ""
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                    enabled = manualSkillInput.isNotBlank() && viewModel.customSkillVerificationStatus != "PENDING",
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("submit_custom_skill_verification_btn")
                ) {
                    Text("SUBMIT FOR SECURE COMPLIANCE VERIFICATION", fontWeight = FontWeight.Bold)
                }

                if (viewModel.customSkillVerificationStatus.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (viewModel.customSkillVerificationStatus == "PENDING") WarningLight else SuccessLight,
                                RoundedCornerShape(8.dp)
                            )
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            color = if (viewModel.customSkillVerificationStatus == "PENDING") WarningAmber else SuccessGreen,
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (viewModel.customSkillVerificationStatus == "PENDING") "Credentials Verification Active" else "Credential Verified & Safe!",
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (viewModel.customSkillVerificationStatus == "PENDING") WarningAmber else SuccessGreen
                            )
                            Text(
                                text = if (viewModel.customSkillVerificationStatus == "PENDING") "Synthesizing LinkedIn entries & resume records..." else "Verified. Compliance indices logged in candidate profile.",
                                style = MaterialTheme.typography.bodySmall,
                                color = NeutralGray
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}



// --- SCREEN: ADVANCED JOB MATCHING & RECRUITER ALIGNMENT ---
@Composable
fun JobMatchAlignmentScreen(viewModel: MainViewModel) {
    val scrollState = rememberScrollState()
    val targetTitle = viewModel.jobMatchTargetTitle
    val jobDesc = viewModel.jobDescriptionInput
    val isAtsLoading = viewModel.atsAnalysisLoading
    val atsReport = viewModel.atsAnalysisResult
    val atsScoreValue = viewModel.atsScore

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Back Navigation Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.navigate(Screen.DashboardHome) },
                modifier = Modifier.size(36.dp).testTag("alignment_back_button")
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back", tint = DeepNavy)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Recruiter Matching Suite",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Hero title block
        Text(
            text = "RECRUITER MATCHING ENGINE",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Black,
            color = DeepNavy
        )
        Text(
            text = "Audit direct hiring alignment against standard ATS models, evaluate scam alerts, and trace recruiter responses.",
            style = MaterialTheme.typography.bodyMedium,
            color = NeutralGray,
            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
        )

        // Scam Protection Alert Safe Badge (Verified Compliant Security Indicator)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SuccessLight),
            border = BorderStroke(1.2.dp, SuccessGreen)
        ) {
            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                Icon(
                    imageVector = Icons.Default.VerifiedUser,
                    contentDescription = "Safe Lock Symbol",
                    tint = SuccessGreen,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "SECURE EMPLOYER VALIDATION BADGE ACTIVE",
                        style = MaterialTheme.typography.labelSmall,
                        color = SuccessGreen,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Every displayed contract on AI Income OS is certified compliant. Scam scanning routines inspect and delete mass fake posts, training charges, and document fee requests instantly.",
                        style = MaterialTheme.typography.bodySmall,
                        color = DeepNavy.copy(alpha = 0.85f),
                        lineHeight = 15.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Matching Formula Breakdown Card (40% Skills, 25% Experience, etc.)
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "HIRING PROFILE MATCH METHODOLOGY",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Our algorithm computes candidate matching ratios according to the following objective factors:",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Five Weight Factors Row list
                MatchRatioBar(factor = "1. Technical Skills Matrix Factor", weightPercent = 40, barColor = PrecisionBlue)
                MatchRatioBar(factor = "2. Relevant Multi-Hustle Experience", weightPercent = 25, barColor = SuccessGreen)
                MatchRatioBar(factor = "3. Portfolio Project Proofs", weightPercent = 15, barColor = WarningAmber)
                MatchRatioBar(factor = "4. Verified Skill Credentials", weightPercent = 10, barColor = Color(0xFF673AB7))
                MatchRatioBar(factor = "5. Regional & Remote Alignment", weightPercent = 10, barColor = Color(0xFF009688))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ATS Analyzer Playground Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "ATS COHERENCE ANALYZER PLAYGROUND",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Paste any draft job spec or posting to run instant keyword mapping & check ATS scoring thresholds.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                OutlinedTextField(
                    value = jobDesc,
                    onValueChange = { viewModel.jobDescriptionInput = it },
                    label = { Text("Raw Job Description") },
                    placeholder = { Text("Paste employer requirements or description text here...") },
                    minLines = 4,
                    maxLines = 10,
                    modifier = Modifier.fillMaxWidth().testTag("playground_job_desc_field"),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PrecisionBlue,
                        unfocusedBorderColor = SoftGrayBorder
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { viewModel.analyzeAtsJobMatch() },
                    colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                    enabled = jobDesc.isNotBlank() && !isAtsLoading,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("submit_ats_analysis_btn")
                ) {
                    Icon(imageVector = Icons.Default.Assessment, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("CALCULATE COHERENCE MATCH WEIGHT", fontWeight = FontWeight.Bold)
                }

                if (isAtsLoading) {
                    Box(modifier = Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = PrecisionBlue)
                    }
                } else if (atsReport.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Display visual ATS score index
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = if (atsScoreValue >= 80) SuccessLight else WarningLight),
                        border = BorderStroke(1.dp, if (atsScoreValue >= 80) SuccessGreen else WarningAmber)
                    ) {
                        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "$atsScoreValue%",
                                style = MaterialTheme.typography.displayMedium,
                                fontWeight = FontWeight.Black,
                                color = if (atsScoreValue >= 80) SuccessGreen else WarningAmber
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = "ATS SUITE COHERENCE SCORE",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (atsScoreValue >= 80) SuccessGreen else WarningAmber
                                )
                                Text(
                                    text = if (atsScoreValue >= 80) "EXCELLENT. Minimal resume updates needed. Recruiter trigger likelihood is high." else "OPTIMIZABLE. Follow recommendations below to bridge key keyword gaps.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = DeepNavy
                                )
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(14.dp))
                    
                    // Detailed Report
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = SlateBackground),
                        border = BorderStroke(1.dp, SoftGrayBorder)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(imageVector = Icons.Default.Assignment, contentDescription = null, tint = PrecisionBlue, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "ATS COHERENCE REPORT METRICS",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = atsReport,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavy,
                                lineHeight = 19.sp
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Salary Benchmarking Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "REGIONAL SALARY BENCHMARK: $targetTitle",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Standard salary spectrum compiled for Nigerian tech structures & cross-border remote work.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // Min Average Premium
                SalaryBenchmarkRow(label = "Minimum Income Level (SME/Entry)", amountLabel = "₦250,000 - ₦350,000 / month", iconColor = NeutralGray)
                SalaryBenchmarkRow(label = "Average Market Income (Mid-Level Hub)", amountLabel = "₦450,000 - ₦650,000 / month", iconColor = PrecisionBlue)
                SalaryBenchmarkRow(label = "Premium / Offshore Remote (Senior Consultant)", amountLabel = "₦1,200,000+ ($1,500+) / month", iconColor = SuccessGreen)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Recruiter Milestones Timeline Progress
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "RECRUITER RESPONSE TRACKER",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "Live compliance trace displaying employer response milestones.",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                // 5 Node Timeline
                TimelineNodeItem(stepNo = 1, title = "Application Received", desc = "Candidate data parsed & security verified", active = true, done = true)
                TimelineNodeItem(stepNo = 2, title = "CV Formats Logged & Scanned", desc = "ATS database parsing completed successfully", active = true, done = true)
                TimelineNodeItem(stepNo = 3, title = "Under Hiring Team Review", desc = "Assigned recruiter evaluates technical and project portfolio", active = true, done = false)
                TimelineNodeItem(stepNo = 4, title = "Interview Shortlist Scheduled", desc = "Secure video room link issued to candidate calendar", active = false, done = false)
                TimelineNodeItem(stepNo = 5, title = "Dynamic Contract Offer Stage", desc = "On-ledger smart split contract proposals open", active = false, done = false)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}



@Composable
fun MatchRatioBar(factor: String, weightPercent: Int, barColor: Color) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(text = factor, style = MaterialTheme.typography.bodyMedium, color = DeepNavy, fontWeight = FontWeight.Bold)
            Text(text = "$weightPercent% weight", style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = weightPercent / 100f,
            color = barColor,
            trackColor = SoftGrayBorder,
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
        )
    }
}

@Composable
fun SalaryBenchmarkRow(label: String, amountLabel: String, iconColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .background(SlateBackground, RoundedCornerShape(8.dp))
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(iconColor))
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = label, style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
            Text(text = amountLabel, style = MaterialTheme.typography.bodyLarge, color = DeepNavy, fontWeight = FontWeight.Black)
        }
    }
}

@Composable
fun TimelineNodeItem(stepNo: Int, title: String, desc: String, active: Boolean, done: Boolean) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), verticalAlignment = Alignment.Top) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.width(36.dp)) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(if (done) SuccessGreen else (if (active) PrecisionBlue else NeutralGray.copy(alpha = 0.3f))),
                contentAlignment = Alignment.Center
            ) {
                if (done) {
                    Icon(imageVector = Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                } else {
                    Text(text = "$stepNo", color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                }
            }
            // Timeline joining bar
            if (stepNo < 5) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(30.dp)
                        .background(if (done) SuccessGreen else NeutralGray.copy(alpha = 0.3f))
                )
            }
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = if (active || done) DeepNavy else NeutralGray
            )
            Text(
                text = desc,
                style = MaterialTheme.typography.bodySmall,
                color = if (active || done) NeutralGray else NeutralGray.copy(alpha = 0.7f)
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SkillsFlowRow(
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    content: @Composable FlowRowScope.() -> Unit
) {
    androidx.compose.foundation.layout.FlowRow(
        modifier = modifier,
        horizontalArrangement = horizontalArrangement,
        content = content
    )
}

// ==========================================
// Phase 6 ENGINE SCREEN 1: NOTIFICATION CENTER SCREEN
// ==========================================
@Composable
fun NotificationCenterScreen(viewModel: MainViewModel) {
    var pushEnabled by remember { mutableStateOf(true) }
    var smsEnabled by remember { mutableStateOf(false) }
    var whatsappEnabled by remember { mutableStateOf(true) }
    var emailEnabled by remember { mutableStateOf(true) }

    var careerAlerts by remember { mutableStateOf(true) }
    var grantAlerts by remember { mutableStateOf(true) }
    var skillsAlerts by remember { mutableStateOf(false) }
    var paymentsAlerts by remember { mutableStateOf(true) }

    var quietHoursActive by remember { mutableStateOf(false) }
    var quietHoursStart by remember { mutableStateOf("22:00") }
    var quietHoursEnd by remember { mutableStateOf("07:00") }

    var isPidgin by remember { mutableStateOf(false) }
    var activeIncomingNotification by remember { mutableStateOf<String?>(null) }
    var notificationPriority by remember { mutableStateOf("CRITICAL") }

    val context = LocalContext.current

    // Notification templates
    val formalAlerts = listOf(
        "CRITICAL: Lagos SME Initiative Grant of ₦5,000,000 matching your Profile. Application closing in 48 hours.",
        "HIGH: Global Tech Fellowship Education Scholarship is open. Complete Mobile Challenge to qualify.",
        "HIGH: USD Freelance Contract Available - Mobile Developer needed for Lekki agency. Apply with optimized CV.",
        "MEDIUM: Your auxiliary payout of $350.00 has cleared and is ready to withdraw to your NGN Wallet."
    )

    val pidginAlerts = listOf(
        "CRITICAL: Lagos SME Initiative Grant of ₦5,000,000 dey match your profile! E close in 48 hours, apply sharp sharp.",
        "HIGH: Global Tech Fellowship Education Scholarship don open. Pass your Mobile Developer test to pick slot.",
        "HIGH: USD Freelance Gigs Available - Dem need person fit build mobile app for Lekki. Use optimized resume bid.",
        "MEDIUM: Your side-contract money of $350.00 don land! You fit transfer am into your local bank right now."
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Top Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.goBack() },
                modifier = Modifier.size(40.dp).testTag("notif_back_btn")
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Go Back", tint = DeepNavy)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "Notification Hub Console",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Managed Local Smart Dispatch Rules",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
            }
        }

        // Live Simulated Banner
        AnimatedVisibility(visible = activeIncomingNotification != null) {
            activeIncomingNotification?.let { notifText ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .border(1.5.dp, if (notificationPriority == "CRITICAL") ErrorRed else PrecisionBlue, RoundedCornerShape(12.dp))
                        .testTag("live_test_banner"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Bolt,
                                    contentDescription = null,
                                    tint = if (notificationPriority == "CRITICAL") ErrorRed else WarningAmber
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "$notificationPriority ALIGNMENT ALERT",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.Black,
                                    color = if (notificationPriority == "CRITICAL") ErrorRed else PrecisionBlue
                                )
                            }
                            IconButton(
                                onClick = { activeIncomingNotification = null },
                                modifier = Modifier.size(24.dp).testTag("dismiss_sim_banner")
                            ) {
                                Icon(imageVector = Icons.Default.Close, contentDescription = "Dismiss", tint = NeutralGray)
                            }
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = notifText,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(horizontalArrangement = Arrangement.End, modifier = Modifier.fillMaxWidth()) {
                            TextButton(
                                onClick = {
                                    activeIncomingNotification = null
                                    viewModel.navigate(Screen.OpportunityFeed)
                                },
                                colors = ButtonDefaults.textButtonColors(contentColor = PrecisionBlue)
                            ) {
                                Text("VIEW MATCH", fontWeight = FontWeight.Black)
                            }
                        }
                    }
                }
            }
        }

        // Language & Push Simulation Controls
        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = DeepNavy),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "WEST AFRICAN CONTEXTUALIZATION",
                    color = SuccessFixed,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Black
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Pidgin English Translations",
                            style = MaterialTheme.typography.titleSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Toggle local dialect for career warnings.",
                            style = MaterialTheme.typography.bodySmall,
                            color = HighlightBlueVariant
                        )
                    }
                    Switch(
                        checked = isPidgin,
                        onCheckedChange = { isPidgin = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = SuccessFixed, checkedTrackColor = SuccessGreen),
                        modifier = Modifier.testTag("pidgin_toggle")
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(HighlightBlueVariant.copy(alpha = 0.3f)))
                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {
                        try {
                            // Simple audio Tone trigger for on-device simulation confirmation
                            val toneGen = android.media.ToneGenerator(android.media.AudioManager.STREAM_ALARM, 85)
                            toneGen.startTone(android.media.ToneGenerator.TONE_PROP_BEEP, 120)
                        } catch (e: Exception) {
                            // Sound fallback if not supported on emulator
                        }
                        // Random choose alert
                        val listSource = if (isPidgin) pidginAlerts else formalAlerts
                        activeIncomingNotification = listSource.random()
                        notificationPriority = if (activeIncomingNotification!!.contains("CRITICAL")) "CRITICAL" else "HIGH"
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().testTag("trigger_test_push")
                ) {
                    Icon(imageVector = Icons.Default.NotificationsActive, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("TRIGGER TEST PUSH ALERT", fontWeight = FontWeight.Bold)
                }
            }
        }

        // Channels Config
        Text(
            text = "Active Dispatch Channels",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ChannelSwitchRow(
                    title = "Push Notifications",
                    desc = "Immediate local on-device banners",
                    checked = pushEnabled,
                    onCheckedChange = { pushEnabled = it },
                    tag = "chan_push"
                )
                ChannelSwitchRow(
                    title = "WhatsApp Alerts Integration",
                    desc = "SMS fallback delivery via WhatsApp Business",
                    checked = whatsappEnabled,
                    onCheckedChange = { whatsappEnabled = it },
                    tag = "chan_wa"
                )
                ChannelSwitchRow(
                    title = "Email Summaries",
                    desc = "Daily digest of matching opportunities",
                    checked = emailEnabled,
                    onCheckedChange = { emailEnabled = it },
                    tag = "chan_email"
                )
                ChannelSwitchRow(
                    title = "Urgent SMS Dispatch",
                    desc = "Deliver critical warnings without internet connectivity",
                    checked = smsEnabled,
                    onCheckedChange = { smsEnabled = it },
                    tag = "chan_sms"
                )
            }
        }

        // Category Subscriptions
        Text(
            text = "Category Subscriptions",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ChannelSwitchRow(
                    title = "Jobs & Career Matches",
                    desc = "Only trigger if Match Score is greater than 80%",
                    checked = careerAlerts,
                    onCheckedChange = { careerAlerts = it },
                    tag = "cat_career"
                )
                ChannelSwitchRow(
                    title = "SME Grants & Tuition Scholarships",
                    desc = "Funding & financial boosts matching registered interests",
                    checked = grantAlerts,
                    onCheckedChange = { grantAlerts = it },
                    tag = "cat_grants"
                )
                ChannelSwitchRow(
                    title = "Payments & Escrow Wallet Updates",
                    desc = "Successful settlements and pending escrow deliverables",
                    checked = paymentsAlerts,
                    onCheckedChange = { paymentsAlerts = it },
                    tag = "cat_payments"
                )
                ChannelSwitchRow(
                    title = "Skills Gap Assessments",
                    desc = "Notice of trending skill premiums and training courses",
                    checked = skillsAlerts,
                    onCheckedChange = { skillsAlerts = it },
                    tag = "cat_skills"
                )
            }
        }

        // Quiet Hours Settings
        Text(
            text = "Notification Protection Rules",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Quiet Hours (Anti-Fatigue)",
                            style = MaterialTheme.typography.titleSmall,
                            color = DeepNavy,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Silences low priority triggers during rest.",
                            style = MaterialTheme.typography.bodySmall,
                            color = NeutralGray
                        )
                    }
                    Switch(
                        checked = quietHoursActive,
                        onCheckedChange = { quietHoursActive = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
                        modifier = Modifier.testTag("quiet_hours_switch")
                    )
                }

                AnimatedVisibility(visible = quietHoursActive) {
                    Column(modifier = Modifier.padding(top = 12.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedTextField(
                                value = quietHoursStart,
                                onValueChange = { quietHoursStart = it },
                                label = { Text("Active From") },
                                singleLine = true,
                                modifier = Modifier.weight(1f).testTag("quiet_start_input"),
                                colors = onboardingTextFieldColors()
                            )
                            OutlinedTextField(
                                value = quietHoursEnd,
                                onValueChange = { quietHoursEnd = it },
                                label = { Text("Active To") },
                                singleLine = true,
                                modifier = Modifier.weight(1f).testTag("quiet_end_input"),
                                colors = onboardingTextFieldColors()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChannelSwitchRow(
    title: String,
    desc: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    tag: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = DeepNavy
            )
            Text(
                text = desc,
                style = MaterialTheme.typography.bodySmall,
                color = NeutralGray
            )
        }
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
            modifier = Modifier.testTag(tag)
        )
    }
}


// ==========================================
// Phase 6 ENGINE SCREEN 2: RECOMMENDATION FEED SCREEN
// ==========================================
@Composable
fun RecommendationFeedScreen(viewModel: MainViewModel) {
    var explainerAnswer by remember { mutableStateOf<String?>(null) }
    var selectedQuestion by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.goBack() },
                modifier = Modifier.size(40.dp).testTag("recs_back_btn")
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Go Back", tint = DeepNavy)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "AI Next Best Actions",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Rank-Weighted Income Growth Recommendations",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
            }
        }

        // Highlight AI Score Card
        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = DeepNavy),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "RECOMMENDATION LEVEL INDEX",
                        color = SuccessFixed,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Black
                    )
                    Surface(color = SuccessGreen, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = "OPTIMIZED",
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "84",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                    Text(
                        text = "/100 Efficiency",
                        style = MaterialTheme.typography.titleMedium,
                        color = HighlightBlueVariant,
                        modifier = Modifier.padding(start = 6.dp, top = 12.dp)
                    )
                }
                Text(
                    text = "Completing recommendations directly boosts your dynamic Match Weights %, maximizing relevant company pings and grant funding readiness.",
                    style = MaterialTheme.typography.bodySmall,
                    color = HighlightBlueVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }

        // Recommendation List
        Text(
            text = "Active Career Acceleration Tasks",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        // CARD 1
        RecommendationPriorityCard(
            title = "Analyze Technical Skill Gaps",
            desc = "Verify your 'Mobile Development' competency level. Completing the skill challenge triggers immediate automated matching priorities with registered Lekki & Lagos tech recruitment hubs.",
            priority = "CRITICAL ACTION",
            priorityColor = ErrorRed,
            premium = "+₦450,000 / month Market Premium",
            eta = "Pass in 10 Mins",
            btnText = "START SKILL OVERALL ASSESSMENT",
            onClick = {
                viewModel.loadSkillAssessment("Mobile Development")
                viewModel.navigate(Screen.SkillAssessment("Mobile Development"))
            }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // CARD 2
        RecommendationPriorityCard(
            title = "Incorporate Auxiliary POS Side Hustle",
            desc = "Boost cash stability indicators immediately by Renting standard POS terminals. Set up in university gates or commercial bus corridors. Fast local transactions build robust auxiliary credit streams.",
            priority = "HIGH YIELD AUX",
            priorityColor = WarningAmber,
            premium = "+₦220,000 / month Auxiliary Flow",
            eta = "Earn in 3 Days",
            btnText = "VIEW SIDE HUSTLE BLUEPRINTS",
            onClick = { viewModel.navigate(Screen.DashboardHome) }
        )

        Spacer(modifier = Modifier.height(12.dp))

        // CARD 3
        RecommendationPriorityCard(
            title = "Polish Resume with CV Optimizer",
            desc = "Detect structural holes in your experience bullets. Replace weak phrasing with automated, high-impact action vectors customized for ATS keyword parsers in HR centers.",
            priority = "STRATEGIC BOOST",
            priorityColor = PrecisionBlue,
            premium = "4.2x Interview Request Pings",
            eta = "Tailor in 5 Mins",
            btnText = "OPTIMIZE DESIGN DOC",
            onClick = { viewModel.navigate(Screen.CVOptimizer) }
        )

        Spacer(modifier = Modifier.height(20.dp))

        // AI Explainer Assistant Section
        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp).testTag("recs_ai_assistant_card"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, PrecisionBlue),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = PrecisionBlue)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "AI Recommend Explain Assistant",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Tap a query below to inspect the mathematical ranking parameters and logic used to calculate your recommendations:",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
                Spacer(modifier = Modifier.height(12.dp))

                // Suggestion chips
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SuggestQueryChip(
                        text = "Why are these three actions sorted before other options?",
                        selected = selectedQuestion == "Why sorted",
                        onClick = {
                            selectedQuestion = "Why sorted"
                            explainerAnswer = "Our Recommendation Engine applies a proprietary ranking equation: RankScore = (YieldPremium * 45%) + (SkillGapsFilled * 30%) + (FreshnessBonus * 25%). Passing the Mobile Developer Assessment fills 3 target gaps on current active roles, giving it the maximum overall score of 96/100, which automatically sorts it to Priority Item 1."
                        }
                    )
                    SuggestQueryChip(
                        text = "How are Monthly Market Premiums estimated?",
                        selected = selectedQuestion == "How premium",
                        onClick = {
                            selectedQuestion = "How premium"
                            explainerAnswer = "Market Premiums are computed live by checking registered salary bands for active job postings in the Opportunity Feed. For example, remote Kotlin candidates command ₦400k-₦600k more than generic positions. We cross-reference this against your current declared baseline to estimate your ROI."
                        }
                    )
                    SuggestQueryChip(
                        text = "What is the security verification behind these recommendations?",
                        selected = selectedQuestion == "Security verified",
                        onClick = {
                            selectedQuestion = "Security verified"
                            explainerAnswer = "Every recommendation traces back only to verified providers with Trust Scores > 80. Fraudulent listings, multi-level schemes, and fee-recharge portals are blocked before calculation. Recommendations focus strictly on compliant, high-yielding local routes."
                        }
                    )
                }

                AnimatedVisibility(visible = explainerAnswer != null) {
                    explainerAnswer?.let { text ->
                        Column(modifier = Modifier.padding(top = 16.dp)) {
                            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder))
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                color = SlateBackground,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "AI EXPLAINER BREAKDOWN",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Black,
                                        color = PrecisionBlue
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = text,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = DeepNavy,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RecommendationPriorityCard(
    title: String,
    desc: String,
    priority: String,
    priorityColor: Color,
    premium: String,
    eta: String,
    btnText: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = priorityColor.copy(alpha = 0.15f),
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = priority,
                        color = priorityColor,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Black,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.Timer, contentDescription = null, tint = NeutralGray, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = eta, style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = desc, style = MaterialTheme.typography.bodySmall, color = NeutralGray, lineHeight = 16.sp)

            Spacer(modifier = Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.TrendingUp, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = premium, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = SuccessGreen)
            }

            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth().height(38.dp)
            ) {
                Text(text = btnText, style = MaterialTheme.typography.labelSmall, color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun SuggestQueryChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        color = if (selected) HighlightBlueVariant else SlateBackground,
        border = BorderStroke(1.dp, if (selected) PrecisionBlue else SoftGrayBorder),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.ChatBubbleOutline,
                contentDescription = null,
                tint = if (selected) PrecisionBlue else NeutralGray,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Medium,
                color = if (selected) PrecisionBlue else DeepNavy
            )
        }
    }
}


// ==========================================
// Phase 6 ENGINE SCREEN 3: OPPORTUNITY SCRAPER & VERIFICATION
// ==========================================
@Composable
fun OpportunityScraperConsoleScreen(viewModel: MainViewModel) {
    var userRepWeight by remember { mutableStateOf(85f) }
    var userContactWeight by remember { mutableStateOf(90f) }
    var sslProtocolActive by remember { mutableStateOf(true) }

    var alertMsg by remember { mutableStateOf<String?>(null) }
    var flaggedProvidersList = remember {
        mutableStateListOf(
            FlaggedItem("Lagos Premium Wealth Fund", "Gmail sender, upfront fee request ₦5,000", "Gmail Senders & Fee Requests"),
            FlaggedItem("Agro-Venture Crowd Multiplier", "Pyramid return structure keywords detected on description webpage", "Pyramid Keywords Match")
        )
    }

    // Mathematical breakdown of the Trust Score Formula:
    // Score = Reputation(30%) + Verification(25%) + SSL(15%) + Quality(15%) + Reports(15%)
    val calculatedTrustScore = (
        (userRepWeight * 0.30f) + 
        (userContactWeight * 0.25f) + 
        (if (sslProtocolActive) 15f else 0f) + 
        15f + 12f // Baseline app depth + history
    ).toInt().coerceIn(10, 100)

    val trustScoreColor = when {
        calculatedTrustScore >= 85 -> SuccessGreen
        calculatedTrustScore >= 70 -> PrecisionBlue
        calculatedTrustScore >= 55 -> WarningAmber
        else -> ErrorRed
    }

    val trustScoreLevel = when {
        calculatedTrustScore >= 85 -> "VERIFIED SECURE"
        calculatedTrustScore >= 70 -> "STABLE PASS"
        calculatedTrustScore >= 55 -> "DOUBLE REVIEW PENDING"
        else -> "FRAUD POTENTIAL BLOCK"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.goBack() },
                modifier = Modifier.size(40.dp).testTag("scraper_back_btn")
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Go Back", tint = DeepNavy)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "Verification Admin Console",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Automated Scrapers & Fraud Threat Audits",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
            }
        }

        // Live Alerts
        AnimatedVisibility(visible = alertMsg != null) {
            alertMsg?.let { text ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = SuccessLight),
                    border = BorderStroke(1.2.dp, SuccessGreen)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(text = text, style = MaterialTheme.typography.bodySmall, color = DeepNavy, fontWeight = FontWeight.Bold)
                        }
                        IconButton(onClick = { alertMsg = null }, modifier = Modifier.size(24.dp)) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = null, tint = NeutralGray)
                        }
                    }
                }
            }
        }

        // Row of stats Card
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            AdminStatCard(title = "DAILY PARSED", value = "1,248", modifier = Modifier.weight(1f))
            AdminStatCard(title = "SCAMS BLOCKED", value = "142", modifier = Modifier.weight(1f))
            AdminStatCard(title = "COHERENCE", value = "88.6%", modifier = Modifier.weight(1f))
        }

        // Interactive Formula Card
        Text(
            text = "AI Trust Score Formula Engine",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).testTag("trust_formula_card"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, PrecisionBlue),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "COMPUTED STABILITY SCORE",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Black,
                            color = NeutralGray
                        )
                        Text(
                            text = "Score: $calculatedTrustScore / 100",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Black,
                            color = DeepNavy
                        )
                    }
                    Surface(color = trustScoreColor, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = trustScoreLevel,
                            color = Color.White,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder))
                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = "Formula: Reputation(30%) + verification(25%) + SSL(15%) + AppQuality(15%) + Reports(15%)",
                    style = MaterialTheme.typography.bodySmall,
                    color = PrecisionBlue,
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Slider 1: Reputation Weight
                Text(
                    text = "Provider Declared Reputation Score: ${userRepWeight.toInt()}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = DeepNavy,
                    fontWeight = FontWeight.Bold
                )
                Slider(
                    value = userRepWeight,
                    onValueChange = { userRepWeight = it },
                    valueRange = 0f..100f,
                    colors = SliderDefaults.colors(thumbColor = PrecisionBlue, activeTrackColor = PrecisionBlue),
                    modifier = Modifier.testTag("rep_slider")
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Slider 2: Verification weight
                Text(
                    text = "Contact Phone/LGA Authenticated Rank: ${userContactWeight.toInt()}%",
                    style = MaterialTheme.typography.bodySmall,
                    color = DeepNavy,
                    fontWeight = FontWeight.Bold
                )
                Slider(
                    value = userContactWeight,
                    onValueChange = { userContactWeight = it },
                    valueRange = 0f..100f,
                    colors = SliderDefaults.colors(thumbColor = PrecisionBlue, activeTrackColor = PrecisionBlue),
                    modifier = Modifier.testTag("contact_slider")
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Toggle SSL status
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Legitimate SSL domain verified (+15)",
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = DeepNavy
                        )
                        Text(
                            text = "Confirms company hosts standard secured protocol",
                            style = MaterialTheme.typography.labelSmall,
                            color = NeutralGray
                        )
                    }
                    Switch(
                        checked = sslProtocolActive,
                        onCheckedChange = { sslProtocolActive = it },
                        colors = SwitchDefaults.colors(checkedThumbColor = PrecisionBlue),
                        modifier = Modifier.testTag("ssl_toggle")
                    )
                }
            }
        }

        // Active Scrapers List
        Text(
            text = "Active Automated Background Scrapers",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ScraperBotRow(name = "Lagos Tech Hub Direct (Kotlin API)", active = true, frequency = "Every 4 Hours")
                ScraperBotRow(name = "West-African Grants Index (NGO Feed)", active = true, frequency = "Every 12 Hours")
                ScraperBotRow(name = "Moniepoint agent placement scraper", active = true, frequency = "Every 2 Hours")
                ScraperBotRow(name = "Global remote freelancing portals", active = true, frequency = "Every 6 Hours")
            }
        }

        // User Flag Review Queue
        Text(
            text = "User Spam Trapping & Flag Queue",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        if (flaggedProvidersList.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Box(modifier = Modifier.padding(20.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Text(text = "Unbelievable! Flag Queue is empty.", color = SuccessGreen, fontWeight = FontWeight.Bold)
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                flaggedProvidersList.forEach { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth().testTag("flagged_item_${item.name.replace(" ", "_")}"),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        border = BorderStroke(1.2.dp, ErrorRed.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.Error, contentDescription = null, tint = ErrorRed)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(text = item.name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                                }
                                Surface(color = ErrorRed.copy(alpha = 0.15f), shape = RoundedCornerShape(4.dp)) {
                                    Text(
                                        text = item.ruleTriggered,
                                        color = ErrorRed,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Black,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Signal audit: " + item.signalData, style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                            Spacer(modifier = Modifier.height(12.dp))
                            Row(
                                horizontalArrangement = Arrangement.End,
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TextButton(
                                    onClick = {
                                        flaggedProvidersList.remove(item)
                                        alertMsg = "Listing '${item.name}' verified legitimate and restored to Feed."
                                    },
                                    colors = ButtonDefaults.textButtonColors(contentColor = PrecisionBlue),
                                    modifier = Modifier.testTag("verify_ok_btn_${item.name.replace(" ", "_")}")
                                ) {
                                    Text("VERIFY LEGIT", fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Button(
                                    onClick = {
                                        flaggedProvidersList.remove(item)
                                        alertMsg = "Listing '${item.name}' permanently banned/blacklisted from system."
                                    },
                                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.height(34.dp).testTag("ban_lender_btn_${item.name.replace(" ", "_")}")
                                ) {
                                    Text("BAN SOURCE", color = Color.White, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class FlaggedItem(
    val name: String,
    val signalData: String,
    val ruleTriggered: String
)

@Composable
fun AdminStatCard(title: String, value: String, modifier: Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(
            modifier = Modifier.padding(12.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = title, style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black, color = DeepNavy)
        }
    }
}

@Composable
fun ScraperBotRow(name: String, active: Boolean, frequency: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(if (active) SuccessGreen else NeutralGray)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
        }
        Text(text = "Pings: $frequency", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
    }
}


// ==========================================
// Phase 6 ENGINE SCREEN 4: FINANCIAL WALLET SCREEN & ESCROW
// ==========================================
@Composable
fun WalletDashboardScreen(viewModel: MainViewModel) {
    var selectedTab by remember { mutableStateOf("NGN") } // NGN, USD
    
    // Local dynamic balance tracking
    var walletNgnBalance by remember { mutableStateOf(125000.0) }
    var walletNgnEscrow by remember { mutableStateOf(80000.0) }
    var walletUsdBalance by remember { mutableStateOf(350.0) }
    var walletUsdEscrow by remember { mutableStateOf(120.0) }

    var payoutSelectedChannel by remember { mutableStateOf("Paystack Local Settlement") }
    var payoutChannelOpened by remember { mutableStateOf(false) }
    var payoutAmountText by remember { mutableStateOf("") }
    var activeLoadingSettle by remember { mutableStateOf(false) }
    var payoutSuccessResultMsg by remember { mutableStateOf<String?>(null) }

    // Escrow contract state
    var deliverable1Done by remember { mutableStateOf(true) }
    var deliverable2Done by remember { mutableStateOf(false) }
    var deliverable3Done by remember { mutableStateOf(false) }
    var escrowStatus by remember { mutableStateOf("Locked in Secure Escrow Sandbox") }
    var escrowFullyReleased by remember { mutableStateOf(false) }

    var paymentAssistantAnswer by remember { mutableStateOf<String?>(null) }
    var paymentAssistantQuerySelected by remember { mutableStateOf("") }

    val context = LocalContext.current

    val launchSettleTransaction = {
        val amtValue = payoutAmountText.toDoubleOrNull() ?: 0.0
        val walletLimit = if (selectedTab == "NGN") walletNgnBalance else walletUsdBalance
        
        if (amtValue > 0.0 && amtValue <= walletLimit) {
            activeLoadingSettle = true
            payoutSuccessResultMsg = null
            
            // Launch simulation timer (1.8 seconds)
            // Using a simple handle lifecycle coroutine inside LaunchedEffect or callback structure
        }
    }

    if (activeLoadingSettle) {
        LaunchedEffect(Unit) {
            kotlinx.coroutines.delay(1800)
            val amtValue = payoutAmountText.toDoubleOrNull() ?: 0.0
            if (selectedTab == "NGN") {
                walletNgnBalance -= amtValue
            } else {
                walletUsdBalance -= amtValue
            }
            try {
                // Beep confirmation chime using local ToneGenerator
                val toneGen = android.media.ToneGenerator(android.media.AudioManager.STREAM_NOTIFICATION, 80)
                toneGen.startTone(android.media.ToneGenerator.TONE_PROP_BEEP2, 140)
            } catch (e: Exception) {}
            
            activeLoadingSettle = false
            payoutSuccessResultMsg = if (selectedTab == "NGN") {
                "Settlement Successful! ₦${java.text.DecimalFormat("#,###").format(amtValue)} transferred to bank account."
            } else {
                "Settlement Successful! $${java.text.DecimalFormat("#,###").format(amtValue)} transferred to global USD Account."
            }
            payoutAmountText = ""
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.goBack() },
                modifier = Modifier.size(40.dp).testTag("wallet_back_btn")
            ) {
                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Go Back", tint = DeepNavy)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(
                    text = "Double-Wallet Ledger",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepNavy,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "Financial Wallets & Joint Gig Escrows",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
            }
        }

        // Payout success result toast banner
        AnimatedVisibility(visible = payoutSuccessResultMsg != null) {
            payoutSuccessResultMsg?.let { text ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = SuccessLight),
                    border = BorderStroke(1.2.dp, SuccessGreen)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp).fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = SuccessGreen)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(text = text, style = MaterialTheme.typography.bodySmall, color = DeepNavy, fontWeight = FontWeight.Bold)
                        }
                        IconButton(onClick = { payoutSuccessResultMsg = null }, modifier = Modifier.size(24.dp)) {
                            Icon(imageVector = Icons.Default.Close, contentDescription = null, tint = NeutralGray)
                        }
                    }
                }
            }
        }

        // Double tab selectors NGN / USD
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // NGN Wallet Tab Button
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clickable { selectedTab = "NGN" },
                color = if (selectedTab == "NGN") DeepNavy else Color.White,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, if (selectedTab == "NGN") DeepNavy else SoftGrayBorder)
            ) {
                Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.Start) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text(text = "NGN WALLET", style = MaterialTheme.typography.labelSmall, color = if (selectedTab == "NGN") SuccessFixed else NeutralGray, fontWeight = FontWeight.Black)
                        Icon(imageVector = Icons.Default.Payments, contentDescription = null, tint = if (selectedTab == "NGN") SuccessFixed else NeutralGray, modifier = Modifier.size(16.dp))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "₦" + java.text.DecimalFormat("#,###").format(walletNgnBalance),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = if (selectedTab == "NGN") Color.White else DeepNavy
                    )
                    Text(text = "Escrow Checked: ₦" + java.text.DecimalFormat("#,###").format(walletNgnEscrow), style = MaterialTheme.typography.labelSmall, color = if (selectedTab == "NGN") HighlightBlueVariant else NeutralGray)
                }
            }

            // USD Wallet Tab Button
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .clickable { selectedTab = "USD" },
                color = if (selectedTab == "USD") DeepNavy else Color.White,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, if (selectedTab == "USD") DeepNavy else SoftGrayBorder)
            ) {
                Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.Start) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text(text = "USD WALLET", style = MaterialTheme.typography.labelSmall, color = if (selectedTab == "USD") SuccessFixed else NeutralGray, fontWeight = FontWeight.Black)
                        Icon(imageVector = Icons.Default.AccountBalanceWallet, contentDescription = null, tint = if (selectedTab == "USD") SuccessFixed else NeutralGray, modifier = Modifier.size(16.dp))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "$" + java.text.DecimalFormat("#,###.00").format(walletUsdBalance),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Black,
                        color = if (selectedTab == "USD") Color.White else DeepNavy
                    )
                    Text(text = "Pending: $" + java.text.DecimalFormat("#,###.00").format(walletUsdEscrow), style = MaterialTheme.typography.labelSmall, color = if (selectedTab == "USD") HighlightBlueVariant else NeutralGray)
                }
            }
        }

        // Active Payout / Settlement Portal
        Text(
            text = "Initiate Secure Settlement Bank Payout",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, PrecisionBlue),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "SELECTION FOR: ${selectedTab} SETTLEMENT ENGINE",
                    style = MaterialTheme.typography.labelSmall,
                    color = PrecisionBlue,
                    fontWeight = FontWeight.Black
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Selector button
                Surface(
                    color = SlateBackground,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, SoftGrayBorder),
                    modifier = Modifier.fillMaxWidth().clickable { payoutChannelOpened = !payoutChannelOpened }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = payoutSelectedChannel, style = MaterialTheme.typography.bodyMedium, color = DeepNavy, fontWeight = FontWeight.Bold)
                        Icon(imageVector = if (payoutChannelOpened) Icons.Default.ArrowBack else Icons.Default.Payments, contentDescription = null, tint = PrecisionBlue, modifier = Modifier.size(18.dp))
                    }
                }

                if (payoutChannelOpened) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 6.dp)
                            .background(SlateBackground, RoundedCornerShape(8.dp))
                            .border(1.dp, SoftGrayBorder, RoundedCornerShape(8.dp))
                    ) {
                        listOf(
                            "Paystack Local Settlement (0.4% Fee)",
                            "Flutterwave Direct Bank Payout (0.5% Fee)",
                            "Moniepoint Commercial Agent Withdrawal (0.3% Fee)",
                            "Global Stripe FX Transfer Routing (USD Only)"
                        ).forEach { option ->
                            Text(
                                text = option,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                color = DeepNavy,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        payoutSelectedChannel = option
                                        payoutChannelOpened = false
                                    }
                                    .padding(12.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = payoutAmountText,
                    onValueChange = { payoutAmountText = it },
                    label = { Text("Transfer Settlement Amount") },
                    placeholder = { Text(if (selectedTab == "NGN") "E.g. 50000" else "E.g. 150") },
                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                        keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                    ),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("wallet_amount_input"),
                    colors = onboardingTextFieldColors()
                )

                Spacer(modifier = Modifier.height(14.dp))

                Box(modifier = Modifier.fillMaxWidth()) {
                    if (activeLoadingSettle) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CircularProgressIndicator(color = PrecisionBlue, modifier = Modifier.size(24.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "VERIFYING LEDGER CONTRACT...", style = MaterialTheme.typography.bodySmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Button(
                            onClick = { launchSettleTransaction() },
                            colors = ButtonDefaults.buttonColors(containerColor = PrecisionBlue),
                            shape = RoundedCornerShape(8.dp),
                            enabled = payoutAmountText.isNotBlank() && (payoutAmountText.toDoubleOrNull() ?: 0.0) <= if (selectedTab == "NGN") walletNgnBalance else walletUsdBalance,
                            modifier = Modifier.fillMaxWidth().testTag("withdraw_settle_btn")
                        ) {
                            Icon(imageVector = Icons.Default.CheckCircle, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("INITIATE IMMEDIATE SETTLEMENT", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Joint Escrow Contract Safe Workspace
        Text(
            text = "Active Joint Escrow Safe Gigs Ledger",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp).testTag("escrow_contract_card"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, SuccessGreen)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "ESCROW CONTRACT ID: #ESC-8930", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
                        Text(text = "Web App UX/UI Redesign", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Black, color = DeepNavy)
                    }
                    Surface(
                        color = if (escrowFullyReleased) SuccessLight else HighlightBlueVariant,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = if (escrowFullyReleased) "STATUS: RELEASED" else "STATUS: ESCROW LOCKED",
                            color = if (escrowFullyReleased) SuccessGreen else PrecisionBlue,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder))
                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "CLIENT FUND DEPOSIT (SECURELY HELD)", style = MaterialTheme.typography.labelSmall, color = NeutralGray)
                        Text(text = "₦180,000", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black, color = SuccessGreen)
                    }
                    Text(text = "Client: Sola K. (Lekki Dev Hub)", style = MaterialTheme.typography.bodySmall, color = DeepNavy, fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(text = "CONTRACT DELIVERABLES CHECKLIST:", style = MaterialTheme.typography.labelSmall, color = DeepNavy, fontWeight = FontWeight.Black)
                Spacer(modifier = Modifier.height(6.dp))

                LaunchStepRow(stepNo = 1, text = "Interactive Visual Mockups & Figma review", checked = deliverable1Done, onCheckChanged = { if (!escrowFullyReleased) deliverable1Done = it }, tag = "esc_del1")
                LaunchStepRow(stepNo = 2, text = "Functional UI Layouts written in Jetpack Compose", checked = deliverable2Done, onCheckChanged = { if (!escrowFullyReleased) deliverable2Done = it }, tag = "esc_del2")
                LaunchStepRow(stepNo = 3, text = "Final code handoff & GitHub PR approval", checked = deliverable3Done, onCheckChanged = { if (!escrowFullyReleased) deliverable3Done = it }, tag = "esc_del3")

                Spacer(modifier = Modifier.height(16.dp))

                val isReleaseReady = deliverable1Done && deliverable2Done && deliverable3Done

                if (escrowFullyReleased) {
                    Surface(
                        color = SuccessLight,
                        border = BorderStroke(1.dp, SuccessGreen),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(modifier = Modifier.padding(12.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                            Text(text = "CONTRACT COMPLETED! ₦180,000 added to NGN balance.", color = SuccessGreen, fontWeight = FontWeight.Bold)
                        }
                    }
                } else {
                    Button(
                        onClick = {
                            try {
                                val toneGen = android.media.ToneGenerator(android.media.AudioManager.STREAM_NOTIFICATION, 85)
                                toneGen.startTone(android.media.ToneGenerator.TONE_PROP_ACK, 200)
                            } catch (e: Exception) {}
                            walletNgnBalance += 180000.0
                            walletNgnEscrow -= 80000.0
                            escrowFullyReleased = true
                            escrowStatus = "Contract Settled - Released to NGN Active"
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = if (isReleaseReady) SuccessGreen else NeutralGray),
                        shape = RoundedCornerShape(8.dp),
                        enabled = isReleaseReady,
                        modifier = Modifier.fillMaxWidth().testTag("release_escrow_btn")
                    ) {
                        Text("MUTUALLY RELEASE DETAILED FUNDS (₦180,000)", fontWeight = FontWeight.Black, color = Color.White)
                    }
                }
            }
        }

        // Permanent Transaction Immutable Ledger
        Text(
            text = "Available Transaction Ledger",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = DeepNavy,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                LedgerItemRow(title = "Freelance UX/UI Redesign Release", type = "+₦180,000 NGN", date = "2026-06-18", credit = true)
                LedgerItemRow(title = "Global Consultant Contract Node App Completed", type = "+$350.00 USD", date = "2026-06-16", credit = true)
                LedgerItemRow(title = "Standard Paystack Local Bank Payout", type = "-₦15,000 NGN", date = "2026-06-15", credit = false)
                LedgerItemRow(title = "Tuition challenge completion bonus reward", type = "+₦5,000 NGN", date = "2026-06-12", credit = true)
            }
        }

        // AI Financial Ledger Assistant Companion
        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp).testTag("wallet_ai_assistant"),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.2.dp, PrecisionBlue),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(imageVector = Icons.Default.AutoAwesome, contentDescription = null, tint = PrecisionBlue)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "AI Wallet Assistant Explainer",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = DeepNavy
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Tap a prompt to inspect remittance structures, commission rates, and Stripe/Paystack/Flutterwave FX conversion indexes:",
                    style = MaterialTheme.typography.bodySmall,
                    color = NeutralGray
                )
                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SuggestQueryChip(
                        text = "What is the security protocol behind safe Escrows?",
                        selected = paymentAssistantQuerySelected == "Escrow Security",
                        onClick = {
                            paymentAssistantQuerySelected = "Escrow Security"
                            paymentAssistantAnswer = "Our secure joint Escrows lock deposit funds in a private Sandbox ledger. Funds can never be drawn by recruiters or developers unilaterally. Release requires both the mutual deliverables checklist validation and electronic signatures from both channels. If a dispute occurs, a verification admin reviews target handoff history."
                        }
                    )
                    SuggestQueryChip(
                        text = "How are NGN/USD FX conversion indexes calculated?",
                        selected = paymentAssistantQuerySelected == "FX Rate",
                        onClick = {
                            paymentAssistantQuerySelected = "FX Rate"
                            paymentAssistantAnswer = "Conversion indexes are polled hourly from official market rates. We include a standard 0.8% routing corridor index to bypass excessive commercial bank hidden fees, transferring maximum value directly to local Moniepoint/Paystack payout routes."
                        }
                    )
                }

                AnimatedVisibility(visible = paymentAssistantAnswer != null) {
                    paymentAssistantAnswer?.let { text ->
                        Column(modifier = Modifier.padding(top = 16.dp)) {
                            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder))
                            Spacer(modifier = Modifier.height(12.dp))
                            Surface(
                                color = SlateBackground,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "AI FINANCIAL BREAKDOWN",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Black,
                                        color = PrecisionBlue
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = text,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = DeepNavy,
                                        lineHeight = 18.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun LedgerItemRow(title: String, type: String, date: String, credit: Boolean) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
            Text(text = "Triggered: $date", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
        }
        Text(
            text = type,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Black,
            color = if (credit) SuccessGreen else ErrorRed
        )
    }
}




