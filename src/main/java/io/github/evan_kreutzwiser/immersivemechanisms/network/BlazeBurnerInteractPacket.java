package io.github.evan_kreutzwiser.immersivemechanisms.network;

import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.LitBlazeBurnerBlock;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import io.github.evan_kreutzwiser.immersivemechanisms.mixin.BlockBehaviorInvoker;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record BlazeBurnerInteractPacket(BlockPos pos, boolean mainHand) implements CustomPacketPayload, IHandleablePacket {

    public static final CustomPacketPayload.Type<BlazeBurnerInteractPacket> TYPE = new CustomPacketPayload.Type<>(
            Utils.modLocation("blaze_burner_interaction")
    );

    public static final StreamCodec<ByteBuf, BlazeBurnerInteractPacket> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            BlazeBurnerInteractPacket::pos,
            ByteBufCodecs.BOOL,
            BlazeBurnerInteractPacket::mainHand,
            BlazeBurnerInteractPacket::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(IPayloadContext context) {
        InteractionHand hand = mainHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
        BlockState state = context.player().level().getBlockState(this.pos);
        Block block = state.getBlock();

        if (NetworkUtil.accessIsSafe(this.pos, (ServerPlayer) context.player())) {
            if (block instanceof BlazeBurnerBlock || block instanceof LitBlazeBurnerBlock) {
                ItemInteractionResult result = ((BlockBehaviorInvoker) block).invokeUseItemOn(
                        context.player().getItemInHand(hand),
                        state,
                        context.player().level(),
                        this.pos,
                        context.player(),
                        hand,
                        new BlockHitResult(this.pos.getCenter(), Direction.UP, this.pos, false)
                );
            }
        }
    }
}
