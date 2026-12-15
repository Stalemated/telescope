package com.stalemated.telescope.zoom;

import com.stalemated.lib.util.math.Easing;
import com.stalemated.telescope.config.TelescopeConfig;
import org.junit.jupiter.api.Test;

import java.util.OptionalDouble;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ZoomTest {
    private static final double PRECISION = 1e-9;

    private final TelescopeConfig config = new TelescopeConfig();
    private OptionalDouble focus = OptionalDouble.empty();
    private final Zoom zoom = new Zoom(() -> config, () -> focus);

    @Test
    void holdingTheKeyReachesTheZoomAmountAfterTheZoomInTime() {
        keyAt(true, 0);
        keyAt(true, 100);
        double midway = zoom.magnification();
        keyAt(true, 250);

        assertTrue(midway > 1.0 && midway < 4.0, "midway magnification was " + midway);
        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void aZeroZoomInTimeZoomsAtOnce() {
        config.zoomInTime = 0.0;

        keyAt(true, 0);

        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void releasingMidwayZoomsOutFromTheCurrentMagnification() {
        config.zoomMode = ZoomMode.HOLD;
        config.zoomInEasing = Easing.LINEAR;
        config.zoomOutEasing = Easing.LINEAR;

        keyAt(true, 0);
        keyAt(true, 125);
        keyAt(false, 125);
        double atRelease = zoom.magnification();
        keyAt(false, 225);
        double halfwayOut = zoom.magnification();
        keyAt(false, 325);

        assertEquals(2.0, atRelease, PRECISION);
        assertEquals(Math.sqrt(2.0), halfwayOut, PRECISION);
        assertEquals(1.0, zoom.magnification(), PRECISION);
    }

    @Test
    void aLinearZoomFromOneToFourPassesThroughTwoAtHalfTime() {
        config.zoomInEasing = Easing.LINEAR;

        keyAt(true, 0);
        keyAt(true, 125);

        assertEquals(2.0, zoom.magnification(), PRECISION);
    }

    @Test
    void toggleModeStaysZoomedAfterTheKeyIsReleased() {
        config.zoomMode = ZoomMode.TOGGLE;
        instantAnimations();

        keyAt(true, 0);
        keyAt(false, 50);
        keyAt(false, 5_000);

        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void aSecondPressInToggleModeZoomsOut() {
        config.zoomMode = ZoomMode.TOGGLE;
        instantAnimations();

        keyAt(true, 0);
        keyAt(false, 50);
        keyAt(true, 1_000);

        assertEquals(1.0, zoom.magnification(), PRECISION);
    }

    @Test
    void scrollingWhileZoomedChangesTheMagnificationAndIsConsumed() {
        instantAnimations();
        keyAt(true, 0);

        boolean consumed = zoom.scroll(1.0, millis(10));

        assertTrue(consumed);
        assertEquals(5.0, zoom.magnification(), PRECISION);
    }

    @Test
    void scrollingWithoutZoomIsLeftToTheHotbar() {
        keyAt(false, 0);

        boolean consumed = zoom.scroll(1.0, millis(10));

        assertFalse(consumed);
        assertEquals(1.0, zoom.magnification(), PRECISION);
    }

    @Test
    void scrollingWithScrollZoomOffIsLeftToTheHotbar() {
        config.scrollZoom = false;
        instantAnimations();
        keyAt(true, 0);

        boolean consumed = zoom.scroll(1.0, millis(10));

        assertFalse(consumed);
        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void scrollStaysBetweenTheSmallestZoomAndTheMaximum() {
        instantAnimations();
        keyAt(true, 0);

        zoom.scroll(100.0, millis(10));
        double highest = zoom.magnification();
        zoom.scroll(-100.0, millis(20));

        assertEquals(20.0, highest, PRECISION);
        assertEquals(1.5, zoom.magnification(), PRECISION);
    }

    @Test
    void theScrollLevelIsForgottenOnReleaseUnlessRemembered() {
        config.zoomMode = ZoomMode.HOLD;
        config.autoFocus = false;
        instantAnimations();
        keyAt(true, 0);
        zoom.scroll(1.0, millis(10));
        keyAt(false, 20);
        keyAt(true, 30);
        double forgotten = zoom.magnification();

        config.rememberScrollZoom = true;
        zoom.scroll(1.0, millis(40));
        keyAt(false, 50);
        keyAt(true, 60);

        assertEquals(4.0, forgotten, PRECISION);
        assertEquals(5.0, zoom.magnification(), PRECISION);
    }

    @Test
    void aNewWorldStartsTheZoomAtTheZoomAmount() {
        instantAnimations();
        keyAt(true, 0);
        zoom.scroll(1.0, millis(10));

        zoom.reset();
        keyAt(false, 20);
        keyAt(true, 30);

        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void theMouseTurnsSlowerInProportionToTheMagnification() {
        instantAnimations();
        keyAt(true, 0);
        double fullReduction = zoom.turnScale();

        config.sensitivityReduction = 50;
        double halfReduction = zoom.turnScale();

        config.sensitivityReduction = 0;

        assertEquals(0.25, fullReduction, PRECISION);
        assertEquals(0.5, halfReduction, PRECISION);
        assertEquals(1.0, zoom.turnScale(), PRECISION);
    }

    @Test
    void theHandKeepsItsFovUnlessZoomHandIsOn() {
        instantAnimations();
        keyAt(true, 0);
        double handFov = zoom.handFov(70.0);

        config.zoomHand = true;

        assertEquals(17.5, zoom.worldFov(70.0), PRECISION);
        assertEquals(70.0, handFov, PRECISION);
        assertEquals(17.5, zoom.handFov(70.0), PRECISION);
    }

    @Test
    void resettingDropsTheZoomWithoutAnAnimation() {
        config.zoomInTime = 0.0;
        keyAt(true, 0);

        zoom.reset();

        assertEquals(1.0, zoom.magnification(), PRECISION);
    }

    @Test
    void aShortTapLocksTheZoomOn() {
        config.zoomMode = ZoomMode.TAP_OR_HOLD;
        instantAnimations();

        keyAt(true, 0);
        keyAt(false, 150);
        keyAt(false, 5_000);

        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void aLongHoldInTapOrHoldModeZoomsOutOnRelease() {
        config.zoomMode = ZoomMode.TAP_OR_HOLD;
        instantAnimations();

        keyAt(true, 0);
        keyAt(true, 500);
        keyAt(false, 500);

        assertEquals(1.0, zoom.magnification(), PRECISION);
    }

    @Test
    void aTapWhileLockedZoomsOut() {
        config.zoomMode = ZoomMode.TAP_OR_HOLD;
        instantAnimations();
        keyAt(true, 0);
        keyAt(false, 100);

        keyAt(true, 1_000);
        double whilePressed = zoom.magnification();
        keyAt(false, 1_050);

        assertEquals(1.0, whilePressed, PRECISION);
        assertEquals(1.0, zoom.magnification(), PRECISION);
    }

    @Test
    void autoFocusBringsATargetSixtyFourBlocksAwayToEightBlocks() {
        config.autoFocus = true;
        focus = OptionalDouble.of(64.0);
        instantAnimations();

        keyAt(true, 0);

        assertEquals(8.0, zoom.magnification(), PRECISION);
    }

    @Test
    void autoFocusNeverPassesTheMaximumZoom() {
        config.autoFocus = true;
        focus = OptionalDouble.of(1_000.0);
        instantAnimations();

        keyAt(true, 0);

        assertEquals(20.0, zoom.magnification(), PRECISION);
    }

    @Test
    void autoFocusOnANearbyTargetStillZoomsALittle() {
        config.autoFocus = true;
        focus = OptionalDouble.of(4.0);
        instantAnimations();

        keyAt(true, 0);

        assertEquals(1.5, zoom.magnification(), PRECISION);
    }

    @Test
    void autoFocusWithoutATargetUsesTheZoomAmount() {
        config.autoFocus = true;
        instantAnimations();

        keyAt(true, 0);

        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void autoFocusIsDecidedWhenTheKeyGoesDown() {
        config.autoFocus = true;
        focus = OptionalDouble.of(64.0);
        instantAnimations();

        keyAt(true, 0);
        focus = OptionalDouble.of(16.0);
        keyAt(true, 500);

        assertEquals(8.0, zoom.magnification(), PRECISION);
    }

    @Test
    void takingDamageZoomsOutEvenWithTheKeyHeld() {
        config.zoomOutWhenHurt = true;
        instantAnimations();
        keyAt(true, 0);

        zoom.hurt(millis(10));
        keyAt(true, 20);

        assertEquals(1.0, zoom.magnification(), PRECISION);
    }

    @Test
    void theKeyMustBePressedAgainAfterDamage() {
        config.zoomOutWhenHurt = true;
        instantAnimations();
        keyAt(true, 0);
        zoom.hurt(millis(10));
        keyAt(true, 500);
        double stillHeld = zoom.magnification();

        keyAt(false, 600);
        keyAt(true, 700);

        assertEquals(1.0, stillHeld, PRECISION);
        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void damageIsIgnoredWhenTheOptionIsOff() {
        instantAnimations();
        keyAt(true, 0);

        zoom.hurt(millis(10));
        keyAt(true, 20);

        assertEquals(4.0, zoom.magnification(), PRECISION);
    }

    @Test
    void farSightScalesEntityDistanceWithTheMagnification() {
        instantAnimations();

        keyAt(true, 0);

        assertEquals(4.0, zoom.entityViewScale(1.0), PRECISION);
    }

    @Test
    void farSightLeavesEntityDistanceAloneWithoutZoom() {
        keyAt(false, 0);

        assertEquals(1.0, zoom.entityViewScale(1.0), PRECISION);
    }

    @Test
    void farSightStopsAtTheFarthestDistanceVanillaAllows() {
        instantAnimations();

        keyAt(true, 0);

        assertEquals(12.5, zoom.entityViewScale(5.0), PRECISION);
        assertEquals(20.0, zoom.entityViewScale(20.0), PRECISION);
    }

    private void instantAnimations() {
        config.zoomInTime = 0.0;
        config.zoomOutTime = 0.0;
        config.scrollTime = 0.0;
    }

    private void keyAt(boolean keyDown, long millis) {
        zoom.frame(keyDown, millis(millis));
    }

    private static long millis(long millis) {
        return millis * 1_000_000L;
    }
}
