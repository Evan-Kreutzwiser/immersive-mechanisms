package io.github.evan_kreutzwiser.immersivemechanisms.client.immersive;

import com.hammy275.immersivemc.api.client.ImmersiveConfigScreenInfo;
import com.hammy275.immersivemc.api.common.hitbox.HitboxInfoFactory;
import com.hammy275.immersivemc.api.common.immersive.ImmersiveHandler;
import com.hammy275.immersivemc.client.immersive.AbstractDragImmersive;
import com.hammy275.immersivemc.client.immersive.info.DragImmersiveInfo;
import com.hammy275.immersivemc.common.immersive.storage.network.impl.NullStorage;
import com.simibubi.create.content.kinetics.crank.HandCrankBlock;
import io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler.ImmersiveHandlers;
import io.github.evan_kreutzwiser.immersivemechanisms.network.TurnHandCrankPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.List;

public class HandCrankImmersive extends AbstractDragImmersive {
    private static final AutoDragSettings settings = new AutoDragSettings(List.of(4), false);

    @Override
    protected void hitboxDragged(DragImmersiveInfo info, int controller, int oldIndex, int newIndex) {
        if (oldIndex < 0 || oldIndex > 3) return;

        int difference = Math.floorMod(newIndex - oldIndex, 4);
        if (difference == 1) {
            PacketDistributor.sendToServer(new TurnHandCrankPacket(info.getBlockPosition(), false));
        } else if (difference == 3) {
            PacketDistributor.sendToServer(new TurnHandCrankPacket(info.getBlockPosition(), true));
        }
    }

    @Override
    public @Nullable AABB getDragHitbox(DragImmersiveInfo info) {
        return info.hitboxes.getLast().getHitbox().asAABB();
    }

    @Override
    protected AutoDragSettings autoDragSettings() {
        return settings;
    }

    @Override
    public DragImmersiveInfo buildInfo(BlockPos pos, Level level) {
        DragImmersiveInfo info = new DragImmersiveInfo(pos);
        Direction facing = level.getBlockState(pos).getValue(HandCrankBlock.FACING);
        Vec3 awayFromSupport = Vec3.atLowerCornerOf(facing.getNormal());
        Vec3 relativeUp;
        if (facing != Direction.UP) {
            relativeUp = new Vec3(0, 0.25, 0);
        } else {
            relativeUp = new Vec3(0.25, 0, 0);
        }
        Vec3 relativeRight = awayFromSupport.cross(relativeUp).normalize().scale(0.25);

        Vec3 crankCenter = pos.getCenter().add(awayFromSupport.scale(-0.1));
        Vec3[] positions = new Vec3[] {
                crankCenter.add(relativeUp).subtract(relativeRight),
                crankCenter.add(relativeUp).add(relativeRight),
                crankCenter.subtract(relativeUp).add(relativeRight),
                crankCenter.subtract(relativeUp).subtract(relativeRight)
        };

        info.hitboxes.addAll(Arrays.stream(positions)
                .map(position -> HitboxInfoFactory.instance().interactHitbox(AABB.ofSize(position, 0.5, 0.5, 0.5)))
                .toList());

        AABB outerBounds = new AABB(info.getBlockPosition()).deflate(awayFromSupport.x * 0.5, awayFromSupport.y * 0.5, awayFromSupport.z * 0.5).move(awayFromSupport.scale(-0.1));
        info.hitboxes.add(HitboxInfoFactory.instance().interactHitbox(outerBounds));

        return info;
    }

    @Override
    public ImmersiveHandler<NullStorage> getHandler() {
        return ImmersiveHandlers.HAND_CRANK_IMMERSIVE_HANDLER;
    }

    @Override
    public @Nullable ImmersiveConfigScreenInfo configScreenInfo() {
        return null;
    }

    @Override
    public boolean isVROnly() {
        return true;
    }
}
