# Dr Eahma — Cherry Homeopathic Clinic Application Specification

## 1. Purpose

This document is the consolidated target specification for a new Android application. The existing HomoeoAssist/Cherry application and its code are reference material only. The new project must not overwrite or modify the existing project unless explicitly requested.

This is a target specification, not a statement that all features are implemented.

## 2. Project overview

- Platform: Android
- Language: Kotlin
- UI: Jetpack Compose
- Database: Room SQLite
- Architecture: MVVM with Repository pattern
- Languages: English and Tamil
- Target user: Dr. Abraham, homeopathic practitioner
- Deployment scope: single doctor and single device for the current phase; multi-user and cloud sync are out of scope unless explicitly requested
- Core operation: offline-first
- Optional AI: on-device or online provider
- Project type: clinical management and doctor decision-support application

## 3. Vision

Create a complete homeopathic clinic application covering:

- Patient registration and structured case taking
- Multiple visits and longitudinal follow-up tracking
- Prescription building and mandatory safety review
- Offline repertory and remedy references
- Bilingual Dr. Eahma AI assistant
- Payments and outstanding dues
- Clinic reports and analytics
- Local backup and restore

The application should reduce paperwork while keeping the qualified practitioner in control of every clinical decision.

## 4. UI and navigation

### Application template

- Cherry logo
- Splash screen with Cherry/Dr Eahma branding and application title
- Top bar title: **Dr Eahma - HomoeoAssist**
- Light cyan background
- Navy text
- Cyan primary actions
- White rounded cards
- Material 3 components
- Mobile-responsive layouts

### Permanent bottom navigation

- New Case
- Follow-ups
- Repertory
- Ask Dr. Eahma
- Reports

### Navigation behavior

- Android Back returns to the previous page/screen and does not close the application during navigation.
- Back on the main/home screen displays an exit confirmation before the application can close.
- Form data is preserved during navigation.
- Forms display an unsaved-changes warning where necessary.

## 5. New case and patient management

### Patient basics

- Name
- DOB or age
  - DOB date picker automatically calculates age
  - Age can be entered directly when DOB is unavailable
- Address
- Contact number
- Alternate contact: name, relationship, and phone number

### Case taking

- Chief complaint
- Dynamic symptom cards containing:
  - Symptom
  - Duration/onset
  - Amelioration / better with
  - Aggravation / worse with
  - Notes
- Add and remove symptoms
- Save Draft
- Save Case

Patient editing is included. Patient data deletion requires admin/doctor authorization, doctor signature or acknowledgement, related-data warnings, and an audit record. The signature mechanism is defined during implementation.

## 6. Visits and follow-ups

- Each patient can have multiple visits.
- Visit 1 stores baseline symptoms.
- Visit 2 and subsequent visits automatically preload previous symptoms.
- Each symptom supports: Improved, Same, Worse, Vanished.
- New symptoms can be added during a visit.
- New symptoms are inherited into future follow-ups.
- Visit history, symptom changes, and improvement trends are available.
- Follow-up statistics include visual charts.

## 7. Dr. Eahma AI assistant

Dr. Eahma is a bilingual hybrid AI and clinical-rules system, not an LLM-only assistant.

### Capabilities

- Understand homeopathy-related queries in Tamil and English.
- Extract symptoms, remedy names, patient context, and request type.
- Provide possible remedy references for doctor review.
- Review remedy combinations.
- Display antidote, inimical, duplicate, and allergy warnings with reasons.
- Analyze previous prescriptions and follow-up history.
- Ask relevant follow-up questions.
- Provide supporting sources and a doctor-verification notice.

### Response format

```text
Possible references for doctor review
Warnings and reasons
Questions to ask the patient
Supporting sources
Doctor verification required
```

Dr. Eahma will provide conversational, structured decision support. It will not claim to be a human doctor, make a final diagnosis, or guarantee treatment outcomes.

### AI workflow

1. Accept a Tamil or English query.
2. Extract symptoms, remedies, patient/visit context, and intent.
3. Search the local remedy/repertory knowledge base.
4. Run deterministic safety rules.
5. Analyze follow-up and previous-prescription context.
6. Generate a structured response with sources and doctor-review requirements.

## 8. Repertory and remedy reference

- Symptom or remedy search
- Source filtering
- Rubric cards
- Source and section details
- Linked remedy references
- Keynotes
- Antidotes
- Inimicals
- Complementary references
- Follows-well references

