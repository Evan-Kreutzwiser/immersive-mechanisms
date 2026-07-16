package io.github.evan_kreutzwiser.immersivemechanisms.client.ticker;

import net.minecraft.world.entity.player.Player;
import org.vivecraft.api.data.VRPose;
import org.vivecraft.api.data.VRPoseHistory;

public abstract class AbstractTicker {

    public void tick(Player player, VRPose pose, VRPoseHistory history) {}
}
