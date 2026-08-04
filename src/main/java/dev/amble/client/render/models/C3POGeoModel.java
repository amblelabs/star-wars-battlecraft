package dev.amble.client.render.models;

import dev.amble.Battlecraft;
import dev.amble.core.entities.C3POAstromechEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class C3POGeoModel extends GeoModel<C3POAstromechEntity> {
    @Override
    public ResourceLocation getModelResource(C3POAstromechEntity animatable) {
        return Battlecraft.id("geo/c3po.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(C3POAstromechEntity animatable) {
        return Battlecraft.id("textures/entity/astromechs/c3po.png");
    }

    @Override
    public ResourceLocation getAnimationResource(C3POAstromechEntity animatable) {
        return Battlecraft.id("animations/c3po.animation.json");
    }
}
