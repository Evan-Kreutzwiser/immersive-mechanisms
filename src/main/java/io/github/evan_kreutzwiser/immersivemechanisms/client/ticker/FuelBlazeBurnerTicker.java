package io.github.evan_kreutzwiser.immersivemechanisms.client.ticker;

import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import io.github.evan_kreutzwiser.immersivemechanisms.Config;
import io.github.evan_kreutzwiser.immersivemechanisms.ImmersiveMechanisms;
import io.github.evan_kreutzwiser.immersivemechanisms.network.BlazeBurnerInteractPacket;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.PacketDistributor;
import org.vivecraft.api.client.VRClientAPI;
import org.vivecraft.api.data.VRBodyPart;
import org.vivecraft.api.data.VRBodyPartData;
import org.vivecraft.api.data.VRPoseHistory;

public class FuelBlazeBurnerTicker extends AbstractHandTicker {

    // Hand must be removed from the block before this can be triggered again
    private boolean activatedMain = false;
    private boolean activatedOffhand = false;

    public void tick(Player player, InteractionHand hand, VRBodyPartData handData, VRPoseHistory poseHistory) {

        BlockPos pos = BlockPos.containing(handData.getPos());
        if (Config.FUEL_BLAZE_BURNER_ENABLED.get() && player.level().getBlockState(pos).getBlock() instanceof BlazeBurnerBlock) {
            ItemStack stack = player.getItemInHand(hand);
            if (!stack.isEmpty() && !activated(hand) && handData.getPos().closerThan(pos.getCenter().add(0,0.1, 0), 0.35)) {
                setActivated(hand, true);
                PacketDistributor.sendToServer(new BlazeBurnerInteractPacket(pos, hand == InteractionHand.MAIN_HAND));
                if (VRClientAPI.instance().isVRActive()) {
                    VRClientAPI.instance().triggerHapticPulse(VRBodyPart.fromInteractionHand(hand), 0.3f);
                }
            }
        } else {
            setActivated(hand, false);
        }
    }

    private boolean activated(InteractionHand hand) {
        return hand == InteractionHand.MAIN_HAND ? activatedMain : activatedOffhand;
    }

    private void setActivated(InteractionHand hand, boolean value) {
        if (hand == InteractionHand.MAIN_HAND) activatedMain = value;
        else activatedOffhand = value;
    }
}
