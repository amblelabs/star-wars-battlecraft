package dev.amble.core.data.astromech;

import dev.amble.Battlecraft;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class DynamicAstromechRegistry {
    public static final ResourceKey<Registry<Astromech>> ASTROMECH_REGISTRY_KEY =
            ResourceKey.createRegistryKey(Battlecraft.id("astromechs"));

    public static void init() {
        DynamicRegistries.registerSynced(ASTROMECH_REGISTRY_KEY, Astromech.CODEC, DynamicRegistries.SyncOption.SKIP_WHEN_EMPTY);
    }
}
