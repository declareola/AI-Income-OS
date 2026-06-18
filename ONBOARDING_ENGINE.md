# ONBOARDING_ENGINE.md

# AI Income OS

Version: 1.0

Status: Approved

Owner: Product Team

---

# Purpose

The onboarding engine determines:

* Who the user is
* What they want
* How they currently earn
* How much they earn
* How much they want to earn
* What opportunities they should see
* What skills they should learn
* What AI recommendations they should receive

The onboarding process powers the entire platform.

Every recommendation originates from onboarding data.

---

# Primary Objective

The onboarding system exists to answer:

"What is the fastest and safest path to help this user increase income?"

---

# Core Principles

Onboarding must be:

* Mobile First
* Simple
* Fast
* Human Friendly
* Non Technical

Maximum Completion Time:

3 Minutes

---

# User Types

The platform supports:

1. University Students
2. Recent Graduates
3. Job Seekers
4. Freelancers
5. Small Business Owners
6. Side Hustlers
7. Professionals
8. Artisans
9. Creators
10. Farmers
11. Traders
12. NGOs
13. Startup Founders

---

# Universal Onboarding Flow

Step 1

Welcome

---

Question

What would you like help with?

Options:

* Get a Job
* Learn a Skill
* Start a Side Hustle
* Grow My Business
* Find Grants
* Find Scholarships
* Find Internships
* Find Freelance Work
* Increase My Income

Multiple Selection Allowed

---

Step 2

Profile Setup

Questions:

* First Name
* Last Name
* Gender (Optional)
* State
* Country
* Phone Number
* Email Address

---

Step 3

Occupation Selection

Question:

Which best describes you?

Options:

* Student
* Graduate
* Job Seeker
* Freelancer
* Employee
* Business Owner
* Side Hustler
* Artisan
* Farmer
* Trader
* Creator
* Startup Founder
* NGO Worker
* Other

---

# Dynamic Onboarding Logic

Different users see different onboarding questions.

No user should see irrelevant questions.

---

# STUDENT FLOW

Show If:

Occupation = Student

---

Questions

Current Level

Options:

* Secondary School
* ND
* HND
* Undergraduate
* Postgraduate

---

Field Of Study

Searchable Dropdown

---

Institution

Searchable Dropdown

---

Career Interest

Options:

* Technology
* Healthcare
* Finance
* Education
* Marketing
* Agriculture
* Creative Industry
* Government
* Entrepreneurship

---

Goal

Options:

* Internship
* Scholarship
* Skill Learning
* Side Hustle
* Job Preparation

---

# RECENT GRADUATE FLOW

Questions

Graduation Year

Course Studied

NYSC Status

Options:

* Not Started
* Serving
* Completed

---

Employment Status

* Employed
* Unemployed

---

Desired Job Role

Free Text

---

# JOB SEEKER FLOW

Questions

Current Employment Status

Options:

* Unemployed
* Employed Seeking Better Job

---

Preferred Industry

---

Desired Role

---

Years Experience

---

Resume Available

Yes / No

---

# FREELANCER FLOW

Questions

Services Offered

Examples:

* Graphic Design
* Copywriting
* Web Development
* Video Editing
* Virtual Assistant
* UI/UX Design
* Data Analysis

---

Current Monthly Income

---

Target Monthly Income

---

International Clients?

Yes / No

---

# BUSINESS OWNER FLOW

Questions

Business Name

---

Business Type

---

Registration Status

* Registered
* Not Registered

---

Monthly Revenue

---

Number Of Employees

---

Primary Challenge

Options:

* Sales
* Marketing
* Funding
* Staff
* Operations
* Logistics

---

# SIDE HUSTLER FLOW

Questions

Current Side Hustle

---

Monthly Earnings

---

Biggest Challenge

---

Growth Goal

---

# INDUSTRY ENGINE

Every user must select at least one industry.

---

Industries

Technology

Healthcare

Finance

Banking

Insurance

Education

Agriculture

Manufacturing

Retail

Construction

Real Estate

Transportation

