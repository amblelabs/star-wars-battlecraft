package dev.amble.client.render.entities;

import dev.amble.client.render.renderlayers.ConditionalGlowingLayer;
import dev.amble.core.entities.AstromechEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AstromechGeoRenderer<T extends AstromechEntity> extends GeoEntityRenderer<T> {

    public AstromechGeoRenderer(EntityRendererProvider.Context context, GeoModel<T> model) {
        super(context, model);
        this.addRenderLayer(new ConditionalGlowingLayer<>(this));
    }
}
