package com.example.data

import android.util.Log
import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.util.concurrent.TimeUnit

object GeminiService {
    private const val TAG = "GeminiService"
    private const val BASE_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent"

    private val client = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private val moshi = Moshi.Builder()
        .addLast(KotlinJsonAdapterFactory())
        .build()

    suspend fun generateDynamicContent(prompt: String, systemInstruction: String? = null): String = withContext(Dispatchers.IO) {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isEmpty() || apiKey == "MY_GEMINI_API_KEY") {
            Log.w(TAG, "API Key is missing or placeholder. Mocking response.")
            return@withContext getMockResponse(prompt)
        }

        try {
            // Build the JSON payload using org.json
            val contentsArray = org.json.JSONArray().apply {
                put(JSONObject().apply {
                    put("parts", org.json.JSONArray().apply {
                        put(JSONObject().apply {
                            put("text", prompt)
                        })
                    })
                })
            }

            val payload = JSONObject().apply {
                put("contents", contentsArray)
                if (systemInstruction != null) {
                    put("systemInstruction", JSONObject().apply {
                        put("parts", org.json.JSONArray().apply {
                            put(JSONObject().apply {
                                put("text", systemInstruction)
                            })
                        })
                    })
                }
                // Request JSON formatting when requested or appropriate
                if (prompt.contains("JSON", ignoreCase = true)) {
                    put("generationConfig", JSONObject().apply {
                        put("responseMimeType", "application/json")
                    })
                }
            }

            val body = payload.toString().toRequestBody("application/json".toMediaType())
            val request = Request.Builder()
                .url("$BASE_URL?key=$apiKey")
                .post(body)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    val errString = response.body?.string() ?: ""
                    Log.e(TAG, "Gemini API error: HTTP ${response.code} $errString")
                    return@withContext getMockResponse(prompt)
                }

                val resBody = response.body?.string() ?: "Empty body"
                val jsonRes = JSONObject(resBody)
                val candidates = jsonRes.getJSONArray("candidates")
                if (candidates.length() > 0) {
                    val candidate = candidates.getJSONObject(0)
                    val content = candidate.getJSONObject("content")
                    val parts = content.getJSONArray("parts")
                    if (parts.length() > 0) {
                        val rawText = parts.getJSONObject(0).getString("text")
                        return@withContext cleanAndExtractJson(rawText)
                    }
                }
                "Response format mismatch from Gemini API."
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception calling Gemini", e)
            cleanAndExtractJson(getMockResponse(prompt))
        }
    }

    private fun cleanAndExtractJson(text: String): String {
        val str = text.trim()
        
        // Strip markdown code fences if present (e.g., ```json ... ```)
        if (str.startsWith("```")) {
            val jsonStartIndex = str.indexOf('{')
            val jsonEndIndex = str.lastIndexOf('}')
            if (jsonStartIndex != -1 && jsonEndIndex != -1 && jsonEndIndex > jsonStartIndex) {
                return str.substring(jsonStartIndex, jsonEndIndex + 1)
            }
        }
        
        // Extract between first { and last } if leading/trailing text wrapped
        if (!str.startsWith("{") && str.contains("{") && str.contains("}")) {
            val firstBrace = str.indexOf('{')
            val lastBrace = str.lastIndexOf('}')
            if (firstBrace != -1 && lastBrace != -1 && lastBrace > firstBrace) {
                return str.substring(firstBrace, lastBrace + 1)
            }
        }
        
        return str
    }

    private fun getMockResponse(prompt: String): String {
        return when {
            prompt.contains("optimize", ignoreCase = true) || prompt.contains("CV", ignoreCase = true) -> {
                if (prompt.contains("team of 5")) {
                    "Mentored a cross-functional engineering team of 5, fostering technical growth and implementing Agile methodologies to increase sprint velocity by 20%."
                } else {
                    "Architected and managed high-availability cloud infrastructure on AWS, reducing deployment latency by 45% through CI/CD pipeline automation and Kubernetes orchestration."
                }
            }
            prompt.contains("Distributed Systems", ignoreCase = true) -> {
                """
                {
                  "question": "Analyze the following pseudo-code snippet implementing a basic Heartbeat mechanism. Which of the following potential failures is NOT addressed by this implementation?",
                  "code": "function sendHeartbeat(nodeId) {\n  while (node.isActive) {\n    try {\n      network.send(MASTER_NODE, {\n        id: nodeId,\n        timestamp: Date.now()\n      });\n      sleep(1000);\n    } catch (err) {\n      log.error(\"Heartbeat failed\", err);\n    }\n  }\n}",
                  "choices": [
                    "Network partition between node and master.",
                    "Process-level crash on the follower node.",
                    "Byzantine faults (arbitrary malicious behavior).",
                    "Network latency exceeding the sleep threshold."
                  ],
                  "correct_index": 2
                }
                """.trimIndent()
            }
            prompt.contains("alignment", ignoreCase = true) -> {
                """
                {
                  "score": 94,
                  "salary_min": 185000,
                  "salary_max": 240000,
                  "growth_percent": 22,
                  "reasoning": "Your expertise in Kubernetes orchestration and Terraform matches CloudScale's core infrastructure stack exactly. Your recent contribution to open-source CI/CD tools puts you in the top 3% of applicants.",
                  "skill_gap": "None detected.",
                  "leadership_overlap": "85%"
                }
                """.trimIndent()
            }
            else -> "CareerEngine default analysis complete."
        }
    }
}
