package dev.amble.client;

import dev.amble.client.render.entities.AstromechRenderer;
import dev.amble.client.render.models.BB8GeoModel;
import dev.amble.client.render.models.BB9EGeoModel;
import dev.amble.client.render.models.C3POGeoModel;
import dev.amble.client.render.models.R2D2GeoModel;
import dev.amble.core.BattlecraftEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class BattlecraftClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerEntityRenderers();
    }

    public static void registerEntityRenderers() {
        EntityRendererRegistry.register(BattlecraftEntityTypes.R2D2_ASTROMECH_ENTITY_TYPE, context -> new AstromechRenderer(context, new R2D2GeoModel()));
        EntityRendererRegistry.register(BattlecraftEntityTypes.C3PO_ASTROMECH_ENTITY_TYPE, context -> new AstromechRenderer(context, new C3POGeoModel()));
        EntityRendererRegistry.register(BattlecraftEntityTypes.BB8_ASTROMECH_ENTITY_TYPE, context -> new AstromechRenderer(context, new BB8GeoModel()));
        EntityRendererRegistry.register(BattlecraftEntityTypes.BB9E_ASTROMECH_ENTITY_TYPE, context -> new AstromechRenderer(context, new BB9EGeoModel()));
    }
}
