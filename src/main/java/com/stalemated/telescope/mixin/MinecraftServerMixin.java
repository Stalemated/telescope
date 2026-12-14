package com.stalemated.telescope.mixin;

import com.stalemated.telescope.Telescope;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
    @Inject(method = "loadLevel", at = @At("HEAD"))
    private void telescope$logLevelLoad(CallbackInfo ci) {
        Telescope.LOGGER.info("{} sees the level loading", Telescope.MOD_ID);
    }
}
