@file:OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class, androidx.compose.foundation.layout.ExperimentalLayoutApi::class)

package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.MainViewModel
import com.example.ui.Screen
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun OnboardingIntro(viewModel: MainViewModel) {
    // Stage controller for the 13 step Income Discovery Wizard
    var currentStep by remember { mutableStateOf(1) }
    var isSubmitting by remember { mutableStateOf(false) }

    // Conditional step checks
    val isBusinessOwnerSelected = viewModel.obSelectedStatuses.any { 
        it.equals("Business Owner", ignoreCase = true) 
    }
    
    // Step configuration helper
    val hasBusinessProfileStep = isBusinessOwnerSelected
    val totalSteps = if (hasBusinessProfileStep) 13 else 12

    // Helper mapping of logical UI steps to physical screen slides
    // If user is NOT a business owner, step 8 is skipped and subsequent steps shift down
    fun getPhysicalStep(logicalStep: Int): Int {
        if (!hasBusinessProfileStep && logicalStep >= 8) {
            return logicalStep + 1
        }
        return logicalStep
    }

    // Progress percentage
    val progress = (currentStep - 1).toFloat() / totalSteps.toFloat()

    // Base background with luxury slate-blue styling
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SlateBackground)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        // Step Tracker Header
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(0.dp, 0.dp, 16.dp, 16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(DeepNavy),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = "Intelligence Platform Icon",
                                tint = SuccessFixed,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Income Discovery Engine",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.ExtraBold,
                            color = DeepNavy
                        )
                    }
                    Text(
                        text = "Step $currentStep of $totalSteps",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = PrecisionBlue
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                // Clean M3 Progress Bar
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp)),
                    color = PrecisionBlue,
                    trackColor = SoftGrayBorder
                )
            }
        }

        // Parent scrollable slides area
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            val visualStep = getPhysicalStep(currentStep)

            when (visualStep) {
                1 -> StepBasicProfile(viewModel = viewModel)
                2 -> StepAgeGroup(viewModel = viewModel)
                3 -> StepCurrentStatus(viewModel = viewModel)
                4 -> StepIncomeProfile(viewModel = viewModel)
                5 -> StepInterests(viewModel = viewModel)
                6 -> StepIndustrySelection(viewModel = viewModel)
                7 -> StepJobRoleSelection(viewModel = viewModel)
                8 -> StepBusinessProfile(viewModel = viewModel)
                9 -> StepSkillMapping(viewModel = viewModel)
                10 -> StepExperienceLevel(viewModel = viewModel)
                11 -> StepOpportunityInterests(viewModel = viewModel)
                12 -> StepConstraintDiscovery(viewModel = viewModel)
                13 -> StepAIReadiness(viewModel = viewModel)
            }
        }

        // Sticky Footer Actions
        Surface(
            color = Color.White,
            shadowElevation = 8.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .navigationBarsPadding()
                    .padding(16.dp)
            ) {
                if (isSubmitting) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(color = PrecisionBlue, modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Calibrating Custom Opportunities...", fontWeight = FontWeight.Bold, color = DeepNavy)
                    }
                } else {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // BACK Button
                        if (currentStep > 1) {
                            OutlinedButton(
                                onClick = { currentStep-- },
                                border = BorderStroke(1.dp, SoftGrayBorder),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = NeutralGray),
                                shape = RoundedCornerShape(8.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .weight(1f)
                                    .testTag("onboarding_back_button")
                            ) {
                                Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back Step")
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Back", fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                        }

                        // NEXT / COMPLETE Button
                        val buttonText = if (currentStep == totalSteps) "Build My Dashboard" else "Next"
                        val isStepValid = validateCurrentStep(currentStep, hasBusinessProfileStep, viewModel)

                        Button(
                            onClick = {
                                if (currentStep == totalSteps) {
                                    isSubmitting = true
                                    viewModel.completeUniversalOnboarding()
                                } else {
                                    currentStep++
                                }
                            },
                            enabled = isStepValid,
                            colors = ButtonDefaults.buttonColors(containerColor = DeepNavy),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .weight(if (currentStep > 1) 1.5f else 1f)
                                .testTag("onboarding_next_button")
                        ) {
                            Text(buttonText, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = if (currentStep == totalSteps) Icons.Default.CheckCircle else Icons.Default.ArrowForward,
                                contentDescription = "Navigate Next"
                            )
                        }
                    }
                }
            }
        }
    }
}

