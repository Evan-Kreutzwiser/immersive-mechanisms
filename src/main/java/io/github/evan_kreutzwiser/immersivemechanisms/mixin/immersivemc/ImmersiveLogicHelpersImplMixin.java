package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.common.api_impl.ImmersiveLogicHelpersImpl;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ImmersiveLogicHelpersImpl.class)
public class ImmersiveLogicHelpersImplMixin {
    @WrapOperation(method = "getHorizontalBlockForward", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;position()Lnet/minecraft/world/phys/Vec3;"))
    private static Vec3 immersivemechanisms$sublevelHorizontalBlockForward(Player instance, Operation<Vec3> original, @Local(argsOnly = true) BlockPos pos) {
        return Utils.transformToTargetSpace(pos.getCenter(), original.call(instance), instance.level());
    }
}
