package com.stalemated.telescope.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.stalemated.lib.client.ClientPlatformHelper;
import net.minecraft.client.KeyMapping;
//? if >=1.21.9 {
/*import com.stalemated.lib.util.ResourceIds;
import com.stalemated.telescope.Telescope;
*///?}

public final class ZoomKey {
    //? if >=1.21.9 {
    /*private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(ResourceIds.of(Telescope.MOD_ID, Telescope.MOD_ID));
    public static final KeyMapping ZOOM = new KeyMapping("key.telescope.zoom", InputConstants.KEY_Z, CATEGORY);
    *///?} else {
    public static final KeyMapping ZOOM = new KeyMapping("key.telescope.zoom", InputConstants.KEY_Z, "key.category.telescope.telescope");
    //?}

    private ZoomKey() {
    }

    public static void register() {
        ClientPlatformHelper.registerKeyBinding(ZOOM);
    }
}
