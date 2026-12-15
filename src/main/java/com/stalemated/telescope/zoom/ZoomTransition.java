package com.stalemated.telescope.zoom;

import com.stalemated.lib.util.math.Easing;

record ZoomTransition(double from, double to, long start, long duration, Easing easing) {
    static ZoomTransition still(double magnification) {
        return new ZoomTransition(magnification, magnification, 0L, 0L, Easing.LINEAR);
    }

    double magnificationAt(long now) {
        long elapsed = now - start;
        if (duration <= 0 || elapsed >= duration) return to;

        return from * Math.pow(to / from, easing.apply((double) elapsed / duration));
    }
}
