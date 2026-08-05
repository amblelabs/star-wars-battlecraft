package dev.amble.datagen.providers;

import dev.amble.core.BattlecraftEntityTypes;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class BattlecraftLanguageProvider extends FabricLanguageProvider {
    public BattlecraftLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(BattlecraftEntityTypes.R2D2_ASTROMECH_ENTITY_TYPE, "R2D2");
        translationBuilder.add(BattlecraftEntityTypes.C3PO_ASTROMECH_ENTITY_TYPE, "C3PO");
        translationBuilder.add(BattlecraftEntityTypes.BB8_ASTROMECH_ENTITY_TYPE, "BB8");
        translationBuilder.add(BattlecraftEntityTypes.BB9E_ASTROMECH_ENTITY_TYPE, "BB9E");
    }
}
