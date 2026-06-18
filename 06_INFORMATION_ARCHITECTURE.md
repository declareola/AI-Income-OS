# 06_INFORMATION_ARCHITECTURE.md

# Purpose

This document defines the complete structure of AI Income OS.

It is the blueprint for:

- Mobile App
- Web Admin Dashboard
- Backend Services
- AI Systems
- Analytics
- Notifications
- Search Systems

Every screen, route, feature, API, and navigation element must follow this architecture.

No screen should exist outside this structure.

---

# Product Structure

AI Income OS consists of:

1. Mobile Application (Primary Product)

2. Web Admin Dashboard (Management System)

3. Backend Microservices

4. AI Services

5. Analytics Services

6. Notification Services

---

# Mobile First Principle

The mobile app is the primary product.

All features must be designed for mobile first.

The admin dashboard exists to manage platform operations.

Not for end users.

---

# Mobile App Navigation

Navigation Style:

Bottom Navigation

Maximum Tabs:

5

Never exceed 5 tabs.

---

# Bottom Navigation Structure

Tab 1

Home

Icon:

House

Purpose:

Personalized dashboard

---

Tab 2

Opportunities

Icon:

Briefcase

Purpose:

Jobs, grants, scholarships, gigs

---

Tab 3

AI Coach

Icon:

Spark

Purpose:

Income guidance

CV support

Career support

Business support

---

Tab 4

Applications

Icon:

Clipboard

Purpose:

Track all applications

---

Tab 5

Profile

Icon:

User

Purpose:

Account settings

Goals

Preferences

Progress

---

# Home Architecture

Home is the most important screen.

Users must immediately see value.

---

Home Sections

1. Welcome Header

Example:

Good morning, Olabode

---

2. Income Goal Card

Example:

Target Income

₦500,000

Current Progress

₦120,000

---

3. Recommended Opportunities

Dynamic feed

---

4. Action Center

Examples:

- Improve CV
- Complete Profile
- Apply to Jobs
- Explore Grants

---

5. Income Insights

Examples:

- New opportunities
- Profile strength
- Suggested actions

---

6. Recent Activity

Examples:

- Applications
- Saved opportunities
- AI recommendations

---

# Opportunities Architecture

Purpose:

Central opportunity hub

---

Opportunity Categories

Jobs

Scholarships

Grants

Freelance Opportunities

Competitions

Internships

Side Hustles

Business Funding

Accelerators

Fellowships

---

Opportunity Screen Structure

Search Bar

↓

Category Filters

↓

Recommended Opportunities

↓

Opportunity Feed

↓

Opportunity Details

↓

Apply

---

Opportunity Filters

Location

Industry

Income Potential

Remote

Hybrid

Onsite

Deadline

Education Level

Experience Level

Funding Amount

---

Opportunity Details Structure

Title

↓

Organization

↓

Summary

↓

Eligibility

↓

Requirements

↓

Benefits

↓

Deadline

↓

Apply Button

↓

Save Button

---

# AI Coach Architecture

Purpose

Help users earn more money.

---

AI Coach Sections

Career Coach

Resume Coach

Interview Coach

Business Coach

Grant Coach

Scholarship Coach

Freelance Coach

Income Coach

---

AI Coach Flow

Question

↓

AI Analysis

↓

Action Plan

↓

Recommended Opportunities

↓

Progress Tracking

---

# Applications Architecture

Purpose

Track everything.

---

Application Categories

Jobs

Scholarships

Grants

Freelance Applications

Competitions

Funding Applications

---

Application Statuses

Draft

Saved

Submitted

Under Review

Interview

Shortlisted

Approved

Rejected

Completed

---

Applications Screen Layout

Search

↓

Filters

↓

Application List

↓

Application Detail

↓

Timeline

↓

Status Updates

---

# Profile Architecture

Profile Sections

Personal Information

Income Goals

Skills

Experience

Education

CV

Portfolio

Achievements

