package com.stalemated.telescope.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.stalemated.telescope.client.ZoomCamera;
import net.minecraft.client.Camera;
//? if <26.1
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

//? if <26.1
@Mixin(GameRenderer.class)
//? if >=26.1
//@Mixin(Camera.class)
public abstract class ZoomFovMixin {
    //? if <1.21.2 {
    @ModifyReturnValue(method = "getFov", at = @At("RETURN"))
    private double telescope$zoomFov(double original, Camera camera, float partialTick, boolean useFovSetting) {
        return ZoomCamera.fov(original, useFovSetting);
    }
    //?} elif <26.1 {
    /*@ModifyReturnValue(method = "getFov", at = @At("RETURN"))
    private float telescope$zoomFov(float original, Camera camera, float partialTick, boolean useFovSetting) {
        return (float) ZoomCamera.fov(original, useFovSetting);
    }
    *///?} else {
    /*@ModifyReturnValue(method = "calculateFov", at = @At("RETURN"))
    private float telescope$zoomFov(float original) {
        return (float) ZoomCamera.fov(original, true);
    }

    @ModifyReturnValue(method = "calculateHudFov", at = @At("RETURN"))
    private float telescope$zoomHandFov(float original) {
        return (float) ZoomCamera.fov(original, false);
    }
    *///?}
}
