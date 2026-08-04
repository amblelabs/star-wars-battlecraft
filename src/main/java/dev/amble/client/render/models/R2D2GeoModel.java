package dev.amble.client.render.models;

import dev.amble.Battlecraft;
import dev.amble.core.entities.R2D2AstromechEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class R2D2GeoModel extends GeoModel<R2D2AstromechEntity> {
    @Override
    public ResourceLocation getModelResource(R2D2AstromechEntity animatable) {
        return Battlecraft.id("geo/r2d2.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(R2D2AstromechEntity animatable) {
        return Battlecraft.id("textures/entity/astromechs/r2d2.png");
    }

    @Override
    public ResourceLocation getAnimationResource(R2D2AstromechEntity animatable) {
        return Battlecraft.id("animations/r2d2.animation.json");
    }
}
