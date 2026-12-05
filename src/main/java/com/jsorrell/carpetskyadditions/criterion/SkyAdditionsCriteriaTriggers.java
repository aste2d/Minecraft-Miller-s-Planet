package com.jsorrell.carpetskyadditions.criterion;

import com.jsorrell.carpetskyadditions.gen.SkyBlockChunkGenerator;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.advancements.CriteriaTriggers;

public class SkyAdditionsCriteriaTriggers {
    public static final GenerateGeodeTrigger GENERATE_GEODE = new GenerateGeodeTrigger();
    public static final ConvertSpiderTrigger CONVERT_SPIDER = new ConvertSpiderTrigger();
    public static final AllayVexTrigger ALLAY_VEX = new AllayVexTrigger();

    public static final PlayerTrigger BREAK_SEABED = new PlayerTrigger(new ResourceLocation("carpetskyadditions", "break_seabed"));
    public static final PlayerTrigger NATURAL_ICE = new PlayerTrigger(new ResourceLocation("carpetskyadditions", "natural_ice"));

    public static final PlayerTrigger CRAFT_BOAT = new PlayerTrigger(new ResourceLocation("carpetskyadditions", "craft_boat"));

    public static final PlayerTrigger NETHER_TRAPDOOR = new PlayerTrigger(new ResourceLocation("carpetskyadditions", "nether_trapdoor"));

    public static void registerAll() {
        CriteriaTriggers.register(NETHER_TRAPDOOR);
        CriteriaTriggers.register(CRAFT_BOAT);
        CriteriaTriggers.register(BREAK_SEABED);
        CriteriaTriggers.register(NATURAL_ICE);
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (player instanceof ServerPlayer serverPlayer
                    && level.dimension().equals(Level.OVERWORLD)
                    && level instanceof net.minecraft.server.level.ServerLevel serverLevel
                    && serverLevel.getChunkSource().getGenerator() instanceof SkyBlockChunkGenerator
                    && pos.getY() == SkyBlockChunkGenerator.FLOOR_Y
                    && state.is(Blocks.STONE)
                    && level.getFluidState(pos.above()).is(FluidTags.WATER)) {
                BREAK_SEABED.trigger(serverPlayer);
            }
        });
        CriteriaTriggers.register(GENERATE_GEODE);
        CriteriaTriggers.register(CONVERT_SPIDER);
        CriteriaTriggers.register(ALLAY_VEX);
    }
}
