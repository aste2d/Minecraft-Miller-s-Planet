package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.MillerProgress;
import net.minecraft.block.BlockState;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.enums.BlockHalf;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public class MillerTrapdoorMixin {
    @Inject(method = "place(Lnet/minecraft/item/ItemPlacementContext;)Lnet/minecraft/util/ActionResult;", at = @At("RETURN"))
    private void awardBuildingUnderTrapdoor(ItemPlacementContext context, CallbackInfoReturnable<ActionResult> callback) {
        if (!callback.getReturnValue().isAccepted()
                || !(context.getPlayer() instanceof ServerPlayerEntity)
                || !World.NETHER.equals(context.getWorld().getRegistryKey())) {
            return;
        }
        BlockState trapdoor = context.getWorld().getBlockState(context.getBlockPos().up());
        if (trapdoor.getBlock() instanceof TrapdoorBlock
                && trapdoor.getBlock() != net.minecraft.block.Blocks.IRON_TRAPDOOR
                && trapdoor.get(TrapdoorBlock.HALF) == BlockHalf.TOP && !trapdoor.get(TrapdoorBlock.OPEN)
                && MillerProgress.isMillerWorld((ServerWorld) context.getWorld())) {
            MillerProgress.grant((ServerPlayerEntity) context.getPlayer(), "trapdoor", "build_under_trapdoor");
        }
    }
}
