package dev.amble.client.render.models;

import dev.amble.Battlecraft;
import dev.amble.client.ClientAstromechCache;
import dev.amble.core.data.Astromech;
import dev.amble.core.entities.AstromechEntity;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class AstromechGeoModel extends GeoModel<AstromechEntity> {
    private static final ResourceLocation FALLBACK_MODEL = Battlecraft.id("geo/entity/astromechs/r2d2.geo.json");
    private static final ResourceLocation FALLBACK_TEX = Battlecraft.id("textures/entity/astromechs/r2d2.png");
    private static final ResourceLocation FALLBACK_ANIM = Battlecraft.id("animations/entity/astromechs/r2d2.animation.json");

    @Override
    public ResourceLocation getModelResource(AstromechEntity animatable) {
        return animatable.getAstromechConfig()
                .map(Astromech::modelLocation)
                .orElse(FALLBACK_MODEL);
    }

    @Override
    public ResourceLocation getTextureResource(AstromechEntity entity) {
        ResourceLocation profileId = entity.getProfileLocation();
        Astromech config = ClientAstromechCache.get(profileId);

        return config != null ? config.textureLocation() : FALLBACK_TEX;
    }

    @Override
    public ResourceLocation getAnimationResource(AstromechEntity animatable) {
        return animatable.getAstromechConfig()
                .map(Astromech::animationLocation)
                .orElse(FALLBACK_ANIM);
    }
}