package io.github.evan_kreutzwiser.immersivemechanisms.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public interface IHandleablePacket extends CustomPacketPayload {
    void handle(IPayloadContext context);
}