// Logic validation for moving forward on onboarding steps securely
private fun validateCurrentStep(step: Int, hasBusinessStep: Boolean, viewModel: MainViewModel): Boolean {
    val physicalStep = if (!hasBusinessStep && step >= 8) step + 1 else step
    return when (physicalStep) {
        1 -> viewModel.obFirstName.isNotBlank() && viewModel.obState.isNotBlank() && viewModel.obPhone.isNotBlank()
        3 -> viewModel.obSelectedStatuses.isNotEmpty() || viewModel.obCustomStatus.isNotBlank()
        5 -> viewModel.obSelectedInterests.isNotEmpty() || viewModel.obCustomInterest.isNotBlank()
        6 -> viewModel.obSelectedIndustries.isNotEmpty() || viewModel.obCustomIndustry.isNotBlank()
        7 -> viewModel.obSelectedJobRoles.isNotEmpty() || viewModel.obCustomJobRole.isNotBlank()
        8 -> viewModel.obBusinessName.isNotBlank() && viewModel.obBusinessType.isNotBlank()
        9 -> viewModel.obSkillsHave.isNotEmpty() || viewModel.obCustomSkill.isNotBlank()
        11 -> viewModel.obOppInterests.isNotEmpty() || viewModel.obCustomOppInterest.isNotBlank()
        12 -> viewModel.obConstraints.isNotEmpty() || viewModel.obCustomConstraint.isNotBlank()
        else -> true // Steps 2, 4, 10, 13 are pre-filled or optional
    }
}

@Composable
fun onboardingTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = PrecisionBlue,
    unfocusedBorderColor = SoftGrayBorder,
    focusedLabelColor = PrecisionBlue,
    unfocusedLabelColor = NeutralGray
)

// ==================== STEP COMPOSABLES ====================

