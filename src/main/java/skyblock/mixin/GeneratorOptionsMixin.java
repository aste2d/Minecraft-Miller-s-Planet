package skyblock.mixin;

import net.minecraft.world.gen.GeneratorOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import skyblock.SkyBlockUtils;

import java.util.Properties;

@Mixin(GeneratorOptions.class)
public class GeneratorOptionsMixin {
    @Inject(method = "fromProperties", at = @At("RETURN"), cancellable = true)
    private static void addSkyblockGeneratorOptionWhenLoadingProperties(Properties properties, CallbackInfoReturnable<GeneratorOptions> cir) {
        if ("skyblock".equals(properties.getProperty("level-type"))) {
        GeneratorOptions defaults = cir.getReturnValue();
        long seed = defaults.getSeed();
        boolean generateStructures = defaults.shouldGenerateStructures();
            GeneratorOptions generatorOptions = new GeneratorOptions(seed, generateStructures, false, GeneratorOptions.method_28608(SkyBlockUtils.getSkyblockSimpleRegistry(seed), SkyBlockUtils.createOverworldGenerator(seed)));
            cir.setReturnValue(generatorOptions);
        }
    }
}
