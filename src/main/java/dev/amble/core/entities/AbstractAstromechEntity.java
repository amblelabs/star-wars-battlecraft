package dev.amble.core.entities;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoAnimatable;

public abstract class AbstractAstromechEntity extends PathfinderMob implements GeoAnimatable {
    protected AbstractAstromechEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new RandomStrollGoal(this, 1.0d, 1));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 2.0f));
    }
}
