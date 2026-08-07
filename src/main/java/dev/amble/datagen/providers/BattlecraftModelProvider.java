package dev.amble.datagen.providers;

import dev.amble.core.BattlecraftBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TexturedModel;

public class BattlecraftModelProvider extends FabricModelProvider {
    public BattlecraftModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialBlock(BattlecraftBlocks.DROID_CRAFTING_STATION_BLOCK, TexturedModel.CUBE);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(BattlecraftBlocks.DROID_CRAFTING_STATION_BLOCK.asItem(), ModelTemplates.FLAT_ITEM);
    }
}