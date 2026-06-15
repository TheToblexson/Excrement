package net.toblexson.excrement.dataproviders;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.toblexson.excrement.Excrement;

@EventBusSubscriber(modid = Excrement.MOD_ID)
public class ExcrementDataGen
{
    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event)
    {
        var generator = event.getGenerator();
        var output = generator.getPackOutput();

        generator.addProvider(true, new ExcrementModelProvider(output));
    }
}
