package io.github.evan_kreutzwiser.immersivemechanisms.client.immersive;

import com.hammy275.immersivemc.api.client.immersive.Immersive;
import com.hammy275.immersivemc.api.common.ImmersiveMCMeta;
import com.hammy275.immersivemc.api.common.ImmersiveMCRegistrationEvent;
import io.github.evan_kreutzwiser.immersivemechanisms.ImmersiveMechanisms;

public class Immersives {
    public static final HandCrankImmersive HAND_CRANK_IMMERSIVE = new HandCrankImmersive();

    public static void registerImmersives(ImmersiveMCRegistrationEvent<Immersive<?,?,?>> event) {
        if (ImmersiveMCMeta.instance().compatibleWithAPIVersion(ImmersiveMechanisms.IMMERSIVE_MC_API_VERSION)) {
            event.register(HAND_CRANK_IMMERSIVE);
        }
    }
}
