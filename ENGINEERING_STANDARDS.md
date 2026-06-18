# ENGINEERING_STANDARDS.md

# Purpose

This document defines the engineering rules, architecture standards, coding conventions, quality requirements, testing expectations, and refactoring policies for AI Income OS.

Every developer, AI coding assistant, contractor, and contributor must follow these standards.

Failure to follow these standards introduces technical debt and increases long-term maintenance costs.

---

# Core Engineering Philosophy

Build for:

* Simplicity
* Scalability
* Maintainability
* Security
* Performance

Never build for short-term convenience.

---

# Golden Rule

Code is read more often than it is written.

Optimize for readability.

---

# Architecture Principles

## Architecture Style

The platform uses:

Microservice Architecture

Each service must be:

* Independently deployable
* Independently testable
* Independently scalable

---

# Service Boundaries

## Auth Service

Responsibilities:

* Registration
* Login
* Authentication
* Authorization
* OTP Verification
* Password Reset

Must NOT:

* Manage opportunities
* Manage AI recommendations
* Manage analytics

---

## User Service

Responsibilities:

* User profiles
* Skills
* Preferences
* Income goals
* User settings

Must NOT:

* Handle authentication
* Handle payments

---

## AI Service

Responsibilities:

* Resume analysis
* Resume generation
* Recommendations
* Career guidance

Must NOT:

* Store user profiles
* Handle payments

---

## Opportunity Service

Responsibilities:

* Jobs
* Grants
* Scholarships
* Internships
* Fellowships
* Competitions

Must NOT:

* Authenticate users

---

## Analytics Service

Responsibilities:

* Metrics
* Reporting
* Tracking

Must NOT:

* Modify user data

---

# Clean Architecture

Every service must follow:

```
Controller
↓
Application Layer
↓
Domain Layer
↓
Infrastructure Layer
```

Business logic must never exist inside:

* Controllers
* Routes
* UI Components

---

# SOLID Principles

All code must follow:

## S

Single Responsibility Principle

Each class has one responsibility.

---

## O

Open Closed Principle

Extend functionality without modifying existing code.

---

## L

Liskov Substitution Principle

Derived classes must remain compatible.

---

## I

Interface Segregation Principle

Small focused interfaces.

---

## D

Dependency Inversion Principle

Depend on abstractions.

Never concrete implementations.

---

# Folder Structure

## Backend

```
service-name/

src/

controllers/

services/

repositories/

entities/

dto/

validators/

middlewares/

events/

config/

tests/
```

---

## Mobile App

```
lib/

core/

features/

shared/

services/

widgets/

screens/

models/

repositories/
```

---

## Admin Dashboard

```
src/

pages/

components/

services/

hooks/

contexts/

types/

utils/
```

---

# File Size Limits

Maximum file sizes:

| File Type  | Limit     |
| ---------- | --------- |
| Component  | 300 Lines |
| Service    | 400 Lines |
| Controller | 200 Lines |
| Utility    | 250 Lines |

If exceeded:

Refactor immediately.

---

# Function Standards

Functions must:

* Do one thing
* Be clearly named
* Be testable

Avoid:

```
processData()
```

Prefer:

```
generateResumeScore()

calculateProfileCompletion()

matchUserToOpportunities()
```

---

# Naming Conventions

## Variables

camelCase

```
incomeGoal
monthlyRevenue
resumeScore
```

---

## Classes

PascalCase

```
ResumeAnalyzer
OpportunityMatcher
UserProfileService
```

---

## Constants

UPPER_CASE

```
MAX_UPLOAD_SIZE
DEFAULT_PAGE_SIZE
```

---

# API Standards

## REST Standards

Use:

```
GET
POST
PUT
PATCH
DELETE
```

---

## Response Format

Success

```json
{
"success": true,
"data": {}
}
```

Error

```json
{
"success": false,
"message": "Error message"
}
```

---

# Validation Rules

All incoming requests must:

* Be validated
* Be sanitized
* Be type checked

Never trust user input.

---

# Database Standards

## Rules

* Normalize data
* Use indexes
* Use foreign keys

Avoid:

* Duplicate data
* Unnecessary joins
* Circular dependencies

---

# Logging Standards

Log:

* Errors
* Warnings
* Security events

Do NOT log:

* Passwords
* Tokens
* Sensitive information

---

# Security Standards

Required:

* HTTPS
* JWT Validation
* Input Sanitization
* Rate Limiting
* RBAC

Must pass:

OWASP Top 10

---

# AI Development Standards

AI must:

* Use structured prompts
* Use version-controlled prompts
* Log prompt versions

AI must never:

* Generate fake opportunities
* Generate fake statistics
* Fabricate recommendations

---

# Testing Standards

## Unit Testing

Minimum:

80% Coverage

Test:

* Services
* Business Logic
* Utilities

---

## Integration Testing

Test:

* API endpoints
* Database operations
* Service communication

---

## End-to-End Testing

Critical workflows:

* Registration
* Login
* Resume generation
* Opportunity search
* Application tracking

---

# Refactoring Policy

## Mandatory Refactoring

Code must be refactored whenever:

* Duplicate logic exists
* Complexity increases
* Readability decreases
* Performance suffers

---

## Refactoring Triggers

Immediate refactoring required when:

* Function exceeds 50 lines
* Component exceeds 300 lines
* Service exceeds 400 lines
* Cyclomatic complexity becomes excessive

---

## Technical Debt Rule

Never add technical debt knowingly.

If temporary code is introduced:

* Create technical debt ticket
* Add TODO reference
* Schedule cleanup

---

# Performance Standards

Mobile screens:

Load under:

2 seconds

---

API responses:

Target:

< 500ms

Maximum:

2 seconds

---

AI responses:

Target:

< 5 seconds

Maximum:

10 seconds

---

# Documentation Standards

Every feature requires:

* Description
* API documentation
* Acceptance criteria

---

# Git Standards

Branch naming:

```
feature/
bugfix/
hotfix/
refactor/
```

Examples:

```
feature/resume-builder

feature/opportunity-hub

refactor/user-service
```

---

# Pull Request Standards

Every PR must include:

* Description
* Screenshots
* Test results
* Acceptance criteria

---

# Code Review Checklist

Verify:

* Readability
* Security
* Performance
* Scalability
* Test coverage

---

# AI Coding Assistant Rules

Google AI Studio, Gemini, Stitch, Cursor, Windsurf, Claude Code, and all AI agents must:

* Follow architecture boundaries
* Avoid duplicate code
* Reuse existing services
* Refactor when necessary
* Generate tests
* Update documentation

AI must never:

* Bypass architecture
* Create massive files
* Hardcode secrets
* Introduce technical debt

---

# Final Engineering Principle

A feature is not complete when it works.

A feature is complete when it is:

* Secure
* Tested
* Documented
* Scalable
* Maintainable
* Refactored where necessary
