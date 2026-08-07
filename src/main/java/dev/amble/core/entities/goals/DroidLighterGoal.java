package dev.amble.core.entities.goals;

import dev.amble.core.entities.AstromechEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.List;

public class DroidLighterGoal extends Goal implements IDynamicLifecycleGoal {
    private final AstromechEntity astromechEntity;
    private final double speedModifier;
    private BlockPos targetFirePos;
    private BlockPos targetBlockPos;
    private int ticksSinceLastSearch;
    private int ignitionTicks;

    private int successfullyIgnitedCount;
    private int maxIgnitionLimit;

    public DroidLighterGoal(AstromechEntity astromechEntity, double speedModifier) {
        this.astromechEntity = astromechEntity;
        this.speedModifier = speedModifier;
        this.setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK));
        this.resetIgnitionLimit();
    }

    public void resetIgnitionLimit() {
        this.successfullyIgnitedCount = 0;
        this.maxIgnitionLimit = this.astromechEntity.getRandom().nextInt(3) + 3;
    }

    @Override
    public boolean canUse() {
        if (this.shouldBeRemoved() || this.astromechEntity.getTarget() != null) {
            return false;
        }

        this.ticksSinceLastSearch++;
        if (this.ticksSinceLastSearch >= 20) {
            this.ticksSinceLastSearch = 0;
            return findTargetBlock();
        }

        return this.targetBlockPos != null;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.shouldBeRemoved() || this.targetBlockPos == null || this.targetFirePos == null) {
            return false;
        }

        Level level = this.astromechEntity.level();
        BlockState targetState = level.getBlockState(this.targetBlockPos);
        BlockState fireState = level.getBlockState(this.targetFirePos);
        FireBlock fireBlock = (FireBlock) Blocks.FIRE;

        boolean isStillFlammable = fireBlock.getBurnOdds(targetState) > 0;

        return isStillFlammable && (fireState.isAir() || fireState.canBeReplaced()) && this.astromechEntity.getTarget() == null;
    }

    @Override
    public void start() {
        this.ignitionTicks = 0;
        if (this.targetFirePos != null) {
            this.astromechEntity.getNavigation().moveTo(
                    this.targetFirePos.getX(),
                    this.targetFirePos.getY(),
                    this.targetFirePos.getZ(),
                    this.speedModifier
            );
        }
    }

    @Override
    public void stop() {
        this.targetBlockPos = null;
        this.targetFirePos = null;
        this.astromechEntity.getNavigation().stop();
        this.astromechEntity.setCharging(false);
    }

    @Override
    public void tick() {
        if (this.targetBlockPos == null || this.targetFirePos == null) return;

        this.astromechEntity.getLookControl().setLookAt(
                this.targetBlockPos.getX() + 0.5D,
                this.targetBlockPos.getY() + 0.5D,
                this.targetBlockPos.getZ() + 0.5D
        );

        double distanceSq = this.astromechEntity.distanceToSqr(
                this.targetFirePos.getX() + 0.5D,
                this.targetFirePos.getY(),
                this.targetFirePos.getZ() + 0.5D
        );

        if (distanceSq <= 9.0D) {
            this.astromechEntity.getNavigation().stop();
            this.astromechEntity.setCharging(true);
            this.ignitionTicks++;

            Level level = this.astromechEntity.level();

            if (this.ignitionTicks == 5 && !this.astromechEntity.isSilent()) {
                level.levelEvent(null, 1015, this.astromechEntity.blockPosition(), 0);
            }

            if (this.ignitionTicks >= 20) {
                if (level.getBlockState(this.targetFirePos).isAir() || level.getBlockState(this.targetFirePos).canBeReplaced()) {
                    level.setBlockAndUpdate(this.targetFirePos, Blocks.FIRE.defaultBlockState());

                    this.successfullyIgnitedCount++;

                    if (!this.astromechEntity.isSilent()) {
                        level.levelEvent(null, 1016, this.astromechEntity.blockPosition(), 0);
                    }
                }
                this.stop();
            }
        } else {
            this.astromechEntity.setCharging(false);
            this.ignitionTicks = 0;

            if (this.astromechEntity.getNavigation().isDone()) {
                this.astromechEntity.getNavigation().moveTo(
                        this.targetFirePos.getX(),
                        this.targetFirePos.getY(),
                        this.targetFirePos.getZ(),
                        this.speedModifier
                );
            }
        }
    }

    private boolean findTargetBlock() {
        BlockPos entityPos = this.astromechEntity.blockPosition();
        Level level = this.astromechEntity.level();
        int radius = 12;

        List<FlammableTarget> validTargets = new ArrayList<>();

        BlockPos pos1 = entityPos.offset(-radius, -radius, -radius);
        BlockPos pos2 = entityPos.offset(radius, radius, radius);

        for (BlockPos checkPos : BlockPos.betweenClosed(pos1, pos2)) {
            BlockState state = level.getBlockState(checkPos);
            FireBlock fireBlock = (FireBlock) Blocks.FIRE;

            if (fireBlock.getBurnOdds(state) > 0) {
                BlockPos fireSpace = getValidFirePlacementSpace(level, checkPos);
                if (fireSpace != null) {
                    validTargets.add(new FlammableTarget(checkPos.immutable(), fireSpace.immutable(), fireBlock.getBurnOdds(state)));
                }
            }
        }

        if (validTargets.isEmpty()) {
            return false;
        }

        validTargets.sort(Comparator.comparingInt(FlammableTarget::burnChance)
                .reversed()
                .thenComparingDouble(target -> entityPos.distSqr(target.blockPos())));

        FlammableTarget bestTarget = validTargets.getFirst();
        this.targetBlockPos = bestTarget.blockPos();
        this.targetFirePos = bestTarget.firePos();
        return true;
    }

    private BlockPos getValidFirePlacementSpace(Level level, BlockPos flammableBlock) {
        for (Direction direction : Direction.values()) {
            BlockPos neighborPos = flammableBlock.relative(direction);
            BlockState neighborState = level.getBlockState(neighborPos);

            if (neighborState.isAir() || neighborState.canBeReplaced()) {
                return neighborPos;
            }
        }
        return null;
    }

    @Override
    public boolean shouldBeRemoved() {
        return this.successfullyIgnitedCount >= this.maxIgnitionLimit;
    }

    private record FlammableTarget(BlockPos blockPos, BlockPos firePos, int burnChance) {}
}
