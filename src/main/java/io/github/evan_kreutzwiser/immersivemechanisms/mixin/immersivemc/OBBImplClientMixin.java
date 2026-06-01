package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.common.api_impl.hitbox.OBBImpl;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.ryanhcode.sable.companion.SableCompanion;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Position;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(OBBImpl.class)
public class OBBImplClientMixin {

    @ModifyReturnValue(method = "getCenter", at = @At("RETURN"))
    private static Vec3 immersivemechanisms$getCenter(Vec3 original) {
        return SableCompanion.INSTANCE.projectOutOfSubLevel(Minecraft.getInstance().level, (Position)original);
    }
}
