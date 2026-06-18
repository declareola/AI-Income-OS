package com.example.data

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class CareerEngineRepository(private val context: Context) {
    private val db = AppDatabase.getDatabase(context)
    private val dao = db.dao()
    private val prefs: SharedPreferences = context.getSharedPreferences("career_engine_prefs", Context.MODE_PRIVATE)

    // Flow listings from database
    val applications: Flow<List<ApplicationEntity>> = dao.getAllApplications()
    val activityLogs: Flow<List<ActivityLogEntity>> = dao.getAllActivityLogs()
    val opportunities: Flow<List<OpportunityEntity>> = dao.getAllOpportunities()
    val incomeTransactions: Flow<List<IncomeTransactionEntity>> = dao.getAllIncomeTransactions()

    // Onboarding and Profile Preferences
    var isLoggedIn: Boolean
        get() = prefs.getBoolean("is_logged_in", false)
        set(value) = prefs.edit().putBoolean("is_logged_in", value).apply()

    var userEmail: String
        get() = prefs.getString("user_email", "") ?: ""
        set(value) = prefs.edit().putString("user_email", value).apply()

    var onboardingComplete: Boolean
        get() = prefs.getBoolean("onboarding_complete", false)
        set(value) = prefs.edit().putBoolean("onboarding_complete", value).apply()

    var onboardingStep: Int
        get() = prefs.getInt("onboarding_step", 1)
        set(value) = prefs.edit().putInt("onboarding_step", value).apply()

    var selectedPersona: String
        get() = prefs.getString("selected_persona", "") ?: ""
        set(value) = prefs.edit().putString("selected_persona", value).apply()

    var targetIncome: Int
        get() = prefs.getInt("target_income", 120000)
        set(value) = prefs.edit().putInt("target_income", value).apply()

    var growthStrategy: Int
        get() = prefs.getInt("growth_strategy", 50)
        set(value) = prefs.edit().putInt("growth_strategy", value).apply()

    var cvName: String
        get() = prefs.getString("cv_name", "") ?: ""
        set(value) = prefs.edit().putString("cv_name", value).apply()

    var userName: String
        get() = prefs.getString("user_name", "Olabode") ?: "Olabode"
        set(value) = prefs.edit().putString("user_name", value).apply()

    var userTitle: String
        get() = prefs.getString("user_title", "Mobile Developer & Freelancer") ?: "Mobile Developer & Freelancer"
        set(value) = prefs.edit().putString("user_title", value).apply()

    // Core database inserts/updates
    suspend fun insertApplication(app: ApplicationEntity) = dao.insertApplication(app)
    suspend fun updateApplication(app: ApplicationEntity) = dao.updateApplication(app)
    suspend fun deleteApplicationById(id: Int) = dao.deleteApplicationById(id)

    suspend fun insertActivityLog(log: ActivityLogEntity) = dao.insertActivityLog(log)
    
    suspend fun insertOpportunity(opp: OpportunityEntity) = dao.insertOpportunity(opp)
    suspend fun updateOpportunity(opp: OpportunityEntity) = dao.updateOpportunity(opp)
    suspend fun deleteOpportunityById(id: Int) = dao.deleteOpportunityById(id)

    suspend fun insertIncomeTransaction(tx: IncomeTransactionEntity) = dao.insertIncomeTransaction(tx)
    suspend fun deleteIncomeTransactionById(id: Int) = dao.deleteIncomeTransactionById(id)

    // Onboarding User Profiles
    suspend fun insertOnboardingProfile(profile: UserOnboardingProfileEntity) = dao.insertOnboardingProfile(profile)
    suspend fun getOnboardingProfile(email: String): UserOnboardingProfileEntity? = dao.getOnboardingProfile(email)
    suspend fun getAllOnboardingProfiles(): List<UserOnboardingProfileEntity> = dao.getAllOnboardingProfiles()

    // Custom Level Submission Inputs (Intelligence Growth)
    suspend fun insertCustomInputOrIncrement(category: String, value: String) {
        val trimmed = value.trim()
        if (trimmed.isEmpty()) return
        val existing = dao.getCustomInputByValue(category, trimmed)
        if (existing != null) {
            dao.insertCustomInput(existing.copy(frequency = existing.frequency + 1))
        } else {
            dao.insertCustomInput(CustomPlatformInputEntity(category = category, value = trimmed, frequency = 1))
        }
    }
    
    suspend fun getCustomInputsByCategory(category: String): List<String> {
        return dao.getCustomInputsByCategory(category).map { it.value }
    }
    
    suspend fun getAllCustomInputs(): List<CustomPlatformInputEntity> = dao.getAllCustomInputs()

    // Onboarding Metrics & Analytics
    suspend fun saveOnboardingAnalytics(key: String, dataJson: String) {
        dao.insertOnboardingAnalytics(OnboardingAnalyticsEntity(metricKey = key, metricDataJson = dataJson))
    }
    
    suspend fun getOnboardingAnalytics(key: String): String? {
        return dao.getOnboardingAnalytics(key)?.metricDataJson
    }

    // Pre-populate data matching the screenshots exactly
    suspend fun seedInitialDataIfNecessary() {
        val hasApps = applications.first().isNotEmpty()
        if (!hasApps) {
            // Applications
            dao.insertApplication(ApplicationEntity(
                title = "Graduate Trainee Program",
                company = "Guaranty Trust Bank (GTBank)",
                status = "PENDING",
                appliedDate = "Jun 12, 2026",
                aiTip = "AI: Follow-up is recommended soon",
                salary = "₦250,000 / month",
                location = "Lagos (Onsite)",
                matchScore = 91,
                type = "JOB"
            ))
            dao.insertApplication(ApplicationEntity(
                title = "Remote Technical Content Writer",
                company = "Deel (International)",
                status = "APPLIED",
                appliedDate = "Jun 14, 2026",
                aiTip = "AI: Application currently being scanned by ATS",
                salary = "$1,500 / month",
                location = "Remote",
                matchScore = 94,
                type = "FREELANCE"
            ))
            dao.insertApplication(ApplicationEntity(
                title = "UI/UX Design Internship",
                company = "Paystack",
                status = "ACCEPTED",
                appliedDate = "Jun 01, 2026",
                aiTip = "AI: Interview prep material ready",
                salary = "₦150,000 / month",
                location = "Lagos (Hybrid)",
                matchScore = 86,
                type = "JOB"
            ))
            dao.insertApplication(ApplicationEntity(
                title = "Agribusiness Growth Grant",
                company = "Tony Elumelu Foundation",
                status = "REJECTED",
                appliedDate = "May 20, 2026",
                aiTip = "Grant cycle closed by provider",
                salary = "₦3,800,000",
                location = "Remote / Nigeria",
                matchScore = 88,
                type = "GRANT"
            ))

            // Recent Activity Log
            dao.insertActivityLog(ActivityLogEntity(
                title = "Offer Received - Paystack Design",
                timestamp = "JUN 01, 14:22 PM"
            ))
            dao.insertActivityLog(ActivityLogEntity(
                title = "AI Resume Scan Complete - GTBank Program",
                timestamp = "JUN 13, 09:15 AM"
            ))
            dao.insertActivityLog(ActivityLogEntity(
                title = "Profile View - Deel (International)",
                timestamp = "JUN 14, 18:40 PM"
            ))

            // Opportunities Feed
            dao.insertOpportunity(OpportunityEntity(
                title = "Graduate Trainee Program",
                company = "Guaranty Trust Bank (GTBank)",
                type = "JOB",
                matchScore = 91,
                description = "Matches 91% of your Graduate qualifications and career interest profile.",
                salary = "₦250,000 / month",
                location = "Lagos (Onsite)"
            ))
            dao.insertOpportunity(OpportunityEntity(
                title = "STEM Undergraduate Scholarship",
                company = "MTN Foundation",
                type = "SCHOLARSHIP",
                matchScore = 95,
                description = "Aligned with your major, academic standing, and technology skills profile.",
                salary = "₦200,000 / yearly",
                location = "Nigeria"
            ))
            dao.insertOpportunity(OpportunityEntity(
                title = "Agribusiness Growth Grant",
                company = "Tony Elumelu Foundation",
                type = "GRANT",
                matchScore = 88,
                description = "Funding seed capital option and mentors for local scale-up business owners.",
                salary = "₦3,800,000",
                location = "Remote / Nigeria"
            ))
            dao.insertOpportunity(OpportunityEntity(
                title = "Remote Technical Content Writer",
                company = "Deel (International)",
                type = "FREELANCE",
                matchScore = 94,
                description = "AI Reasoning: Excellent match with your writing portfolio and freelancing history.",
                salary = "$1,500 / month",
                location = "Remote (Global)"
            ))
            dao.insertOpportunity(OpportunityEntity(
                title = "UI/UX Design Internship",
                company = "Paystack",
                type = "JOB",
                matchScore = 86,
                description = "Entry-level design opportunity. Includes dynamic mentor-matching.",
                salary = "₦150,000 / month",
                location = "Lagos (Hybrid)"
            ))
            dao.insertOpportunity(OpportunityEntity(
                title = "Soap Reselling & Sales Program",
                company = "SupaClean Retail",
                type = "SIDE_HUSTLE",
                matchScore = 82,
                description = "Earn 30% commission per sale. Low starting capital with step-by-step videos.",
                salary = "₦50,000+ commission",
                location = "Flexible / Remote"
            ))
            dao.insertOpportunity(OpportunityEntity(
                title = "Senior Mobile Engineer",
                company = "Moniepoint",
                type = "JOB",
                matchScore = 97,
                description = "High-velocity team building financial services in West Africa. Top tier salary + health package.",
                salary = "₦1,200,000 / month",
                location = "Lagos (Hybrid)"
            ))
            dao.insertOpportunity(OpportunityEntity(
                title = "Micro-Gigs for Graphic Design",
                company = "Fiverr Nigeria Node",
                type = "FREELANCE",
                matchScore = 91,
                description = "Contract value: $100 - $500. Warning: High competition index.",
                salary = "$300 / contract",
                location = "Remote",
                isFlagged = true,
                flagReason = "High competition index detected. Bidding advice applied."
            ))

            // Pre-seed illustrative multi-source supplemental income logs
            dao.insertIncomeTransaction(IncomeTransactionEntity(
                title = "Tech Blog Writing on Polkadot",
                source = "Freelance Writer",
                amount = 85000.0,
                date = "2026-06-10",
                category = "ACTIVE",
                isRecurring = false
            ))
            dao.insertIncomeTransaction(IncomeTransactionEntity(
                title = "E-Commerce Digital Templates",
                source = "Creative Store",
                amount = 45000.0,
                date = "2026-06-13",
                category = "PASSIVE",
                isRecurring = true
            ))
            dao.insertIncomeTransaction(IncomeTransactionEntity(
                title = "Figma Design Consult Service",
                source = "Consulting",
                amount = 150000.0,
                date = "2026-06-16",
                category = "ACTIVE",
                isRecurring = false
            ))
        }
    }
}
