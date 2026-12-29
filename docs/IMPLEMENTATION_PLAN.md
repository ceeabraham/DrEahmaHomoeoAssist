# Implementation Plan

## Phase 0 — Decisions, sources, and safety baseline

Objectives:

- Complete the pending decisions in `DECISIONS.md`.
- Finalize the Free/Lite/Pro feature-flag matrix with production billing activation disabled.
- Review Pro AI provider privacy terms and design explicit data consent.
- Select the Lite on-device model through Tamil accuracy, RAM/storage, speed, and size tests.
- Review repertory source licensing for target release countries.
- Define repertory OCR cleanup, structured import, provenance, and clinical validation steps.
- Define privacy, safety, backup, and testing requirements.

Exit criteria:

- All Phase 0 decisions are documented and approved.
- Repertory source rights and validation approach are documented.
- AI provider data flows and consent requirements are documented.
- Paid-plan production activation remains disabled.

## Phase 1 — New project, Room schema, and standard UI template

Objectives:

- Create the Android/Kotlin/Jetpack Compose project.
- Implement Material 3 template, Cherry branding, top app bar, and permanent bottom navigation.
- Implement splash screen with Cherry/Dr Eahma branding and application title.
- Implement Android Back navigation to previous screens with exit confirmation only on the main/home screen.
- Create Room schema for patients, cases, symptoms, visits, prescriptions, payments, and app settings.
- Define Room entity relationships, required-field validation, and audit records for patient data deletion.
- Implement MVVM and Repository pattern.
- Implement feature flags for Free/Lite/Pro without production billing activation.
- Preserve form data during navigation and add unsaved-changes warnings.

Exit criteria:

- Main navigation works on all main screens.
- Room schema migrations and basic DAO tests pass.
- Splash screen, Back navigation, and draft preservation behave as specified; Back does not close the app except confirmed exit from main/home.

## Phase 2 — Two-step New Case flow

Objectives:

- Implement Patient Basics.
- Implement DOB/age handling and alternate contact.
- Implement Case Taking with dynamic symptom cards.
- Implement Save Draft and Save Case.
- Implement patient editing and admin/doctor-authorized deletion with doctor signature or acknowledgement, related-data warnings, and an audit record.

Exit criteria:

- Draft/final saving does not lose form data.
- DOB and age flows work independently.
- Symptom cards can be added, edited, and removed.
- Patient deletion cannot complete without admin/doctor authorization and doctor signature or acknowledgement.

## Phase 3 — Structured symptoms, visits, and follow-up inheritance

Objectives:

- Implement multiple visits per patient.
- Store baseline symptoms in Visit 1.
- Preload previous symptoms in Visit 2 and later visits.
- Support Improved, Same, Worse, and Vanished states.
- Inherit new symptoms into future follow-ups.
- Implement visit history, symptom changes, improvement trends, and charts.

Exit criteria:

- Previous symptoms automatically appear in later visits.
- New symptoms carry forward correctly.
- Follow-up statistics reconcile with saved visit data.

## Phase 4 — Prescription builder and special prescription types

Objectives:

- Implement remedy-by-remedy entry, potency, administration, timing, duration, quantity, instructions, and repeats.
- Implement automatic prescription grouping.
- Implement weekly dose schedules.
- Implement biochemic medicines with quantity and frequency.
- Implement mother tincture and drops with frequency and instructions.
- Preserve previous prescription versions.

Exit criteria:

- All prescription types can be created and edited.
- Previous prescription versions remain preserved.

## Phase 5 — Offline repertory and Dr. Eahma AI integration

Objectives:

- Import validated repertory data into the local knowledge layer with source/version/page provenance.
- Implement symptom/remedy search, source filtering, rubric cards, and linked remedy references.
- Implement keynotes, antidotes, inimicals, complementary, and follows-well references where validated.
- Keep Repertory independent from AI and available in the Free plan.
- Implement configurable AI provider interface.
- Implement bilingual query extraction, local knowledge-base search, deterministic safety rules, follow-up context analysis, and structured responses.
- Include sources and doctor-verification notices in AI responses.

Exit criteria:

- Repertory works offline without AI enabled.
- Tamil and English queries are understood in testing.
- AI responses include sources and doctor-review requirements.
- Patient data is not sent externally without explicit consent.

## Phase 6 — Mandatory prescription safety review

Objectives:

- Implement an independent deterministic safety engine.
- Check duplicate remedies, allergies, antidotes, inimicals, combination safety, patient context, and previous prescriptions.
- Require doctor acknowledgement for warnings.
- Block save, PDF generation, sharing, and finalization until mandatory review is completed.

Exit criteria:

- Every prescription passes mandatory review before save, PDF, sharing, or finalization.
- Safety warnings cannot be disabled by a subscription plan.

## Phase 7 — Payments, outstanding dues, and reports

Objectives:

- Implement visit-linked charges, discounts, amount paid, balance due, and payment method.
- Implement patient-level outstanding dues and last visit details.
- Implement daily, weekly, monthly, and yearly reports from Room data.
- Include income, new patients, visits, follow-ups, improvement trends, outstanding dues, most-used remedies, and prescription review history.

Exit criteria:

- Reports reconcile with saved database records.
- Outstanding dues calculations are covered by tests.

## Phase 8 — PDF, backup, security, and final validation

Objectives:

- Implement branded prescription PDF with patient details, prescription, advice, review date, doctor signature, QR code, and sharing.
- Implement encrypted local JSON backup and restore.
- Implement CSV/Excel export where supported.
- Implement optional PIN/biometric security and subscription/renewal reminders without activating production billing.
- Complete unit, UI, integration, offline/online AI, privacy, safety, backup/restore, and Play test-license purchase/restore testing.

Exit criteria:

- All acceptance criteria pass.
- Code review and full testing are complete.
- Paid plans are ready for explicit production activation approval, but remain disabled until that approval.
