package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface CareerEngineDao {
    @Query("SELECT * FROM applications ORDER BY id DESC")
    fun getAllApplications(): Flow<List<ApplicationEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApplication(app: ApplicationEntity): Long

    @Update
    suspend fun updateApplication(app: ApplicationEntity)

    @Query("DELETE FROM applications WHERE id = :id")
    suspend fun deleteApplicationById(id: Int)

    @Query("SELECT * FROM activity_logs ORDER BY id DESC")
    fun getAllActivityLogs(): Flow<List<ActivityLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActivityLog(log: ActivityLogEntity): Long

    @Query("SELECT * FROM opportunities ORDER BY id DESC")
    fun getAllOpportunities(): Flow<List<OpportunityEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOpportunity(opp: OpportunityEntity): Long

    @Update
    suspend fun updateOpportunity(opp: OpportunityEntity)
    
    @Query("DELETE FROM opportunities WHERE id = :id")
    suspend fun deleteOpportunityById(id: Int)

    // Onboarding User Profiles
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOnboardingProfile(profile: UserOnboardingProfileEntity)

    @Query("SELECT * FROM user_onboarding_profile WHERE email = :email LIMIT 1")
    suspend fun getOnboardingProfile(email: String): UserOnboardingProfileEntity?

    @Query("SELECT * FROM user_onboarding_profile")
    suspend fun getAllOnboardingProfiles(): List<UserOnboardingProfileEntity>

    // Custom Platform Level Inputs (Intelligence Growth)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomInput(input: CustomPlatformInputEntity): Long

    @Query("SELECT * FROM custom_platform_inputs WHERE category = :category ORDER BY frequency DESC, value ASC")
    suspend fun getCustomInputsByCategory(category: String): List<CustomPlatformInputEntity>

    @Query("SELECT * FROM custom_platform_inputs ORDER BY frequency DESC")
    suspend fun getAllCustomInputs(): List<CustomPlatformInputEntity>

    @Query("SELECT * FROM custom_platform_inputs WHERE category = :category AND value = :value LIMIT 1")
    suspend fun getCustomInputByValue(category: String, value: String): CustomPlatformInputEntity?

    // Onboarding Analytics
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOnboardingAnalytics(analytics: OnboardingAnalyticsEntity)

    @Query("SELECT * FROM onboarding_analytics WHERE metricKey = :key LIMIT 1")
    suspend fun getOnboardingAnalytics(key: String): OnboardingAnalyticsEntity?

    // Income Tracking Engine
    @Query("SELECT * FROM income_transactions ORDER BY id DESC")
    fun getAllIncomeTransactions(): Flow<List<IncomeTransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIncomeTransaction(tx: IncomeTransactionEntity): Long

    @Query("DELETE FROM income_transactions WHERE id = :id")
    suspend fun deleteIncomeTransactionById(id: Int)
}
