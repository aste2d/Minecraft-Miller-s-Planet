package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.gen.SkyBlockChunkGenerator;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.NetherPortalBlock;
import net.minecraft.world.level.portal.DimensionTransition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NetherPortalBlock.class)
public class NetherPortalBlockMixin {
    @Unique
    private static final ResourceLocation MILLERS_PLANET_LAVA_GIFT = ResourceLocation.fromNamespaceAndPath("skyblock", "progression/lava_bucket");

    @Inject(method = "getPortalDestination", at = @At("HEAD"), cancellable = true)
    private void requireLavaGift(
            ServerLevel level, Entity entity, BlockPos portalPos, CallbackInfoReturnable<DimensionTransition> cir) {
        if (level.dimension().equals(Level.NETHER)
                || !(level.getChunkSource().getGenerator() instanceof SkyBlockChunkGenerator)) {
            return;
        }

        AdvancementHolder gift = level.getServer().getAdvancements().get(MILLERS_PLANET_LAVA_GIFT);
        if (gift == null) {
            return;
        }

        boolean locked = false;
        for (Entity passenger : entity.getSelfAndPassengers().toList()) {
            if (passenger instanceof ServerPlayer player && !player.getAdvancements().getOrStartProgress(gift).isDone()) {
                player.sendSystemMessage(Component.translatableWithFallback(
                        "advancements.millersplanet.portal.locked",
                        "Receive a lava bucket as a gift from a smith before entering the Nether."), true);
                locked = true;
            }
        }
        if (locked) {
            cir.setReturnValue(null);
        }
    }
}
