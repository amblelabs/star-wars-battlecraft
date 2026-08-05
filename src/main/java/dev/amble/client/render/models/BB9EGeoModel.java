package dev.amble.client.render.models;

import dev.amble.Battlecraft;
import dev.amble.core.entities.BB9EAstromechEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BB9EGeoModel extends GeoModel<BB9EAstromechEntity> {
    @Override
    public ResourceLocation getModelResource(BB9EAstromechEntity animatable) {
        return Battlecraft.id("geo/bb9e.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BB9EAstromechEntity animatable) {
        return Battlecraft.id("textures/entity/astromechs/bb9e.png");
    }

    @Override
    public ResourceLocation getAnimationResource(BB9EAstromechEntity animatable) {
        return Battlecraft.id("animations/bb9e.animation.json");
    }
}
