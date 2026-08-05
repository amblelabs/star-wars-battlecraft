package dev.amble.client;

import dev.amble.core.data.Astromech;
import net.minecraft.resources.ResourceLocation;
import java.util.Collections;
import java.util.Map;

public class ClientAstromechCache {
    private static Map<ResourceLocation, Astromech> CACHE = Collections.emptyMap();

    public static void updateCache(Map<ResourceLocation, Astromech> newData) {
        CACHE = java.util.Map.copyOf(newData);
    }

    public static Astromech get(ResourceLocation id) {
        return CACHE.get(id);
    }

    public static void clear() {
        CACHE = Collections.emptyMap();
    }
}
