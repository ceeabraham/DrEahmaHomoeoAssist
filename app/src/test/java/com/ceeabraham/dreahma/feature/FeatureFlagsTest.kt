package com.ceeabraham.dreahma.feature

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FeatureFlagsTest {
    @Test
    fun freePlanDisablesAiButKeepsRepertory() {
        val flags = FeatureFlags(PlanTier.FREE)

        assertFalse(flags.isAiEnabled)
        assertTrue(flags.isRepertoryEnabled)
        assertFalse(flags.isPaidActivationEnabled)
    }

    @Test
    fun proIncludesOfflineAndOnlineAi() {
        val flags = FeatureFlags(PlanTier.PRO)

        assertTrue(flags.isAiEnabled)
        assertTrue(flags.isOfflineAiEnabled)
        assertTrue(flags.isOnlineAiEnabled)
        assertFalse(flags.isPaidActivationEnabled)
    }
}
