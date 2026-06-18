# 04_ACCESSIBILITY_AND_SIMPLICITY_RULEBOOK.md

# Purpose

This document defines how every screen, button, message, AI output, and interaction must be written and designed.

The goal is simple:

Every user must understand the app without help.

This includes:

- Students
- Graduates
- Job seekers
- Freelancers
- Business owners
- Side hustlers

No technical knowledge is required.

No jargon is allowed.

---

# Core Principle

The app must feel like a conversation, not a system.

Every instruction must feel like:

- Clear guidance
- Simple action
- Direct result

Not:

- Technical explanation
- System behavior
- Developer language

---

# Language Rules

## Rule 1: Simple Words Only

Use everyday words.

Allowed:
- Get
- Find
- Earn
- Apply
- Improve
- Save
- Start

Not allowed:
- Optimize
- Configure
- Initialize
- Execute
- Deploy
- Authenticate
- Synchronize

---

## Rule 2: Short Sentences

Every sentence must contain one idea.

Bad:
- “Optimize your profile to improve visibility and increase recruiter engagement.”

Good:
- “Improve your profile.”
- “Get more recruiter responses.”

---

## Rule 3: Direct Instructions

Always tell the user what to do.

Examples:
- Upload your CV
- Choose your goal
- Apply for this job
- Save this opportunity

Avoid passive statements.

---

## Rule 4: No Technical Explanation in UI

Users must never see:
- API details
- System logs
- Error codes
- Backend terms
- Database terms

Errors must be human readable.

Example:

Bad:
- “Error 403: Unauthorized access token.”

Good:
- “You are not signed in. Please log in to continue.”

---

# UI Text Rules

## Buttons

Buttons must use action words only.

Examples:
- Get started
- Find jobs
- Improve CV
- Apply now
- Save opportunity

Avoid:
- Click here
- Submit form
- Execute action

---

## Notifications

Notifications must show:

- What happened
- Why it matters
- What to do next

Example:

“You were matched with 5 new jobs. Review them now.”

---

## Empty States

When no data exists:

Bad:
- “No records found.”

Good:
- “No jobs yet. Start by updating your profile.”

---

# Accessibility Rules

## Mobile First

- All screens must fit small mobile devices first
- Large text is preferred over dense layouts
- One action per screen where possible

---

## Low Data Usage

- Compress images
- Avoid heavy animations
- Reduce unnecessary API calls
- Load content progressively

---

## Offline Awareness

The app must:

- Show saved opportunities offline
- Allow resume edits offline
- Sync when internet returns

---

## Readability Level

All content must match:

Grade 6–8 reading level

---

# Personalization Rules

The language must adapt based on user type:

## Student Mode
- Simpler language
- More guidance
- More explanation in steps

## Graduate Mode
- Balanced guidance
- Professional tone
- Career-focused wording

## Freelancer Mode
- Income-focused language
- Clear earning potential

## Business Owner Mode
- Revenue-focused language
- Practical action steps

## Job Seeker Mode
- Direct job-focused instructions
- Fast action language

## Side Hustler Mode
- Simple and motivational instructions
- Quick-start guidance

---

# Error Handling Rules

All errors must follow:

1. Clear problem
2. Simple reason
3. Next step

Example:

Bad:
“Network request failed.”

Good:
“No internet connection.
Turn on mobile data and try again.”

---

# AI Output Rules

AI responses must:

- Be short
- Be direct
- Focus on action
- Avoid long explanations
- Avoid unnecessary context

AI must never:

- Confuse users
- Over-explain
- Use technical language

---

# Code Refactoring Requirement

All system components must support continuous improvement.

This includes:

- Frontend components
- Backend services
- AI prompts
- APIs
- Database models

## Rule:

If any part of the system becomes:

- Complex
- Slow
- Hard to maintain
- Repetitive
- Confusing

It must be refactored immediately.

---

## Refactoring Standards

Refactoring must:

- Simplify structure
- Reduce duplication
- Improve readability
- Improve performance
- Improve scalability
- Improve clarity for AI generation tools

---

## Code Quality Rule

Code must always prioritize:

1. Simplicity
2. Readability
3. Maintainability
4. Consistency
5. Performance (last priority for MVP)

---

# UX Clarity Rule

Every screen must answer:

- What is this?
- What do I do next?
- Why does it matter?

If a screen cannot answer all three, it must be redesigned.

---

# Final Rule

If any instruction or feature increases confusion for users, it must be removed or simplified.
