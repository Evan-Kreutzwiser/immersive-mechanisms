package io.github.evan_kreutzwiser.immersivemechanisms;

import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<Boolean> HAND_CRANK_ENABLED = BUILDER
            .comment("Enables VR immersive for create's hand crank")
            .define("hand_crank_enabled", true);

    public static final ModConfigSpec.ConfigValue<Boolean> SAW_ENABLED = BUILDER
            .comment("Enables VR immersive for create's mechanical saw")
            .define("saw_enabled", true);

    public static final ModConfigSpec.ConfigValue<Boolean> FUEL_BLAZE_BURNER_ENABLED = BUILDER
            .comment("Enables VR immersive for hand-feeding fuel to blaze burners")
            .define("fuel_blaze_burner_enabled", true);

    static final ModConfigSpec SPEC = BUILDER.build();
}
