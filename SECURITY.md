# SECURITY.md

# AI Income OS

Version: 1.0

Status: Approved

Owner: Security Team

Last Updated: June 2026

---

# Purpose

This document defines all security requirements for:

* Mobile App
* Admin Dashboard
* API Gateway
* Microservices
* AI Services
* Databases
* File Storage
* Third-Party Integrations

No feature may be deployed without passing these security requirements.

---

# Security Philosophy

The platform handles:

* Personal information
* Resumes
* Employment data
* Business information
* Grants
* Scholarships
* Financial goals
* AI recommendations

Security is not optional.

Every feature must follow:

1. Secure by Design
2. Least Privilege Access
3. Zero Trust Architecture
4. Defense in Depth
5. Privacy First

---

# Security Objectives

Protect against:

* Data breaches
* Account takeovers
* AI prompt attacks
* Phishing
* Fake opportunities
* Malware uploads
* Insider threats
* API abuse
* Bot attacks
* Credential theft

---

# Security Standards

Mandatory Compliance:

* OWASP Top 10
* OWASP API Security Top 10
* NIST Cybersecurity Framework
* Google Cloud Security Best Practices

---

# Authentication Security

Authentication Method

JWT Access Token

JWT Refresh Token

---

Access Token

Expiry:

15 Minutes

---

Refresh Token

Expiry:

30 Days

---

Password Rules

Minimum:

12 Characters

Must Include:

* Uppercase Letter
* Lowercase Letter
* Number
* Special Character

Example:

Income@2026Secure

---

Password Storage

Passwords must never be stored in plaintext.

Allowed:

* Argon2
* Bcrypt

Not Allowed:

* SHA256
* MD5
* Plain Text

---

Multi-Factor Authentication

Required For:

* Admins
* Super Admins

Optional For:

* Users

Methods:

* Email OTP
* Authenticator App

---

Session Security

Users can view:

* Active Sessions
* Login Devices
* Login Locations

Users can revoke sessions.

---

Role-Based Access Control (RBAC)

Roles:

* USER
* MODERATOR
* ADMIN
* SUPER_ADMIN

---

USER Permissions

Can:

* Manage Profile
* Apply For Opportunities
* Use AI Features

Cannot:

* Access Admin Dashboard

---

MODERATOR Permissions

Can:

* Review Opportunities
* Flag Fraudulent Listings

Cannot:

* Delete Users

---

ADMIN Permissions

Can:

* Manage Users
* Manage Opportunities
* Access Analytics

---

SUPER_ADMIN Permissions

Full Platform Control

---

Authorization Rules

Every API endpoint must verify:

* User Identity
* User Role
* Resource Ownership

Before granting access.

---

API Security

Every endpoint must:

* Validate JWT
* Validate Input
* Sanitize Input
* Rate Limit Requests

---

API Gateway Rules

All requests must pass through:

API Gateway

No direct microservice access allowed.

---

Rate Limiting

Anonymous Users

100 Requests/Hour

---

Authenticated Users

1000 Requests/Hour

---

Admins

5000 Requests/Hour

---

Brute Force Protection

After:

5 Failed Login Attempts

Action:

Temporary Account Lock

Duration:

15 Minutes

---

Input Validation

All user inputs must:

* Be validated
* Be sanitized
* Be length checked

Before processing.

---

Prevent:

* SQL Injection
* NoSQL Injection
* Command Injection
* XSS
* CSRF

---

Database Security

All databases must:

* Require Authentication
* Use Private Networking
* Encrypt Data

---

Encryption At Rest

Required

Algorithm:

AES-256

---

Encryption In Transit

Required

Protocol:

TLS 1.3

---

Database Backups

Frequency:

Daily

Retention:

90 Days

---

Backup Storage

Encrypted

Separate Region

---

File Upload Security

Allowed Formats

Documents:

* PDF
* DOCX

Images:

* JPG
* JPEG
* PNG

---

Maximum File Size

10 MB

---

Mandatory Virus Scanning

Every uploaded file must be scanned.

Before:

* Storage
* Processing
* Download Availability

---

Blocked Files

* EXE
* BAT
* APK
* ZIP
* RAR
* JS
* DLL

---

Malicious Upload Handling

If malware detected:

1. Reject Upload
2. Log Event
3. Alert Security Team

---

Resume Security

