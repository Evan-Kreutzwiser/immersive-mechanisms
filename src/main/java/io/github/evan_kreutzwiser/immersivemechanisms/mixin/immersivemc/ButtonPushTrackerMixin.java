package io.github.evan_kreutzwiser.immersivemechanisms.mixin.immersivemc;

import com.hammy275.immersivemc.common.config.CommonConstants;
import com.hammy275.immersivemc.common.vr.VRRumble;
import com.hammy275.immersivemc.mixin.ButtonBlockMixin;
import com.hammy275.immersivemc.server.ticker.hand.ButtonPushTicker;
import dev.ryanhcode.sable.companion.SableCompanion;
import dev.ryanhcode.sable.companion.SubLevelAccess;
import io.github.evan_kreutzwiser.immersivemechanisms.ImmersiveMechanisms;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.vivecraft.api.data.VRBodyPartData;
import org.vivecraft.api.data.VRPoseHistory;

@Mixin(ButtonPushTicker.class)
public class ButtonPushTrackerMixin {

    @Inject(method = "tickHand", at = @At("HEAD"))
    private static void immersivemechanisms$tickHand(Player player, InteractionHand hand, VRBodyPartData handData, VRPoseHistory poseHistory, CallbackInfo ci) {
        SubLevelAccess sublevel = SableCompanion.INSTANCE.getContaining(player.level(), handData.getPos());
        if (sublevel != null) {
            ImmersiveMechanisms.LOGGER.info("Hand pose contains a sublevel! ({})", handData.getPos());

            Vec3 local = sublevel.logicalPose().transformPositionInverse(handData.getPos());
            BlockState state = player.level().getBlockState(BlockPos.containing(local));
            ImmersiveMechanisms.LOGGER.info("     Block at position: {}", state.getBlock().getName());
        }
    }

    @Inject(method = "tickHand", at = @At("HEAD"))
    private static void immersivemechanisms$tickHandWrapper(Player player, InteractionHand hand, VRBodyPartData handData, VRPoseHistory poseHistory, CallbackInfo ci) {

        Iterable<? extends SubLevelAccess> sublevels = Utils.getSurroundingSublevels(handData.getPos(), 0.5);

        for (SubLevelAccess level : sublevels) {
            Vec3 handPos = level.logicalPose().transformPositionInverse(handData.getPos());
            BlockPos pos = BlockPos.containing(handPos);
            BlockState state = player.level().getBlockState(pos);

            // Logic duplicated from ImmersiveMC
            if (state.getBlock() instanceof ButtonBlock && !state.getValue(ButtonBlock.POWERED)) {
                ButtonBlock button = (ButtonBlock) state.getBlock();
                VoxelShape shape = state.getShape(player.level(), pos,
                        CollisionContext.of(player));
                // Start and end vectors need to be slightly different, so we just give a bit extra on the y axis
                BlockHitResult res = shape.clip(
                        handPos.add(0, -0.01, 0),
                        handPos.add(0, 0.01, 0),
                        pos);
                if (res != null && res.getBlockPos().equals(pos)) {
                    button.press(state, player.level(), pos, null);
                    ((ButtonBlockMixin) button).immersiveMC$playButtonSound(null, player.level(), pos, true);
                    VRRumble.rumbleIfVR(player, hand, CommonConstants.vibrationTimeWorldInteraction);
                }
            }
        }
    }
}
