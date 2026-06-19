package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import com.hammy275.immersivemc.client.subscribe.ClientRenderSubscriber;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import io.github.evan_kreutzwiser.immersivemechanisms.WrappedBoundingBox;
import io.github.evan_kreutzwiser.immersivemechanisms.client.RenderHelpers;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ClientRenderSubscriber.class)
public class ClientRenderSubscriberMixin {
    @WrapOperation(method = "renderItemGuide", at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;translate(DDD)V"))
    private static void immersivemechanisms$sublevelItemGuide(PoseStack stack, double x, double y, double z, Operation<Void> original, @Local(argsOnly = true) BoundingBox hitbox) {
        RenderHelpers.applySublevelRotation(stack, hitbox);
        Vec3 center = ((WrappedBoundingBox) hitbox).getRenderCenter().subtract(Minecraft.getInstance().gameRenderer.getMainCamera().getPosition());
        original.call(stack, center.x, center.y, center.z);
    }
}
