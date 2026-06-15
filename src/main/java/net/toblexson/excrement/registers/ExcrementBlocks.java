package net.toblexson.excrement.registers;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.LiquidBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.toblexson.excrement.Excrement;

public class ExcrementBlocks
{
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(Excrement.MOD_ID);

    public static DeferredBlock<LiquidBlock> SEWAGE = REGISTER.registerBlock("sewage", properties ->
            new LiquidBlock(ExcrementFluids.SEWAGE.value(), properties.noCollision().strength(100.0F).noLootTable().replaceable()));

    public static void register(IEventBus bus)
    {
        REGISTER.register(bus);
    }
}
