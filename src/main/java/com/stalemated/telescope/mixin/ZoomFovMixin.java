package com.stalemated.telescope.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.stalemated.telescope.client.ZoomCamera;
import net.minecraft.client.Camera;
//? if <26.1
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;

//? if <26.1
@Mixin(GameRenderer.class)
//? if >=26.1
//@Mixin(Camera.class)
public abstract class ZoomFovMixin {
    //? if <1.21.2 {
    @WrapMethod(method = "getFov")
    private double telescope$zoomFov(Camera camera, float partialTick, boolean useFovSetting, Operation<Double> original) {
        return ZoomCamera.fov(original.call(camera, partialTick, useFovSetting), useFovSetting);
    }
    //?} elif <26.1 {
    /*@WrapMethod(method = "getFov")
    private float telescope$zoomFov(Camera camera, float partialTick, boolean useFovSetting, Operation<Float> original) {
        return (float) ZoomCamera.fov(original.call(camera, partialTick, useFovSetting), useFovSetting);
    }
    *///?} else {
    /*@WrapMethod(method = "calculateFov")
    private float telescope$zoomFov(float partialTick, Operation<Float> original) {
        return (float) ZoomCamera.fov(original.call(partialTick), true);
    }

    @WrapMethod(method = "calculateHudFov")
    private float telescope$zoomHandFov(float partialTick, Operation<Float> original) {
        return (float) ZoomCamera.fov(original.call(partialTick), false);
    }
    *///?}
}
