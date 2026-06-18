# AI Income OS

# Database Design Document

Version: 1.0

Status: Approved

---

# Purpose

This document defines:

- Database structure
- Tables
- Relationships
- Indexes
- Enums
- Constraints
- Audit Logs
- Analytics Events

Every database change must follow this document.

---

# Database Strategy

Architecture:

Database Per Service

Services:

1. auth_db
2. user_db
3. opportunity_db
4. analytics_db
5. notification_db

---

# AUTH DATABASE

Database:

auth_db

---

## users

Stores account information.

| Field | Type |
|---------|---------|
| id | UUID |
| email | VARCHAR |
| phone | VARCHAR |
| password_hash | TEXT |
| role | ENUM |
| status | ENUM |
| created_at | TIMESTAMP |
| updated_at | TIMESTAMP |

Indexes:

- email
- phone

---

## otp_verifications

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| otp_code | VARCHAR |
| expires_at | TIMESTAMP |
| verified | BOOLEAN |

---

## sessions

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| device_name | VARCHAR |
| device_type | VARCHAR |
| ip_address | VARCHAR |
| last_active | TIMESTAMP |

---

# USER DATABASE

Database:

user_db

---

## profiles

Master user profile.

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| first_name | VARCHAR |
| last_name | VARCHAR |
| gender | VARCHAR |
| date_of_birth | DATE |
| state | VARCHAR |
| country | VARCHAR |
| bio | TEXT |
| profile_photo | TEXT |
| onboarding_completed | BOOLEAN |
| created_at | TIMESTAMP |

---

# ONBOARDING SYSTEM

---

## onboarding_answers

Stores all onboarding responses.

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| question_code | VARCHAR |
| answer | TEXT |
| created_at | TIMESTAMP |

---

## occupations

Master occupation list.

| Field | Type |
|---------|---------|
| id | UUID |
| name | VARCHAR |
| category | VARCHAR |

Examples:

- Student
- Graduate
- Freelancer
- Business Owner
- Side Hustler

---

## industries

| Field | Type |
|---------|---------|
| id | UUID |
| name | VARCHAR |
| category | VARCHAR |

Examples:

- Agriculture
- Fintech
- Healthcare
- Education
- Energy
- Logistics
- Construction
- Fashion
- Manufacturing
- AI
- Government

---

## skills

Master skill database.

| Field | Type |
|---------|---------|
| id | UUID |
| skill_name | VARCHAR |
| category | VARCHAR |
| industry_id | UUID |

Examples:

- Copywriting
- Graphic Design
- Flutter
- Data Analysis
- Sales
- Marketing

---

## user_skills

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| skill_id | UUID |
| proficiency | ENUM |

---

## custom_skills

Skills entered by users.

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| skill_name | VARCHAR |
| approved | BOOLEAN |

---

## income_profiles

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| current_income |
DECIMAL |
| target_income |
DECIMAL |
| income_satisfaction |
INTEGER |

---

## career_goals

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| goal_type | VARCHAR |
| description | TEXT |

---

# EDUCATION

---

## education_records

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| school_name | VARCHAR |
| degree | VARCHAR |
| course | VARCHAR |
| graduation_year | INTEGER |

---

## certifications

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| certification_name | VARCHAR |
| issuing_body | VARCHAR |

---

# EMPLOYMENT

---

## work_experience

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| company_name | VARCHAR |
| role | VARCHAR |
| start_date | DATE |
| end_date | DATE |
| currently_working | BOOLEAN |

---

# BUSINESS OWNERS

---

## businesses

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| business_name | VARCHAR |
| industry_id | UUID |
| registration_status | ENUM |
| monthly_revenue | DECIMAL |
| employee_count | INTEGER |

---

## business_challenges

| Field | Type |
|---------|---------|
| id | UUID |
| business_id | UUID |
| challenge_type | VARCHAR |

Examples:

- Funding
- Customers
- Electricity
- Tax

---

# FREELANCERS

---

