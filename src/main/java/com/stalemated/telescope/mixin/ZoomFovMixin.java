package com.stalemated.telescope.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.stalemated.telescope.client.ZoomCamera;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GameRenderer.class)
public abstract class ZoomFovMixin {
    @ModifyReturnValue(method = "getFov", at = @At("RETURN"))
    private double telescope$zoomFov(double original, Camera camera, float partialTick, boolean useFovSetting) {
        return ZoomCamera.fov(original, useFovSetting);
    }
}
