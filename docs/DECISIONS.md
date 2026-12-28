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
| Patient data deletion | Restricted to admin/doctor authorization with typed doctor acknowledgement, related-data warnings, timestamp, and audit record |
| Pro plan | Pro includes Lite offline AI features plus online advanced AI |
| Lite AI evaluation | Gemma 4 E2B quantized via LiteRT-LM; final model selected after Tamil accuracy, RAM/storage, speed, and size testing |
| Pro AI provider | Privacy review first; no provider selected or enabled until privacy/legal review |
| Pricing | Monthly and yearly plans first; weekly plan optional later |
| Repertory scope | Full offline repertory, separate from AI and available in the Free plan |
| Primary repertory source | Kent's Repertory, 1897 edition, two volumes, Public Domain Mark at Internet Archive |
| Billing activation | Disabled during coding and testing; production activation only after code review, full testing, and explicit approval |

## Remaining Phase 0 items

Detailed research and recommendations are in [Phase 0](PHASE_0.md).

1. Complete Lite model/device evaluation and final selection.
2. Complete Pro provider privacy/legal review and select the provider.
3. Complete repertory legal and clinical review.
4. Confirm backup encryption and data-export requirements.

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
