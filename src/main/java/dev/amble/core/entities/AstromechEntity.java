package dev.amble.core.entities;

import dev.amble.Battlecraft;
import dev.amble.client.util.IHasEmissive;
import dev.amble.core.data.astromech.Astromech;
import dev.amble.core.data.astromech.DynamicAstromechRegistry;
import dev.amble.core.data.tools.AstromechTools;
import dev.amble.core.entities.goals.DroidAttackGoal;
import dev.amble.core.entities.goals.DroidLighterGoal;
import dev.amble.core.entities.goals.DynamicLifecycleWrapper;
import dev.amble.core.entities.goals.IDynamicLifecycleGoal;
import net.minecraft.core.Holder;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.Optional;

@SuppressWarnings("resource")
public class AstromechEntity extends PathfinderMob implements GeoAnimatable, IHasEmissive {

    private static final EntityDataAccessor<String> ASTROMECH_PROFILE_ID =
            SynchedEntityData.defineId(AstromechEntity.class, EntityDataSerializers.STRING);

    private static final EntityDataAccessor<Boolean> CHARGING =
            SynchedEntityData.defineId(AstromechEntity.class, EntityDataSerializers.BOOLEAN);

    private static final String PROFILE_ID_KEY = "AstromechProfileId";

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private int age = 0;

    public AstromechEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new RandomStrollGoal(this, 1.0d, 1));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 2.0f));
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ASTROMECH_PROFILE_ID, Battlecraft.MOD_ID + ":default_astromech");
        builder.define(CHARGING, false);
    }

    public boolean isCharging() {
        return this.entityData.get(CHARGING);
    }

    public void setCharging(boolean charging) {
        this.entityData.set(CHARGING, charging);
    }

    public ResourceLocation getProfileLocation() {
        return ResourceLocation.parse(this.entityData.get(ASTROMECH_PROFILE_ID));
    }

    // unused
    public void setAstromechProfile(ResourceLocation newProfileId) {
        this.entityData.set(ASTROMECH_PROFILE_ID, newProfileId.toString());
        this.applyDataPackAttributes();
    }

    public Optional<Astromech> getAstromechConfig() {
        ResourceLocation profileId = this.getProfileLocation();

        return this.level().registryAccess()
                .registry(DynamicAstromechRegistry.ASTROMECH_REGISTRY_KEY)
                .flatMap(registry -> registry.getOptional(profileId));
    }

    public void applyDataPackAttributes() {
        if (!this.level().isClientSide()) {
            getAstromechConfig().ifPresent(config -> {
                AttributeInstance speedAttribute = this.getAttribute(Attributes.MOVEMENT_SPEED);
                if (speedAttribute != null) {
                    speedAttribute.setBaseValue(config.baseSpeed());
                }
            });
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putString(PROFILE_ID_KEY, this.getProfileLocation().toString());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains(PROFILE_ID_KEY, 8)) {
            ResourceLocation savedId = ResourceLocation.tryParse(compound.getString(PROFILE_ID_KEY));
            if (savedId != null) {
                this.entityData.set(ASTROMECH_PROFILE_ID, savedId.toString());
            }
        }
    }

    @Override
    protected @NotNull InteractionResult mobInteract(Player player, InteractionHand interactionHand) {
        ItemStack heldItem = player.getItemInHand(interactionHand);

        if (!heldItem.isEmpty()) {
            Optional<AstromechTools> activeTool = getAstromechConfig().flatMap(config ->
                    config.tools().stream()
                            .map(Holder::value)
                            .filter(tool -> tool.keyItem() == heldItem.getItem())
                            .findFirst()
            );

            if (activeTool.isPresent()) {
                if (!this.level().isClientSide()) {
                    activeTool.get().executeAction(this);
                }
                return InteractionResult.sidedSuccess(this.level().isClientSide());
            }
        }
        return super.mobInteract(player, interactionHand);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);

        if (ASTROMECH_PROFILE_ID.equals(key)) {
            this.applyDataPackAttributes();

            if (this.level().isClientSide()) {
                AnimatableInstanceCache cache = this.getAnimatableInstanceCache();
                if (cache != null) {
                    cache.getManagerForId(this.getId())
                            .getAnimationControllers()
                            .values()
                            .forEach(AnimationController::stop);
                }
            }
        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main_controller", 5, state -> {
            if (this.isCharging()) {
                return state.setAndContinue(RawAnimation.begin().thenLoop("charge"));
            }
            if (state.isMoving()) {
                return state.setAndContinue(RawAnimation.begin().thenLoop("walk"));
            }
            return state.setAndContinue(RawAnimation.begin().thenLoop("idle"));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            this.goalSelector.getAvailableGoals().stream()
                    .map(WrappedGoal::getGoal)
                    .filter(goal -> goal instanceof DynamicLifecycleWrapper && ((DynamicLifecycleWrapper) goal).shouldRemove())
                    .map(goal -> (DynamicLifecycleWrapper) goal)
                    .toList()
                    .forEach(wrapper -> {
                        wrapper.cleanUp();
                        this.goalSelector.removeGoal(wrapper);
                    });
        } else {
            this.age++;
        }
    }

    @Override
    public double getTick(Object object) {
        return this.age;
    }

    @Override
    public boolean isEmissive() {
        if (this.getAstromechConfig().isEmpty()) return false;
        Astromech astromech = this.getAstromechConfig().get();
        return astromech.hasEmissiveTexture();
    }

    public void startTargetingEntityTask(int priority, double speed) {
        DroidAttackGoal rawGoal = new DroidAttackGoal(this, speed, 4, 20, 64);

        this.goalSelector.addGoal(priority, new DynamicLifecycleWrapper(
                rawGoal,
                rawGoal::shouldBeRemoved,
                () -> {}
        ));
    }

    public void startLighterTask(int priority, double speed) {
        DroidLighterGoal rawGoal = new DroidLighterGoal(this, speed);

        this.goalSelector.addGoal(priority, new DynamicLifecycleWrapper(
                rawGoal,
                rawGoal::shouldBeRemoved,
                () -> this.setCharging(false)
        ));
    }
}