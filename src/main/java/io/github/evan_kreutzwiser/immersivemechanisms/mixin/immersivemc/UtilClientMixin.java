package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import com.hammy275.immersivemc.common.util.Util;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.evan_kreutzwiser.immersivemechanisms.WrappedBoundingBox;
import io.github.evan_kreutzwiser.immersivemechanisms.client.ClientUtils;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;

@Mixin(Util.class)
public class UtilClientMixin {

    @WrapOperation(
            method = "rayTraceClosest(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Ljava/lang/Iterable;)Ljava/util/Optional;",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;contains(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;Lnet/minecraft/world/phys/Vec3;)Z"
            )
    )
    private static boolean immersivemechanisms$rayTraceDetectIntersection(BoundingBox box, Vec3 pos, Operation<Boolean> original) {
        // Case where the start of the raycast is inside the target bounding box
        Vec3 adjustedPos = ClientUtils.transformToTargetSpace(box, pos);
        return original.call(box, adjustedPos);
    }

    @WrapOperation(
            method = "rayTraceClosest(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Ljava/lang/Iterable;)Ljava/util/Optional;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/phys/AABB;clip(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;)Ljava/util/Optional;"
            )
    )
    private static Optional<Vec3> immersivemechanisms$rayTraceAABB(AABB instance, Vec3 from, Vec3 _to, Operation<Optional<Vec3>> original) {
        // TODO: When the player is tracking a sublevel, the raycast seems to be offset based on sublevel motion?
        return original.call(instance, ClientUtils.transformToTargetSpace((BoundingBox) instance, from), ClientUtils.transformToTargetSpace((BoundingBox) instance, _to));
    }

    @WrapOperation(
            method = "rayTraceClosest(Lnet/minecraft/world/phys/Vec3;Lnet/minecraft/world/phys/Vec3;Ljava/lang/Iterable;)Ljava/util/Optional;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/phys/Vec3;distanceToSqr(Lnet/minecraft/world/phys/Vec3;)D"
            )
    )
    private static double immersivemechanisms$rayTracePlayerDistance(Vec3 instance, Vec3 vec, Operation<Double> original) {
        // `instance` is a position on a face of a hitbox which may be inside a sublevel
        return original.call(instance, ClientUtils.transformToTargetSpace(instance, vec));
    }



    @WrapOperation(
            method = "getFirstIntersect(Lnet/minecraft/world/phys/Vec3;Ljava/lang/Iterable;)Ljava/util/Optional;",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;contains(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;Lnet/minecraft/world/phys/Vec3;)Z"
            )
    )
    private static boolean immersivemechanisms$getFirstIntersect(BoundingBox box, Vec3 pos, Operation<Boolean> original) {
        Vec3 adjustedPos = ClientUtils.transformToTargetSpace(box, pos);
        return original.call(box, adjustedPos);
    }

    @WrapOperation(
            method = "getClosestIntersect",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;contains(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;Lnet/minecraft/world/phys/Vec3;)Z"
            )
    )
    private static boolean immersivemechanisms$getClosestIntersectDetection(BoundingBox box, Vec3 pos, Operation<Boolean> original) {
        Vec3 adjustedPos = ClientUtils.transformToTargetSpace(box, pos);
        return original.call(box, adjustedPos);
    }


    @WrapOperation(
            method = "getClosestIntersect",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;getCenter(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;)Lnet/minecraft/world/phys/Vec3;"
            )
    )
    private static Vec3 immersivemechanisms$rayTracePlayerDistanceDistance(BoundingBox box, Operation<Vec3> original) {
        return ((WrappedBoundingBox) box).getRenderCenter();
    }

}
