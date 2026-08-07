package dev.amble.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.amble.Battlecraft;
import net.fabricmc.fabric.api.client.model.loading.v1.FabricBakedModelManager;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class LightsaberItemRenderer implements BuiltinItemRendererRegistry.DynamicItemRenderer {

    @Override
    public void render(ItemStack stack, ItemDisplayContext mode, PoseStack matrices, MultiBufferSource vertexConsumers, int light, int overlay) {
        matrices.pushPose();
        matrices.translate(0.5, 0.5, 0.5);

        Minecraft mc = Minecraft.getInstance();
        ItemRenderer itemRenderer = mc.getItemRenderer();

        ResourceLocation hiltModelId = Battlecraft.id("item/lightsaber_hilt");

        BakedModel hiltModel = mc.getModelManager().getModel(hiltModelId);

        if (hiltModel != null) {
            itemRenderer.render(
                    stack,
                    mode,
                    false,
                    matrices,
                    vertexConsumers,
                    light,
                    overlay,
                    hiltModel
            );
        }

        Vec3 bladeBase = new Vec3(0.0D, 0D, 0.0D);
        Vec3 bladeTip = new Vec3(0.0D, 1.6D, 0.0D);

        LaserRenderer.renderLocalLaser(
                matrices,
                vertexConsumers,
                bladeBase,
                bladeTip,
                0.05f,
                0.0f, 0.9f, 1.0f,
                1.0f
        );

        matrices.popPose();
    }
}