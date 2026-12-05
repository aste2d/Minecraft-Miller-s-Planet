package com.jsorrell.carpetskyadditions.advancements.criterion;

import com.jsorrell.carpetskyadditions.gen.SkyBlockChunkGenerator;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import com.jsorrell.carpetskyadditions.mixin.CriteriaTriggersAccessor;
import com.jsorrell.carpetskyadditions.util.SkyAdditionsResourceLocation;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.advancements.critereon.PlayerTrigger;

public class SkyAdditionsCriteriaTriggers {
    public static final PlayerTrigger GENERATE_GEODE = register("generate_geode", new PlayerTrigger());
    public static final ConvertSpiderTrigger CONVERT_SPIDER = register("convert_spider", new ConvertSpiderTrigger());
    public static final AllayVexTrigger ALLAY_VEX = register("allay_vex", new AllayVexTrigger());

    private static <T extends CriterionTrigger<?>> T register(String name, T trigger) {
        ResourceLocation resourceLocation = new SkyAdditionsResourceLocation(name);

        if (CriteriaTriggersAccessor.getCriteria().putIfAbsent(resourceLocation, trigger) != null) {
            throw new IllegalArgumentException("Duplicate criterion id " + resourceLocation);
        } else {
            return trigger;
        }
    }

    public static final PlayerTrigger BREAK_SEABED =
            register("break_seabed", new PlayerTrigger());
    public static final PlayerTrigger NATURAL_ICE =
            register("natural_ice", new PlayerTrigger());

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
