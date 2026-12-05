package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.criterion.SkyAdditionsCriteriaTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.properties.Half;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public class TrapdoorPlacementMixin {
    @Inject(method = "place", at = @At("RETURN"))
    private void awardNetherTrapdoor(BlockPlaceContext context, CallbackInfoReturnable<InteractionResult> cir) {
        if (!cir.getReturnValue().consumesAction()
                || !(context.getPlayer() instanceof ServerPlayer player)
                || !context.getLevel().dimension().equals(Level.NETHER)) {
            return;
        }
        var trapdoor = context.getLevel().getBlockState(context.getClickedPos().above());
        if (trapdoor.is(BlockTags.WOODEN_TRAPDOORS)
                && trapdoor.getValue(TrapDoorBlock.HALF) == Half.TOP
                && !trapdoor.getValue(TrapDoorBlock.OPEN)) {
            SkyAdditionsCriteriaTriggers.NETHER_TRAPDOOR.trigger(player);
        }
    }
}
