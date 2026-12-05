package com.jsorrell.skyblock.mixin;

import java.util.Properties;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.util.registry.DynamicRegistryManager;
import net.minecraft.util.registry.Registry;
import net.minecraft.util.registry.SimpleRegistry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;

import com.jsorrell.skyblock.gen.SkyBlockGenerationSettings;

@Mixin(GeneratorOptions.class)
public class GeneratorOptionsMixin {

  @Inject(
      method = "fromProperties",
      at = @At("RETURN"),
      cancellable = true)
  private static void addSkyBlockGeneratorOptionWhenLoadingProperties(
      DynamicRegistryManager drm,
      Properties properties,
      CallbackInfoReturnable<GeneratorOptions> cir) {
    if (SkyBlockGenerationSettings.NAME.equals(properties.getProperty("level-type"))) {
        GeneratorOptions defaults = cir.getReturnValue();
        long seed = defaults.getSeed();
        boolean generateStructures = defaults.shouldGenerateStructures();
        Registry<DimensionType> dimensionTypeRegistry = drm.get(Registry.DIMENSION_TYPE_KEY);
        Registry<Biome> biomeRegistry = drm.get(Registry.BIOME_KEY);
        Registry<ChunkGeneratorSettings> settingsRegistry = drm.get(Registry.CHUNK_GENERATOR_SETTINGS_KEY);
      SimpleRegistry<DimensionOptions> dimensionOptions =
          SkyBlockGenerationSettings.getSkyBlockDimensionOptions(
              dimensionTypeRegistry, biomeRegistry, settingsRegistry, seed);
      GeneratorOptions generatorOptions =
          new GeneratorOptions(seed, generateStructures, false, dimensionOptions);
      cir.setReturnValue(generatorOptions);
    }
  }
}
