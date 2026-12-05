package com.jsorrell.carpetskyadditions.mixin;

import com.jsorrell.carpetskyadditions.MillerProgress;
import net.minecraft.advancement.Advancement;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Entity.class)
public class MillerTravelMixin {
    @Redirect(method = "tickNetherPortal", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/Entity;moveToWorld(Lnet/minecraft/server/world/ServerWorld;)Lnet/minecraft/entity/Entity;"))
    private Entity requireGift(Entity entity, ServerWorld destination) {
        if (entity instanceof ServerPlayerEntity && World.NETHER.equals(destination.getRegistryKey())) {
            ServerPlayerEntity player = (ServerPlayerEntity) entity;
            if (MillerProgress.isMillerWorld((ServerWorld) player.getEntityWorld())) {
                Advancement gift = MillerProgress.find(player, "lava_bucket");
                if (gift != null && !MillerProgress.progress(player, gift).isDone()) {
                    player.sendMessage(Text.translatable("Receive a gifted lava bucket to unlock the Nether."), true);
                    return entity;
                }
            }
        }
        return entity.moveToWorld(destination);
    }
}