The repertory is stored locally and available offline. Repertory access is separate from AI chat; disabling AI in the Free plan does not disable the Repertory module.

## 9. Prescription engine and mandatory review

### Prescription builder

- Remedy-by-remedy entry
- Potency selection
- Administration type
- Multiple timing selections
- Duration and custom duration
- Quantity, pills/tablets, or drops
- Water/temperature instructions where applicable
- Repeat options
- Automatic prescription grouping

### Special prescription types

- Weekly dose schedules
- Biochemic medicines with quantity and frequency
- Mother tincture and drops with frequency and instructions

### Mandatory review

Every prescription is reviewed before save, PDF generation, sharing, or finalization.

Checks include:

- Duplicate remedies
- Allergy warnings
- Antidote and inimical warnings
- Combination safety
- Relevant patient context
- Previous prescription comparison

Warnings require doctor acknowledgement. Previous prescription versions remain preserved.

## 10. Payments and outstanding dues

- Visit-linked consultation and medicine charges
- Discounts
- Amount paid
- Balance due
- Payment method
- Patient-level total outstanding due
- Last visit details

## 11. Reports

Reports are generated from saved Room data, not AI guesses.

### Periods

- Daily
- Weekly
- Monthly
- Yearly

### Metrics

- Income
- New patients
- Visits
- Follow-ups and improvement trends
- Outstanding dues
- Most-used remedies
- Prescription review history

## 12. PDF, backup, and settings

- Prescription PDF with Cherry/Dr. Eahma branding
- Patient details, prescription, advice, review date, and doctor signature
- QR code and sharing support
- Encrypted local JSON backup and restore
- CSV/Excel export where supported
- Optional PIN/biometric security
- Optional subscription and renewal-reminder functionality

## 13. AI and subscription plan model

| Plan | AI mode | Features |
|---|---|---|
| Free | AI disabled | Patient records, case taking, follow-ups, Repertory, and non-AI safety references remain available. Ask Dr. Eahma shows an upgrade message. |
| Lite | Offline AI | On-device AI with limited responses and features. Internet not required. Model size, speed, and Tamil accuracy limitations apply. |
| Pro | Online advanced AI | Advanced bilingual understanding, remedy/combination analysis, prescription and follow-up review with higher limits. Internet and explicit data consent required. |

Confirmed plan rule: **Pro includes Lite features as well as online advanced AI.**

### Plan rules

- Free disables AI, but Repertory and basic non-AI safety references remain available.
- Offline Lite AI is not equivalent to advanced online AI.
- A paid plan alone does not improve offline AI; offline advanced AI requires an on-device model.
- Essential safety warnings and doctor verification must not be disabled by the plan.
- Patient data must not be sent to an external AI service without explicit consent.
- Plan tiers use feature flags rather than hardcoded release behavior.

## 14. Technical architecture

- Android, Kotlin, and Jetpack Compose
- Room SQLite
- Room entity relationships, required-field validation, and audit records for patient data deletion
- MVVM and Repository pattern
- Separate repertory/clinical knowledge layer
- Configurable AI provider interface
- Independent deterministic safety engine
- Encrypted local backup
- Privacy-preserving offline fallback

## 15. Safety, privacy, and clinical requirements

- Dr. Eahma is decision support, not a replacement for a qualified practitioner.
- Every remedy, combination, and safety warning requires professional verification.
- No guaranteed cure or unsupported medical claims.
- Emergency/red-flag symptoms must receive urgent-care guidance.
- Patient data must not leave the device without explicit consent.
- Patient data deletion requires admin/doctor authorization, doctor signature or acknowledgement, related-data warnings, and an audit record.
- AI responses must include sources and doctor-review requirements where applicable.

## 16. Acceptance criteria

- Tamil and English queries are understood in testing.
- The standard top bar and permanent bottom navigation work on all main screens.
- Splash screen is displayed with Cherry/Dr Eahma branding.
- Android Back navigates to the previous page without closing the app; only main/home Back shows exit confirmation.
- Draft/final saving and Back navigation do not lose form data.
- Previous symptoms automatically appear in later visits.
- New symptoms carry forward into future follow-ups.
- Every prescription passes mandatory review.
- Reports reconcile with saved database records.
- Patient data is not sent externally without explicit consent.
- The current deployment scope is single doctor and single device.
- Patient data deletion requires admin/doctor authorization, doctor signature or acknowledgement, related-data warnings, and an audit record.
- Paid plans are activated only after code review and full testing.