Settings

---

Profile Completion System

Display:

Profile Strength %

Examples:

40%

65%

90%

100%

---

Profile Strength Factors

Bio

Skills

CV

Experience

Education

Portfolio

Goals

---

# Search Architecture

Global Search

Available Across:

- Home
- Opportunities
- Applications

---

Search Targets

Jobs

Grants

Scholarships

Organizations

Programs

Skills

Opportunities

---

Search Flow

Search Query

↓

Results

↓

Filters

↓

Detail Page

↓

Action

---

# Notification Architecture

Notification Categories

Jobs

Scholarships

Grants

Applications

AI Recommendations

Deadlines

System Messages

Security Alerts

---

Priority Levels

High

Medium

Low

---

High Priority Examples

Application deadline

Interview invitation

Grant acceptance

Scholarship award

---

# Permission Architecture

Minimal Permission Principle

Only request permissions when needed.

---

Required Permissions

Notifications

Purpose:

Opportunity alerts

---

Optional Permissions

File Upload

Purpose:

CV upload

Portfolio upload

---

Camera

Purpose:

Profile photo

Document scan

---

Storage Access

Purpose:

Download CV

Save documents

---

Never Request

Contacts

Call Logs

SMS Access

Microphone

Location

Unless a future feature specifically requires it.

---

# Offline Architecture

Offline Features

View Saved Opportunities

View Profile

Edit Draft Applications

Edit Profile

Read AI Recommendations Already Cached

---

Online Required

Submit Applications

Receive Notifications

AI Processing

Data Synchronization

---

# Deep Linking Architecture

Supported Deep Links

Opportunity

app://opportunity/{id}

---

Job

app://job/{id}

---

Grant

app://grant/{id}

---

Scholarship

app://scholarship/{id}

---

Application

app://application/{id}

---

Profile

app://profile

---

AI Coach

app://coach

---

# Analytics Architecture

Track:

Screen Views

Applications

CV Uploads

Opportunity Saves

AI Usage

Profile Completion

Income Goal Changes

Drop Off Points

---

Business Metrics

Daily Active Users

Weekly Active Users

Monthly Active Users

Applications Submitted

CVs Generated

Opportunities Saved

Conversion Rates

Retention Rates

---

# Admin Dashboard Architecture

Purpose

Manage platform operations.

Not intended for end users.

---

Admin Modules

Dashboard

Users

Opportunities

Applications

AI Monitoring

Moderation

Analytics

Notifications

System Settings

Audit Logs

---

Admin Dashboard Navigation

Dashboard

↓

Users

↓

Opportunities

↓

Applications

↓

AI Systems

↓

Analytics

↓

Moderation

↓

Settings

---

# Microservice Mapping

User Service

Manages:

Accounts

Profiles

Settings

---

Opportunity Service

Manages:

Jobs

Grants

Scholarships

Funding

---

Application Service

Manages:

Submissions

Tracking

Statuses

---

AI Service

Manages:

Recommendations

Resume Analysis

Coaching

Matching

---

Notification Service

Manages:

Push

Email

In-App Alerts

---

Analytics Service

Manages:

Tracking

Reports

Insights

---

Admin Service

Manages:

Moderation

Management

Operations

---

# Scalability Rules

Architecture must support:

100 Users

↓

1,000 Users

↓

10,000 Users

↓

100,000 Users

↓

1,000,000+ Users

Without major redesign.

---

# Refactoring Requirement

Architecture must be reviewed continuously.

Refactor when:

- Navigation becomes confusing
- Screens become crowded
- User flows become longer
- Performance degrades
- Duplicate functionality appears
- Microservices become tightly coupled

---

Refactoring Priorities

1. Simplicity

2. Maintainability

3. Scalability

4. Performance

5. Feature Expansion

---

# Final Rule

Every screen, feature, service, and navigation element must support the platform mission:

Help users increase their income.

If it does not contribute to that mission, it should not be built.
