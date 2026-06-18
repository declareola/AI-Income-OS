package com.example.data

import com.example.data.OpportunityEntity

enum class TrustLevel {
    HIGH, MEDIUM, SUSPICIOUS, FLAG_REQUIRED
}

data class VerificationResult(
    val trustLevel: TrustLevel,
    val reason: String,
    val scoreImpact: Int
)

object OpportunityVerificationHelper {
    
    fun verifyOpportunity(opp: OpportunityEntity): VerificationResult {
        val titleLower = opp.title.lowercase()
        val descLower = opp.description.lowercase()
        
        // Scam/Suspicious Keywords
        val scamKeywords = listOf(
            "pay upfront", "payment required", "registration fee", "wire money", 
            "transfer cash", "deposit needed", "private wallet", "send crypto", 
            "guaranteed double"
        )
        
        // Check for scam words
        for (keyword in scamKeywords) {
            if (descLower.contains(keyword) || titleLower.contains(keyword)) {
                return VerificationResult(
                    trustLevel = TrustLevel.FLAG_REQUIRED,
                    reason = "Threat Detected: Request for upfront cash payment or private cryptographic transactions.",
                    scoreImpact = -40
                )
            }
        }
        
        // Suspicious financial claims
        if (descLower.contains("get rich quick") || titleLower.contains("make millions fast") || descLower.contains("guaranteed risk-free")) {
            return VerificationResult(
                trustLevel = TrustLevel.SUSPICIOUS,
                reason = "High Risk: Dynamic scanning detected extreme, unrealistic commercial scaling claims.",
                scoreImpact = -25
            )
        }

        // Check if item was flagged explicitly in database/repository
        if (opp.isFlagged) {
            return VerificationResult(
                trustLevel = TrustLevel.FLAG_REQUIRED,
                reason = opp.flagReason.ifEmpty { "Threat compliance flag applied by system moderators." },
                scoreImpact = -15
            )
        }
        
        // Quality indicators
        if (opp.matchScore >= 90) {
            return VerificationResult(
                trustLevel = TrustLevel.HIGH,
                reason = "Secured & Aligned: Optimal matched vector with your localized operational intelligence.",
                scoreImpact = 10
            )
        }
        
        return VerificationResult(
            trustLevel = TrustLevel.HIGH,
            reason = "Verified: Stable, non-threat localized placement option.",
            scoreImpact = 0
        )
    }
}
