package dev.amble.core.entities.goals;

import dev.amble.core.BattlecraftEntityTypes;
import dev.amble.core.entities.AstromechEntity;
import dev.amble.core.entities.LaserProjectileEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.projectile.Projectile;

import java.util.EnumSet;
import java.util.List;

public class DroidAttackGoal extends Goal implements IDynamicLifecycleGoal {
    private final AstromechEntity astromechEntity;
    private final double speedModifier;
    private final int attackInterval;
    private final float laserSpeed;
    private final float attackRadiusSqr;

    private LivingEntity target;
    private int seeTime;
    private int attackTime;

    public DroidAttackGoal(AstromechEntity astromechEntity, double speedModifier, int attackIntervalTicks, float attackRadiusBlocks, float laserSpeed) {
        this.astromechEntity = astromechEntity;
        this.speedModifier = speedModifier;
        this.attackInterval = attackIntervalTicks;
        this.laserSpeed = laserSpeed;
        this.attackRadiusSqr = attackRadiusBlocks * attackRadiusBlocks;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (this.shouldBeRemoved()) {
            return false;
        }

        if (this.target != null && this.target.isAlive()) {
            return true;
        }

        return findRandomHostileTarget();
    }

    @Override
    public boolean canContinueToUse() {
        return (this.target != null && this.target.isAlive()) || !this.astromechEntity.getNavigation().isDone();
    }

    @Override
    public void start() {
        this.seeTime = 0;
        this.attackTime = this.attackInterval / 2;
    }

    @Override
    public void stop() {
        this.target = null;
        this.seeTime = 0;
        this.astromechEntity.getNavigation().stop();
        this.astromechEntity.setCharging(false);
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (this.target == null || !this.target.isAlive()) return;

        double distanceSqr = this.astromechEntity.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
        boolean canSee = this.astromechEntity.getSensing().hasLineOfSight(this.target);

        if (canSee) {
            this.seeTime++;
        } else {
            this.seeTime = 0;
        }

        if (distanceSqr <= (double) this.attackRadiusSqr && this.seeTime >= 5) {
            this.astromechEntity.getNavigation().stop();
        } else {
            this.astromechEntity.getNavigation().moveTo(this.target, this.speedModifier);
        }

        this.astromechEntity.getLookControl().setLookAt(
                this.target.getX(),
                this.target.getEyeY(),
                this.target.getZ(),
                30.0F,
                30.0F
        );

        if (this.attackTime == this.attackInterval - 5) {
            this.astromechEntity.setCharging(false);
        }

        if (--this.attackTime <= 0) {
            if (!canSee) return;

            if (distanceSqr <= this.attackRadiusSqr) {
                this.attackTime = this.attackInterval;
                this.astromechEntity.setCharging(true);

                LaserProjectileEntity laser = new LaserProjectileEntity(BattlecraftEntityTypes.LASER_PROJECTILE_ENTITY_TYPE, this.astromechEntity.level(), this.astromechEntity, this.laserSpeed);

                shootProjectile(this.astromechEntity, laser, this.target, this.laserSpeed, 0.0F);
                this.astromechEntity.level().addFreshEntity(laser);

                this.astromechEntity.level().levelEvent(null, 1004, this.astromechEntity.blockPosition(), 0);
            }
        }
    }

    protected void shootProjectile(LivingEntity shooter, Projectile projectile, LivingEntity target, float velocity, float inaccuracy) {
        double d0 = target.getX() - shooter.getX();
        double d1 = target.getY(0.3333333333333333D) - projectile.getY();
        double d2 = target.getZ() - shooter.getZ();

        projectile.shoot(d0, d1, d2, velocity, inaccuracy);
    }

    private boolean findRandomHostileTarget() {
        List<LivingEntity> potentialTargets = this.astromechEntity.level().getEntitiesOfClass(
                LivingEntity.class,
                this.astromechEntity.getBoundingBox().inflate(Math.sqrt(this.attackRadiusSqr)),
                entity -> entity instanceof Enemy && entity.isAlive() && this.astromechEntity.getSensing().hasLineOfSight(entity)
        );

        if (!potentialTargets.isEmpty()) {
            int randomIndex = this.astromechEntity.getRandom().nextInt(potentialTargets.size());
            this.target = potentialTargets.get(randomIndex);
            return true;
        }

        return false;
    }

    @Override
    public boolean shouldBeRemoved() {
        return this.target != null && !this.target.isAlive();
    }
}