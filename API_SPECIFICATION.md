Excellent. `API_SPECIFICATION.md` is one of the most important documents in the entire project because it becomes the contract between:

* Mobile App
* Admin Dashboard
* API Gateway
* Microservices
* AI Services
* Future Third-Party Integrations

Without it, AI Studio will generate inconsistent endpoints and break service communication.

---

# API_SPECIFICATION.md

````md
# AI Income OS

# API Specification

Version: 1.0

Status: Approved

---

# Purpose

This document defines:

- API standards
- Endpoints
- Authentication
- Requests
- Responses
- Error handling
- Rate limiting

All services must follow this specification.

---

# API Architecture

Style:

REST API

Format:

JSON

Versioning:

/api/v1

Example:

/api/v1/users

---

# Base URL

Development

https://dev-api.aiincomeos.com

Staging

https://staging-api.aiincomeos.com

Production

https://api.aiincomeos.com

---

# Authentication

Method:

JWT Bearer Token

Header:

Authorization: Bearer <token>

---

# Standard Success Response

```json
{
  "success": true,
  "message": "Operation successful",
  "data": {}
}
````

---

# Standard Error Response

```json
{
  "success": false,
  "message": "Validation failed",
  "errors": []
}
```

---

# HTTP Status Codes

| Code | Meaning           |
| ---- | ----------------- |
| 200  | Success           |
| 201  | Created           |
| 400  | Bad Request       |
| 401  | Unauthorized      |
| 403  | Forbidden         |
| 404  | Not Found         |
| 409  | Conflict          |
| 422  | Validation Error  |
| 429  | Too Many Requests |
| 500  | Server Error      |

---

# AUTH SERVICE

Base Route

/api/v1/auth

---

## Register

POST

/auth/register

Request

```json
{
  "email": "user@email.com",
  "phone": "08000000000",
  "password": "Password123"
}
```

Response

```json
{
  "success": true,
  "message": "Account created"
}
```

---

## Login

POST

/auth/login

Request

```json
{
  "email": "user@email.com",
  "password": "Password123"
}
```

Response

```json
{
  "success": true,
  "token": "jwt_token",
  "refreshToken": "refresh_token"
}
```

---

## Verify OTP

POST

/auth/verify-otp

Request

```json
{
  "userId": "uuid",
  "otp": "123456"
}
```

---

## Forgot Password

POST

/auth/forgot-password

---

## Reset Password

POST

/auth/reset-password

---

# USER SERVICE

Base Route

/api/v1/users

---

## Get Profile

GET

/users/profile

Response

```json
{
  "success": true,
  "data": {
    "id": "uuid",
    "name": "John Doe"
  }
}
```

---

## Update Profile

PUT

/users/profile

Request

```json
{
  "firstName": "John",
  "lastName": "Doe",
  "state": "Lagos"
}
```

---

## Upload Profile Photo

POST

/users/profile-photo

Multipart Form Data

---

# ONBOARDING

Base Route

/api/v1/onboarding

---

## Submit Onboarding

POST

/onboarding/submit

Request

```json
{
  "occupation": "Student",
  "industry": "Technology",
  "skills": [
    "Graphic Design",
    "Copywriting"
  ]
}
```

---

## Get Onboarding Progress

GET

/onboarding/progress

---

## Update Onboarding

PATCH

/onboarding/update

---

# SKILLS

Base Route

/api/v1/skills

---

## Get Skills

GET

/skills

Filters

* category
* industry

Example

/skills?industry=technology

---

## Add Custom Skill

POST

/skills/custom

Request

```json
{
  "skillName": "Prompt Engineering"
}
```

---

## Update User Skills

PUT

/skills/user

Request

```json
{
  "skills": [
    "uuid1",
    "uuid2"
  ]
}
```

---

# OPPORTUNITY SERVICE

Base Route

/api/v1/opportunities

---

## Get Opportunities

GET

/opportunities

Filters

* type
* industry
* location
* keyword

Example

/opportunities?type=grant

---

## Get Single Opportunity

GET

/opportunities/{id}

---

## Save Opportunity

POST

/opportunities/save

Request

```json
{
  "opportunityId": "uuid"
}
```

---

## Apply To Opportunity

POST

/opportunities/apply

Request

```json
{
  "opportunityId": "uuid"
}
```

---

## Get Saved Opportunities

GET

/opportunities/saved

---

## Get Applications

GET

/opportunities/applications

---

# RESUME SERVICE

Base Route

/api/v1/resume

---

## Upload Resume

POST

/resume/upload

Content Type

multipart/form-data

Supported Formats

* PDF
* DOCX

Max Size

10MB

---

## Analyze Resume

POST

/resume/analyze

Request

```json
{
  "resumeId": "uuid"
}
```

Response

```json
{
  "atsScore": 78,
  "strengths": [],
  "weaknesses": [],
  "recommendations": []
}
```

---

## Generate Resume

POST

/resume/generate

Request

```json
{
  "template": "modern"
}
```

---

## Download Resume

GET

/resume/download/{id}

---

# AI SERVICE

Base Route

/api/v1/ai

---

## Get Recommendations

GET

/ai/recommendations

Response

```json
{
  "recommendedJobs": [],
  "recommendedSkills": [],
  "recommendedGrants": []
}
```

---

## Skill Recommendation

POST

/ai/skills

Request

```json
{
  "targetIncome": 500000
}
```

---

## Career Advice

POST

/ai/career-advice

Request

```json
{
  "question": "How can I become a data analyst?"
}
```

---

## Resume Improvement

POST

/ai/resume-improvement

Request

```json
{
  "resumeId": "uuid"
}
```

---

# NOTIFICATIONS

Base Route

/api/v1/notifications

---

## Get Notifications

GET

/notifications

---

## Mark As Read

PATCH

/notifications/read/{id}

---

## Mark All As Read

PATCH

/notifications/read-all

---

# ANALYTICS

Base Route

/api/v1/analytics

Admin Only

---

## Dashboard Overview

GET

/analytics/dashboard

---

## User Growth

GET

/analytics/users

---

## Opportunity Metrics

GET

/analytics/opportunities

---

# ADMIN SERVICE

Base Route

/api/v1/admin

Role Required:

ADMIN

SUPER_ADMIN

---

## Create Opportunity

POST

/admin/opportunities

---

## Update Opportunity

PUT

/admin/opportunities/{id}

---

## Delete Opportunity

DELETE

/admin/opportunities/{id}

---

## Verify Opportunity

PATCH

/admin/opportunities/verify/{id}

---

## Get Users

GET

/admin/users

---

## Suspend User

PATCH

/admin/users/suspend/{id}

---

## Activate User

PATCH

/admin/users/activate/{id}

---

# SEARCH

Base Route

/api/v1/search

---

## Global Search

GET

/search

Query Parameters

* keyword
* type
* industry

Example

/search?keyword=marketing

---

# PAGINATION

Standard

?page=1&limit=20

Response

```json
{
  "success": true,
  "data": [],
  "pagination": {
    "page": 1,
    "limit": 20,
    "total": 500
  }
}
```

---

# RATE LIMITING

Anonymous Users

100 requests/hour

Authenticated Users

1000 requests/hour

Admin

5000 requests/hour

---

# FILE UPLOAD RULES

Supported Types

* PDF
* DOCX
* PNG
* JPG
* JPEG

Max Size

10MB

Virus Scan Required

Yes

---

# SECURITY RULES

All endpoints must:

* Validate JWT
* Validate Input
* Sanitize Data
* Log Errors

---

# API CONTRACT RULE

Mobile App, Admin Dashboard, and Microservices must never communicate outside these API contracts.

No undocumented endpoint may be deployed.

No exceptions.

```

