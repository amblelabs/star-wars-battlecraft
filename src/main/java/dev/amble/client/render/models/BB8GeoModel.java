package dev.amble.client.render.models;

import dev.amble.Battlecraft;
import dev.amble.core.entities.BB8AstromechEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class BB8GeoModel extends GeoModel<BB8AstromechEntity> {
    @Override
    public ResourceLocation getModelResource(BB8AstromechEntity animatable) {
        return Battlecraft.id("geo/bb8.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(BB8AstromechEntity animatable) {
        return Battlecraft.id("textures/entity/astromechs/bb8.png");
    }

    @Override
    public ResourceLocation getAnimationResource(BB8AstromechEntity animatable) {
        return Battlecraft.id("animations/bb8.animation.json");
    }
}
