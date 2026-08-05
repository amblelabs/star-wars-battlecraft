package dev.amble.datagen.providers;

import dev.amble.core.data.tools.DynamicToolRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class AstromechToolsDataPackProvider extends FabricDynamicRegistryProvider {

    public AstromechToolsDataPackProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.addAll(registries.lookupOrThrow(DynamicToolRegistry.TOOL_REGISTRY_KEY));
    }

    @Override
    public String getName() {
        return "Battlecraft Astromech Tools Types Provider";
    }
}
