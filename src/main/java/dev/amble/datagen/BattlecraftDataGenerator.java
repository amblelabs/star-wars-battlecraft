package dev.amble.datagen;

import dev.amble.Battlecraft;
import dev.amble.core.data.astromech.Astromech;
import dev.amble.core.data.astromech.DynamicAstromechRegistry;
import dev.amble.core.data.tools.AstromechTools;
import dev.amble.core.data.tools.DynamicToolRegistry;
import dev.amble.core.entities.AstromechEntity;
import dev.amble.datagen.providers.AstromechDataPackProvider;
import dev.amble.datagen.providers.AstromechToolsDataPackProvider;
import dev.amble.datagen.providers.BattlecraftLanguageProvider;
import dev.amble.datagen.providers.BattlecraftModelProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class BattlecraftDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(AstromechToolsDataPackProvider::new);
		pack.addProvider(BattlecraftLanguageProvider::new);
		pack.addProvider(AstromechDataPackProvider::new);
		pack.addProvider(BattlecraftModelProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(DynamicToolRegistry.TOOL_REGISTRY_KEY, BattlecraftDataGenerator::bootstrapTools);
		registryBuilder.add(DynamicAstromechRegistry.ASTROMECH_REGISTRY_KEY, BattlecraftDataGenerator::bootstrapAstromechs);
	}

	private static void bootstrapTools(BootstrapContext<AstromechTools> context) {
		registerTool(context, "r2d2_lighter", Items.FLINT_AND_STEEL, "r2d2_lighter", "lighter");
		registerTool(context, "bb9e_gun", Items.CROSSBOW, "bb9e_gun", "gun");
		registerTool(context, "c3po_information_unit", Items.CONDUIT, "c3po_inform", "info");
		registerTool(context, "bb8_scanner", Items.LIGHT_BLUE_STAINED_GLASS_PANE, "bb8_scanner", "scanner");
		registerTool(context, "r2d2_mining_laser", Items.STONE_PICKAXE, "r2d2_mining_laser", "mining_laser");
	}

	private static void bootstrapAstromechs(BootstrapContext<Astromech> context) {
		HolderGetter<AstromechTools> toolLookup = context.lookup(DynamicToolRegistry.TOOL_REGISTRY_KEY);

		registerDroid(context, "r2d2", false, toolLookup, "r2d2_lighter", "r2d2_mining_laser");
		registerDroid(context, "c3po", true, toolLookup, "c3po_information_unit");
		registerDroid(context, "bb8", false, toolLookup, "bb8_scanner");
		registerDroid(context, "bb9e", false, toolLookup, "bb9e_gun");
	}

	private static void registerTool(BootstrapContext<AstromechTools> context, String name, Item item, String animName, String actionId) {
		ResourceKey<AstromechTools> key = ResourceKey.create(DynamicToolRegistry.TOOL_REGISTRY_KEY, Battlecraft.id(name));
		context.register(key, new AstromechTools(
				name,
				item,
				Battlecraft.id("animation/entity/astromechs/" + animName + ".animation.json"),
				actionId
		));
	}

	private static void registerDroid(BootstrapContext<Astromech> context, String name, boolean isEmissive, HolderGetter<AstromechTools> toolLookup, String... toolNames) {
		ResourceKey<Astromech> key = ResourceKey.create(DynamicAstromechRegistry.ASTROMECH_REGISTRY_KEY, Battlecraft.id(name));

		List<Holder<AstromechTools>> tools = Arrays.stream(toolNames)
				.map(toolName -> ResourceKey.create(DynamicToolRegistry.TOOL_REGISTRY_KEY, Battlecraft.id(toolName)))
				.map(toolLookup::getOrThrow)
				.map(ref -> (Holder<AstromechTools>) ref)
				.toList();

		context.register(key, new Astromech(
				Battlecraft.id("geo/entity/astromechs/" + name + ".geo.json"),
				Battlecraft.id("textures/entity/astromechs/" + name + ".png"),
				Battlecraft.id("animations/entity/astromechs/" + name + ".animation.json"),
				0.3d,
				isEmissive,
				tools
		));
	}

}
