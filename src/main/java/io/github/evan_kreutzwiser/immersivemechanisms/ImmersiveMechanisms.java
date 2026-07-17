package io.github.evan_kreutzwiser.immersivemechanisms;

import com.hammy275.immersivemc.api.common.ImmersiveMCRegistration;
import io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler.ImmersiveHandlers;
import io.github.evan_kreutzwiser.immersivemechanisms.network.Network;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.common.NeoForge;

@Mod(ImmersiveMechanisms.MODID)
public class ImmersiveMechanisms {
    public static final String MODID = "immersivemechanisms";
    public static final String IMMERSIVE_MC_API_VERSION = "4.0";

    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ImmersiveMechanisms(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(Network::registerPackets);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ImmersiveMechanisms) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        ImmersiveMCRegistration.instance().addImmersiveHandlerRegistrationHandler(ImmersiveHandlers::registerHandlers);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
