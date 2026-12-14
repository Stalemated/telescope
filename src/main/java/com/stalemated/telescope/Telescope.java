package com.stalemated.telescope;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//? if forge {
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
public final class Telescope {
    public static final String MOD_ID = "telescope";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    //? if forge {
    /*public Telescope() {
        if (FMLEnvironment.dist == Dist.CLIENT) TelescopeClient.init();
    }
    *///?} elif neoforge {
    /*public Telescope(Dist dist) {
        if (dist == Dist.CLIENT) TelescopeClient.init();
    }
    *///?} else {
    private Telescope() {
    }
    //?}
}
