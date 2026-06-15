package net.toblexson.excrement.registers;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.toblexson.excrement.Excrement;

import java.util.function.Supplier;

public class ExcrementCreativeModeTabs
{
    public static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Excrement.MOD_ID);

    public static final Supplier<CreativeModeTab> EXCREMENT_TAB = REGISTER.register("excrement_tab", () ->
            CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Blocks.DIRT))
                    .title(Component.translatable("creativetab.excrement.excrement_tab"))
                    .displayItems((itemDisplayParameters, output) ->
                                  {
                                      output.accept(ExcrementItems.SEWAGE_BUCKET);
                                  })
                    .build());

    public static void register(IEventBus bus)
    {
        REGISTER.register(bus);
    }
}
