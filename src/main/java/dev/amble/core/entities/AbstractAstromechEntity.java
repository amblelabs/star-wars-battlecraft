package dev.amble.core.entities;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoAnimatable;

public abstract class AbstractAstromechEntity extends Mob implements GeoAnimatable {
    protected AbstractAstromechEntity(EntityType<? extends Mob> entityType, Level level) {
        super(entityType, level);
    }
}
