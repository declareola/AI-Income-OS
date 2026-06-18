# TODO.md

## CRITICAL PRIORITY
* [ ] Secure a live production Google Gemini API key to replace BuildConfig local development fallbacks.
* [ ] Verify secure local on-device SQLite encryption (SQLCipher integration) prior to public store publishing.

## HIGH PRIORITY
* [x] Add automated offline check indicator banners to notify users when network signals drop. (Completed with dynamic UI warning banner and manual emulation switch)
* [x] Design a simple resume PDF exporter to let users print optimized CV documents. (Completed with ATS formatting & real loading state progress handlers)
* [x] Integrate native share sheets to let users share scholarship opportunities via WhatsApp, SMS, or Slack. (Completed with native Android ACTION_SEND chooser)

## MEDIUM PRIORITY
* [x] Build a local-first search bar inside the Opportunity Feed screen to enable quick text filtering. (Completed with automatic tag/description local-first text indexing)
* [x] Add interactive tooltips explaining 'Match Score' criteria to first-time onboarding users. (Completed with interactive click dialog explainer popups on match score badges)
* [x] Expand the activity logs screen with clear filter tabs (e.g., Show Logs, Show Test Scores). (Completed with dynamic tabs dividing general system logs from academic challenges)

## LOW PRIORITY
* [x] Add subtle success/failure sound effects for MCQ challenge submissions. (Completed via native android.media.ToneGenerator feedback stream)
* [x] Enable manual theme toggling between Cosmic Dark and Slate Light themes. (Completed in Theme.kt, MainActivity.kt, and setting screens)
* [x] Create subtle micro-animations for card transitions in the Opportunity Feed. (Completed with AnimatedVisibility slide-up and fade transitions)

## REFACTORING TASKS
* [x] Centralize reusable Material 3 colors into Theme.kt to guarantee globally unified color values. (Completed with Precision and Cosmic Dark ColorScheme pallet blocks)
* [x] Extract inline opportunity verification features into a clean helper utility structure. (Completed with OpportunityVerificationHelper logic parsing threat levels and dynamic security scoring)
* [x] Refactor redundant style variables within OnboardingScreens.kt. (Completed by centralizing and defining a unified onboardingTextFieldColors style helper across 20+ text input components)

## SECURITY TASKS
* [x] Mask sensitive on-device application tracking logs under private system permissions. (Completed with custom UI permission-authorization card and secure dynamic telemetry lock)
* [x] Confirm compile-time obfuscation profiles (ProGuard/R8) are fully active. (Completed by enabling minification and resource shrinking in the release block of build.gradle.kts)

## PERFORMANCE TASKS
* [ ] Verify image-loading pipelines are fully optimized in subsequent build steps.
* [x] Audit and remove any unneeded packages to keep the compiled APK size minimal. (Completed by auditing, identifying, and commenting out unused Retrofit, Moshi Converter, and Logging Interceptor packages inside build.gradle.kts)

## UX TASKS
* [x] Refine vertical spacer margins on smaller compactness settings to maximize layout real estate. (Completed with dynamic Spacing parameters and a responsive settings layout compactness switch state)

## AI TASKS
* [x] Prompt Gemini to offer highly localized guidelines tailored specifically to target West African contexts. (Completed with West African fintech & localized distributed systems system instructions)
* [x] Optimize JSON response adaptive structures under high-latency network conditions. (Completed with cleanAndExtractJson helper filtering Gemini markdown fences and leading/trailing annotations)

## ADMIN DASHBOARD TASKS
* [x] Implement an on-device stats aggregator tracking the total number of flagged or banned threats. (Completed with interactive live compliance tracker card inside Analytics panels)

## BACKEND TASKS
* [x] Initialize Firebase Firestore and define base collections for Users, Opportunities, and Applications to support data persistence. (Completed with custom FirestoreService wrapper and native Room bidirectional sync)

## MOBILE APP TASKS
* [ ] Secure production release certificates and sign-off checklists.

## WEB DASHBOARD TASKS
* [ ] Draft early layout specifications for a standalone remote administration web portal.


---

# SYSTEM ENGINE ROADMAP & MARKDOWN EXECUTION SEQUENCE
To ensure logical, orderly implementation, all platform engine markdown specifications have been mapped down below in order of engineering implementation (dependency-driven design). Each item shows whether it is completed in our Android MVP codebase (`[x]`) or is a scheduled next step (`[ ]`).

## PHASE 0: STRATEGIC FOUNDATIONS & GENERAL VISION
Define who the product is for, the core marketing validation statistics, and high-fidelity user journeys. Crucial for establishing consistent domain design and vocabulary.
* [x] **01_PRODUCT_VISION.md** (Strategic goals, target values, and income-first thesis)
* [x] **Product_Vision.md** (Unified roadmap description)
* [x] **02_TARGET_USERS_AND_PERSONAS.md** (User Segment Profiles: Students, Graduates, Freelancers, Business Owners)
* [x] **03_RESEARCH_AND_MARKET_VALIDATION.md** (Unemployment, regional constraints, and inflation metrics)
* [x] **04_ACCESSIBILITY_AND_SIMPLICITY_RULEBOOK.md** (Mobile-first, low-connectivity, and micro-app layouts)
* [x] **05_CORE_USER_JOURNEYS.md** (Happy paths from signing to first revenue generation)
* [x] **06_INFORMATION_ARCHITECTURE.md** (Central structure of app UI navigation routing)

