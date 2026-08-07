package dev.amble.core.entities;

import dev.amble.core.BattlecraftEntityTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class LaserProjectileEntity extends Projectile {

    private static final EntityDataAccessor<Float> DATA_SPEED = SynchedEntityData.defineId(LaserProjectileEntity.class, EntityDataSerializers.FLOAT);

    public LaserProjectileEntity(EntityType<? extends Projectile> entityType, Level level) {
        super(entityType, level);
        this.noPhysics = true;
    }

    public LaserProjectileEntity(EntityType<? extends Projectile> entityType, Level level, LivingEntity owner, float speed) {
        super(entityType, level);
        this.setOwner(owner);
        this.setLaserSpeed(speed);
        this.noPhysics = true;

        this.setPos(owner.getX(), owner.getEyeY() - 0.1, owner.getZ());
        Vec3 look = owner.getLookAngle();
        this.setDeltaMovement(look.scale(speed));
    }

    public void setLaserSpeed(float speed) {
        this.entityData.set(DATA_SPEED, speed);
    }

    public float getLaserSpeed() {
        return this.entityData.get(DATA_SPEED);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_SPEED, 1.5f);
    }

    @Override
    public void tick() {
        super.tick();

        Vec3 movement = this.getDeltaMovement();
        HitResult hitResult = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);

        if (hitResult.getType() != HitResult.Type.MISS) {
            this.onHit(hitResult);
        }

        this.setPos(this.getX() + movement.x, this.getY() + movement.y, this.getZ() + movement.z);
    }

    @Override
    protected void onHitEntity(EntityHitResult entityHitResult) {
        super.onHitEntity(entityHitResult);
        if (!this.level().isClientSide) {
            entityHitResult.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 6.0f);
            this.discard();
        }
    }

    @Override
    protected void onHitBlock(BlockHitResult blockHitResult) {
        super.onHitBlock(blockHitResult);
        if (!this.level().isClientSide) {
            this.discard();
        }
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("LaserSpeed")) {
            this.setLaserSpeed(compound.getFloat("LaserSpeed"));
        }
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putFloat("LaserSpeed", this.getLaserSpeed());
    }
}
