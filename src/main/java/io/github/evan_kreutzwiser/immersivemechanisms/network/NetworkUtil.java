package io.github.evan_kreutzwiser.immersivemechanisms.network;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;

public class NetworkUtil {
    // Prevent exploits and accidental invalid world accesses
    public static boolean accessIsSafe(BlockPos pos, ServerPlayer player) {
        return player.level().isLoaded(pos) && player.distanceToSqr(pos.getCenter()) < 256;
    }
}
