package dev.amble.core.blockentities;

import dev.amble.core.BattlecraftBlockEntityTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class DroidCraftingStationBlockEntity extends BlockEntity {

    public DroidCraftingStationBlockEntity(BlockPos pos, BlockState state) {
        super(BattlecraftBlockEntityTypes.DROID_CRAFTING_STATION_BLOCK_ENTITY_TYPE, pos, state);
    }
}