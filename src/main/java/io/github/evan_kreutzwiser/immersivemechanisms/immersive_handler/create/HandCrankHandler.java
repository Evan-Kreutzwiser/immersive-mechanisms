package io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler.create;

import com.hammy275.immersivemc.api.common.immersive.ImmersiveHandler;
import com.hammy275.immersivemc.api.common.immersive.ItemSwapAmount;
import com.hammy275.immersivemc.common.immersive.storage.network.impl.NullStorage;
import com.simibubi.create.content.kinetics.crank.HandCrankBlock;
import com.simibubi.create.content.kinetics.crank.ValveHandleBlock;
import io.github.evan_kreutzwiser.immersivemechanisms.Config;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class HandCrankHandler implements ImmersiveHandler<NullStorage> {

    @Override
    public NullStorage makeInventoryContents(ServerPlayer serverPlayer, BlockPos blockPos) {
        return getEmptyNetworkStorage();
    }

    @Override
    public NullStorage getEmptyNetworkStorage() {
        return new NullStorage();
    }

    @Override
    public void swap(int i, InteractionHand interactionHand, BlockPos blockPos, ServerPlayer serverPlayer, ItemSwapAmount itemSwapAmount) {
        // No-op
    }

    @Override
    public boolean isDirtyForClientSync(ServerPlayer serverPlayer, BlockPos blockPos) {
        return false;
    }

    @Override
    public boolean isValidBlock(BlockPos blockPos, Level level) {
        Block block = level.getBlockState(blockPos).getBlock();
        return block instanceof HandCrankBlock || block instanceof ValveHandleBlock;
    }

    @Override
    public boolean enabledInConfig(Player player) {
        return Config.HAND_CRANK_ENABLED.get();
    }

    @Override
    public boolean clientAuthoritative() {
        return true;
    }

    @Override
    public ResourceLocation getID() {
        return Utils.modLocation("create_hand_crank");
    }
}
