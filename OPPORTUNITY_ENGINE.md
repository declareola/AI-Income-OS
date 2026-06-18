# OPPORTUNITY_ENGINE.md

# AI Income OS

Version: 1.0

Status: Approved

Owner: Product + Data + Trust Team

---

# Purpose

The Opportunity Engine is the backbone of the platform.

Its responsibility is to:

* Discover opportunities
* Verify opportunities
* Rank opportunities
* Personalize opportunities
* Remove fake opportunities
* Remove expired opportunities
* Increase user trust

---

# Mission

Users should never have to search across:

* WhatsApp Groups
* Telegram Channels
* Facebook Groups
* Random Blogs
* Scam Websites

to find opportunities.

The platform becomes the single trusted source.

---

# Opportunity Categories

The system supports:

### Employment

* Full-Time Jobs
* Part-Time Jobs
* Contract Jobs
* Remote Jobs
* Graduate Trainee Programs
* NYSC Opportunities

---

### Freelancing

* Freelance Gigs
* Project Contracts
* International Gigs
* Local Gigs

---

### Education

* Scholarships
* Fellowships
* Academic Grants
* Exchange Programs

---

### Entrepreneurship

* Startup Grants
* SME Grants
* Business Competitions
* Accelerator Programs
* Incubators

---

### Career Development

* Internships
* Apprenticeships
* Training Programs
* Bootcamps
* Certifications

---

### Funding

* Angel Funding
* Venture Funding
* Business Loans
* Government Funding

---

# Opportunity Database Schema

Every opportunity must contain:

```json
{
  "id": "",
  "title": "",
  "description": "",
  "category": "",
  "industry": "",
  "provider": "",
  "country": "",
  "state": "",
  "deadline": "",
  "applicationUrl": "",
  "requirements": [],
  "benefits": [],
  "trustScore": 0,
  "verificationStatus": "",
  "status": "",
  "createdAt": "",
  "updatedAt": ""
}
```

---

# Required Opportunity Fields

## Basic Information

* Opportunity Title
* Opportunity Type
* Industry
* Provider Name
* Provider Website
* Application Link
* Deadline

---

## Eligibility

* Age Requirements
* Country Requirements
* Education Requirements
* Experience Requirements
* Skill Requirements

---

## Benefits

Examples

* Salary
* Stipend
* Scholarship Value
* Grant Amount
* Funding Amount

---

# Opportunity Sources

Sources include:

### Jobs

* Corporate Career Pages
* Recruitment Partners
* Job Boards
* Direct Employers

---

### Scholarships

* Universities
* Foundations
* NGOs
* Governments

---

### Grants

* Foundations
* Development Agencies
* Government Programs
* Corporate CSR Programs

---

### Funding

* Accelerators
* Venture Capital Firms
* Angel Networks

---

# Opportunity Verification Workflow

Every opportunity must pass verification.

---

Stage 1

Automated Verification

Checks:

* Website Exists
* Domain Valid
* SSL Valid
* Application Link Works
* Deadline Exists

---

Stage 2

AI Verification

Checks:

* Scam Signals
* Suspicious Language
* Unrealistic Claims
* Duplicate Opportunities

---

Stage 3

Human Review

Required for:

* New Providers
* High-Risk Listings
* User Reported Listings

---

# Trust Scoring Engine

Every opportunity receives a trust score.

Range

0–100

---

Score Factors

Provider Reputation = 30%

Verification Level = 25%

Website Quality = 15%

Application Validity = 15%

User Reports = 15%

---

# Trust Levels

90–100

Verified Trusted

---

75–89

Trusted

---

60–74

Review Required

---

Below 60

Blocked

---

# Fraud Detection Engine

Automatically detect:

* Fake Jobs
* Advance Fee Scams
* Pyramid Schemes
* Fake Grants
* Fake Scholarships

---

Detection Signals

* Requests For Money
* Gmail Addresses
* No Company Website
* Missing Contact Details
* Unrealistic Promises

---

# Duplicate Detection

Prevent duplicates using:

* URL Matching
* Title Similarity
* Provider Similarity
* AI Semantic Matching

---

# Expiration Engine

Opportunities must expire automatically.

---

Statuses

Active

Closing Soon

Expired

Archived

---

Rules

If Deadline Passed

↓

Expired

↓

Removed From Recommendations

---

# Urgency Engine

Display urgency badges.

Examples

* Ends Today
* Ends In 3 Days
* Ends This Week

---

# Opportunity Ranking Engine

Ranking Formula

```text
Ranking Score =

Trust Score × 40%

Relevance × 30%

Freshness × 20%

Popularity × 10%
```

---

# Relevance Factors

Based On:

* User Skills
* User Goals
* User Industry
* User Segment
* User Location

---

# Popularity Factors

Track:

* Views
* Saves
* Applications
* Shares

---

# Application Tracking

Users can:

* Save Opportunities
* Apply
* Mark Applied
* Track Status

---

Application Statuses

* Interested
* Applied
* Interviewing
* Accepted
* Rejected

---

# Opportunity Analytics

Track:

### Opportunity Metrics

* Total Views
* Total Saves
* Total Applications
* Conversion Rate

---

### Provider Metrics

* Provider Trust Score
* Provider Approval Rate
* Provider Success Rate

---

# Opportunity Feed Structure

Feed Sections

---

Recommended For You

---

New Opportunities

---

Trending Opportunities

---

High Income Opportunities

---

Urgent Opportunities

---

Recently Verified

---

# AI Matching Engine

Every opportunity receives:

Match Score

0–100

---

Example

Match Score: 92%

Why?

✓ Matches Industry

✓ Matches Skills

✓ Matches Career Goal

✓ Matches Location

---

# Search Engine

Users can search by:

* Keyword
* Industry
* Country
* State
* Salary
* Grant Amount
* Scholarship Value
* Deadline

---

# Saved Opportunities

Users can:

* Save
* Categorize
* Archive
* Delete

---

# User Reporting System

Users can report:

* Scam
* Expired Listing
* Incorrect Information
* Duplicate Opportunity

---

Reports trigger:

Immediate Review Queue

---

# Opportunity Refresh Engine

Refresh Frequency

Every 6 Hours

---

Immediate Refresh

When:

* New Opportunity Added
* Deadline Updated
* Trust Score Changes

---

# Opportunity API Requirements

Endpoints

```text
GET /opportunities

GET /opportunities/:id

POST /opportunities

PUT /opportunities/:id

DELETE /opportunities/:id

GET /opportunities/recommended

GET /opportunities/trending

GET /opportunities/saved
```

---

# Admin Dashboard Requirements

Admins can:

* Approve Opportunities
* Reject Opportunities
* Edit Opportunities
* Archive Opportunities
* View Reports
* Manage Providers

---

# Refactoring Rules

Code Refactoring Required:

* Every sprint
* Before every release
* Before scaling

Remove:

* Duplicate Queries
* Slow Filters
* Hardcoded Logic

Optimize:

* Search Performance
* Ranking Algorithms
* Matching Algorithms

---

# Success Metrics

Target KPIs

Opportunity Accuracy > 90%

Scam Rate < 1%

Expired Opportunity Rate < 2%

User Trust Rating > 4.5/5

Application Conversion Rate > 15%

---

# Final Rule

Every opportunity shown must answer:

"Can this help the user earn more, learn more, or grow more?"

If the answer is NO,

Do not show it.

---

