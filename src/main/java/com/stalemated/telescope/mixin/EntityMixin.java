package com.stalemated.telescope.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.stalemated.telescope.client.ZoomCamera;
import net.minecraft.world.entity.Entity;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
public abstract class EntityMixin {
    @ModifyExpressionValue(method = "shouldRenderAtSqrDistance", at = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/Entity;viewScale:D", opcode = Opcodes.GETSTATIC))
    private double telescope$farSight(double original) {
        return ZoomCamera.entityViewScale(original);
    }

    @ModifyReturnValue(method = "getViewScale", at = @At("RETURN"))
    private static double telescope$farSightForSubclasses(double original) {
        return ZoomCamera.entityViewScale(original);
    }
}
