package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.MillerProgress;
import net.minecraft.block.Blocks;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.network.ServerPlayerInteractionManager;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ServerPlayerInteractionManager.class)
public class MillerSeabedMixin {
    @Shadow protected ServerPlayerEntity player;

    @Redirect(method = "tryBreakBlock", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/world/ServerWorld;removeBlock(Lnet/minecraft/util/math/BlockPos;Z)Z"))
    private boolean rememberBrokenSeabed(ServerWorld world, BlockPos pos, boolean move) {
        boolean seabed = pos.getY() == 62 && World.OVERWORLD.equals(world.getRegistryKey())
                && world.getBlockState(pos).getBlock() == Blocks.STONE
                && MillerProgress.isMillerWorld(world);
        boolean removed = world.removeBlock(pos, move);
        if (removed && seabed) {
            MillerProgress.grant(player, "cobblestone", "break_seabed");
        }
        return removed;
    }
}
