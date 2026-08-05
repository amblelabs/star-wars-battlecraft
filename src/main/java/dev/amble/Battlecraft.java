package dev.amble;

import dev.amble.core.BattlecraftEntityTypes;
import dev.amble.core.entities.BB8AstromechEntity;
import dev.amble.core.entities.BB9EAstromechEntity;
import dev.amble.core.entities.C3POAstromechEntity;
import dev.amble.core.entities.R2D2AstromechEntity;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.ResourceLocation;

import net.minecraft.world.entity.ai.attributes.Attributes;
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
		BattlecraftEntityTypes.init();
		registerEntityAttributes();
	}

	public static void registerEntityAttributes() {
		FabricDefaultAttributeRegistry.register(BattlecraftEntityTypes.R2D2_ASTROMECH_ENTITY_TYPE, R2D2AstromechEntity.createMobAttributes());
		FabricDefaultAttributeRegistry.register(BattlecraftEntityTypes.C3PO_ASTROMECH_ENTITY_TYPE, C3POAstromechEntity.createMobAttributes());
		FabricDefaultAttributeRegistry.register(BattlecraftEntityTypes.BB8_ASTROMECH_ENTITY_TYPE, BB8AstromechEntity.createMobAttributes());
		FabricDefaultAttributeRegistry.register(BattlecraftEntityTypes.BB9E_ASTROMECH_ENTITY_TYPE, BB9EAstromechEntity.createMobAttributes());
	}
}
