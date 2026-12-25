package net.yumin.silver.worldgen;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.yumin.silver.Config;

/** Vanilla ore generation, with the vein size and air exposure chance taken from the config file. */
public class SilverOreFeature extends Feature<OreConfiguration> {
    public SilverOreFeature() {
        super(OreConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        OreConfiguration configuration = new OreConfiguration(
                context.config().targetStates,
                Config.VEIN_SIZE.get(),
                Config.AIR_EXPOSURE_DISCARD_CHANCE.get().floatValue()
        );
        return Feature.ORE.place(configuration, context.level(), context.chunkGenerator(), context.random(), context.origin());
    }
}