Logistics

Telecommunications

Government

Energy

Oil And Gas

Fashion

Beauty

Media

Entertainment

Sports

Hospitality

Tourism

Food And Beverage

Legal

NGO

Nonprofit

Security

Creative Industry

E-Commerce

Artificial Intelligence

Blockchain

Other

---

# JOB ROLE ENGINE

Technology

* Software Engineer
* Frontend Developer
* Backend Developer
* Mobile Developer
* Data Analyst
* Data Scientist
* Product Manager
* QA Engineer
* Cybersecurity Analyst
* DevOps Engineer

---

Finance

* Accountant
* Auditor
* Financial Analyst
* Banker
* Credit Officer

---

Marketing

* Digital Marketer
* SEO Specialist
* Social Media Manager
* Growth Marketer
* Content Strategist

---

Healthcare

* Nurse
* Doctor
* Pharmacist
* Lab Scientist

---

Creative

* Graphic Designer
* Video Editor
* Photographer
* Animator
* Content Creator

---

# BUSINESS TYPES

Retail Store

Restaurant

Fashion Brand

Beauty Salon

Barbing Salon

Agribusiness

POS Business

Logistics Company

Transport Company

Cleaning Service

Construction Company

Real Estate Business

E-Commerce Store

Digital Agency

Consulting Firm

Printing Business

Event Business

Travel Agency

NGO

Startup

Other

---

# SIDE HUSTLE TYPES

Affiliate Marketing

Content Creation

Freelancing

POS Business

Dropshipping

Digital Products

Online Coaching

Tutoring

Social Media Management

Graphics Design

Video Editing

Photography

Copywriting

Blogging

YouTube

TikTok Creator

Reselling

Mini Importation

Laundry Services

Delivery Services

Other

---

# SKILLS ENGINE

Every occupation, industry, and goal maps to skills.

---

Technology Skills

* HTML
* CSS
* JavaScript
* React
* Flutter
* Python
* NodeJS
* SQL
* Cloud Computing

---

Marketing Skills

* Copywriting
* SEO
* Facebook Ads
* Google Ads
* Email Marketing

---

Business Skills

* Sales
* Customer Service
* Negotiation
* Financial Management

---

Creative Skills

* Graphic Design
* Canva
* Figma
* Video Editing
* Motion Graphics

---

# Custom Skills

Every skill screen must include:

"Add a skill not listed"

User may enter:

Custom Skill Name

---

Custom skills require moderation.

---

# Income Engine

Question

Current Monthly Income

Options

* Under ₦50,000
* ₦50,000–₦150,000
* ₦150,000–₦300,000
* ₦300,000–₦500,000
* ₦500,000–₦1,000,000
* Above ₦1,000,000

---

Target Monthly Income

Options

* ₦150,000
* ₦300,000
* ₦500,000
* ₦1,000,000
* ₦2,000,000
* ₦5,000,000+

---

# Opportunity Preferences

Users can select:

* Jobs
* Remote Jobs
* Internships
* Scholarships
* Grants
* Competitions
* Fellowships
* Freelance Gigs
* Business Funding
* Accelerator Programs

---

# Notification Preferences

Notify User About

* New Jobs
* New Grants
* New Scholarships
* New Skills
* Business Opportunities

---

# Personalization Output

After onboarding the system generates:

User Segment

Examples:

Student + Technology + Internship

Freelancer + Design + International Income

Business Owner + Retail + Funding

---

# AI Inputs Generated

Onboarding produces:

* User Persona
* Income Goal
* Opportunity Interests
* Skill Profile
* Industry Profile
* Recommendation Profile

---

# Refactoring Rule

As new industries emerge:

* Add new occupations
* Add new businesses
* Add new skills
* Add new opportunities

Do not hardcode lists.

All onboarding datasets must come from database tables.

---

# Success Metric

Onboarding Completion Rate

Target:

Above 85%

---

# Final Rule

Every onboarding question must answer:

"Will this help the platform recommend a better income opportunity?"

If not,

Remove the question.
