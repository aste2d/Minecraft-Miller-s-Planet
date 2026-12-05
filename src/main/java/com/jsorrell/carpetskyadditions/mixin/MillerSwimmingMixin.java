package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.MillerProgress;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.criterion.CriterionProgress;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public class MillerSwimmingMixin {
    @Inject(method = "playerTick", at = @At("TAIL"))
    private void checkOceanProgress(CallbackInfo callback) {
        ServerPlayerEntity player = (ServerPlayerEntity) (Object) this;
        ServerWorld world = (ServerWorld) player.getEntityWorld();
        BlockPos feet = new BlockPos(player.getX(), player.getY(), player.getZ());
        if (feet.getY() > 64 || !World.OVERWORLD.equals(world.getRegistryKey())
                || !MillerProgress.isMillerWorld(world)) {
            return;
        }
        FluidState water = world.getFluidState(feet);
        if (feet.getY() >= 63 && water.getFluid() == Fluids.WATER) {
            MillerProgress.grant(player, "go_down", "is_low");
        }
        if (feet.getY() <= 62 && water.getFluid() == Fluids.FLOWING_WATER) {
            Advancement descent = MillerProgress.find(player, "cobblestone");
            if (descent != null) {
                CriterionProgress broken = MillerProgress.progress(player, descent).getCriterionProgress("break_seabed");
                if (broken != null && broken.isObtained()) {
                    MillerProgress.grant(player, "cobblestone", "follow_water");
                }
            }
        }
    }
}
