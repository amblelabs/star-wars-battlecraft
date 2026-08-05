package dev.amble.datagen.providers;

import dev.amble.Battlecraft;
import dev.amble.core.data.Astromech;
import dev.amble.core.data.DynamicAstromechRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class AstromechDataPackProvider extends FabricDynamicRegistryProvider {

    public AstromechDataPackProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        makeDroid(entries, "r2d2", 0.2d, Items.CROSSBOW);
        makeDroid(entries, "c3po", 0.1d, Items.BOW);
        makeDroid(entries, "bb8", 0.2d, Items.FLINT_AND_STEEL);
        makeDroid(entries, "bb9e", 0.2d, Items.FLINT_AND_STEEL);
    }

    private void makeDroid(Entries entries, String name, double speed, Item... items) {
        ResourceKey<Astromech> droidKey = ResourceKey.create(DynamicAstromechRegistry.ASTROMECH_REGISTRY_KEY,
                Battlecraft.id(name));

        Astromech droid = new Astromech(Battlecraft.id("geo/entity/astromechs/" + name + ".geo.json"),
                Battlecraft.id("textures/entity/astromechs/" + name + ".png"),
                Battlecraft.id("animations/entity/astromechs/" + name + ".animation.json"),
                0.3d,
                List.of(items));
        entries.add(droidKey, droid);
    }

    @Override
    public String getName() {
        return "Battlecraft Astromech Types Provider";
    }
}
