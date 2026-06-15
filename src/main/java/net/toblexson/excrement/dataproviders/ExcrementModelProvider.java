package net.toblexson.excrement.dataproviders;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;
import net.toblexson.excrement.Excrement;
import net.toblexson.excrement.registers.ExcrementBlocks;
import net.toblexson.excrement.registers.ExcrementItems;

public class ExcrementModelProvider extends ModelProvider
{
    public ExcrementModelProvider(PackOutput output)
    {
        super(output, Excrement.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels)
    {
        /* ITEMS */
        itemModels.generateFlatItem(ExcrementItems.SEWAGE_BUCKET.get(), ModelTemplates.FLAT_ITEM);

        /* Blocks */
        blockModels.createParticleOnlyBlock(ExcrementBlocks.SEWAGE.get());
    }
}
