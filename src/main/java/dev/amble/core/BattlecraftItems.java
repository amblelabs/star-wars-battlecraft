package dev.amble.core;

import dev.amble.Battlecraft;
import dev.amble.core.items.LightsaberItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class BattlecraftItems {

    public static Item LIGHTSABER = register("lightsaber", new LightsaberItem(new Item.Properties()));

    private static Item register(String name, Item item) {
        return Registry.register(BuiltInRegistries.ITEM, Battlecraft.id(name), item);
    }

    public static void init() {}
}
