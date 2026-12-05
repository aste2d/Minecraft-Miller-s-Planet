package com.jsorrell.carpetskyadditions.advancements.criterion;

import com.jsorrell.carpetskyadditions.gen.SkyBlockChunkGenerator;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.advancements.triggers.PlayerTrigger;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class SkyAdditionsCriteriaTriggers {
    public static final PlayerTrigger BREAK_SEABED = new PlayerTrigger();
    public static final PlayerTrigger NATURAL_ICE = new PlayerTrigger();
    public static final GenerateGeodeTrigger GENERATE_GEODE = new GenerateGeodeTrigger();
    public static final ConvertSpiderTrigger CONVERT_SPIDER = new ConvertSpiderTrigger();
    public static final AllayVexTrigger ALLAY_VEX = new AllayVexTrigger();
    public static final BreezeRodTrialSpawnerTrigger ACTIVATE_TRIAL_SPAWNER = new BreezeRodTrialSpawnerTrigger();
    public static final CreakingHeartTrigger CREAKING_HEART = new CreakingHeartTrigger();
    public static final DeadBushToBushTrigger DEAD_BUSH_TO_BUSH = new DeadBushToBushTrigger();


    public static void registerAll() {
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:break_seabed", BREAK_SEABED);
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:natural_ice", NATURAL_ICE);
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:generate_geode", GENERATE_GEODE);
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:convert_spider", CONVERT_SPIDER);
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:allay_vex", ALLAY_VEX);
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:activate_trial_spawner", ACTIVATE_TRIAL_SPAWNER);
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:creaking_heart", CREAKING_HEART);
        Registry.register(BuiltInRegistries.TRIGGER_TYPES, "carpetskyadditions:bush", DEAD_BUSH_TO_BUSH);

        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (player instanceof ServerPlayer serverPlayer
                    && level.dimension().equals(Level.OVERWORLD)
                    && serverPlayer.level().getChunkSource().getGenerator() instanceof SkyBlockChunkGenerator
                    && pos.getY() == SkyBlockChunkGenerator.FLOOR_Y
                    && state.is(Blocks.STONE)
                    && level.getFluidState(pos.above()).is(FluidTags.WATER)) {
                BREAK_SEABED.trigger(serverPlayer);
            }
        });

    }
}
