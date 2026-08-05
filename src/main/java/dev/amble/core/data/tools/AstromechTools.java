package dev.amble.core.data.tools;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public record AstromechTools(String name, Item keyItem, ResourceLocation animation) {
    public static final Codec<AstromechTools> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("name").forGetter(AstromechTools::name),
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("key_item").forGetter(AstromechTools::keyItem),
            ResourceLocation.CODEC.fieldOf("animation").forGetter(AstromechTools::animation))
            .apply(instance, AstromechTools::new));
}
