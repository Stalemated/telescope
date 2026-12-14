package com.stalemated.telescope.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.OptionalDouble;

final class FocusTarget {
    private static final double BLOCKS_PER_CHUNK = 16.0;

    private FocusTarget() {
    }

    static OptionalDouble distance() {
        Minecraft minecraft = Minecraft.getInstance();
        Entity camera = minecraft.getCameraEntity();
        if (camera == null) return OptionalDouble.empty();

        double reach = minecraft.options.getEffectiveRenderDistance() * BLOCKS_PER_CHUNK;
        Vec3 eye = camera.getEyePosition(1.0F);
        HitResult block = camera.pick(reach, 1.0F, false);
        boolean blockHit = block.getType() != HitResult.Type.MISS;
        double blockDistance = blockHit ? eye.distanceTo(block.getLocation()) : reach;

        Vec3 sight = camera.getViewVector(1.0F).scale(blockDistance);
        AABB swept = camera.getBoundingBox().expandTowards(sight).inflate(1.0);
        EntityHitResult entity = ProjectileUtil.getEntityHitResult(camera, eye, eye.add(sight), swept, FocusTarget::canBeFocused, blockDistance * blockDistance);
        if (entity != null) return OptionalDouble.of(eye.distanceTo(entity.getLocation()));
        if (blockHit) return OptionalDouble.of(blockDistance);
        return OptionalDouble.empty();
    }

    private static boolean canBeFocused(Entity entity) {
        return !entity.isSpectator() && entity.isPickable();
    }
}
