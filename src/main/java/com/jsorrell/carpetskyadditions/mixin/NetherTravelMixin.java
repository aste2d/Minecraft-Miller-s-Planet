package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.gen.SkyBlockChunkGenerator;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Entity.class)
public class NetherTravelMixin {
    @Unique
    private static final ResourceLocation MILLERS_PLANET_LAVA_GIFT = new ResourceLocation("skyblock", "progression/lava_bucket");

    @Redirect(
            method = "handleNetherPortal",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;changeDimension(Lnet/minecraft/server/level/ServerLevel;)Lnet/minecraft/world/entity/Entity;"))
    private Entity requireLavaGift(Entity entity, ServerLevel destination) {
        if (!destination.dimension().equals(Level.NETHER)
                || !(entity.level() instanceof ServerLevel source)
                || !(source.getChunkSource().getGenerator() instanceof SkyBlockChunkGenerator)) {
            return entity.changeDimension(destination);
        }
        AdvancementHolder gift = source.getServer().getAdvancements().get(MILLERS_PLANET_LAVA_GIFT);
        if (gift != null) {
            for (Entity passenger : entity.getSelfAndPassengers().toList()) {
                if (passenger instanceof ServerPlayer player && !player.getAdvancements().getOrStartProgress(gift).isDone()) {
                    player.sendSystemMessage(Component.translatableWithFallback(
                            "advancements.millersplanet.portal.locked",
                            "Receive a lava bucket as a gift from a smith before entering the Nether."), true);
                    return null;
                }
            }
        }
        return entity.changeDimension(destination);
    }
}
