package com.jsorrell.skyblock.mixin;

import com.jsorrell.skyblock.gen.SkyBlockGenerationSettings;
import net.minecraft.server.dedicated.ServerPropertiesHandler;
import net.minecraft.util.registry.DynamicRegistryManager;
import net.minecraft.world.gen.GeneratorOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GeneratorOptions.class)
public class GeneratorOptionsMixin {

  @Inject(
      method = "fromProperties",
      at = @At("RETURN"),
      cancellable = true)
  private static void addSkyBlockGeneratorOptionWhenLoadingProperties(
      DynamicRegistryManager drm,
      ServerPropertiesHandler.WorldGenProperties worldGenProperties,
      CallbackInfoReturnable<GeneratorOptions> cir) {
    if (SkyBlockGenerationSettings.NAME.equals(worldGenProperties.levelType())) {
        long seed = cir.getReturnValue().getSeed();
      GeneratorOptions generatorOptions = new GeneratorOptions(
          seed,
          worldGenProperties.generateStructures(),
          false,
          SkyBlockGenerationSettings.getSkyBlockDimensionOptionsRegistry(drm, seed)
      );
      cir.setReturnValue(generatorOptions);
    }
  }
}
