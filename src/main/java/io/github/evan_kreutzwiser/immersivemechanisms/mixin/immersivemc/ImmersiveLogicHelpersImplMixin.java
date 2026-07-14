package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.common.api_impl.ImmersiveLogicHelpersImpl;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ImmersiveLogicHelpersImpl.class)
public class ImmersiveLogicHelpersImplMixin {
    @Redirect(method = "getHorizontalBlockForward", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;position()Lnet/minecraft/world/phys/Vec3;"))
    private static Vec3 immersivemechanisms$sublevelHorizontalBlockForward(Player instance, @Local(argsOnly = true) BlockPos pos) {
        // Sublevel awareness, and moves reference position from feet to roughly neck level
        // This should make the chosen direction feel more natural when sublevels are significantly tilted
        // TODO: This works in some cases, but for top-face immersives it would be better to try aligning it with the player's
        //  own up direction when blocks are on their sides
        return Utils.transformToTargetSpace(pos.getCenter(), instance.getEyePosition().lerp(instance.getPosition(0), 0.16), instance.level());
    }
}
