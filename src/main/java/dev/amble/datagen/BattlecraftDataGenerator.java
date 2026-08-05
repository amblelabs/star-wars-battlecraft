package dev.amble.datagen;

import dev.amble.core.data.DynamicAstromechRegistry;
import dev.amble.datagen.providers.AstromechDataPackProvider;
import dev.amble.datagen.providers.BattlecraftLanguageProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataGenerator;

public class BattlecraftDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(AstromechDataPackProvider::new);
		pack.addProvider(BattlecraftLanguageProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(DynamicAstromechRegistry.ASTROMECH_REGISTRY_KEY, context -> {});
	}
}
