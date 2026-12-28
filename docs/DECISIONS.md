# Decisions

## Confirmed decisions

| Area | Confirmed choice |
|---|---|
| Platform | New Android application in Kotlin with Jetpack Compose, Room SQLite, MVVM, and Repository pattern |
| Repository | `ceeabraham/DrEahmaHomoeoAssist` |
| Default branch | `main` |
| Initial commit | Documentation and implementation plan only |
| Reference repository | `ceeabraham/HomoeoAssist` remains reference-only and is not modified |
| Deployment scope | Single doctor and single device for the current phase; multi-user and cloud sync are out of scope unless explicitly requested |
| Data model and validation | Entity relationships, required fields, and deletion/audit rules are included in implementation |
| Patient data deletion | Restricted to admin/doctor authorization with doctor signature or acknowledgement, related-data warnings, and an audit record |
| Pro plan | Pro includes Lite offline AI features plus online advanced AI |
| Lite AI | Quantized on-device model approach; final model selected after Tamil accuracy, RAM, storage, and size testing |
| Pro AI provider | Selected in Phase 0 after provider comparison, privacy-terms review, and explicit data-consent design |
| Repertory scope | Full offline repertory, separate from AI and available in the Free plan |
| Primary repertory source | Kent's Repertory, 1897 edition, two volumes, Public Domain Mark at Internet Archive |
| Billing activation | Disabled during coding and testing; production activation only after code review, full testing, and explicit approval |

## Phase 0 decisions still required

Detailed research and recommendations are in [Phase 0](PHASE_0.md).

1. Select the final on-device model for Lite mode after evaluating size, RAM/storage requirements, speed, and Tamil support.
2. Select the Pro online AI provider and document its privacy terms, data-retention behavior, and explicit-consent flow.
3. Confirm monthly/yearly pricing and whether a weekly plan is also required.
4. Complete repertory source legal review for the target release countries.
5. Complete OCR cleanup, structured-data validation, and clinical validation for the repertory import pipeline.
6. Confirm backup encryption, PIN/biometric security, and data-export requirements.
7. Define the doctor signature or acknowledgement mechanism for admin-authorized patient data deletion.

## Paid-plan rule

Paid-plan activation must not happen at the beginning of coding.

Recommended sequence:

1. Finalize the synopsis and Free/Lite/Pro plan matrix.
2. Implement plan tiers and feature flags during coding with production billing activation disabled.
3. Complete code review and full testing:
   - Unit tests
   - UI tests
   - Integration tests
   - Offline/online AI tests
   - Privacy and safety checks
   - Backup/restore tests
   - Purchase and restore tests using Play test licenses
4. Prepare monthly/yearly products and offers in Play Console test or internal tracking.
5. Activate monthly/yearly paid plans in production only after review, testing, and explicit approval.

Debug or test unlock must never be enabled in the production release.
