package com.stalemated.telescope.zoom;

import com.stalemated.lib.util.math.Easing;
import com.stalemated.lib.util.math.MathUtils;
import com.stalemated.telescope.config.TelescopeConfig;

import java.util.OptionalDouble;
import java.util.function.Supplier;

public final class Zoom {
    private static final double NO_ZOOM = 1.0;
    private static final double MIN_FOCUSED_MAGNIFICATION = 1.5;
    private static final double NANOS_PER_SECOND = 1_000_000_000.0;
    private static final double FARTHEST_VANILLA_VIEW_SCALE = 12.5;

    private final Supplier<TelescopeConfig> config;
    private final Supplier<OptionalDouble> targetDistance;

    private ZoomTransition transition = ZoomTransition.still(NO_ZOOM);
    private OptionalDouble scrolledMagnification = OptionalDouble.empty();
    private double target = NO_ZOOM;
    private boolean zoomed;
    private boolean keyDown;
    private boolean pressZoomedIn;
    private long pressedAt;
    private long now;

    public Zoom(Supplier<TelescopeConfig> config, Supplier<OptionalDouble> targetDistance) {
        this.config = config;
        this.targetDistance = targetDistance;
    }

    public void frame(boolean keyDown, long now) {
        this.now = now;
        boolean pressed = keyDown && !this.keyDown;
        boolean released = !keyDown && this.keyDown;
        this.keyDown = keyDown;

        if (pressed) press(config.get());
        if (released) release(config.get());
    }

    public boolean scroll(double steps, long now) {
        TelescopeConfig settings = config.get();
        if (!zoomed || !settings.scrollZoom) return false;

        this.now = now;
        double ceiling = Math.max(settings.maxZoom, settings.zoomAmount);
        double scrolled = MathUtils.clamp(target * Math.pow(1.0 + settings.scrollStep / 100.0, steps), NO_ZOOM, ceiling);
        Easing easing = scrolled >= magnification() ? settings.zoomInEasing : settings.zoomOutEasing;
        target = scrolled;
        scrolledMagnification = OptionalDouble.of(scrolled);
        animateTo(scrolled, settings.scrollTime, easing);
        return true;
    }

    public void hurt(long now) {
        TelescopeConfig settings = config.get();
        if (!zoomed || !settings.zoomOutWhenHurt) return;

        this.now = now;
        zoomOut(settings);
    }

    public void reset() {
        zoomed = false;
        transition = ZoomTransition.still(NO_ZOOM);
    }

    public double magnification() {
        return transition.magnificationAt(now);
    }

    public double worldFov(double vanillaFov) {
        return vanillaFov / magnification();
    }

    public double handFov(double vanillaFov) {
        return config.get().zoomHand ? worldFov(vanillaFov) : vanillaFov;
    }

    public double turnScale() {
        return Math.pow(magnification(), -config.get().sensitivityReduction / 100.0);
    }

    public boolean cinematic() {
        return zoomed && config.get().cinematicCamera;
    }

    public double entityViewScale(double vanillaViewScale) {
        if (!config.get().farSight) return vanillaViewScale;

        return Math.max(vanillaViewScale, Math.min(vanillaViewScale * magnification(), FARTHEST_VANILLA_VIEW_SCALE));
    }

    private void press(TelescopeConfig settings) {
        pressedAt = now;
        pressZoomedIn = !zoomed || !settings.zoomMode.pressZoomsOut();
        if (pressZoomedIn) zoomIn(settings);
        else zoomOut(settings);
    }

    private void release(TelescopeConfig settings) {
        if (zoomed && pressZoomedIn && settings.zoomMode.releaseZoomsOut(now - pressedAt)) zoomOut(settings);
    }

    private void zoomIn(TelescopeConfig settings) {
        zoomed = true;
        target = startingMagnification(settings);
        animateTo(target, settings.zoomInTime, settings.zoomInEasing);
    }

    private void zoomOut(TelescopeConfig settings) {
        zoomed = false;
        if (!settings.rememberScrollZoom) scrolledMagnification = OptionalDouble.empty();
        animateTo(NO_ZOOM, settings.zoomOutTime, settings.zoomOutEasing);
    }

    private double startingMagnification(TelescopeConfig settings) {
        if (settings.autoFocus) return focusedMagnification(settings);
        if (settings.scrollZoom && scrolledMagnification.isPresent()) return scrolledMagnification.getAsDouble();
        return settings.zoomAmount;
    }

    private double focusedMagnification(TelescopeConfig settings) {
        OptionalDouble distance = targetDistance.get();
        if (distance.isEmpty()) return settings.zoomAmount;

        return MathUtils.clamp(distance.getAsDouble() / settings.focusDistance, MIN_FOCUSED_MAGNIFICATION, settings.maxZoom);
    }

    private void animateTo(double destination, double seconds, Easing easing) {
        transition = new ZoomTransition(magnification(), destination, now, Math.round(seconds * NANOS_PER_SECOND), easing);
    }
}
