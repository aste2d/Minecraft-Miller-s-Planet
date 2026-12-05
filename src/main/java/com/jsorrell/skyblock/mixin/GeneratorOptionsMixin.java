package com.jsorrell.skyblock.mixin;

import com.jsorrell.skyblock.gen.SkyBlockGenerationSettings;
import net.minecraft.util.registry.DynamicRegistryManager;
import net.minecraft.world.gen.GeneratorOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Properties;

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
      GeneratorOptions x = new GeneratorOptions(
          seed,
          generateStructures,
          false,
          SkyBlockGenerationSettings.getSkyBlockDimensionOptionsRegistry(drm, seed)
      );
      cir.setReturnValue(x);
    }
  }
}