## freelancer_profiles

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| service_category | VARCHAR |
| years_experience | INTEGER |
| portfolio_url | TEXT |

---

# SIDE HUSTLES

---

## side_hustles

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| hustle_name | VARCHAR |
| monthly_income | DECIMAL |

---

# OPPORTUNITY DATABASE

Database:

opportunity_db

---

## opportunities

Master opportunities table.

| Field | Type |
|---------|---------|
| id | UUID |
| title | VARCHAR |
| description | TEXT |
| type | ENUM |
| provider_name | VARCHAR |
| country | VARCHAR |
| application_url | TEXT |
| deadline | TIMESTAMP |
| verified | BOOLEAN |
| status | ENUM |

Types:

- Job
- Internship
- Scholarship
- Grant
- Fellowship
- Competition
- Side Hustle

---

## opportunity_skills

| Field | Type |
|---------|---------|
| id | UUID |
| opportunity_id | UUID |
| skill_id | UUID |

---

## opportunity_categories

| Field | Type |
|---------|---------|
| id | UUID |
| category_name | VARCHAR |

---

## user_saved_opportunities

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| opportunity_id | UUID |

---

## opportunity_applications

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| opportunity_id | UUID |
| status | ENUM |
| applied_at | TIMESTAMP |

---

# RESUME SYSTEM

---

## resumes

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| file_url | TEXT |
| ats_score | INTEGER |
| uploaded_at | TIMESTAMP |

---

## resume_analysis

| Field | Type |
|---------|---------|
| id | UUID |
| resume_id | UUID |
| strengths | JSONB |
| weaknesses | JSONB |
| recommendations | JSONB |

---

# AI SYSTEM

---

## ai_recommendations

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| recommendation_type | VARCHAR |
| recommendation_data | JSONB |
| generated_at | TIMESTAMP |

---

## ai_conversations

Future AI Coach.

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| prompt | TEXT |
| response | TEXT |
| created_at | TIMESTAMP |

---

# NOTIFICATIONS

Database:

notification_db

---

## notifications

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| title | VARCHAR |
| message | TEXT |
| type | VARCHAR |
| read | BOOLEAN |
| created_at | TIMESTAMP |

---

# ANALYTICS DATABASE

Database:

analytics_db

---

## analytics_events

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| event_name | VARCHAR |
| event_data | JSONB |
| created_at | TIMESTAMP |

---

## feature_usage

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| feature_name | VARCHAR |
| usage_count | INTEGER |

---

## revenue_events

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| amount | DECIMAL |
| revenue_type | VARCHAR |
| created_at | TIMESTAMP |

---

# AUDIT LOGGING

---

## audit_logs

Tracks all critical actions.

| Field | Type |
|---------|---------|
| id | UUID |
| user_id | UUID |
| action | VARCHAR |
| entity_type | VARCHAR |
| entity_id | UUID |
| metadata | JSONB |
| created_at | TIMESTAMP |

---

# ENUMS

---

## User Roles

- USER
- MODERATOR
- ADMIN
- SUPER_ADMIN

---

## User Status

- ACTIVE
- INACTIVE
- SUSPENDED
- BANNED

---

## Opportunity Status

- DRAFT
- ACTIVE
- EXPIRED
- CLOSED

---

## Application Status

- SAVED
- APPLIED
- REVIEWING
- SHORTLISTED
- REJECTED
- ACCEPTED

---

## Skill Proficiency

- BEGINNER
- INTERMEDIATE
- ADVANCED
- EXPERT

---

# Index Strategy

Create indexes on:

- user_id
- email
- opportunity_type
- deadline
- skill_id
- industry_id
- created_at

---

# Future Tables

Planned:

- Gig Marketplace
- Learning Courses
- Payment System
- Subscription System
- Escrow System
- Business Funding Marketplace
- Referral System

---

# Database Rule

No table may be added without:

- Primary Key
- Foreign Keys
- Index Review
- Audit Requirement Review
- Security Review

No exceptions.