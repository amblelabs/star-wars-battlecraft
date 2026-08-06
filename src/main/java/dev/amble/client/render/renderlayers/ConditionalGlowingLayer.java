package dev.amble.client.render.renderlayers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.amble.client.util.IHasEmissive;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.AutoGlowingGeoLayer;

/**
 * @apiNote This `ConditionalGlowingLayer` is intended for checking whether an Astromech
 * has emission or not, using the `IHasEmissive` interface.
 * @param <T> GeoAnimatable
 * @author Loqor
 */
public class ConditionalGlowingLayer<T extends GeoAnimatable> extends AutoGlowingGeoLayer<T> {
    public ConditionalGlowingLayer(GeoRenderer<T> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, T animatable, BakedGeoModel bakedModel, @Nullable RenderType renderType, MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        if (animatable instanceof IHasEmissive emissive) {
            if (!emissive.isEmissive())
                return;
        }

        super.render(poseStack, animatable, bakedModel, renderType, bufferSource, buffer, partialTick, packedLight, packedOverlay);
    }
}
