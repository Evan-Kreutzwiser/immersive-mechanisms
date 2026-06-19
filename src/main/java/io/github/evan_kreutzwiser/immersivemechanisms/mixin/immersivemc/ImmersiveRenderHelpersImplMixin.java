package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import com.hammy275.immersivemc.client.api_impl.ImmersiveRenderHelpersImpl;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import io.github.evan_kreutzwiser.immersivemechanisms.WrappedBoundingBox;
import io.github.evan_kreutzwiser.immersivemechanisms.client.RenderHelpers;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ImmersiveRenderHelpersImpl.class)
public class ImmersiveRenderHelpersImplMixin {

    // Items inside immersives

    @WrapOperation(method = "renderItem(Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;FLcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;ZILjava/lang/Float;Lnet/minecraft/core/Direction;Lnet/minecraft/core/Direction;)V",
            at = @At(value = "INVOKE", target = "Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;getCenter(Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;)Lnet/minecraft/world/phys/Vec3;"))
    private Vec3 immersivemechanisms$transformItemCenter(BoundingBox box, Operation<Vec3> original) {
        return ((WrappedBoundingBox) box).getRenderCenter();
    }

    @Inject(method = "renderItem(Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;FLcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;ZILjava/lang/Float;Lnet/minecraft/core/Direction;Lnet/minecraft/core/Direction;)V",
            at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(DDD)V"))
    private void immersivemechanisms$itemRotation(ItemStack item, PoseStack stack, float size, BoundingBox hitbox, boolean renderItemCounts, int light, Float spinDegrees, Direction facing, Direction upDown, CallbackInfo ci) {
        RenderHelpers.applySublevelRotation(stack, hitbox);
    }

    // Debug hitboxes

    @WrapOperation(
            method = "renderHitbox(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;ZFFFF)V",
            at = @At(value = "INVOKE", target="Lnet/minecraft/client/renderer/LevelRenderer;renderLineBox(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/mojang/blaze3d/vertex/VertexConsumer;Lnet/minecraft/world/phys/AABB;FFFF)V")
    )
    private void immersivemechanisms$renderHitbox(PoseStack poseStack, VertexConsumer buffer, AABB box, float red, float green, float blue, float alpha, Operation<Void> original) {
        RenderHelpers.renderAABB(poseStack, buffer, box, red, green, blue, alpha);
    }
}
