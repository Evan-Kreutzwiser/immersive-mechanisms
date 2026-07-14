package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import com.hammy275.immersivemc.client.api_impl.ImmersiveRenderHelpersImpl;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.ryanhcode.sable.companion.ClientSubLevelAccess;
import dev.ryanhcode.sable.companion.SableCompanion;
import io.github.evan_kreutzwiser.immersivemechanisms.WrappedBoundingBox;
import io.github.evan_kreutzwiser.immersivemechanisms.client.RenderHelpers;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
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

    @ModifyArg(method = "renderItem(Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;FLcom/hammy275/immersivemc/api/common/hitbox/BoundingBox;ZILjava/lang/Float;Lnet/minecraft/core/Direction;Lnet/minecraft/core/Direction;)V",
        at = @At(value = "INVOKE", target = "Lcom/hammy275/immersivemc/client/api_impl/ImmersiveRenderHelpersImpl;renderText(Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/world/phys/Vec3;IF)V"))
    private Vec3 immersivemechanisms$itemStackTextPosition(Vec3 pos, @Local(argsOnly = true) BoundingBox box) {
        // ImmersiveMC applies an offset in global space to push the text away from the face an item stack / slot renders on
        // Rotate the offset to match the hitbox's frame of reference
        WrappedBoundingBox wrappedBox = (WrappedBoundingBox) box;
        Vec3 boxPos = wrappedBox.getRenderCenter();
        ClientSubLevelAccess sublevel = SableCompanion.INSTANCE.getContainingClient(wrappedBox.getRawCenter());
        if (sublevel != null) {
            Vector3f offset = wrappedBox.getRenderOrientation().transform(pos.subtract(boxPos).toVector3f());
            return boxPos.add(offset.x(), offset.y(), offset.z());
        }

        return pos;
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
