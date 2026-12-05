package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.MillerProgress;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BoatItem;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.CraftingResultSlot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(CraftingResultSlot.class)
public class MillerCraftingMixin {
    @Shadow @Final private PlayerEntity player;

    @Inject(method = "onCrafted(Lnet/minecraft/item/ItemStack;)V", at = @At("HEAD"))
    private void awardCraftedBoat(ItemStack result, CallbackInfo callback) {
        if (result.getItem() instanceof BoatItem && player instanceof ServerPlayerEntity
                && MillerProgress.isMillerWorld((ServerWorld) player.getEntityWorld())) {
            MillerProgress.grant((ServerPlayerEntity) player, "boat", "craft_boat");
        }
    }
}
