package io.github.evan_kreutzwiser.immersivemechanisms;

import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Unique;

public interface WrappedBoundingBox {
    @Unique
    Vec3 getRawCenter();

    @Unique
    Quaternionf getRenderOrientation();

    @Unique
    Vec3 getRenderCenter();
}
