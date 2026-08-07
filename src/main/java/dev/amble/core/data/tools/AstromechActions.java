package dev.amble.core.data.tools;

import dev.amble.core.entities.AstromechEntity;
import dev.amble.core.entities.goals.DroidLighterGoal;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;

import java.util.List;

public class AstromechActions {
    private static final List<String> INFO_LIST = List.of(
            "We're doomed!", "I don't think that's a good idea, R2.",
            "I got a bad feeling about this..", "Master Skywalker!",
            "That's no moon.", "Get off me you miserable ape!",
            "Watch out for that Wookie, he tore my arms off!"
    );

    public static void registerAll() {
        AstromechTools.registerAction("info", entity -> {
            String text = INFO_LIST.get(entity.getRandom().nextInt(INFO_LIST.size()));
            Component message = Component.literal(text);

            Player nearestPlayer = entity.level().getNearestPlayer(entity, 16.0D);
            if (nearestPlayer != null) {
                nearestPlayer.sendSystemMessage(message);
            }
        });

        AstromechTools.registerAction("lighter", entity -> {
            entity.startLighterTask(0, 1.15d);
        });

        AstromechTools.registerAction("scanner", entity -> {
        });

        AstromechTools.registerAction("gun", entity -> {
            entity.startTargetingEntityTask(0, 1.15d);
        });
    }
}
