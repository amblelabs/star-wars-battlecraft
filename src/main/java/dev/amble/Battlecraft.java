package dev.amble;

import dev.amble.core.BattlecraftEntityTypes;
import dev.amble.core.data.Astromech;
import dev.amble.core.data.DynamicAstromechRegistry;
import dev.amble.core.entities.*;
import dev.amble.core.networking.AstromechRegistrySyncPayload;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerConfigurationNetworking;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

public class Battlecraft implements ModInitializer {
	public static final String MOD_ID = "battlecraft";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}

	@Override
	public void onInitialize() {
		BattlecraftEntityTypes.init();
		DynamicAstromechRegistry.init();
		initNetworking();
		registerEntityAttributes();
	}

	public static void registerEntityAttributes() {
		FabricDefaultAttributeRegistry.register(BattlecraftEntityTypes.ASTROMECH_ENTITY_TYPE, AstromechEntity.createMobAttributes());
	}

	public void initNetworking() {
		PayloadTypeRegistry.configurationS2C().register(
				AstromechRegistrySyncPayload.TYPE,
				AstromechRegistrySyncPayload.CODEC
		);

		ServerConfigurationConnectionEvents.CONFIGURE.register((handler, server) -> {
			if (ServerConfigurationNetworking.canSend(handler, AstromechRegistrySyncPayload.TYPE)) {
				Registry<Astromech> registry = server.registryAccess().registryOrThrow(DynamicAstromechRegistry.ASTROMECH_REGISTRY_KEY);

				Map<ResourceLocation, Astromech> syncMap = new HashMap<>();
				registry.keySet().forEach(key -> {
					Astromech data = registry.get(key);
					if (data != null) {
						syncMap.put(key, data);
					}
				});

				ServerConfigurationNetworking.send(handler, new AstromechRegistrySyncPayload(syncMap));
			}
		});
	}
}
