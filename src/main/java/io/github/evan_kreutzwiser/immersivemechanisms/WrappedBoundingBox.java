package io.github.evan_kreutzwiser.immersivemechanisms;

import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Unique;

public interface WrappedBoundingBox {
    // The logical center of the hitbox. When the hitbox is attached to a target
    // within a sublevel, this position is in the sable plot grid.
    @Unique
    Vec3 getRawCenter();

    @Unique
    Quaternionf getRenderOrientation();

    // When within a sable sublevel, return the partial-tick-aware visual center of the hitbox in global space
    @Unique
    Vec3 getRenderCenter();
}
