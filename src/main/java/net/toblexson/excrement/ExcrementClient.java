package net.toblexson.excrement;

import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.toblexson.excrement.Excrement;
import net.toblexson.excrement.registers.ExcrementFluids;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = Excrement.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = Excrement.MOD_ID, value = Dist.CLIENT)
public class ExcrementClient
{
    public ExcrementClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onRegisterFluidModels(RegisterFluidModelsEvent event)
    {
        event.register(new FluidModel.Unbaked(
                new Material(ExcrementFluids.SEWAGE_STILL, true),
                new Material(ExcrementFluids.SEWAGE_FLOWING, true),
                null,
                null
        ), ExcrementFluids.SEWAGE.get(), ExcrementFluids.FLOWING_SEWAGE.get());
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event)
    {
    }
}
