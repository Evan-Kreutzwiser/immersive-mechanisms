package io.github.evan_kreutzwiser.immersivemechanisms.client.ticker;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import org.vivecraft.api.data.VRBodyPartData;
import org.vivecraft.api.data.VRPose;
import org.vivecraft.api.data.VRPoseHistory;

public abstract class AbstractHandTicker extends AbstractTicker {

    public void tick(Player player, VRPose pose, VRPoseHistory history) {
        for (InteractionHand hand : InteractionHand.values()) {
            tick(player, hand, pose.getHand(hand), history);
        }
    }

    public void tick(Player player, InteractionHand hand, VRBodyPartData handPose, VRPoseHistory history) {}

}
