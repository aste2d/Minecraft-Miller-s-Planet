package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.advancements.criterion.SkyAdditionsCriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerLevel.class)
public class ServerLevelMixin {
    private static final int ICE_OBSERVATION_RADIUS = 16;

    @Redirect(
            method = "tickPrecipitation",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;setBlockAndUpdate(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z",
                    ordinal = 0))
    private boolean onWaterFreezes(
            ServerLevel level, BlockPos pos, BlockState ice) {
        boolean placed = level.setBlockAndUpdate(pos, ice);
        if (placed) {
            Vec3 center = Vec3.atCenterOf(pos);
            for (var player : level.players()) {
                if (!player.isSpectator()
                        && player.distanceToSqr(center) <= ICE_OBSERVATION_RADIUS * ICE_OBSERVATION_RADIUS) {
                    SkyAdditionsCriteriaTriggers.NATURAL_ICE.trigger(player);
                }
            }
        }
        return placed;
    }
}
