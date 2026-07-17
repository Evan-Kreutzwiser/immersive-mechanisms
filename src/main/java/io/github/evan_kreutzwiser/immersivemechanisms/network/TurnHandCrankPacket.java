package io.github.evan_kreutzwiser.immersivemechanisms.network;

import com.simibubi.create.content.kinetics.crank.HandCrankBlockEntity;
import com.simibubi.create.content.kinetics.crank.ValveHandleBlockEntity;
import io.github.evan_kreutzwiser.immersivemechanisms.Utils;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record TurnHandCrankPacket(BlockPos pos, boolean reversed) implements CustomPacketPayload, IHandleablePacket {

    public static final CustomPacketPayload.Type<TurnHandCrankPacket> TYPE = new CustomPacketPayload.Type<>(Utils.modLocation("turn_hand_crank"));

    public static final StreamCodec<ByteBuf, TurnHandCrankPacket> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC,
            TurnHandCrankPacket::pos,
            ByteBufCodecs.BOOL,
            TurnHandCrankPacket::reversed,
            TurnHandCrankPacket::new
    );

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public void handle(IPayloadContext context) {
        if (NetworkUtil.accessIsSafe(this.pos, (ServerPlayer) context.player())) {
            BlockEntity entity = context.player().level().getBlockEntity(this.pos);
            if (entity instanceof HandCrankBlockEntity crank) crank.turn(this.reversed);
            else if (entity instanceof ValveHandleBlockEntity handle) handle.activate(reversed);
        }
    }
}