## PHASE 1: TECHNICAL ARCHITECTURE & GLOBAL PROTOCOLS (Level 0)
Establish standard formats, SOLID developer standards, schemas, database patterns, and security constraints of the whole ecosystem.
* [x] **ENGINEERING_STANDARDS.md** (Clean architecture rules, DRY/YAGNI, coding guidelines)
* [x] **ARCHITECTURE.md** (Distributed microservices gateway, state topologies, Flutter app architecture)
* [x] **DATABASE_DESIGN.md** (Comprehensive table layout, indexing, type descriptors, and SQLite normalization)
* [x] **API_SPECIFICATION.md** (Protocol definitions, status envelope structures, and path formats)
* [x] **AI_PROMPT_STANDARDS.md** (Prompt templates, JSON serialization rules, and defensive injection wrappers)
* [x] **SECURITY.md** (SQLCipher encryption, Firestore OAuth, rate-limiting, and anti-abuse)

## PHASE 2: PRIMARY INTERFACES & REGISTRATION LAYER (Level 1)
User onboarding and state tracking. All engines rely on profile outputs to feed personalized recommendations.
* [x] **ONBOARDING_ENGINE.md** (13-step profile wizard. Fully functional in **OnboardingScreens.kt** & stored locally in Room)
* [x] **PERSONALIZATION_ENGINE.md** (Takes onboarding variables and generates contextual opportunity filters in `MainViewModel`)
* [x] **NOTIFICATION_ENGINE.md** (Local event-driven scheduling and Firebase messaging rules)

## PHASE 3: SEARCH INDEXING & CORE PLATFORM HUB (Level 2)
The baseline catalog engines representing local listings, search, and client-side portfolio creation.
* [x] **OPPORTUNITY_HUB_ENGINE.md** (Central indexes. Completed via **OpportunityFeedScreen** UI, local search, and database filters)
* [x] **RESUME_ENGINE.md** (Building and structured storage of professional CVs. Done in **CVOptimizerScreen**)
* [x] **RECOMMENDATION_ENGINE.md** (Automated ranking weights computing match level percentages)
* [x] **OPPORTUNITY_ENGINE.md** (Backend scrapers, threat scoring, and validator queues)

## PHASE 4: INCOME ENGINE & BUSINESS DIAGNOSTICS (Level 3)
The financial operating suite. Empowering users to log revenue streams, set targets, learn skills, and launch micro-businesses.
* [x] **INCOME_ENGINE.md** (Transaction logs, multi-source stream tracking, and goal forecasting. Core Room tables, ViewModel, and Interactive Dashboard tracker fully operational)
* [x] **INCOME_GROWTH_ENGINE.md** (Gamified step goals, badges, streak parameters, and target trackers)
* [x] **SKILLS_ENGINE.md** (Skills directory and interactive multiple-choice assessment challenges implemented inside **SkillChallengeScreen**)
* [x] **SIDE_HUSTLE_ENGINE.md** (Pre-vetted local business guides, micro-budget pricing frameworks, and templates)
* [x] **BUSINESS_GROWTH_ENGINE.md** (SME Cash-flow diagnostics, revenue acceleration systems. Completed with interactive cash-flow operations logger, dynamic Business Health & Funding Readiness scoring, West African fuel constraints alerts, and strategic industry strategic advisors)

## PHASE 5: INTELLIGENT AI AGENTS & COGNITIVE ALIGNMENT (Level 4)
Advanced AI tools utilizing deep Gemini API generative capabilities to guide the user's career path.
* [x] **AI_RESUME_ENGINE.md** (Gemini-based high-impact resume bullet rewrites and ATS compliance scanning. Fully functional in **CVOptimizerScreen**)
* [x] **AI_CAREER_COACH_ENGINE.md** / **AI_CAREER_COACH.md** (Conversational dialogue counselor. Done in interactive chatbot screen using custom safety guidelines)
* [x] **SKILL_INTELLIGENCE_ENGINE.md** (Dynamic assessment parsing and automated generation of custom learning paths based on skills gap - Fully implemented in SkillsGapAnalyzerScreen)
* [x] **JOB_MATCHING_ENGINE.md** (Recruiter hiring alignment algorithms compiling matching metrics - Fully implemented in JobMatchAlignmentScreen)

## PHASE 6: GOVERNANCE, TRANSACTIONS, & PRODUCTION VERIFICATION (Level 5)
Sustaining the system long-term. Controlling compliance, escrow routing, audit, and metrics.
* [x] **PAYMENT_ENGINE.md** (Stripe, Paystack, Flutterwave, local wallet structures, escrow and payout logic)
* [x] **ADMIN_ENGINE.md** (Moderators panel for compliance monitoring and flagging threats. Fully live on on-device stats aggregator)
* [x] **ANALYTICS_ENGINE.md** (Analytics pipelines tracking secured incomes and trends. Implemented inside **SystemAnalyticsScreen**)
* [x] **Prelaunch Audit Checklist.md** (Final checks, security parameters, signing, and release gates)

