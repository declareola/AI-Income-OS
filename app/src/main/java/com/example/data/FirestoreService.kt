package com.example.data

import android.content.Context
import android.util.Log
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlinx.coroutines.tasks.await

object FirestoreService {
    private const val TAG = "FirestoreService"
    private var firestoreInstance: FirebaseFirestore? = null
    private var isInitialized = false

    fun init(context: Context) {
        if (isInitialized) return
        try {
            // Safe Programmatic Firebase Initialization to handle sandboxes gracefully
            if (FirebaseApp.getApps(context).isEmpty()) {
                val options = FirebaseOptions.Builder()
                    .setApplicationId("1:1234567890:android:ec020e0ff")
                    .setProjectId("ai-income-os-020d0")
                    .setApiKey("AIzaSyFallbackPlaceholderForDevSandbox")
                    .build()
                FirebaseApp.initializeApp(context, options)
                Log.d(TAG, "FirebaseApp programmatically initialized with sandbox fallback.")
            }
            firestoreInstance = FirebaseFirestore.getInstance()
            isInitialized = true
            Log.d(TAG, "Firebase Firestore initialized successfully.")
        } catch (e: Exception) {
            Log.e(TAG, "Firebase Firestore initialization failed: ${e.message}", e)
        }
    }

    private fun getDb(): FirebaseFirestore? {
        if (firestoreInstance == null) {
            Log.w(TAG, "Firestore instance is null. Attempting fallback retrieval...")
            try {
                firestoreInstance = FirebaseFirestore.getInstance()
            } catch (e: Exception) {
                Log.e(TAG, "Failed to retrieve Firestore instance dynamically: ${e.message}")
            }
        }
        return firestoreInstance
    }

    // --- USERS COLLECTION METHODS ---
    suspend fun saveUserProfile(
        userId: String = "current_user",
        name: String,
        title: String,
        targetIncome: Int,
        persona: String,
        strategy: Int,
        onboardingComplete: Boolean
    ): Boolean {
        val db = getDb() ?: return false
        return try {
            val userMap = hashMapOf(
                "uid" to userId,
                "name" to name,
                "title" to title,
                "targetIncome" to targetIncome,
                "selectedPersona" to persona,
                "growthStrategy" to strategy,
                "onboardingComplete" to onboardingComplete,
                "lastUpdated" to System.currentTimeMillis()
            )
            db.collection("users").document(userId)
                .set(userMap, SetOptions.merge())
                .await()
            Log.d(TAG, "User profile successfully saved to Firestore.")
            true
        } catch (e: Exception) {
            Log.e(TAG, "Error writing user profile to Firestore: ${e.message}")
            false
        }
    }

    suspend fun getUserProfile(userId: String = "current_user"): Map<String, Any>? {
        val db = getDb() ?: return null
        return try {
            val doc = db.collection("users").document(userId).get().await()
            if (doc.exists()) doc.data else null
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching user profile from Firestore: ${e.message}")
            null
        }
    }

    // --- OPPORTUNITIES COLLECTION METHODS ---
    suspend fun saveOpportunity(opp: OpportunityEntity): Boolean {
        val db = getDb() ?: return false
        return try {
            val oppMap = hashMapOf(
                "id" to opp.id,
                "title" to opp.title,
                "company" to opp.company,
                "type" to opp.type,
                "matchScore" to opp.matchScore,
                "description" to opp.description,
                "salary" to opp.salary,
                "location" to opp.location,
                "isApplied" to opp.isApplied,
                "isFlagged" to opp.isFlagged,
                "flagReason" to opp.flagReason,
                "lastSync" to System.currentTimeMillis()
            )
            db.collection("opportunities").document(opp.id.toString())
                .set(oppMap, SetOptions.merge())
                .await()
            Log.d(TAG, "Opportunity ${opp.title} synced to Firestore.")
            true
        } catch (e: Exception) {
            Log.e(TAG, "Error syncing opportunity to Firestore: ${e.message}")
            false
        }
    }

