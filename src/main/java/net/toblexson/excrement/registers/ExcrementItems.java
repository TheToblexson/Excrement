package net.toblexson.excrement.registers;

import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.toblexson.excrement.Excrement;

public class ExcrementItems
{
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(Excrement.MOD_ID);

    public static final DeferredItem<BucketItem> SEWAGE_BUCKET = REGISTER.registerItem("sewage_bucket", properties ->
            new BucketItem(ExcrementFluids.SEWAGE.get(), properties.craftRemainder(Items.BUCKET).stacksTo(1)));

    public static void register(IEventBus bus)
    {
        REGISTER.register(bus);
    }
}
