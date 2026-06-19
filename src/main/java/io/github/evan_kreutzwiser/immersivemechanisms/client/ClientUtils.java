package io.github.evan_kreutzwiser.immersivemechanisms.client;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import dev.ryanhcode.sable.companion.ClientSubLevelAccess;
import dev.ryanhcode.sable.companion.SableCompanion;
import io.github.evan_kreutzwiser.immersivemechanisms.WrappedBoundingBox;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class ClientUtils {

    public static float partialTick() {
        return Minecraft.getInstance().getTimer().getGameTimeDeltaPartialTick(true);
    }

    /// Conditionally transform the query position into the same coordinate space as the target bounding box
    /// This variant utilizing partial ticks, making it well suited for rendering or interactivity tasks
    public static Vec3 transformToTargetSpace(BoundingBox target, Vec3 pos) {
        return transformToTargetSpace(((WrappedBoundingBox) target).getRawCenter(), pos);
    }

    public static Vec3 transformToTargetSpace(Vec3 target, Vec3 pos) {
        ClientSubLevelAccess sublevel = SableCompanion.INSTANCE.getContainingClient(target);
        if (sublevel != null) {
            return sublevel.renderPose(partialTick()).transformPositionInverse(pos);
        }
        return pos;
    }
}
