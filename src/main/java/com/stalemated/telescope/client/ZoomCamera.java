package com.stalemated.telescope.client;

import com.stalemated.telescope.config.TelescopeConfigRegistry;
import com.stalemated.telescope.zoom.Zoom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;

public final class ZoomCamera {
    private static final Zoom ZOOM = new Zoom(TelescopeConfigRegistry.CONFIG::get, FocusTarget::distance);

    private static ClientLevel level;
    private static int lastHurtTime;

    private ZoomCamera() {
    }

    public static double fov(double vanillaFov, boolean world) {
        if (!world) return ZOOM.handFov(vanillaFov);

        update(Minecraft.getInstance(), System.nanoTime());
        return ZOOM.worldFov(vanillaFov);
    }

    public static boolean scroll(double vertical) {
        Options options = Minecraft.getInstance().options;
        double steps = (options.discreteMouseScroll().get() ? Math.signum(vertical) : vertical) * options.mouseWheelSensitivity().get();
        return ZOOM.scroll(steps, System.nanoTime());
    }

    public static double turnScale() {
        return ZOOM.turnScale();
    }

    public static boolean cinematic() {
        return ZOOM.cinematic();
    }

    public static double entityViewScale(double vanillaViewScale) {
        return ZOOM.entityViewScale(vanillaViewScale);
    }

    private static void update(Minecraft minecraft, long now) {
        if (minecraft.level != level) {
            level = minecraft.level;
            ZOOM.reset();
        }

        LocalPlayer player = minecraft.player;
        int hurtTime = player == null ? 0 : player.hurtTime;
        if (hurtTime > lastHurtTime) ZOOM.hurt(now);
        lastHurtTime = hurtTime;

        ZOOM.frame(ZoomKey.ZOOM.isDown(), now);
    }
}
