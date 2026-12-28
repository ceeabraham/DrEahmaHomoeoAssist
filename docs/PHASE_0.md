# Phase 0 — Decisions, Sources, and Safety Baseline

Status: in progress. This document records research and recommendations. It does not approve production AI usage, patient-data transfer, or paid-plan activation.

Legal and clinical review must be completed by qualified professionals. This document is not legal or medical advice.

## 1. Confirmed scope

- Single doctor and single device for the current phase.
- Offline-first operation.
- Pro includes Lite features plus online advanced AI.
- Repertory remains available in the Free plan without AI.
- Patient data must not leave the device without explicit consent.

## 2. Lite on-device AI

Recommendation: evaluate quantized **Gemma 4 E2B using LiteRT-LM** for broader Android device support. AICore/Gemini Nano can be evaluated separately as a device-specific option.

Official source notes:

- Gemma 4 is Apache 2.0 licensed and advertised with support for over 140 languages: [Google Developers Blog](https://developers.googleblog.com/bring-state-of-the-art-agentic-skills-to-the-edge-with-gemma-4/).
- LiteRT-LM reports that Gemma 4 E2B can use under 1.5 GB memory on some devices with 2-bit or 4-bit weights: [Google Developers Blog](https://developers.googleblog.com/bring-state-of-the-art-agentic-skills-to-the-edge-with-gemma-4/).
- AICore Developer Preview models are available only on AICore-enabled devices; other devices initially use a CPU implementation that is not representative of final production performance: [Android Developers Blog](https://developer.android.com/blog/posts/announcing-gemma-4-in-the-ai-core-developer-preview).

Required tests before final model selection:

- Tamil and English homeopathy query accuracy
- RAM, storage, model size, startup time, inference latency, and battery use
- Offline behavior and fallback
- Doctor-review and safety behavior

Exit criterion: final model and target-device matrix approved.

## 3. Pro online AI provider

Recommendation: do not select or enable a provider until privacy and legal review is complete. Patient data requires explicit consent and provider terms covering no training, zero data retention or approved retention, data processing terms, residency, and deletion.

Research note: the Mistral privacy policy states that input and output are kept for thirty rolling days for abuse monitoring unless zero data retention is activated; training use is subject to opt-out. Standard API terms therefore require contract and configuration review before patient data is used: [Mistral Privacy Policy](https://legal.mistral.ai/terms/privacy-policy/).

Provider evaluation checklist:

- Endpoint-specific retention and zero-data-retention coverage
- Training opt-out and data-processing terms
- Subprocessors and data residency
- Deletion and consent controls
- Offline fallback when the provider is unavailable

Status: pending provider selection and legal review.

## 4. Repertory source and validation

- Primary source: Kent's Repertory, 1897 edition, two volumes, Public Domain Mark at Internet Archive.
- Volume 1: https://archive.org/details/b20416234_001
- Volume 2: https://archive.org/details/b20416234_002
- Planning download verified both volumes and available text, XML, EPUB, and PDF files.
- OCR inspection found noise and inconsistent remedy abbreviations; raw OCR must not be imported directly into clinical screens or the safety engine.

Required before release:

- Legal review for target release countries
- OCR cleanup with source/page provenance
- Structured import validation
- Clinical review by a qualified homeopath

Status: source selected; legal and clinical validation are external dependencies.

## 5. Security, backup, and deletion authorization

Recommendation:

- Use Android Keystore-backed AES-GCM encryption for local backup and test restore.
- Provide app lock with PIN/biometric options and keep patient data out of logs.
- Require admin/doctor authorization for patient data deletion.
- Show related-data warnings before deletion.
- Record doctor signature or acknowledgement, timestamp, doctor identity, and audit event.

Pending decision: typed acknowledgement versus cryptographic digital signature for the doctor signature requirement.

## 6. Pricing

Recommendation: monthly and yearly plans first; weekly plan optional later. Production billing activation remains disabled until code review, full testing, and explicit approval.

Status: user confirmation required.

## 7. User confirmations needed

1. Approve Gemma 4 E2B/LiteRT-LM as the Lite evaluation candidate.
2. Confirm Pro provider evaluation criteria and whether Mistral enterprise/ZDR should be evaluated first.
3. Confirm monthly/yearly pricing and whether a weekly plan is required.
4. Confirm the patient-deletion doctor signature mechanism.
5. Arrange legal and clinical review for the repertory source.
