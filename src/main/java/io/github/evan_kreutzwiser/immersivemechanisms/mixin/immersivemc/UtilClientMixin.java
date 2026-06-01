package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import com.hammy275.immersivemc.common.util.Util;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.ryanhcode.sable.companion.SableCompanion;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Util.class)
public class UtilClientMixin {

    @WrapOperation(
            method = "rayTraceClosest(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Ljava/lang/Iterable;)Ljava/util/Optional;",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;contains(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;Lnet/minecraft/world/phys/Vec3;)Z"
            )
    )
    private static boolean immersivemechanisms$rayTraceClosest(BoundingBox target, Vec3 pos, Operation<Boolean> original) {
        // Only handles the case where the start of the raycast is inside the target bounding box
        // TODO: Needs separate hooks for the bounding box casting functions for other situations
        Vec3 adjustedPos = Utils.transformToTargetSpace(target, pos, Minecraft.getInstance().level);
        return original.call(target, adjustedPos);
    }

    @WrapOperation(
            method = "getFirstIntersect(Lnet/minecraft/world/phys/Vec3;Ljava/lang/Iterable;)Ljava/util/Optional;",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;contains(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;Lnet/minecraft/world/phys/Vec3;)Z"
            )
    )
    private static boolean immersivemechanisms$getFirstIntersect(BoundingBox target, Vec3 pos, Operation<Boolean> original) {
        Vec3 adjustedPos = Utils.transformToTargetSpace(target, pos, Minecraft.getInstance().level);
        return original.call(target, adjustedPos);
    }

    @WrapOperation(
            method = "getClosestIntersect",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;contains(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;Lnet/minecraft/world/phys/Vec3;)Z"
            )
    )
    private static boolean immersivemechanisms$getClosestIntersect(BoundingBox target, Vec3 pos, Operation<Boolean> original) {
        Vec3 adjustedPos = Utils.transformToTargetSpace(target, pos, Minecraft.getInstance().level);
        return original.call(target, adjustedPos);
    }
}
