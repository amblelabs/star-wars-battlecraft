package dev.amble.client;

import dev.amble.client.render.entities.AstromechGeoRenderer;
import dev.amble.client.render.models.*;
import dev.amble.core.BattlecraftEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class BattlecraftClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerEntityRenderers();
    }

    public static void registerEntityRenderers() {
        EntityRendererRegistry.register(BattlecraftEntityTypes.ASTROMECH_ENTITY_TYPE, context ->
                new AstromechGeoRenderer<>(context, new AstromechGeoModel()));
    }
}
