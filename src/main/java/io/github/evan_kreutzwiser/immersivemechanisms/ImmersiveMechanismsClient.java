package io.github.evan_kreutzwiser.immersivemechanisms;

import com.hammy275.immersivemc.api.client.ImmersiveMCClientRegistration;
import com.hammy275.immersivemc.api.common.ImmersiveMCMeta;
import io.github.evan_kreutzwiser.immersivemechanisms.client.immersive.Immersives;
import io.github.evan_kreutzwiser.immersivemechanisms.client.ticker.Tickers;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = ImmersiveMechanisms.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ImmersiveMechanisms.MODID, value = Dist.CLIENT)
public class ImmersiveMechanismsClient {
    public ImmersiveMechanismsClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        ImmersiveMechanisms.LOGGER.info("HELLO FROM CLIENT SETUP");
        ImmersiveMechanisms.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    static void onClientTick(ClientTickEvent.Post event) {
        Tickers.clientTick(Minecraft.getInstance().player);
    }
}
