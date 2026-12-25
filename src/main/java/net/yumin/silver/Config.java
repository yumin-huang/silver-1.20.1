package net.yumin.silver;

import net.minecraftforge.common.ForgeConfigSpec;

/** Ore generation settings, saved in config/silver-common.toml. */
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    static {
        BUILDER.comment(
                "Silver ore generation. Changes only affect chunks generated afterwards.",
                "On a multiplayer server, only the server's file is used."
        ).push("ore");
    }

    public static final ForgeConfigSpec.BooleanValue ENABLED = BUILDER
            .comment("Generate silver ore in the Overworld")
            .define("enabled", true);

    public static final ForgeConfigSpec.IntValue VEINS_PER_CHUNK = BUILDER
            .comment("Vein placement attempts per chunk")
            .defineInRange("veinsPerChunk", 3, 0, 256);

    public static final ForgeConfigSpec.IntValue VEIN_SIZE = BUILDER
            .comment("Vein size, the same setting vanilla ores use. It is not an exact number of blocks")
            .defineInRange("veinSize", 3, 1, 64);

    public static final ForgeConfigSpec.IntValue MIN_Y = BUILDER
            .comment("Lowest height. Veins follow a triangular distribution, most common halfway between minY and maxY")
            .defineInRange("minY", -58, -2032, 2031);

    public static final ForgeConfigSpec.IntValue MAX_Y = BUILDER
            .comment("Highest height")
            .defineInRange("maxY", -8, -2032, 2031);

    public static final ForgeConfigSpec.DoubleValue AIR_EXPOSURE_DISCARD_CHANCE = BUILDER
            .comment("Chance to skip an ore block that would touch air. 1.0 means silver is never exposed in caves")
            .defineInRange("airExposureDiscardChance", 0.95, 0.0, 1.0);

    static {
        BUILDER.pop();
    }

    public static final ForgeConfigSpec SPEC = BUILDER.build();
}
