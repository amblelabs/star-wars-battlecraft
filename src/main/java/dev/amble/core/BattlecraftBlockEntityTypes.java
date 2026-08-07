package dev.amble.core;

import dev.amble.Battlecraft;
import dev.amble.core.blockentities.DroidCraftingStationBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class BattlecraftBlockEntityTypes {

    public static final BlockEntityType<DroidCraftingStationBlockEntity> DROID_CRAFTING_STATION_BLOCK_ENTITY_TYPE =
            register("droid_crafting_station", BlockEntityType.Builder.of(DroidCraftingStationBlockEntity::new));

    public static <T extends BlockEntity> BlockEntityType<T> register(
            String name,
            BlockEntityType.Builder<T> builder) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                Battlecraft.id(name), builder.build(null));
    }

    public static void init() {}
}
