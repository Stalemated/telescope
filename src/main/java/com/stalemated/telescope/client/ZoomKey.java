package com.stalemated.telescope.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.stalemated.lib.client.ClientPlatformHelper;
import net.minecraft.client.KeyMapping;

public final class ZoomKey {
    public static final KeyMapping ZOOM = new KeyMapping("key.telescope.zoom", InputConstants.KEY_C, "key.telescope.category");

    private ZoomKey() {
    }

    public static void register() {
        ClientPlatformHelper.registerKeyBinding(ZOOM);
    }
}
