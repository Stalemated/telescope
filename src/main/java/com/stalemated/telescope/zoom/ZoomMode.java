package com.stalemated.telescope.zoom;

public enum ZoomMode {
    HOLD,
    TOGGLE,
    TAP_OR_HOLD;

    private static final long TAP_NANOS = 200_000_000L;

    boolean pressZoomsOut() {
        return this != HOLD;
    }

    boolean releaseZoomsOut(long heldNanos) {
        return switch (this) {
            case HOLD -> true;
            case TOGGLE -> false;
            case TAP_OR_HOLD -> heldNanos >= TAP_NANOS;
        };
    }
}
