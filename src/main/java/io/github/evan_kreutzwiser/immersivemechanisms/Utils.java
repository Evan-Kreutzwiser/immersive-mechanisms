package io.github.evan_kreutzwiser.immersivemechanisms;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import dev.ryanhcode.sable.companion.ClientSubLevelAccess;
import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.companion.SubLevelAccess;
import dev.ryanhcode.sable.companion.math.BoundingBox3d;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class Utils {

    /// Take in a position that may or may not be inside a sable sublevel,
    /// and transform it to the equivalent global position
    public static Vec3 transformToGlobalSpace(Vec3 pos, Level level) {
        SubLevelAccess sublevel = SableCompanion.INSTANCE.getContaining(level, pos);
        if (sublevel != null) {
            return sublevel.logicalPose().transformPosition(pos);
        }
        return pos;
    }

    /// Take in a position that may or may not be inside a sable sublevel,
    /// and transform it to the equivalent global position
    public static Vec3 transformToGlobalRenderSpace(Vec3 pos) {
        ClientSubLevelAccess sublevel = SableCompanion.INSTANCE.getContainingClient(pos);
        if (sublevel != null) {
            return sublevel.renderPose().transformPosition(pos);
        }
        return pos;
    }

    /// Conditionally transform the query position into the same coordinate space as the target bounding box
    /// (potentially a sable sublevel)
    public static Vec3 transformToTargetSpace(BoundingBox target, Vec3 pos, Level level) {
        return transformToTargetSpace(((WrappedBoundingBox) target).getRawCenter(), pos, level);
    }

    public static Vec3 transformToTargetSpace(Vec3 target, Vec3 pos, Level level) {
        SubLevelAccess sublevel = SableCompanion.INSTANCE.getContaining(level, target);
        if (sublevel != null) {
            return sublevel.logicalPose().transformPositionInverse(pos);
        }
        return pos;
    }

    public static Iterable<? extends SubLevelAccess> getSurroundingSublevels(Vec3 pos, double range) {
        return SableCompanion.INSTANCE.getAllIntersecting(Minecraft.getInstance().level, new BoundingBox3d(AABB.ofSize(pos, range, range, range)));
    }

    public static ResourceLocation modLocation(String path) {
        return ResourceLocation.fromNamespaceAndPath(ImmersiveMechanisms.MODID, path);
    }
}
