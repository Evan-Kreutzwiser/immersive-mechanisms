package io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler.create;

import com.hammy275.immersivemc.api.common.immersive.ImmersiveHandler;
import com.hammy275.immersivemc.api.common.immersive.ItemSwapAmount;
import com.hammy275.immersivemc.common.immersive.storage.network.impl.NullStorage;
import com.simibubi.create.content.kinetics.saw.SawBlock;
import com.simibubi.create.content.kinetics.saw.SawBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.filtering.FilteringBehaviour;
import io.github.evan_kreutzwiser.immersivemechanisms.Config;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class SawHandler implements ImmersiveHandler<NullStorage> {
    @Override
    public NullStorage makeInventoryContents(ServerPlayer player, BlockPos pos) {
        return getEmptyNetworkStorage();
    }

    @Override
    public NullStorage getEmptyNetworkStorage() {
        return new NullStorage();
    }

    @Override
    public void swap(int slot, InteractionHand hand, BlockPos pos, ServerPlayer player, ItemSwapAmount amount) {
        ItemStack handStack = player.getItemInHand(hand);
        if (player.level().getBlockEntity(pos) instanceof SawBlockEntity sawEntity) {
            if (slot == 0) {
                if (handStack.isEmpty()) {
                    player.setItemInHand(hand, sawEntity.inventory.getStackInSlot(0));
                    sawEntity.inventory.clear();
                    sawEntity.sendData();
                } else {
                    player.setItemInHand(hand, sawEntity.inventory.insertItem(0, handStack, false));
                }
            } else {
                sawEntity.getBehaviour(FilteringBehaviour.TYPE).onShortInteract(player, hand, Direction.UP, new BlockHitResult(pos.getCenter(), Direction.UP, pos, true));
            }
        }
    }

    @Override
    public boolean isDirtyForClientSync(ServerPlayer player, BlockPos pos) {
        return false;
    }

    @Override
    public boolean isValidBlock(BlockPos pos, Level level) {
        BlockState state = level.getBlockState(pos);
        return state.getBlock() instanceof SawBlock && state.getValue(SawBlock.FACING) == Direction.UP;
    }

    @Override
    public boolean enabledInConfig(Player player) {
        return Config.SAW_ENABLED.get();
    }

    @Override
    public boolean clientAuthoritative() {
        return true;
    }

    @Override
    public ResourceLocation getID() {
        return Utils.modLocation("create_horizontal_saw");
    }
}
