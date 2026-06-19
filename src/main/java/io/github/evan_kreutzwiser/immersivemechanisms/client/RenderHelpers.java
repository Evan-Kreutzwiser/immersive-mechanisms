package io.github.evan_kreutzwiser.immersivemechanisms.client;

import com.hammy275.immersivemc.api.common.hitbox.BoundingBox;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.ryanhcode.sable.companion.ClientSubLevelAccess;
import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.companion.math.Pose3dc;
import io.github.evan_kreutzwiser.immersivemechanisms.WrappedBoundingBox;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.joml.Quaternionf;

@OnlyIn(Dist.CLIENT)
public class RenderHelpers {

    // Sublevel-aware wrapper for LevelRenderer.renderLineBox
    public static void renderAABB(PoseStack stack, VertexConsumer consumer, AABB box, float red, float green, float blue, float alpha) {
        ClientSubLevelAccess sublevel = SableCompanion.INSTANCE.getContainingClient((box.getMinPosition()));

        if (sublevel == null) {
            LevelRenderer.renderLineBox(stack, consumer, box, red, green, blue, alpha);
            return;
        }

        Pose3dc sublevelPose = sublevel.renderPose(ClientUtils.partialTick());
        PoseStack.Pose pose = stack.last().copy();
        Quaternionf rotation = new Quaternionf();
        sublevelPose.orientation().get(rotation);
        // Adjusts both the normals and position.
        // This harms the position information, so a copy of the pose for positions is obtained earlier.
        stack.mulPose(rotation);
        PoseStack.Pose normalPose = stack.last();

        renderTransformedLineBox(consumer, pose, normalPose, sublevelPose, box.getMinPosition(), box.getMaxPosition(), red, green, blue, alpha);
    }

    private static void renderTransformedLineBox(VertexConsumer consumer, PoseStack.Pose pose, PoseStack.Pose normalPose, Pose3dc sublevelPose, Vec3 min, Vec3 max, float red, float green, float blue, float alpha) {
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, min.y, min.z, 1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, min.y, min.z, 1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, min.y, min.z, 0.0F, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, max.y, min.z, 0.0F, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, min.y, min.z, 0.0F, 0.0F, 1.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, min.y, max.z, 0.0F, 0.0F, 1.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, min.y, min.z, 0.0F, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, max.y, min.z, 0.0F, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, max.y, min.z, -1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, max.y, min.z, -1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, max.y, min.z, 0.0F, 0.0F, 1.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, max.y, max.z, 0.0F, 0.0F, 1.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, max.y, max.z, 0.0F, -1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, min.y, max.z, 0.0F, -1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, min.y, max.z, 1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, min.y, max.z, 1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, min.y, max.z, 0.0F, 0.0F, -1.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, min.y, min.z, 0.0F, 0.0F, -1.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, min.x, max.y, max.z, 1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, max.y, max.z, 1.0F, 0.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, min.y, max.z, 0.0F, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, max.y, max.z, 0.0F, 1.0F, 0.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, max.y, min.z, 0.0F, 0.0F, 1.0F, red, green, blue, alpha);
        addVertex(consumer, pose, normalPose, sublevelPose, max.x, max.y, max.z, 0.0F, 0.0F, 1.0F, red, green, blue, alpha);
    }

    private static void addVertex(VertexConsumer consumer, PoseStack.Pose pose, PoseStack.Pose normalPose, Pose3dc sublevelPose, double x, double y, double z, float nx, float ny, float nz, float red, float green, float blue, float alpha) {
        Vec3 transformed = sublevelPose.transformPosition(new Vec3(x, y, z));
        consumer.addVertex(pose, (float) transformed.x, (float) transformed.y, (float) transformed.z).setColor(red, green, blue, alpha).setNormal(normalPose, nx, ny, nz);
    }

    public static void applySublevelRotation(PoseStack stack, BoundingBox hitbox) {
        ClientSubLevelAccess sublevel = SableCompanion.INSTANCE.getContainingClient(((WrappedBoundingBox) hitbox).getRawCenter());
        if (sublevel != null) {
            Vec3 center = ((WrappedBoundingBox) hitbox).getRenderCenter().subtract(Minecraft.getInstance().gameRenderer.getMainCamera().getPosition());
            stack.rotateAround(((WrappedBoundingBox) hitbox).getRenderOrientation(), (float) center.x, (float) center.y, (float) center.z);
        }
    }
}
