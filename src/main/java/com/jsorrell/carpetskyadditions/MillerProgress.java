package com.jsorrell.carpetskyadditions;

import com.jsorrell.carpetskyadditions.gen.SkyBlockChunkGenerator;
import net.minecraft.advancement.Advancement;
import net.minecraft.advancement.AdvancementProgress;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;

public final class MillerProgress {
    private MillerProgress() {}

    public static boolean isMillerWorld(ServerWorld world) {
        return world.getChunkManager().getChunkGenerator() instanceof SkyBlockChunkGenerator;
    }

    public static Advancement find(ServerPlayerEntity player, String key) {
        return player.server.getAdvancementLoader().get(new Identifier("skyblock", "progression/" + key));
    }

    public static AdvancementProgress progress(ServerPlayerEntity player, Advancement advancement) {
        return player.getAdvancementTracker().getProgress(advancement);
    }

    public static void grant(ServerPlayerEntity player, String key, String criterion) {
        Advancement advancement = find(player, key);
        if (advancement != null) {
            player.getAdvancementTracker().grantCriterion(advancement, criterion);
        }
    }
}