Resumes contain personal information.

Rules:

* Private By Default
* User Controlled Sharing
* Secure Storage
* Encryption At Rest

---

Admin Security

Admin Dashboard must require:

* MFA
* IP Monitoring
* Audit Logging

---

Admin Actions Logged

* User Suspension
* Opportunity Approval
* Opportunity Deletion
* Role Changes
* System Settings Changes

---

Audit Logging

Log:

* Login Events
* Logout Events
* Password Changes
* Opportunity Creation
* AI Requests
* Admin Actions

---

Do Not Log:

* Passwords
* Tokens
* Full Payment Information

---

Log Retention

365 Days

---

AI Security

The platform uses AI extensively.

Special protections required.

---

Prompt Injection Protection

AI must reject attempts to:

* Reveal system prompts
* Access hidden instructions
* Override platform rules
* Generate restricted content

---

Response Template

"I cannot comply with that request."

---

AI Data Protection

AI must never expose:

* User passwords
* Internal prompts
* Admin data
* Hidden configurations

---

AI Hallucination Prevention

AI must never:

* Invent jobs
* Invent grants
* Invent scholarships
* Invent internships
* Invent funding opportunities

If verification unavailable:

Response:

"Opportunity cannot be verified."

---

AI Recommendation Rules

Recommendations must come from:

* Verified database
* Approved sources

Never from generated assumptions.

---

Fraud Prevention

Nigeria has significant scam risks.

Platform must actively protect users.

---

Opportunity Verification

All opportunities must be:

* Verified
* Reviewed
* Approved

Before publication.

---

Opportunity Trust Score

Every opportunity receives:

0-100 Trust Score

Based on:

* Source
* Organization Verification
* Previous Reports
* Domain Reputation

---

Fraud Detection Signals

Flag:

* Upfront Payments
* Suspicious Domains
* Fake Recruiters
* Duplicate Listings

---

User Reporting

Users can report:

* Scam Jobs
* Fake Grants
* Fake Scholarships
* Fraudulent Recruiters

---

Emergency Response

Critical Incident Examples:

* Data Breach
* Ransomware
* Unauthorized Access
* Mass Account Takeover

---

Response Timeline

Critical:

Within 1 Hour

High:

Within 4 Hours

Medium:

Within 24 Hours

---

Incident Response Team

Must include:

* Security Lead
* Backend Lead
* Product Owner

---

Disaster Recovery

Recovery Time Objective

RTO:

4 Hours

---

Recovery Point Objective

RPO:

1 Hour

---

Infrastructure Security

Google Cloud Requirements

* Private VPC
* Secret Manager
* Cloud Armor
* IAM Controls

---

Secrets Management

Never Store:

* API Keys
* JWT Secrets
* Database Credentials

In:

* GitHub
* Source Code
* Frontend

---

Store Only In:

Google Secret Manager

---

Monitoring

Monitor:

* Login Failures
* API Abuse
* Traffic Spikes
* AI Abuse Attempts
* Fraud Reports

---

Alert Thresholds

Immediate Alert:

* Suspicious Admin Login
* Data Export
* Multiple Failed Logins
* Prompt Injection Attempts

---

Code Security

All Pull Requests Must Pass:

* Linting
* Unit Tests
* Security Scanning
* Dependency Scanning

---

Refactoring Requirement

Security debt must not accumulate.

Engineers must:

* Refactor insecure code
* Remove unused endpoints
* Remove deprecated libraries
* Upgrade vulnerable packages

Security refactoring is mandatory.

---

Third-Party Security

Every integration must undergo:

* Security Review
* Vendor Assessment
* Permission Review

Before deployment.

---

Privacy Rules

Users own their data.

Users can:

* Download Data
* Edit Data
* Delete Data

At any time.

---

Account Deletion

User data removal process:

1. User Requests Deletion
2. Soft Delete
3. 30-Day Recovery Window
4. Permanent Deletion

---

Security Testing

Required Before Release

* SAST
* DAST
* Penetration Testing
* Vulnerability Scanning

---

Release Gate

No release may go live if:

* Critical vulnerabilities exist
* High-risk vulnerabilities remain unresolved

No exceptions.

---

Final Security Principle

Protect the user first.

If a feature increases risk without meaningful user value:

Do not ship it.

Security is a product feature.

Not an afterthought.
