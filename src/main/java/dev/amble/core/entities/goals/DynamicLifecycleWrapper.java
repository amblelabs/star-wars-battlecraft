package dev.amble.core.entities.goals;

import net.minecraft.world.entity.ai.goal.Goal;

import java.util.function.BooleanSupplier;

public class DynamicLifecycleWrapper extends Goal {
    private final Goal wrappedGoal;
    private final BooleanSupplier removeCondition;
    private final Runnable onRemove;

    public DynamicLifecycleWrapper(Goal wrappedGoal, BooleanSupplier removeCondition, Runnable onRemove) {
        this.wrappedGoal = wrappedGoal;
        this.removeCondition = removeCondition;
        this.onRemove = onRemove;
        this.setFlags(wrappedGoal.getFlags());
    }

    // Redirect core goal functions to the inner goal
    @Override public boolean canUse() { return !removeCondition.getAsBoolean() && wrappedGoal.canUse(); }
    @Override public boolean canContinueToUse() { return !removeCondition.getAsBoolean() && wrappedGoal.canContinueToUse(); }
    @Override public boolean isInterruptable() { return wrappedGoal.isInterruptable(); }
    @Override public void start() { wrappedGoal.start(); }
    @Override public void stop() { wrappedGoal.stop(); }
    @Override public void tick() { wrappedGoal.tick(); }

    public boolean shouldRemove() {
        return removeCondition.getAsBoolean();
    }

    public void cleanUp() {
        if (onRemove != null) onRemove.run();
    }
}