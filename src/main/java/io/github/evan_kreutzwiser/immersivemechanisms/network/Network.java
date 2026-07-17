package io.github.evan_kreutzwiser.immersivemechanisms.network;

import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.handling.IPayloadHandler;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import org.jetbrains.annotations.NotNull;

public class Network {
    public static void registerPackets(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                TurnHandCrankPacket.TYPE,
                TurnHandCrankPacket.STREAM_CODEC,
                new ServerPacketHandler<>()
        );

        registrar.playToServer(
                BlazeBurnerInteractPacket.TYPE,
                BlazeBurnerInteractPacket.STREAM_CODEC,
                new ServerPacketHandler<>()
        );
    }

    static class ServerPacketHandler<T extends IHandleablePacket> implements IPayloadHandler<T> {

        public void handle(T packet, @NotNull IPayloadContext context) {
            packet.handle(context);
        }
    }
}