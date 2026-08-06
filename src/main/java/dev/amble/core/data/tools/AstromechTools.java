package dev.amble.core.data.tools;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.amble.core.entities.AstromechEntity;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public record AstromechTools(String name, Item keyItem, ResourceLocation animation, String actionId) {

    private static final Map<String, Consumer<AstromechEntity>> TOOL_ACTIONS = new HashMap<>();

    public static void registerAction(String actionId, Consumer<AstromechEntity> callback) {
        TOOL_ACTIONS.put(actionId, callback);
    }

    public static final Codec<AstromechTools> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("name").forGetter(AstromechTools::name),
            BuiltInRegistries.ITEM.byNameCodec().fieldOf("key_item").forGetter(AstromechTools::keyItem),
            ResourceLocation.CODEC.fieldOf("animation").forGetter(AstromechTools::animation),
            Codec.STRING.optionalFieldOf("action_id", "").forGetter(AstromechTools::actionId) // Made optional
    ).apply(instance, AstromechTools::new));

    public void executeAction(AstromechEntity entity) {
        if (TOOL_ACTIONS.containsKey(this.actionId)) {
            TOOL_ACTIONS.get(this.actionId).accept(entity);
        }
    }
}
