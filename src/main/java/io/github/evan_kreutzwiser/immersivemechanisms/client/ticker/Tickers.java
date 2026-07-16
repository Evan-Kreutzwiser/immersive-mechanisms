package io.github.evan_kreutzwiser.immersivemechanisms.client.ticker;

import net.minecraft.world.entity.player.Player;
import org.vivecraft.api.client.VRClientAPI;

import java.util.List;

public class Tickers {

    private static final VRClientAPI VR = VRClientAPI.instance();

    private static final List<AbstractTicker> CLIENT_TICKERS = List.of(
            new FuelBlazeBurnerTicker()
    );

    public static void clientTick(Player player) {
        if (!VR.isVRActive() || player == null) return;

        for (AbstractTicker ticker : CLIENT_TICKERS) {
            ticker.tick(player, VR.getPostTickWorldPose(), VR.getHistoricalVRPoses());
        }
    }
}
