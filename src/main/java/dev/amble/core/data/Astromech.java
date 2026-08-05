package dev.amble.core.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.List;

public record Astromech(ResourceLocation modelLocation,
                        ResourceLocation textureLocation,
                        ResourceLocation animationLocation,
                        double baseSpeed,
                        List<Item> tools
) {
    public static final Codec<Astromech> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("model_location").forGetter(Astromech::modelLocation),
            ResourceLocation.CODEC.fieldOf("texture_location").forGetter(Astromech::textureLocation),
            ResourceLocation.CODEC.fieldOf("animation_location").forGetter(Astromech::animationLocation),
            Codec.DOUBLE.fieldOf("base_speed").forGetter(Astromech::baseSpeed),
            BuiltInRegistries.ITEM.byNameCodec().listOf().fieldOf("tools").forGetter(Astromech::tools)
    ).apply(instance, Astromech::new));

    private static final StreamCodec<FriendlyByteBuf, Item> ITEM_NETWORK_CODEC = StreamCodec.of(
            (buf, item) -> ResourceLocation.STREAM_CODEC.encode(buf, BuiltInRegistries.ITEM.getKey(item)),
            buf -> BuiltInRegistries.ITEM.get(ResourceLocation.STREAM_CODEC.decode(buf))
    );

    public static final StreamCodec<FriendlyByteBuf, Astromech> STREAM_CODEC = StreamCodec.composite(
            ResourceLocation.STREAM_CODEC, Astromech::modelLocation,
            ResourceLocation.STREAM_CODEC, Astromech::textureLocation,
            ResourceLocation.STREAM_CODEC, Astromech::animationLocation,
            ByteBufCodecs.DOUBLE, Astromech::baseSpeed,
            ITEM_NETWORK_CODEC.apply(ByteBufCodecs.list()), Astromech::tools,
            Astromech::new
    );
}
