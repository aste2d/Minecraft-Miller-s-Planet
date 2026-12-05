package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.advancements.criterion.SkyAdditionsCriteriaTriggers;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerLevel.class)
public class ServerLevelMixin {
    private static final int ICE_OBSERVATION_RADIUS = 16;

    @WrapOperation(
            method = "tickPrecipitation",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;setBlockAndUpdate(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z",
                    ordinal = 0))
    private boolean onWaterFreezes(
            ServerLevel level, BlockPos pos, BlockState ice, Operation<Boolean> original) {
        boolean placed = original.call(level, pos, ice);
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
