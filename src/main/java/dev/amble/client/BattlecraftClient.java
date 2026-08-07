package dev.amble.client;

import dev.amble.Battlecraft;
import dev.amble.client.render.LaserRenderer;
import dev.amble.client.render.LightsaberItemRenderer;
import dev.amble.client.render.entities.AstromechGeoRenderer;
import dev.amble.client.render.entities.LaserProjectileRenderer;
import dev.amble.client.render.models.*;
import dev.amble.core.BattlecraftEntityTypes;
import dev.amble.core.BattlecraftItems;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

public class BattlecraftClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        registerEntityRenderers();
        BuiltinItemRendererRegistry.INSTANCE.register(BattlecraftItems.LIGHTSABER.asItem(), new LightsaberItemRenderer());
        ModelLoadingPlugin.register(pluginContext -> {
            pluginContext.addModels(Battlecraft.id("item/lightsaber_hilt"));
        });
    }

    public static void registerEntityRenderers() {
        EntityRendererRegistry.register(BattlecraftEntityTypes.ASTROMECH_ENTITY_TYPE, context ->
                new AstromechGeoRenderer<>(context, new AstromechGeoModel()));
        EntityRendererRegistry.register(BattlecraftEntityTypes.LASER_PROJECTILE_ENTITY_TYPE, LaserProjectileRenderer::new);
    }
}