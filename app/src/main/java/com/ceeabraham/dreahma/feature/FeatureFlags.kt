package com.ceeabraham.dreahma.feature

enum class PlanTier {
    FREE,
    LITE,
    PRO
}

data class FeatureFlags(
    val planTier: PlanTier = PlanTier.FREE
) {
    val isAiEnabled: Boolean
        get() = planTier != PlanTier.FREE

    val isRepertoryEnabled: Boolean
        get() = true

    val isOfflineAiEnabled: Boolean
        get() = planTier == PlanTier.LITE || planTier == PlanTier.PRO

    val isOnlineAiEnabled: Boolean
        get() = planTier == PlanTier.PRO

    val isPaidActivationEnabled: Boolean
        get() = false
}
