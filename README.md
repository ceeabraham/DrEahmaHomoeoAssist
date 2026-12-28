# Dr Eahma HomoeoAssist

Android clinical management and doctor decision-support application for Dr. Abraham, a homeopathic practitioner.

## Status

- Phase 1 scaffold includes the Android/Kotlin/Compose project, Room schema, MVVM/Repository, splash screen, bottom navigation, back/exit handling, and feature flags.
- Initial repository content also includes the specification, confirmed decisions, repertory source notes, and implementation plan.
- Paid-plan activation is disabled until code review, full testing, and explicit approval.
- The existing `ceeabraham/HomoeoAssist` repository is reference material only and is not modified.

## Platform

- Android and Kotlin
- Jetpack Compose and Material 3
- Room SQLite
- MVVM with Repository pattern
- Offline-first operation
- English and Tamil support

## Build and verification

- `./gradlew testDebugUnitTest assembleDebug`
- `./gradlew assembleDebugAndroidTest`
- `./gradlew lintDebug`

## Documentation

- [Project specification](docs/PROJECT_SPEC.md)
- [Confirmed and pending decisions](docs/DECISIONS.md)
- [Implementation plan](docs/IMPLEMENTATION_PLAN.md)
- [Repertory sources and import rules](docs/REPERTORY_SOURCES.md)

## Safety and privacy

Dr Eahma is decision support, not a replacement for a qualified practitioner. Every remedy, combination, and safety warning requires professional verification. Patient data must not leave the device without explicit consent.
