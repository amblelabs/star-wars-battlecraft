package dev.amble.client.render.entities;

import dev.amble.client.render.models.R2D2GeoModel;
import dev.amble.core.entities.AbstractAstromechEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class AstromechRenderer extends GeoEntityRenderer<AbstractAstromechEntity> {
    public AstromechRenderer(EntityRendererProvider.Context renderManager, GeoModel model) {
        super(renderManager, model);
    }
}
