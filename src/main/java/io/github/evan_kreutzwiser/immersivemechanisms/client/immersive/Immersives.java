package io.github.evan_kreutzwiser.immersivemechanisms.client.immersive;

import com.hammy275.immersivemc.api.client.ImmersiveClientConstants;
import com.hammy275.immersivemc.api.client.ImmersiveClientLogicHelpers;
import com.hammy275.immersivemc.api.client.immersive.*;
import com.hammy275.immersivemc.api.common.ImmersiveMCMeta;
import com.hammy275.immersivemc.api.common.ImmersiveMCRegistrationEvent;
import com.simibubi.create.content.kinetics.saw.SawBlock;
import com.simibubi.create.content.kinetics.saw.SawBlockEntity;
import io.github.evan_kreutzwiser.immersivemechanisms.ImmersiveMechanisms;
import io.github.evan_kreutzwiser.immersivemechanisms.immersive_handler.ImmersiveHandlers;
import net.minecraft.client.Minecraft;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.Objects;

public class Immersives {
    public static final HandCrankImmersive HAND_CRANK_IMMERSIVE = new HandCrankImmersive();

    public static final BuiltImmersive<?,?,?> SAW_IMMERSIVE = ImmersiveBuilder.create(ImmersiveHandlers.SAW_HANDLER)
            .shouldDisableRightClicksWhenInteractionsDisabled(false)
            .setPositioningMode(HitboxPositioningMode.TOP_LITERAL)
            .setShouldRenderItemGuideFunction((renderState, index) -> index == 0)
            .addHitbox(RelativeHitboxInfoBuilder.createItemInput((BuiltImmersiveInfo<?> info) -> {
                BlockState state = Minecraft.getInstance().level.getBlockState(info.getBlockPosition());
                SawBlockEntity blockEntity = (SawBlockEntity) Objects.requireNonNull(Minecraft.getInstance().level.getBlockEntity(info.getBlockPosition()));
                boolean alongX = state.getValue(SawBlock.AXIS_ALONG_FIRST_COORDINATE);
                int flip = (state.getValue(SawBlock.FLIPPED) ^ blockEntity.getTheoreticalSpeed() < 0) ? -1 : 1;
                return alongX ? new Vec3(0, -3.0/16, -0.35 * flip) : new Vec3(-0.35 * flip, -3.0/16, 0);
            }, 0.25).build())
            .addHitbox(RelativeHitboxInfoBuilder.createItemInput((BuiltImmersiveInfo<?> info) -> {
                BlockState state = Minecraft.getInstance().level.getBlockState(info.getBlockPosition());
                boolean alongX = state.getValue(SawBlock.AXIS_ALONG_FIRST_COORDINATE);
                int flip = state.getValue(SawBlock.FLIPPED) ? -1 : 1;
                return alongX ? new Vec3(0.2 * flip, -3.0/16, 0) : new Vec3(0, -3.0/16, 0.2 * flip);
            }, 0.25).build())
            .setHitboxInteractHandler((info, player, slots, hand, modifierPressed) -> {
                ImmersiveClientLogicHelpers.instance().sendSwapPacket(info.getBlockPosition(), slots, hand, modifierPressed);
                return ImmersiveClientConstants.instance().defaultCooldown();
            })
            .setVROnly(true)
            .setNoDragHitbox()
            .build();

    public static void registerImmersives(ImmersiveMCRegistrationEvent<Immersive<?,?,?>> event) {
        if (ImmersiveMCMeta.instance().compatibleWithAPIVersion(ImmersiveMechanisms.IMMERSIVE_MC_API_VERSION)) {
            event.register(HAND_CRANK_IMMERSIVE);
            event.register(SAW_IMMERSIVE);
        }
    }
}
