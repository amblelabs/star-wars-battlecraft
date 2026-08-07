package dev.amble;

import dev.amble.core.BattlecraftBlockEntityTypes;
import dev.amble.core.BattlecraftBlocks;
import dev.amble.core.BattlecraftEntityTypes;
import dev.amble.core.BattlecraftItems;
import dev.amble.core.data.astromech.Astromech;
import dev.amble.core.data.astromech.DynamicAstromechRegistry;
import dev.amble.core.data.tools.AstromechActions;
import dev.amble.core.data.tools.AstromechTools;
import dev.amble.core.data.tools.DynamicToolRegistry;
import dev.amble.core.entities.*;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Battlecraft implements ModInitializer {
	public static final String MOD_ID = "battlecraft";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		AstromechActions.registerAll();
		DynamicToolRegistry.init();
		BattlecraftEntityTypes.init();
		DynamicAstromechRegistry.init();
		BattlecraftItems.init();
		BattlecraftBlocks.init();
		BattlecraftBlockEntityTypes.init();
		registerEntityAttributes();
	}

	public static void registerEntityAttributes() {
		FabricDefaultAttributeRegistry.register(BattlecraftEntityTypes.ASTROMECH_ENTITY_TYPE, AstromechEntity.createMobAttributes());
	}
}
