package com.stalemated.telescope;

import com.stalemated.telescope.config.TelescopeConfigRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? if fabric {
import net.fabricmc.api.ModInitializer;
//?} elif forge {
/*import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
*///?} elif neoforge {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
*///?}

//? if forge || neoforge {
/*@Mod(Telescope.MOD_ID)
*///?}
public final class Telescope //? if fabric
implements ModInitializer
{
    public static final String MOD_ID = "telescope";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //? if fabric {
    @Override
    public void onInitialize() {
        init();
    }
    //?} elif forge {
    /*public Telescope() {
        init();
        if (FMLEnvironment.dist == Dist.CLIENT) TelescopeClient.init();
    }
    *///?} elif neoforge {
    /*public Telescope(Dist dist) {
        init();
        if (dist == Dist.CLIENT) TelescopeClient.init();
    }
    *///?}

    private static void init() {
        TelescopeConfigRegistry.register();
    }
}
