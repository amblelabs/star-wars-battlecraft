package dev.amble.core;

import dev.amble.Battlecraft;
import dev.amble.core.blocks.DroidCraftingStationBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class BattlecraftBlocks {
    public static Block DROID_CRAFTING_STATION_BLOCK = registerWithItem("droid_crafting_station",
            new DroidCraftingStationBlock(
            BlockBehaviour.Properties.of().lightLevel(blockState -> 6)),
            new Item.Properties().rarity(Rarity.EPIC));

    private static Block registerWithItem(String name, Block block, Item.Properties properties) {
        BlockItem item = new BlockItem(block, properties);
        Registry.register(BuiltInRegistries.ITEM, Battlecraft.id(name), item);
        return register(name, block);
    }

    private static Block register(String name, Block block) {
        return Registry.register(BuiltInRegistries.BLOCK, Battlecraft.id(name), block);
    }

    public static void init() {}
}
