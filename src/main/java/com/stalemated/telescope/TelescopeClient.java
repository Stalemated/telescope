package com.stalemated.telescope;

import com.stalemated.lib.client.SLibConfigScreens;
import com.stalemated.telescope.config.TelescopeConfigRegistry;
import com.stalemated.telescope.config.TelescopeConfigScreen;

//? if fabric
import net.fabricmc.api.ClientModInitializer;

public final class TelescopeClient //? if fabric
implements ClientModInitializer
{
    //? if fabric {
    @Override
    public void onInitializeClient() {
        init();
    }
    //?} else {
    /*private TelescopeClient() {
    }
    *///?}

    static void init() {
        TelescopeConfigRegistry.register();
        SLibConfigScreens.register(Telescope.MOD_ID, () -> TelescopeConfigScreen::create);
    }
}
