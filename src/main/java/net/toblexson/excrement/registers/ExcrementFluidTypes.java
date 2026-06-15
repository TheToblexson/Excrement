package net.toblexson.excrement.registers;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.toblexson.excrement.Excrement;

public class ExcrementFluidTypes
{
    public static final DeferredRegister<FluidType> REGISTER = DeferredRegister.create(NeoForgeRegistries.FLUID_TYPES, Excrement.MOD_ID);

    public static final DeferredHolder<FluidType, FluidType> SEWAGE = REGISTER.register("sewage", () -> new FluidType(FluidType.Properties.create()));

    public static void register(IEventBus bus)
    {
        REGISTER.register(bus);
    }
}