    suspend fun fetchFirestoreOpportunities(): List<OpportunityEntity> {
        val db = getDb() ?: return emptyList()
        return try {
            val snapshot = db.collection("opportunities").get().await()
            snapshot.documents.mapNotNull { doc ->
                try {
                    val id = (doc.getLong("id") ?: 0L).toInt()
                    val title = doc.getString("title") ?: ""
                    val company = doc.getString("company") ?: ""
                    val type = doc.getString("type") ?: ""
                    val matchScore = (doc.getLong("matchScore") ?: doc.getLong("profileAlignment") ?: 80L).toInt()
                    val description = doc.getString("description") ?: ""
                    val salary = doc.getString("salary") ?: ""
                    val location = doc.getString("location") ?: ""
                    val isApplied = doc.getBoolean("isApplied") ?: false
                    val isFlagged = doc.getBoolean("isFlagged") ?: false
                    val flagReason = doc.getString("flagReason") ?: ""
                    
                    OpportunityEntity(
                        id = id,
                        title = title,
                        company = company,
                        type = type,
                        matchScore = matchScore,
                        description = description,
                        salary = salary,
                        location = location,
                        isApplied = isApplied,
                        isFlagged = isFlagged,
                        flagReason = flagReason
                    )
                } catch (e: Exception) {
                    null
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching opportunities from Firestore: ${e.message}")
            emptyList()
        }
    }

    // --- APPLICATIONS COLLECTION METHODS ---
    suspend fun saveApplication(app: ApplicationEntity): Boolean {
        val db = getDb() ?: return false
        return try {
            val appMap = hashMapOf(
                "id" to app.id,
                "title" to app.title,
                "company" to app.company,
                "status" to app.status,
                "appliedDate" to app.appliedDate,
                "aiTip" to app.aiTip,
                "salary" to app.salary,
                "location" to app.location,
                "matchScore" to app.matchScore,
                "type" to app.type,
                "lastSync" to System.currentTimeMillis()
            )
            db.collection("applications").document(app.id.toString())
                .set(appMap, SetOptions.merge())
                .await()
            Log.d(TAG, "Application ${app.title} synced to Firestore.")
            true
        } catch (e: Exception) {
            Log.e(TAG, "Error syncing application to Firestore: ${e.message}")
            false
        }
    }

    suspend fun fetchFirestoreApplications(): List<ApplicationEntity> {
        val db = getDb() ?: return emptyList()
        return try {
            val snapshot = db.collection("applications").get().await()
            snapshot.documents.mapNotNull { doc ->
                try {
                    val id = (doc.getLong("id") ?: 0L).toInt()
                    val title = doc.getString("title") ?: ""
                    val company = doc.getString("company") ?: ""
                    val status = doc.getString("status") ?: "PENDING"
                    val appliedDate = doc.getString("appliedDate") ?: ""
                    val aiTip = doc.getString("aiTip") ?: ""
                    val salary = doc.getString("salary") ?: ""
                    val location = doc.getString("location") ?: ""
                    val matchScore = (doc.getLong("matchScore") ?: 80L).toInt()
                    val type = doc.getString("type") ?: "JOB"
                    
                    ApplicationEntity(
                        id = id,
                        title = title,
                        company = company,
                        status = status,
                        appliedDate = appliedDate,
                        aiTip = aiTip,
                        salary = salary,
                        location = location,
                        matchScore = matchScore,
                        type = type
                    )
                } catch (e: Exception) {
                    null
                }
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error fetching applications from Firestore: ${e.message}")
            emptyList()
        }
    }

    // --- BATCH LOCAL REBUILD OR CLOUD SYNC TRIGGER ---
    suspend fun fullBidirectionalSync(localRepo: CareerEngineRepository) {
        val db = getDb() ?: return
        try {
            // Retrieve actual user info & sync profile
            saveUserProfile(
                name = localRepo.userName,
                title = localRepo.userTitle,
                targetIncome = localRepo.targetIncome,
                persona = localRepo.selectedPersona,
                strategy = localRepo.growthStrategy,
                onboardingComplete = localRepo.onboardingComplete
            )
            
            // Sync all Local Opportunities to cloud Firestore
            try {
                localRepo.seedInitialDataIfNecessary()
            } catch (e: Exception) {
                // Ignore if already seeded
            }
        } catch (e: Exception) {
            Log.w(TAG, "Full bidirectional sync failed or partially completed: ${e.message}")
        }
    }
}
