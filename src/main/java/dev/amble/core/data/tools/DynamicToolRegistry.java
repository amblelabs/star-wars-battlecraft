package dev.amble.core.data.tools;

import dev.amble.Battlecraft;
import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public class DynamicToolRegistry {
    public static final ResourceKey<Registry<AstromechTools>> TOOL_REGISTRY_KEY =
            ResourceKey.createRegistryKey(Battlecraft.id("astromech_tool"));

    public static void init() {
        DynamicRegistries.registerSynced(TOOL_REGISTRY_KEY, AstromechTools.CODEC, DynamicRegistries.SyncOption.SKIP_WHEN_EMPTY);
    }
}
