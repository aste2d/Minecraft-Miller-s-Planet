package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.MillerProgress;
import net.minecraft.block.BlockState;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerWorld.class)
public class MillerFreezingMixin {
    @Redirect(method = "tickChunk", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/world/ServerWorld;setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;)Z", ordinal = 0))
    private boolean observeNaturalIce(ServerWorld world, BlockPos pos, BlockState ice) {
        boolean placed = world.setBlockState(pos, ice);
        if (placed && MillerProgress.isMillerWorld(world)) {
            for (ServerPlayerEntity player : world.getPlayers()) {
                if (!player.isSpectator()
                        && player.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 256) {
                    MillerProgress.grant(player, "natural_ice", "water_freezes");
                }
            }
        }
        return placed;
    }
}
