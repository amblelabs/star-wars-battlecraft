package dev.amble.client;

import dev.amble.client.render.models.*;
import dev.amble.core.BattlecraftEntityTypes;
import dev.amble.core.networking.AstromechRegistrySyncPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientConfigurationNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BattlecraftClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        initClientNetworking();
        registerEntityRenderers();
    }

    public static void registerEntityRenderers() {
        EntityRendererRegistry.register(BattlecraftEntityTypes.ASTROMECH_ENTITY_TYPE, context -> new GeoEntityRenderer<>(context, new AstromechGeoModel()));
    }

    public void initClientNetworking() {
        ClientConfigurationNetworking.registerGlobalReceiver(AstromechRegistrySyncPayload.TYPE, (payload, context) -> {
            context.client().execute(() -> {
                ClientAstromechCache.updateCache(payload.registryData());
            });
        });

        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            client.execute(ClientAstromechCache::clear);
        });
    }
}
