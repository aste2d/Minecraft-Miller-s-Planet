package com.jsorrell.carpetskyadditions.advancements.criterion;

import com.jsorrell.carpetskyadditions.gen.SkyBlockChunkGenerator;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.resources.ResourceLocation;
import com.jsorrell.carpetskyadditions.util.SkyAdditionsResourceLocation;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.critereon.PlayerTrigger;

public class SkyAdditionsCriteriaTriggers {
    public static final PlayerTrigger GENERATE_GEODE =
            CriteriaTriggers.register(new PlayerTrigger(new SkyAdditionsResourceLocation("generate_geode")));
    public static final ConvertSpiderTrigger CONVERT_SPIDER = CriteriaTriggers.register(new ConvertSpiderTrigger());
    public static final AllayVexTrigger ALLAY_VEX = CriteriaTriggers.register(new AllayVexTrigger());

    public static final PlayerTrigger BREAK_SEABED =
            CriteriaTriggers.register(new PlayerTrigger(new ResourceLocation("carpetskyadditions", "break_seabed")));
    public static final PlayerTrigger NATURAL_ICE =
            CriteriaTriggers.register(new PlayerTrigger(new ResourceLocation("carpetskyadditions", "natural_ice")));

    public static void bootstrap() {
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (player instanceof ServerPlayer serverPlayer
                    && level.dimension().equals(Level.OVERWORLD)
                    && serverPlayer.serverLevel().getChunkSource().getGenerator() instanceof SkyBlockChunkGenerator
                    && pos.getY() == SkyBlockChunkGenerator.FLOOR_Y
                    && state.is(Blocks.STONE)
                    && level.getFluidState(pos.above()).is(FluidTags.WATER)) {
                BREAK_SEABED.trigger(serverPlayer);
            }
        });
    }
}
