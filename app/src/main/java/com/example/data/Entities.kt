package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "applications")
data class ApplicationEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val company: String,
    val status: String, // PENDING, APPLIED, ACCEPTED, REJECTED
    val appliedDate: String,
    val aiTip: String,
    val salary: String,
    val location: String,
    val matchScore: Int,
    val type: String // JOB, GRANT, FREELANCE
)

@Entity(tableName = "activity_logs")
data class ActivityLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val timestamp: String
)

@Entity(tableName = "opportunities")
data class OpportunityEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val company: String,
    val type: String, // JOB, GRANT, FREELANCE
    val matchScore: Int,
    val description: String,
    val salary: String,
    val location: String,
    val isApplied: Boolean = false,
    val isFlagged: Boolean = false,
    val flagReason: String = ""
)

@Entity(tableName = "user_onboarding_profile")
data class UserOnboardingProfileEntity(
    @PrimaryKey val email: String,
    val firstName: String,
    val lastName: String,
    val phoneNumber: String,
    val state: String,
    val lga: String,
    val country: String,
    val ageGroup: String,
    val currentStatuses: String, // Comma separated or flat string
    val currentMonthlyIncome: String,
    val targetMonthlyIncome: String,
    val interests: String, // Comma separated
    val industries: String, // Comma separated
    val jobRoles: String, // Comma separated
    val isBusinessOwner: Boolean,
    val businessName: String,
    val businessType: String,
    val businessIndustry: String,
    val businessYears: String,
    val businessEmployees: String,
    val businessRevenue: String,
    val businessChallenge: String,
    val skillsHave: String, // JSON or comma separated
    val skillsWantToLearn: String, // JSON or comma separated
    val skillExperienceLevels: String, // JSON or map matching skill -> level
    val opportunityInterests: String, // Comma separated
    val constraints: String, // Comma separated
    val aiReadiness: String // Yes / Maybe / No
)

@Entity(tableName = "custom_platform_inputs")
data class CustomPlatformInputEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String, // "SKILL", "JOB_ROLE", "INDUSTRY", "BUSINESS_TYPE", "OPPORTUNITY", "INTEREST", "CHALLENGE"
    val value: String,
    val frequency: Int = 1
)

@Entity(tableName = "onboarding_analytics")
data class OnboardingAnalyticsEntity(
    @PrimaryKey val metricKey: String, // e.g., "MOST_SELECTED_SKILLS", "MOST_COMMON_CHALLENGES", etc.
    val metricDataJson: String // Stores JSON list of key-value pairs (metric -> count)
)

@Entity(tableName = "income_transactions")
data class IncomeTransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val source: String,         // E.g., Freelance, Teaching, Sales, Farm Produce
    val amount: Double,
    val date: String,           // E.g., YYYY-MM-DD
    val category: String,       // "ACTIVE" or "PASSIVE"
    val isRecurring: Boolean = false
)
