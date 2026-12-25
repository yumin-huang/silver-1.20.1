package net.yumin.silver.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.placement.*;
import net.yumin.silver.Config;

import java.util.stream.Stream;

/** Picks vein positions using the count and height range from the config file. */
public class ConfigOrePlacement extends PlacementModifier {
    public static final ConfigOrePlacement INSTANCE = new ConfigOrePlacement();
    public static final Codec<ConfigOrePlacement> CODEC = Codec.unit(INSTANCE);

    @Override
    public Stream<BlockPos> getPositions(PlacementContext context, RandomSource random, BlockPos pos) {
        if (!Config.ENABLED.get()) return Stream.empty();

        int minY = Math.min(Config.MIN_Y.get(), Config.MAX_Y.get());
        int maxY = Math.max(Config.MIN_Y.get(), Config.MAX_Y.get());
        PlacementModifier height = HeightRangePlacement.triangle(VerticalAnchor.absolute(minY), VerticalAnchor.absolute(maxY));

        return CountPlacement.of(Config.VEINS_PER_CHUNK.get()).getPositions(context, random, pos)
                .flatMap(p -> InSquarePlacement.spread().getPositions(context, random, p))
                .flatMap(p -> height.getPositions(context, random, p));
    }

    @Override
    public PlacementModifierType<?> type() {
        return ModFeatures.CONFIG_ORE_PLACEMENT.get();
    }
}
