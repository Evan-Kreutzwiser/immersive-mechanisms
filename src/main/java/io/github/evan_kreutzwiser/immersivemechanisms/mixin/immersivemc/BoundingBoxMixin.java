package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import dev.ryanhcode.sable.companion.ClientSubLevelAccess;
import dev.ryanhcode.sable.companion.SableCompanion;
import io.github.evan_kreutzwiser.immersivemechanisms.WrappedBoundingBox;
import io.github.evan_kreutzwiser.immersivemechanisms.client.ClientUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Position;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.joml.Quaterniond;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BoundingBox.class)
public interface BoundingBoxMixin extends WrappedBoundingBox {

    @Unique
    private BoundingBox This() {
        return (BoundingBox) (Object) this;
    }

    default Vec3 getRawCenter()  {
        return This().isOBB() ? This().asOBB().getCenter() : This().asAABB().getCenter();
    }

    @OnlyIn(Dist.CLIENT)
    default Vec3 getRenderCenter() {
        ClientSubLevelAccess sublevel = SableCompanion.INSTANCE.getContainingClient(this.getRawCenter());
        if (sublevel != null) {
            return sublevel.renderPose(ClientUtils.partialTick()).transformPosition(this.getRawCenter());
        }

        return getRawCenter();
    }

    default Quaternionf getRenderOrientation() {
        ClientSubLevelAccess sublevel = SableCompanion.INSTANCE.getContainingClient(this.getRawCenter());

        if (sublevel != null) {
            float partialTick = Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true);
            Quaterniond quaternion = (Quaterniond) sublevel.renderPose(partialTick).orientation();
            Quaternionf qF =  new Quaternionf(quaternion.x(), quaternion.y(), quaternion.z(), quaternion.w());

            if (This().isAABB()) {
                return qF;
            } else {
                Vector3d angles = new Vector3d();
                quaternion.getEulerAnglesXYZ(angles);
                return This().asOBB().getRotation().add(qF);
            }
        }

        if (This().isOBB()) {
            return This().asOBB().getRotation();
        }
        return new Quaternionf();
    }

    @ModifyReturnValue(method = "getCenter", at = @At("RETURN"))
    private static Vec3 getCenter(Vec3 original) {
        return SableCompanion.INSTANCE.projectOutOfSubLevel(Minecraft.getInstance().level, (Position) original);
    }
}
