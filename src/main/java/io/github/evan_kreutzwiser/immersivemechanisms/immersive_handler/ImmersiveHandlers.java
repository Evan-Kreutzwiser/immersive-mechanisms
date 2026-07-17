package io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler;

import com.hammy275.immersivemc.api.common.ImmersiveMCMeta;
import com.hammy275.immersivemc.api.common.ImmersiveMCRegistrationEvent;
import com.hammy275.immersivemc.api.common.immersive.ImmersiveHandler;
import io.github.evan_kreutzwiser.immersivemechanisms.ImmersiveMechanisms;
import io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler.create.HandCrankHandler;
import io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler.create.SawHandler;

public class ImmersiveHandlers {
    public static final HandCrankHandler HAND_CRANK_IMMERSIVE_HANDLER = new HandCrankHandler();

    public static final SawHandler SAW_HANDLER = new SawHandler();

    public static void registerHandlers(ImmersiveMCRegistrationEvent<ImmersiveHandler<?>> event) {
        if(ImmersiveMCMeta.instance().compatibleWithAPIVersion(ImmersiveMechanisms.IMMERSIVE_MC_API_VERSION)) {
            event.register(HAND_CRANK_IMMERSIVE_HANDLER);
            event.register(SAW_HANDLER);
        } else {
            ImmersiveMechanisms.LOGGER.warn("Current version of ImmersiveMC is not compatible with API version {}.\n" +
                    "Some Immersive Mechanisms features will not function.", ImmersiveMechanisms.IMMERSIVE_MC_API_VERSION);
        }
    }
}
