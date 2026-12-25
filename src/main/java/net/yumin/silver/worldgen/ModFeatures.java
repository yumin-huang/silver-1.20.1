package net.yumin.silver.worldgen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.yumin.silver.Silver;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, Silver.MOD_ID);

    public static final DeferredRegister<PlacementModifierType<?>> PLACEMENT_MODIFIERS =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, Silver.MOD_ID);

    public static final RegistryObject<SilverOreFeature> SILVER_ORE =
            FEATURES.register("silver_ore", SilverOreFeature::new);

    public static final RegistryObject<PlacementModifierType<ConfigOrePlacement>> CONFIG_ORE_PLACEMENT =
            PLACEMENT_MODIFIERS.register("config_ore", () -> () -> ConfigOrePlacement.CODEC);

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
        PLACEMENT_MODIFIERS.register(eventBus);
    }
}