@Composable
fun StepBasicProfile(viewModel: MainViewModel) {
    StepLayout(
        title = "Tell us about yourself",
        subtitle = "We need basic details to verify your identity and map localized opportunities.",
        icon = Icons.Outlined.Person
    ) {
        // First Name
        OutlinedTextField(
            value = viewModel.obFirstName,
            onValueChange = { viewModel.obFirstName = it },
            label = { Text("First Name") },
            placeholder = { Text("E.g. Olabode") },
            modifier = Modifier.fillMaxWidth().testTag("ob_first_name_input"),
            singleLine = true,
            colors = onboardingTextFieldColors()
        )
        
        Spacer(modifier = Modifier.height(12.dp))

        // Last Name
        OutlinedTextField(
            value = viewModel.obLastName,
            onValueChange = { viewModel.obLastName = it },
            label = { Text("Last Name") },
            placeholder = { Text("E.g. Ojo") },
            modifier = Modifier.fillMaxWidth().testTag("ob_last_name_input"),
            singleLine = true,
            colors = onboardingTextFieldColors()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Phone Number
        OutlinedTextField(
            value = viewModel.obPhone,
            onValueChange = { viewModel.obPhone = it },
            label = { Text("Phone Number") },
            placeholder = { Text("E.g. 08123456789") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            modifier = Modifier.fillMaxWidth().testTag("ob_phone_input"),
            singleLine = true,
            colors = onboardingTextFieldColors()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // State Dropdown
        val nigerianStates = listOf(
            "Abia", "Adamawa", "Akwa Ibom", "Anambra", "Bauchi", "Bayelsa", "Benue", "Borno", 
            "Cross River", "Delta", "Ebonyi", "Edo", "Ekiti", "Enugu", "FCT (Abuja)", "Gombe", 
            "Imo", "Jigawa", "Kaduna", "Kano", "Katsina", "Kebbi", "Kogi", "Kwara", "Lagos", 
            "Nasarawa", "Niger", "Ogun", "Ondo", "Osun", "Oyo", "Plateau", "Rivers", "Sokoto", 
            "Taraba", "Yobe", "Zamfara"
        )
        
        var showStateExpanded by remember { mutableStateOf(false) }

        Text("STATE OF RESIDENCE", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        ExposedDropdownMenuBox(
            expanded = showStateExpanded,
            onExpandedChange = { showStateExpanded = !showStateExpanded }
        ) {
            OutlinedTextField(
                value = viewModel.obState,
                onValueChange = {},
                readOnly = true,
                placeholder = { Text("Select State") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showStateExpanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor().testTag("ob_state_input"),
                colors = onboardingTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = showStateExpanded,
                onDismissRequest = { showStateExpanded = false }
            ) {
                nigerianStates.forEach { stateName ->
                    DropdownMenuItem(
                        text = { Text(stateName) },
                        onClick = {
                            viewModel.obState = stateName
                            showStateExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Country
        OutlinedTextField(
            value = viewModel.obCountry,
            onValueChange = { viewModel.obCountry = it },
            label = { Text("Country") },
            placeholder = { Text("Nigeria") },
            modifier = Modifier.fillMaxWidth().testTag("ob_country_input"),
            singleLine = true,
            colors = onboardingTextFieldColors()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Profile Photo Mock upload
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SupportContainer.copy(alpha = 0.3f)),
            border = BorderStroke(1.dp, SoftGrayBorder)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(SuccessFixed),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = Icons.Default.CameraAlt, contentDescription = "Photo", tint = DeepNavy)
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column {
                    Text("Profile Photo", fontWeight = FontWeight.Bold, color = DeepNavy)
                    Text("Click to mockup photo capture", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
                }
            }
        }
    }
}

@Composable
fun StepAgeGroup(viewModel: MainViewModel) {
    StepLayout(
        title = "What is your age group?",
        subtitle = "Some grants, scholarships, and apprentice programs have custom age conditions.",
        icon = Icons.Outlined.BarChart
    ) {
        val options = listOf("Under 18", "18–24", "25–34", "35–44", "45+")
        options.forEach { item ->
            val isSelected = viewModel.obAgeGroup == item
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { viewModel.obAgeGroup = item },
                color = if (isSelected) HighlightBlueVariant else Color.White,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.2.dp, if (isSelected) PrecisionBlue else SoftGrayBorder)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = item,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        color = if (isSelected) PrecisionBlue else DeepNavy,
                        style = MaterialTheme.typography.bodyLarge
                    )
                    RadioButton(
                        selected = isSelected,
                        onClick = { viewModel.obAgeGroup = item },
                        colors = RadioButtonDefaults.colors(selectedColor = PrecisionBlue)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepCurrentStatus(viewModel: MainViewModel) {
    StepLayout(
        title = "What do you currently do?",
        subtitle = "Feel free to check more than one option. It paints your dynamic operational context.",
        icon = Icons.Outlined.AssignmentInd
    ) {
        val statuses = listOf(
            "Student", "Recent Graduate", "Job Seeker", "Employed", "Freelancer", 
            "Business Owner", "Side Hustler", "Apprentice", "Artisan", "Creator", 
            "Farmer", "Trader", "Professional", "Unemployed"
        )
        
        Text("SELECT ALL THAT APPLY", style = MaterialTheme.typography.labelSmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            statuses.forEach { item ->
                val isSelected = viewModel.obSelectedStatuses.contains(item)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) viewModel.obSelectedStatuses.remove(item)
                        else viewModel.obSelectedStatuses.add(item)
                    },
                    label = { Text(item) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = HighlightBlueVariant,
                        selectedLabelColor = PrecisionBlue
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Custom Status Custom input
        OutlinedTextField(
            value = viewModel.obCustomStatus,
            onValueChange = { viewModel.obCustomStatus = it },
            label = { Text("Custom Status (If not listed)") },
            placeholder = { Text("E.g. Retired Public Officer") },
            modifier = Modifier.fillMaxWidth().testTag("ob_custom_status_input"),
            singleLine = true,
            colors = onboardingTextFieldColors()
        )
    }
}

@Composable
fun StepIncomeProfile(viewModel: MainViewModel) {
    StepLayout(
        title = "Let's calibrate your income",
        subtitle = "This defines your starting index, and calculates exact targeted growth pathways.",
        icon = Icons.Outlined.Savings
    ) {
        Text("CURRENT ESTIMATED MONTHLY INCOME", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
        val currents = listOf("No income", "Under ₦50,000", "₦50,000–₦150,000", "₦150,000–₦300,000", "₦300,000–₦500,000", "Above ₦50,000")
        
        var showCurrentExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = showCurrentExpanded,
            onExpandedChange = { showCurrentExpanded = !showCurrentExpanded }
        ) {
            OutlinedTextField(
                value = viewModel.obCurrentIncome,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCurrentExpanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor(),
                colors = onboardingTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = showCurrentExpanded,
                onDismissRequest = { showCurrentExpanded = false }
            ) {
                currents.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            viewModel.obCurrentIncome = option
                            showCurrentExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        Text("TARGET MONTHLY INCOME", style = MaterialTheme.typography.labelSmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
        val targets = listOf("₦150,000–₦300,000", "₦300,000–₦500,000", "₦500,000–₦1,000,000", "Above ₦1,000,000")
        
        var showTargetExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = showTargetExpanded,
            onExpandedChange = { showTargetExpanded = !showTargetExpanded }
        ) {
            OutlinedTextField(
                value = viewModel.obTargetIncome,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showTargetExpanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor(),
                colors = onboardingTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = showTargetExpanded,
                onDismissRequest = { showTargetExpanded = false }
            ) {
                targets.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            viewModel.obTargetIncome = option
                            showTargetExpanded = false
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepInterests(viewModel: MainViewModel) {
    StepLayout(
        title = "What are your core interests?",
        subtitle = "We map fields you like with highest-paying complementary avenues.",
        icon = Icons.Outlined.AutoAwesome
    ) {
        val interests = listOf(
            "Software Development", "Data Analysis", "Cybersecurity", "Product Design", "AI",
            "Sales", "Marketing", "Operations", "Management", "Entrepreneurship",
            "Graphic Design", "Video Editing", "Photography", "Writing", "Animation",
            "Accounting", "Bookkeeping", "Investment Analysis", "Teaching", "Tutoring",
            "Research", "Nursing", "Public Health", "Pharmacy", "Civil Engineering",
            "Mechanical", "Electrical", "Farming", "Agribusiness", "Livestock",
            "Plumbing", "Welding", "Carpentry", "Tailoring", "Journalism", "Content Creation",
            "Social Media"
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            interests.forEach { item ->
                val isSelected = viewModel.obSelectedInterests.contains(item)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) viewModel.obSelectedInterests.remove(item)
                        else viewModel.obSelectedInterests.add(item)
                    },
                    label = { Text(item) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = HighlightBlueVariant,
                        selectedLabelColor = PrecisionBlue
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Custom Interest Input
        OutlinedTextField(
            value = viewModel.obCustomInterest,
            onValueChange = { viewModel.obCustomInterest = it },
            label = { Text("Add Your Own Interest") },
            placeholder = { Text("E.g. Web3 Cryptography") },
            modifier = Modifier.fillMaxWidth().testTag("ob_custom_interest_input"),
            singleLine = true,
            trailingIcon = {
                if (viewModel.obCustomInterest.isNotBlank()) {
                    IconButton(onClick = {
                        if (!viewModel.obSelectedInterests.contains(viewModel.obCustomInterest.trim())) {
                            viewModel.obSelectedInterests.add(viewModel.obCustomInterest.trim())
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add custom")
                    }
                }
            },
            colors = onboardingTextFieldColors()
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepIndustrySelection(viewModel: MainViewModel) {
    StepLayout(
        title = "Which industries interest you?",
        subtitle = "We track demand, micro-jobs, and investment across these spaces.",
        icon = Icons.Outlined.Business
    ) {
        val industries = listOf(
            "Technology", "Finance", "Healthcare", "Education", "Agriculture", 
            "Construction", "Manufacturing", "Oil & Gas", "Telecommunications", 
            "Media", "Government", "Hospitality", "Retail", "Transportation", 
            "E-commerce", "Real Estate", "Entertainment", "Sports", "NGOs", 
            "Renewable Energy", "Beauty & Fashion", "Food & Beverage", "Logistics", 
            "Legal", "Consulting"
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            industries.forEach { item ->
                val isSelected = viewModel.obSelectedIndustries.contains(item)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) viewModel.obSelectedIndustries.remove(item)
                        else viewModel.obSelectedIndustries.add(item)
                    },
                    label = { Text(item) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = HighlightBlueVariant,
                        selectedLabelColor = PrecisionBlue
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Custom Industry Input
        OutlinedTextField(
            value = viewModel.obCustomIndustry,
            onValueChange = { viewModel.obCustomIndustry = it },
            label = { Text("Add Your Own Industry") },
            placeholder = { Text("E.g. Space Tech") },
            modifier = Modifier.fillMaxWidth().testTag("ob_custom_industry_input"),
            singleLine = true,
            trailingIcon = {
                if (viewModel.obCustomIndustry.isNotBlank()) {
                    IconButton(onClick = {
                        if (!viewModel.obSelectedIndustries.contains(viewModel.obCustomIndustry.trim())) {
                            viewModel.obSelectedIndustries.add(viewModel.obCustomIndustry.trim())
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add custom")
                    }
                }
            },
            colors = onboardingTextFieldColors()
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepJobRoleSelection(viewModel: MainViewModel) {
    StepLayout(
        title = "What target job roles do you want?",
        subtitle = "Choose from preset categories. We index salary standards across these exact terms.",
        icon = Icons.Outlined.WorkOutline
    ) {
        val presetRoles = mapOf(
            "Technology" to listOf("Software Engineer", "Frontend Developer", "Backend Developer", "Mobile Developer", "Product Manager", "Data Analyst"),
            "Business" to listOf("Sales Executive", "Marketing Manager", "Business Development Officer"),
            "Healthcare" to listOf("Nurse", "Pharmacist", "Medical Laboratory Scientist"),
            "Creative" to listOf("Graphic Designer", "UI Designer", "Content Writer", "Video Editor"),
            "Construction" to listOf("Architect", "Quantity Surveyor"),
            "Agriculture" to listOf("Farm Manager", "Agribusiness Officer")
        )

        presetRoles.forEach { (cat, roles) ->
            Text(text = cat, style = MaterialTheme.typography.titleSmall, color = PrecisionBlue, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                roles.forEach { role ->
                    val isSelected = viewModel.obSelectedJobRoles.contains(role)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (isSelected) viewModel.obSelectedJobRoles.remove(role)
                            else viewModel.obSelectedJobRoles.add(role)
                        },
                        label = { Text(role) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HighlightBlueVariant,
                            selectedLabelColor = PrecisionBlue
                        )
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Custom Job Role Input
        OutlinedTextField(
            value = viewModel.obCustomJobRole,
            onValueChange = { viewModel.obCustomJobRole = it },
            label = { Text("Add Your Own Job Role") },
            placeholder = { Text("E.g. Logistics Director") },
            modifier = Modifier.fillMaxWidth().testTag("ob_custom_role_input"),
            singleLine = true,
            trailingIcon = {
                if (viewModel.obCustomJobRole.isNotBlank()) {
                    IconButton(onClick = {
                        if (!viewModel.obSelectedJobRoles.contains(viewModel.obCustomJobRole.trim())) {
                            viewModel.obSelectedJobRoles.add(viewModel.obCustomJobRole.trim())
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add custom")
                    }
                }
            },
            colors = onboardingTextFieldColors()
        )
    }
}

@Composable
fun StepBusinessProfile(viewModel: MainViewModel) {
    StepLayout(
        title = "Complete your Business Profile",
        subtitle = "Since you run a business, we formulate specialized scale insights, funding resources, and CRM structures.",
        icon = Icons.Outlined.Storefront
    ) {
        // Business Name
        OutlinedTextField(
            value = viewModel.obBusinessName,
            onValueChange = { viewModel.obBusinessName = it },
            label = { Text("Business Name") },
            placeholder = { Text("E.g. Ojo Farms Enterprise") },
            modifier = Modifier.fillMaxWidth().testTag("ob_biz_name_input"),
            singleLine = true,
            colors = onboardingTextFieldColors()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Business Type
        OutlinedTextField(
            value = viewModel.obBusinessType,
            onValueChange = { viewModel.obBusinessType = it },
            label = { Text("Business Type") },
            placeholder = { Text("E.g. Agro-processing Retail") },
            modifier = Modifier.fillMaxWidth().testTag("ob_biz_type_input"),
            singleLine = true,
            colors = onboardingTextFieldColors()
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Number of Employees selector
        Text("NUMBER OF EMPLOYEES", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
        val empOptions = listOf("Solo / 1", "2–5 employees", "6–20 employees", "21–50 employees", "50+ employees")
        var empExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = empExpanded,
            onExpandedChange = { empExpanded = !empExpanded }
        ) {
            OutlinedTextField(
                value = viewModel.obBusinessEmployees.ifEmpty { "Solo / 1" },
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = empExpanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor(),
                colors = onboardingTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = empExpanded,
                onDismissRequest = { empExpanded = false }
            ) {
                empOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            viewModel.obBusinessEmployees = option
                            empExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Revenue Range
        Text("ESTIMATED MONTHLY REVENUE", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
        val revOptions = listOf("Under ₦100,000", "₦100,000–₦500,000", "₦500,000–₦2,000,000", "Above ₦2,000,000")
        var revExpanded by remember { mutableStateOf(false) }
        ExposedDropdownMenuBox(
            expanded = revExpanded,
            onExpandedChange = { revExpanded = !revExpanded }
        ) {
            OutlinedTextField(
                value = viewModel.obBusinessRevenue.ifEmpty { "Under ₦100,000" },
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = revExpanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor(),
                colors = onboardingTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = revExpanded,
                onDismissRequest = { revExpanded = false }
            ) {
                revOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            viewModel.obBusinessRevenue = option
                            revExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Business Challenges
        var challengeExpanded by remember { mutableStateOf(false) }
        val challenges = listOf("Finding Customers", "Funding", "Marketing", "Operations", "Staff", "Technology", "Logistics", "Other")
        
        Text("BIGGEST BUSINESS CHALLENGE", style = MaterialTheme.typography.labelSmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
        ExposedDropdownMenuBox(
            expanded = challengeExpanded,
            onExpandedChange = { challengeExpanded = !challengeExpanded }
        ) {
            OutlinedTextField(
                value = viewModel.obBusinessChallenge,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = challengeExpanded) },
                modifier = Modifier.fillMaxWidth().menuAnchor(),
                colors = onboardingTextFieldColors()
            )
            ExposedDropdownMenu(
                expanded = challengeExpanded,
                onDismissRequest = { challengeExpanded = false }
            ) {
                challenges.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            viewModel.obBusinessChallenge = option
                            challengeExpanded = false
                        }
                    )
                }
            }
        }

        if (viewModel.obBusinessChallenge == "Other") {
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = viewModel.obBusinessCustomChallenge,
                onValueChange = { viewModel.obBusinessCustomChallenge = it },
                label = { Text("Specify Custom Challenge") },
                placeholder = { Text("E.g. Electricity supply costs") },
                modifier = Modifier.fillMaxWidth().testTag("ob_custom_biz_challenge"),
                singleLine = true,
                colors = onboardingTextFieldColors()
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepSkillMapping(viewModel: MainViewModel) {
    // Dynamic pre-loading configuration
    val preloadedSkillsMap = mapOf(
        "Software Engineer" to listOf("JavaScript", "Python", "React", "Git", "APIs", "SQL"),
        "Frontend Developer" to listOf("HTML", "CSS", "JavaScript", "React", "TypeScript", "Tailwind"),
        "Backend Developer" to listOf("Python", "Go", "Node.js", "SQL", "Docker", "APIs", "Git"),
        "Mobile Developer" to listOf("Kotlin", "Swift", "Jetpack Compose", "Git", "Flutter", "APIs"),
        "Product Manager" to listOf("Agile", "Roadmapping", "Jira", "User Research", "Analytics"),
        "Data Analyst" to listOf("SQL", "Python", "Excel", "Tableau", "PowerBI", "Statistics"),
        "Graphic Designer" to listOf("Canva", "Photoshop", "Illustrator", "Branding", "Typography"),
        "UI Designer" to listOf("Figma", "Wireframing", "Prototyping", "Branding", "Design Systems"),
        "Content Writer" to listOf("SEO", "Copywriting", "Research", "Editing", "Content Strategy"),
        "Video Editor" to listOf("Premiere Pro", "After Effects", "Color Grading", "Sound Editing"),
        "Architect" to listOf("AutoCAD", "SketchUp", "Revit", "3D Modeling", "Building Codes"),
        "Quantity Surveyor" to listOf("Cost Estimation", "Project Management", "Procurement", "Excel"),
        "Farm Manager" to listOf("Crop Planning", "Irrigation", "Budgets", "Logistics", "Pest Control"),
        "Agribusiness Officer" to listOf("Agribusiness Marketing", "Supply Chain", "Sales", "Cooperative Mgmt"),
        "Agribusiness" to listOf("Crop Management", "Irrigation", "Livestock Care", "Supply Chain"),
        "Technology" to listOf("Software Development", "Data Literacy", "Cloud Platforms", "Problem Solving"),
        "Business Owner" to listOf("Sales", "Marketing", "Accounting", "Customer Service", "Financial Planning")
    )

    // Assemble dynamic list
    val mappedPreloads = remember {
        val list = mutableSetOf<String>()
        val matches = viewModel.obSelectedJobRoles + viewModel.obSelectedStatuses
        matches.forEach { key ->
            preloadedSkillsMap[key]?.let { list.addAll(it) }
        }
        if (list.size < 4) {
            list.addAll(listOf("Sales", "Marketing", "Customer Service", "Writing", "Canva", "Communication"))
        }
        list.toList()
    }

    StepLayout(
        title = "Map Your Core Skills",
        subtitle = "We have compiled targeted high-demand skills matched with your selected roles. Pick those you currently possess and those you would like to master.",
        icon = Icons.Outlined.Psychology
    ) {
        Text("SKILLS YOU HAVE", style = MaterialTheme.typography.labelSmall, color = PrecisionBlue, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        FlowRow(
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            mappedPreloads.forEach { skill ->
                val isSelected = viewModel.obSkillsHave.contains(skill)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) viewModel.obSkillsHave.remove(skill)
                        else {
                            viewModel.obSkillsHave.add(skill)
                            viewModel.obSkillsWantToLearn.remove(skill)
                        }
                    },
                    label = { Text(skill) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = SuccessLight,
                        selectedLabelColor = SuccessGreen
                    )
                )
            }
        }

        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(SoftGrayBorder))
        Spacer(modifier = Modifier.height(12.dp))

        Text("SKILLS YOU WANT TO LEARN", style = MaterialTheme.typography.labelSmall, color = NeutralGray, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            mappedPreloads.forEach { skill ->
                if (!viewModel.obSkillsHave.contains(skill)) {
                    val isSelected = viewModel.obSkillsWantToLearn.contains(skill)
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            if (isSelected) viewModel.obSkillsWantToLearn.remove(skill)
                            else viewModel.obSkillsWantToLearn.add(skill)
                        },
                        label = { Text(skill) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HighlightBlueVariant,
                            selectedLabelColor = PrecisionBlue
                        )
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Custom Skill Input
        OutlinedTextField(
            value = viewModel.obCustomSkill,
            onValueChange = { viewModel.obCustomSkill = it },
            label = { Text("Add Custom Skill") },
            placeholder = { Text("E.g. Rust, Copywriting") },
            modifier = Modifier.fillMaxWidth().testTag("ob_custom_skill_input"),
            singleLine = true,
            trailingIcon = {
                if (viewModel.obCustomSkill.isNotBlank()) {
                    IconButton(onClick = {
                        if (!viewModel.obSkillsHave.contains(viewModel.obCustomSkill.trim())) {
                            viewModel.obSkillsHave.add(viewModel.obCustomSkill.trim())
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add skill")
                    }
                }
            },
            colors = onboardingTextFieldColors()
        )
    }
}

@Composable
fun StepExperienceLevel(viewModel: MainViewModel) {
    StepLayout(
        title = "Assess Your Experience Levels",
        subtitle = "Tap to rate your capability on each selected skill. This dictates what learning modules or high-index job matches you qualify for.",
        icon = Icons.Outlined.TrendingUp
    ) {
        val list = viewModel.obSkillsHave.toList()

        if (list.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(imageVector = Icons.Outlined.School, contentDescription = null, modifier = Modifier.size(48.dp), tint = NeutralGray)
                Spacer(modifier = Modifier.height(12.dp))
                Text("No skills selected in the previous step.", fontWeight = FontWeight.Bold, color = NeutralGray)
                Text("Go back or enter custom skills to rate experience.", style = MaterialTheme.typography.bodySmall, color = NeutralGray)
            }
        } else {
            list.forEach { skill ->
                val currentRating = viewModel.obSkillLevels[skill] ?: "Beginner"
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, SoftGrayBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(text = skill, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = DeepNavy)
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        // Rating Pill Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            listOf("Beginner", "Intermediate", "Advanced", "Expert").forEach { rating ->
                                val isSelected = currentRating == rating
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(if (isSelected) DeepNavy else SupportContainer.copy(alpha = 0.5f))
                                        .clickable { viewModel.obSkillLevels[skill] = rating }
                                        .padding(vertical = 8.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = rating,
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isSelected) Color.White else NeutralGray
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepOpportunityInterests(viewModel: MainViewModel) {
    StepLayout(
        title = "What opportunities do you want?",
        subtitle = "Select multiple items. Our Intelligence operational sync scans global databases to serve matching feeds.",
        icon = Icons.Outlined.CheckCircle
    ) {
        val entries = listOf(
            "Jobs", "Remote Jobs", "Internships", "Freelance Gigs", "Scholarships", 
            "Grants", "Competitions", "Business Funding", "Training Programs", 
            "Apprenticeships", "Volunteer Programs", "Accelerators", "Incubators", 
            "Business Partnerships", "Government Programs", "Tenders", "Contracts"
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            entries.forEach { item ->
                val isSelected = viewModel.obOppInterests.contains(item)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) viewModel.obOppInterests.remove(item)
                        else viewModel.obOppInterests.add(item)
                    },
                    label = { Text(item) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = HighlightBlueVariant,
                        selectedLabelColor = PrecisionBlue
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Custom Opportunity Type Input
        OutlinedTextField(
            value = viewModel.obCustomOppInterest,
            onValueChange = { viewModel.obCustomOppInterest = it },
            label = { Text("Add Custom Opportunity") },
            placeholder = { Text("E.g. Creative Residency") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {
                if (viewModel.obCustomOppInterest.isNotBlank()) {
                    IconButton(onClick = {
                        if (!viewModel.obOppInterests.contains(viewModel.obCustomOppInterest.trim())) {
                            viewModel.obOppInterests.add(viewModel.obCustomOppInterest.trim())
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add custom")
                    }
                }
            },
            colors = onboardingTextFieldColors()
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun StepConstraintDiscovery(viewModel: MainViewModel) {
    StepLayout(
        title = "What is stopping you from earning more?",
        subtitle = "This helps the AI Coach suggest specific micro-optimizations (like VPN configs, solar setups, or internet packages).",
        icon = Icons.Outlined.SentimentVeryDissatisfied
    ) {
        val constraints = listOf(
            "Lack of Skills", "Lack of Opportunities", "Lack of Experience", "Lack of Funding", 
            "Poor Internet", "Power Problems", "Lack of Customers", "Lack of Equipment", 
            "Lack of Mentorship", "Time Constraints"
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            constraints.forEach { item ->
                val isSelected = viewModel.obConstraints.contains(item)
                FilterChip(
                    selected = isSelected,
                    onClick = {
                        if (isSelected) viewModel.obConstraints.remove(item)
                        else viewModel.obConstraints.add(item)
                    },
                    label = { Text(item) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = ErrorRed.copy(alpha = 0.08f),
                        selectedLabelColor = ErrorRed
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Custom Constraint Input
        OutlinedTextField(
            value = viewModel.obCustomConstraint,
            onValueChange = { viewModel.obCustomConstraint = it },
            label = { Text("Specify Custom Challenge / Factor") },
            placeholder = { Text("E.g. Local transport congestion") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            trailingIcon = {
                if (viewModel.obCustomConstraint.isNotBlank()) {
                    IconButton(onClick = {
                        if (!viewModel.obConstraints.contains(viewModel.obCustomConstraint.trim())) {
                            viewModel.obConstraints.add(viewModel.obCustomConstraint.trim())
                        }
                    }) {
                        Icon(imageVector = Icons.Default.Add, contentDescription = "Add custom")
                    }
                }
            },
            colors = onboardingTextFieldColors()
        )
    }
}

@Composable
fun StepAIReadiness(viewModel: MainViewModel) {
    StepLayout(
        title = "Would you like an AI Assistant?",
        subtitle = "Our local-first assistant scans matches, generates custom pitches, and drafts portfolios directly on your phone.",
        icon = Icons.Outlined.AutoAwesome
    ) {
        val options = listOf(
            "Yes" to "Absolutely! Suggest micro-gigs and optimize my CV automatically.",
            "Maybe" to "I'd like to browse options first manually.",
            "No" to "No assistant features required at this time."
        )

        options.forEach { (choice, label) ->
            val isSelected = viewModel.obAiReadiness == choice
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable { viewModel.obAiReadiness = choice },
                color = if (isSelected) HighlightBlueVariant else Color.White,
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.2.dp, if (isSelected) PrecisionBlue else SoftGrayBorder)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = isSelected,
                        onClick = { viewModel.obAiReadiness = choice },
                        colors = RadioButtonDefaults.colors(selectedColor = PrecisionBlue)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = choice, fontWeight = FontWeight.Bold, color = if (isSelected) PrecisionBlue else DeepNavy, style = MaterialTheme.typography.bodyLarge)
                        Text(text = label, style = MaterialTheme.typography.bodyMedium, color = NeutralGray)
                    }
                }
            }
        }
    }
}

// Reusable structural helper for uniform onboarding step design
@Composable
fun StepLayout(
    title: String,
    subtitle: String,
    icon: ImageVector,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftGrayBorder)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(HighlightBlueVariant),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(imageVector = icon, contentDescription = null, tint = PrecisionBlue, modifier = Modifier.size(20.dp))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.ExtraBold,
                    color = DeepNavy
                )
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = NeutralGray,
                modifier = Modifier.padding(top = 10.dp, bottom = 20.dp),
                lineHeight = 20.sp
            )
            Divider(color = SoftGrayBorder, modifier = Modifier.padding(bottom = 16.dp))
            content()
        }
    }
}

// Backward-compatible screens to ensure perfect compilation safety

@Composable
fun SelectPersona(viewModel: MainViewModel) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Redirecting Persona Wizard...", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { viewModel.navigate(Screen.OnboardingIntro) }) {
                Text("Go to Income Engine")
            }
        }
    }
}

@Composable
fun ImportData(viewModel: MainViewModel) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Import Data Module", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { viewModel.navigate(Screen.DashboardHome) }) {
                Text("Sign in & Build Dashboard")
            }
        }
    }
}

@Composable
fun IncomeGoal(viewModel: MainViewModel) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("Income Goal Profile", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))
            Button(onClick = { viewModel.navigate(Screen.DashboardHome) }) {
                Text("Sign in & Build Dashboard")
            }
        }
    }
}
