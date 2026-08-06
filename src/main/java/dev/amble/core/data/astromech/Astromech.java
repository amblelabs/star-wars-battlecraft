package dev.amble.core.data.astromech;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.amble.core.data.tools.AstromechTools;
import dev.amble.core.data.tools.DynamicToolRegistry;
import net.minecraft.core.Holder;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.resources.ResourceLocation;

import java.util.List;

public record Astromech(ResourceLocation modelLocation,
                        ResourceLocation textureLocation,
                        ResourceLocation animationLocation,
                        double baseSpeed,
                        boolean hasEmissiveTexture,
                        List<Holder<AstromechTools>> tools
) {
    public static final Codec<Astromech> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceLocation.CODEC.fieldOf("model_location").forGetter(Astromech::modelLocation),
            ResourceLocation.CODEC.fieldOf("texture_location").forGetter(Astromech::textureLocation),
            ResourceLocation.CODEC.fieldOf("animation_location").forGetter(Astromech::animationLocation),
            Codec.DOUBLE.lenientOptionalFieldOf("base_speed", 0.2d).forGetter(Astromech::baseSpeed),
            Codec.BOOL.lenientOptionalFieldOf("has_emissive_texture", false).forGetter(Astromech::hasEmissiveTexture),
            RegistryFixedCodec.create(DynamicToolRegistry.TOOL_REGISTRY_KEY).listOf().lenientOptionalFieldOf("tools", List.of()).forGetter(Astromech::tools)
    ).apply(instance, Astromech::new));
}
