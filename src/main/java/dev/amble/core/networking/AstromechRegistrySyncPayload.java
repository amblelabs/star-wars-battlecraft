package dev.amble.core.networking;

import dev.amble.Battlecraft;
import dev.amble.core.data.Astromech;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public record AstromechRegistrySyncPayload(Map<ResourceLocation, Astromech> registryData) implements CustomPacketPayload {
    public static final Type<AstromechRegistrySyncPayload> TYPE = new Type<>(Battlecraft.id("astromech_registry_sync"));

    // FIXED: Smoothly encodes a map directly into a standard FriendlyByteBuf stream
    public static final StreamCodec<FriendlyByteBuf, AstromechRegistrySyncPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.map(HashMap::new, ResourceLocation.STREAM_CODEC, Astromech.STREAM_CODEC),
            AstromechRegistrySyncPayload::registryData,
            AstromechRegistrySyncPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
