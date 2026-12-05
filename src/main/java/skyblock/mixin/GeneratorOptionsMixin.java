package skyblock.mixin;

import net.minecraft.util.registry.DynamicRegistryManager;
import net.minecraft.util.registry.Registry;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.GeneratorOptions;
import net.minecraft.world.gen.chunk.ChunkGeneratorSettings;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import skyblock.SkyBlockUtils;

import java.util.Properties;

@Mixin(GeneratorOptions.class)
public class GeneratorOptionsMixin {
    @Inject(method = "fromProperties", at = @At("RETURN"), cancellable = true)
    @SuppressWarnings("unused")
    private static void addSkyblockGeneratorOptionWhenLoadingProperties(DynamicRegistryManager drm, Properties properties, CallbackInfoReturnable<GeneratorOptions> cir) {
        if ("skyblock".equals(properties.getProperty("level-type"))) {
        GeneratorOptions defaults = cir.getReturnValue();
        long seed = defaults.getSeed();
        boolean generateStructures = defaults.shouldGenerateStructures();
        Registry<DimensionType> dimensionTypeRegistry = drm.get(Registry.DIMENSION_TYPE_KEY);
        Registry<Biome> biomeRegistry = drm.get(Registry.BIOME_KEY);
        Registry<ChunkGeneratorSettings> settingsRegistry = drm.get(Registry.NOISE_SETTINGS_WORLDGEN);
            GeneratorOptions generatorOptions = new GeneratorOptions(seed, generateStructures, false, GeneratorOptions.method_28608(dimensionTypeRegistry, SkyBlockUtils.getSkyblockSimpleRegistry(dimensionTypeRegistry, biomeRegistry, settingsRegistry, seed), SkyBlockUtils.createOverworldGenerator(biomeRegistry, settingsRegistry, seed)));
            cir.setReturnValue(generatorOptions);
        }
    }
}
