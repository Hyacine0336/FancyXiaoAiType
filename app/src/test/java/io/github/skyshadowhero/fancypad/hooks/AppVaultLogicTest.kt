package io.github.skyshadowhero.fancypad.hooks

import io.github.skyshadowhero.fancypad.hooks.AppVaultLogic.SheetKind
import io.github.skyshadowhero.fancypad.hooks.AppVaultLogic.SpanCommitAction
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AppVaultLogicTest {

    @Test
    fun computeGridSpec_defaultMinMaxAndPortraitClamping() {
        // Default 100% on landscape tablet (shortEdge=1600, available=2560, edgePadding=20)
        val defaultSpec = AppVaultLogic.computeGridSpec(1600, 2560, 20, 100f)
        assertNotNull(defaultSpec)
        assertEquals(0.45f, defaultSpec!!.ratio, 0.0001f)
        assertEquals(720, defaultSpec.contentWidth)
        assertEquals(170, defaultSpec.cellSize)

        // Min 50% (clamped below 50%)
        val minSpec = AppVaultLogic.computeGridSpec(1600, 2560, 20, 20f)
        assertNotNull(minSpec)
        assertEquals(0.225f, minSpec!!.ratio, 0.0001f)
        assertEquals(360, minSpec.contentWidth)
        assertEquals(80, minSpec.cellSize)

        // Max 200% (clamped above 200%)
        val maxSpec = AppVaultLogic.computeGridSpec(1600, 2560, 20, 250f)
        assertNotNull(maxSpec)
        assertEquals(0.90f, maxSpec!!.ratio, 0.0001f)
        assertEquals(1440, maxSpec.contentWidth)
        assertEquals(350, maxSpec.cellSize)

        // Portrait clamping to 95% of available width
        val clampedSpec = AppVaultLogic.computeGridSpec(1600, 1000, 20, 200f)
        assertNotNull(clampedSpec)
        assertEquals(950, clampedSpec!!.contentWidth)
        assertEquals(228, clampedSpec.cellSize)

        // Zero / negative guards
        assertNull(AppVaultLogic.computeGridSpec(0, 1000, 20, 100f))
        assertNull(AppVaultLogic.computeGridSpec(-100, 1000, 20, 100f))
        assertNull(AppVaultLogic.computeGridSpec(1000, 0, 20, 100f))
        assertNull(AppVaultLogic.computeGridSpec(1000, -50, 20, 100f))
    }

    @Test
    fun shouldInflateSpanOnBind_respectsPickerStateAndOpenSource() {
        assertFalse(AppVaultLogic.shouldInflateSpanOnBind(pickerActive = true, pickerOpenSource = 0))
        assertFalse(AppVaultLogic.shouldInflateSpanOnBind(pickerActive = true, pickerOpenSource = 1))
        assertFalse(AppVaultLogic.shouldInflateSpanOnBind(pickerActive = true, pickerOpenSource = 2))
        assertFalse(AppVaultLogic.shouldInflateSpanOnBind(pickerActive = false, pickerOpenSource = 2))
        assertTrue(AppVaultLogic.shouldInflateSpanOnBind(pickerActive = false, pickerOpenSource = 0))
        assertTrue(AppVaultLogic.shouldInflateSpanOnBind(pickerActive = false, pickerOpenSource = 1))
    }

    @Test
    fun resolveCommitSpanAction_mapsDestination() {
        assertEquals(SpanCommitAction.RESTORE_CONFIG_SPAN, AppVaultLogic.resolveCommitSpanAction(1))
        assertEquals(SpanCommitAction.RESTORE_HOST_SPAN, AppVaultLogic.resolveCommitSpanAction(2))
        assertEquals(SpanCommitAction.NONE, AppVaultLogic.resolveCommitSpanAction(0))
        assertEquals(SpanCommitAction.NONE, AppVaultLogic.resolveCommitSpanAction(99))
    }

    @Test
    fun resolveReplaceSpanAction_mapsOpenSource() {
        assertEquals(SpanCommitAction.RESTORE_CONFIG_SPAN, AppVaultLogic.resolveReplaceSpanAction(1))
        assertEquals(SpanCommitAction.RESTORE_HOST_SPAN, AppVaultLogic.resolveReplaceSpanAction(0))
        assertEquals(SpanCommitAction.RESTORE_HOST_SPAN, AppVaultLogic.resolveReplaceSpanAction(2))
    }

    @Test
    fun computeRestoredSpan_validatesRange() {
        assertEquals(1 to 1, AppVaultLogic.computeRestoredSpan(1, 1))
        assertEquals(4 to 4, AppVaultLogic.computeRestoredSpan(4, 4))
        assertEquals(2 to 3, AppVaultLogic.computeRestoredSpan(2, 3))
        assertNull(AppVaultLogic.computeRestoredSpan(8, 4))
        assertNull(AppVaultLogic.computeRestoredSpan(4, 5))
        assertNull(AppVaultLogic.computeRestoredSpan(0, 2))
        assertNull(AppVaultLogic.computeRestoredSpan(2, 0))
        assertNull(AppVaultLogic.computeRestoredSpan(-1, 2))
    }

    @Test
    fun classifySheetKind_classifiesActivities() {
        assertEquals(SheetKind.OVERLAY_OR_UNKNOWN, AppVaultLogic.classifySheetKind(null))
        assertEquals(SheetKind.OVERLAY_OR_UNKNOWN, AppVaultLogic.classifySheetKind(""))
        assertEquals(SheetKind.OVERLAY_OR_UNKNOWN, AppVaultLogic.classifySheetKind("   "))
        assertEquals(SheetKind.PICKER, AppVaultLogic.classifySheetKind("com.miui.personalassistant.PickerHomeActivity"))
        assertEquals(SheetKind.EDIT_OR_SETTINGS, AppVaultLogic.classifySheetKind("com.miui.personalassistant.EditAppWidgetActivity"))
        assertEquals(SheetKind.EDIT_OR_SETTINGS, AppVaultLogic.classifySheetKind("com.miui.personalassistant.SettingActivity"))
        assertEquals(SheetKind.EDIT_OR_SETTINGS, AppVaultLogic.classifySheetKind("com.miui.personalassistant.ConfigActivity"))
        assertEquals(SheetKind.EDIT_OR_SETTINGS, AppVaultLogic.classifySheetKind("com.miui.personalassistant.AssistantActivity"))
        assertEquals(SheetKind.OTHER, AppVaultLogic.classifySheetKind("com.example.MainActivity"))
    }

    @Test
    fun shouldWidenSheet_falseOnlyForOther() {
        assertTrue(AppVaultLogic.shouldWidenSheet(SheetKind.PICKER))
        assertTrue(AppVaultLogic.shouldWidenSheet(SheetKind.EDIT_OR_SETTINGS))
        assertTrue(AppVaultLogic.shouldWidenSheet(SheetKind.OVERLAY_OR_UNKNOWN))
        assertFalse(AppVaultLogic.shouldWidenSheet(SheetKind.OTHER))
    }

    @Test
    fun shouldFitSettingsSheetHeight_respectsKindAndPickerActive() {
        assertFalse(AppVaultLogic.shouldFitSettingsSheetHeight(SheetKind.PICKER, pickerActive = false))
        assertFalse(AppVaultLogic.shouldFitSettingsSheetHeight(SheetKind.PICKER, pickerActive = true))
        assertTrue(AppVaultLogic.shouldFitSettingsSheetHeight(SheetKind.EDIT_OR_SETTINGS, pickerActive = false))
        assertTrue(AppVaultLogic.shouldFitSettingsSheetHeight(SheetKind.EDIT_OR_SETTINGS, pickerActive = true))
        assertTrue(AppVaultLogic.shouldFitSettingsSheetHeight(SheetKind.OVERLAY_OR_UNKNOWN, pickerActive = false))
        assertFalse(AppVaultLogic.shouldFitSettingsSheetHeight(SheetKind.OVERLAY_OR_UNKNOWN, pickerActive = true))
        assertFalse(AppVaultLogic.shouldFitSettingsSheetHeight(SheetKind.OTHER, pickerActive = false))
    }

    @Test
    fun isPhoneFloatingWidth_checksToleranceAndPositivity() {
        assertTrue(AppVaultLogic.isPhoneFloatingWidth(1000, 1000))
        assertTrue(AppVaultLogic.isPhoneFloatingWidth(1004, 1000))
        assertTrue(AppVaultLogic.isPhoneFloatingWidth(996, 1000))
        assertFalse(AppVaultLogic.isPhoneFloatingWidth(1005, 1000))
        assertFalse(AppVaultLogic.isPhoneFloatingWidth(0, 1000))
        assertFalse(AppVaultLogic.isPhoneFloatingWidth(1000, 0))
    }

    @Test
    fun computeSheetWidth_clampsToMaxAndReturnsNullWhenWider() {
        assertEquals(800, AppVaultLogic.computeSheetWidth(currentWidthPx = 400, targetWidthPx = 800, screenWidthPx = 1000))
        // Clamped to 92% of 1000 = 920
        assertEquals(920, AppVaultLogic.computeSheetWidth(currentWidthPx = 400, targetWidthPx = 1200, screenWidthPx = 1000))
        // Already wider than target
        assertNull(AppVaultLogic.computeSheetWidth(currentWidthPx = 920, targetWidthPx = 1200, screenWidthPx = 1000))
        assertNull(AppVaultLogic.computeSheetWidth(currentWidthPx = 850, targetWidthPx = 800, screenWidthPx = 1000))
        // Invalid inputs
        assertNull(AppVaultLogic.computeSheetWidth(currentWidthPx = 400, targetWidthPx = 0, screenWidthPx = 1000))
        assertNull(AppVaultLogic.computeSheetWidth(currentWidthPx = 400, targetWidthPx = 800, screenWidthPx = 0))
    }

    @Test
    fun computeSettingsSheetHeightRatio_returnsSmallerValidRatio() {
        val ratio = AppVaultLogic.computeSettingsSheetHeightRatio(currentRatio = 0.9f, contentHeightPx = 600, screenHeightPx = 1000)
        assertNotNull(ratio)
        assertEquals(0.6f, ratio!!, 0.0001f)

        // currentRatio <= target
        assertNull(AppVaultLogic.computeSettingsSheetHeightRatio(currentRatio = 0.5f, contentHeightPx = 600, screenHeightPx = 1000))
        assertNull(AppVaultLogic.computeSettingsSheetHeightRatio(currentRatio = 0.6f, contentHeightPx = 600, screenHeightPx = 1000))
        // Out of 0.1..0.98 range
        assertNull(AppVaultLogic.computeSettingsSheetHeightRatio(currentRatio = 0.9f, contentHeightPx = 50, screenHeightPx = 1000))
        assertNull(AppVaultLogic.computeSettingsSheetHeightRatio(currentRatio = 0.99f, contentHeightPx = 990, screenHeightPx = 1000))
        // Invalid inputs
        assertNull(AppVaultLogic.computeSettingsSheetHeightRatio(currentRatio = 0.9f, contentHeightPx = 0, screenHeightPx = 1000))
        assertNull(AppVaultLogic.computeSettingsSheetHeightRatio(currentRatio = 0.9f, contentHeightPx = 600, screenHeightPx = 0))
    }

    @Test
    fun computeHalfPreviewSize_roundsAndGuardsInvalid() {
        assertEquals(50 to 100, AppVaultLogic.computeHalfPreviewSize(100, 200))
        assertEquals(51 to 1, AppVaultLogic.computeHalfPreviewSize(101, 1))
        assertNull(AppVaultLogic.computeHalfPreviewSize(0, 100))
        assertNull(AppVaultLogic.computeHalfPreviewSize(100, 0))
        assertNull(AppVaultLogic.computeHalfPreviewSize(-10, 100))
    }

    @Test
    fun resolveShortcutRowSpan_clampsToAtLeastOne() {
        assertEquals(1, AppVaultLogic.resolveShortcutRowSpan(1))
        assertEquals(2, AppVaultLogic.resolveShortcutRowSpan(2))
        assertEquals(1, AppVaultLogic.resolveShortcutRowSpan(0))
        assertEquals(1, AppVaultLogic.resolveShortcutRowSpan(-3))
    }

    @Test
    fun normalizeTabletSmallestWidthDp_mapsHoleBucketsToCanonicalTablet() {
        // Violin tablet trapped in sw845dp
        assertEquals(761, AppVaultLogic.normalizeTabletSmallestWidthDp(854))

        // Hole bucket boundaries
        for (swDp in listOf(600, 678, 696, 710, 741, 760, 845, 887, 926, 999)) {
            assertEquals("Expected $swDp -> 761", 761, AppVaultLogic.normalizeTabletSmallestWidthDp(swDp))
        }

        // Valid tablet buckets -> null
        for (swDp in listOf(679, 711, 761, 888, 1000)) {
            assertNull("Expected $swDp -> null", AppVaultLogic.normalizeTabletSmallestWidthDp(swDp))
        }

        // Phones (< 600dp) -> null
        for (swDp in listOf(392, 411, 599)) {
            assertNull("Expected $swDp -> null", AppVaultLogic.normalizeTabletSmallestWidthDp(swDp))
        }
    }

    @Test
    fun clampPickerDensityScale_clampsToPhysicalScreenAndGuardsInvalid() {
        // Violin 2136x3200 @ 2.5f: maxLand = 3200 / (2.5 * 1150) ≈ 1.11304f
        val expectedMax = 3200f / (2.5f * 1150f)
        assertEquals(
            expectedMax,
            AppVaultLogic.clampPickerDensityScale(1.25f, 2.5f, 2136, 3200),
            0.0001f,
        )
        assertEquals(
            1.069f,
            AppVaultLogic.clampPickerDensityScale(1.069f, 2.5f, 2136, 3200),
            0.0001f,
        )
        assertEquals(
            1.0f,
            AppVaultLogic.clampPickerDensityScale(1.0f, 2.5f, 2136, 3200),
            0.0001f,
        )

        // Zero / negative density or edges -> returns original scaleFactor
        assertEquals(1.25f, AppVaultLogic.clampPickerDensityScale(1.25f, 0f, 2136, 3200), 0.0001f)
        assertEquals(1.25f, AppVaultLogic.clampPickerDensityScale(1.25f, -2.5f, 2136, 3200), 0.0001f)
        assertEquals(1.25f, AppVaultLogic.clampPickerDensityScale(1.25f, 2.5f, 0, 3200), 0.0001f)
        assertEquals(1.25f, AppVaultLogic.clampPickerDensityScale(1.25f, 2.5f, -2136, 3200), 0.0001f)
        assertEquals(1.25f, AppVaultLogic.clampPickerDensityScale(1.25f, 2.5f, 2136, 0), 0.0001f)
        assertEquals(1.25f, AppVaultLogic.clampPickerDensityScale(1.25f, 2.5f, 2136, -3200), 0.0001f)
    }

    @Test
    fun computePickerNavSearchTopMarginPx_alignsWithActionBarAndIsIdempotent() {
        // sw761dp @ 2.5f: actionBarH=177, padTop=31, searchH=110 -> center=104, top=49
        // When fallbackMinTopMarginPx=50, target coerces up to 50.
        assertEquals(
            50,
            AppVaultLogic.computePickerNavSearchTopMarginPx(
                currentTopMarginPx = 10,
                actionBarHeightPx = 177,
                actionBarPaddingTopPx = 31,
                searchBarHeightPx = 110,
                fallbackMinTopMarginPx = 50,
            ),
        )
        // With fallbackMinTopMarginPx=40, exact action-bar centering returns 49.
        assertEquals(
            49,
            AppVaultLogic.computePickerNavSearchTopMarginPx(
                currentTopMarginPx = 10,
                actionBarHeightPx = 177,
                actionBarPaddingTopPx = 31,
                searchBarHeightPx = 110,
                fallbackMinTopMarginPx = 40,
            ),
        )
        // Already sufficient margin -> null
        assertNull(
            AppVaultLogic.computePickerNavSearchTopMarginPx(
                currentTopMarginPx = 50,
                actionBarHeightPx = 177,
                actionBarPaddingTopPx = 31,
                searchBarHeightPx = 110,
                fallbackMinTopMarginPx = 40,
            ),
        )
        // Missing action bar dimens -> falls back to fallbackMinTopMarginPx
        assertEquals(
            50,
            AppVaultLogic.computePickerNavSearchTopMarginPx(
                currentTopMarginPx = 10,
                actionBarHeightPx = 0,
                actionBarPaddingTopPx = 0,
                searchBarHeightPx = 110,
                fallbackMinTopMarginPx = 50,
            ),
        )
    }

    @Test
    fun shouldRewriteTerminalToPhone_truthTable() {
        assertTrue(AppVaultLogic.shouldRewriteTerminalToPhone(paidUnlockEnabled = true, pickerActive = true, shortcutEnabled = false, isShortcutRequest = false))
        assertFalse(AppVaultLogic.shouldRewriteTerminalToPhone(paidUnlockEnabled = true, pickerActive = false, shortcutEnabled = false, isShortcutRequest = false))
        assertTrue(AppVaultLogic.shouldRewriteTerminalToPhone(paidUnlockEnabled = true, pickerActive = true, shortcutEnabled = true, isShortcutRequest = false))
        assertTrue(AppVaultLogic.shouldRewriteTerminalToPhone(paidUnlockEnabled = false, pickerActive = false, shortcutEnabled = true, isShortcutRequest = true))
        assertFalse(AppVaultLogic.shouldRewriteTerminalToPhone(paidUnlockEnabled = false, pickerActive = true, shortcutEnabled = true, isShortcutRequest = false))
        assertFalse(AppVaultLogic.shouldRewriteTerminalToPhone(paidUnlockEnabled = false, pickerActive = false, shortcutEnabled = false, isShortcutRequest = true))
    }

    @Test
    fun shouldUseDefaultDisplayTransformerDirectly_handlesPaidAndShortcut() {
        assertFalse(AppVaultLogic.shouldUseDefaultDisplayTransformerDirectly(paidUnlockEnabled = true, quickOnly = false, shortcutEnabled = false, inputCardCount = 0))
        assertTrue(AppVaultLogic.shouldUseDefaultDisplayTransformerDirectly(paidUnlockEnabled = true, quickOnly = false, shortcutEnabled = false, inputCardCount = 10))
        assertTrue(AppVaultLogic.shouldUseDefaultDisplayTransformerDirectly(paidUnlockEnabled = false, quickOnly = true, shortcutEnabled = true, inputCardCount = 6))
        assertFalse(AppVaultLogic.shouldUseDefaultDisplayTransformerDirectly(paidUnlockEnabled = false, quickOnly = false, shortcutEnabled = true, inputCardCount = 10))
        assertFalse(AppVaultLogic.shouldUseDefaultDisplayTransformerDirectly(paidUnlockEnabled = false, quickOnly = true, shortcutEnabled = false, inputCardCount = 6))
    }

    @Test
    fun shouldSpanFullRowInPadGrid_checksServiceDirectAndPhoneFullRowTypes() {
        assertTrue(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = true, paidUnlockEnabled = false, itemViewType = null))
        assertTrue(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = true, itemViewType = 1002))
        assertTrue(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = true, itemViewType = 36))
        assertTrue(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = true, itemViewType = 38))
        assertTrue(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = false, itemViewType = 35, layoutFitEnabled = true))
        assertTrue(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = false, itemViewType = 34, layoutFitEnabled = true))
        assertFalse(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = false, itemViewType = 1002))
        assertFalse(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = true, itemViewType = 1))
        assertFalse(AppVaultLogic.shouldSpanFullRowInPadGrid(isServiceDirectFragment = false, paidUnlockEnabled = false, itemViewType = 102, layoutFitEnabled = true))
    }

    @Test
    fun padCardMergeAndPromotion_handles2x1() {
        assertTrue(AppVaultLogic.shouldPreventDoubleColumnMergeOnPad(6))
        assertFalse(AppVaultLogic.shouldPreventDoubleColumnMergeOnPad(1))
        assertFalse(AppVaultLogic.shouldPreventDoubleColumnMergeOnPad(5))
        assertTrue(AppVaultLogic.shouldPromoteSmallWidgetToBigOnPad(originStyle = 6, cardType = 9))
        assertFalse(AppVaultLogic.shouldPromoteSmallWidgetToBigOnPad(originStyle = 6, cardType = 8))
        assertFalse(AppVaultLogic.shouldPromoteSmallWidgetToBigOnPad(originStyle = 1, cardType = 9))
    }

    @Test
    fun normalizePadCardPreviewSize_fixesStretched4x1And2x3() {
        // 4x1 (originStyle=3) stretched to 246x112dp (664x302px)
        val norm4x1 = AppVaultLogic.normalizePadCardPreviewSize(3, 664, 302)
        assertNotNull(norm4x1)
        assertEquals(664, norm4x1!!.first)
        assertEquals(116, norm4x1.second)
        // Normal 4x1 stays null
        assertNull(AppVaultLogic.normalizePadCardPreviewSize(3, 664, 116))

        // 2x3 / SuitCard (originStyle=7) stretched to 112x246dp (302x664px)
        val norm2x3 = AppVaultLogic.normalizePadCardPreviewSize(7, 302, 664)
        assertNotNull(norm2x3)
        assertEquals(302, norm2x3!!.first)
        assertEquals(491, norm2x3.second)
        // Normal 2x3 stays null
        assertNull(AppVaultLogic.normalizePadCardPreviewSize(7, 302, 491))

        // Other styles / invalid inputs
        assertNull(AppVaultLogic.normalizePadCardPreviewSize(1, 302, 302))
        assertNull(AppVaultLogic.normalizePadCardPreviewSize(3, 0, 302))
        assertNull(AppVaultLogic.normalizePadCardPreviewSize(7, 302, 0))
    }

    @Test
    fun computeSmallBannerPadSize_clampsToSlotWidth() {
        val fitted = AppVaultLogic.computeSmallBannerPadSize(currentWidthPx = 454, currentHeightPx = 432, maxSlotWidthPx = 302)
        assertNotNull(fitted)
        assertEquals(302, fitted!!.first)
        assertEquals(287, fitted.second)
        assertNull(AppVaultLogic.computeSmallBannerPadSize(currentWidthPx = 300, currentHeightPx = 280, maxSlotWidthPx = 302))
        assertNull(AppVaultLogic.computeSmallBannerPadSize(currentWidthPx = 454, currentHeightPx = 0, maxSlotWidthPx = 302))
    }

    @Test
    fun computePickerNavCenterPaddingAndSearchSpec_computesCompactCenteredValues() {
        // Total left width 862, design width 729 -> symmetric padding 66px
        assertEquals(66, AppVaultLogic.computePickerNavCenterPaddingPx(862, 729))
        assertEquals(0, AppVaultLogic.computePickerNavCenterPaddingPx(700, 729))

        val spec = AppVaultLogic.computePickerNavSearchSpec(density = 2.5f, actionBarHeightPx = 177, actionBarPaddingTopPx = 31)
        assertNotNull(spec)
        assertEquals(90, spec!!.heightPx)
        assertEquals(45, spec.horizontalMarginPx)
        assertEquals(45, spec.iconSizePx)
        assertEquals(30, spec.iconMarginStartPx)
        assertEquals(15, spec.iconMarginEndPx)
        assertEquals(14f, spec.textSizeSp, 0.001f)
        assertEquals(59, spec.topMarginPx)

        assertNull(AppVaultLogic.computePickerNavSearchSpec(density = 0f, actionBarHeightPx = 177, actionBarPaddingTopPx = 31))
    }
}
