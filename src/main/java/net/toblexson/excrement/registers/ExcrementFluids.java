package net.toblexson.excrement.registers;

import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.WaterFluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.toblexson.excrement.Excrement;

public class ExcrementFluids
{
    public static final DeferredRegister<Fluid> REGISTER = DeferredRegister.create(Registries.FLUID, Excrement.MOD_ID);

    public static final Identifier SEWAGE_STILL = Identifier.fromNamespaceAndPath(Excrement.MOD_ID, "block/sewage_still");
    public static final Identifier SEWAGE_FLOWING = Identifier.fromNamespaceAndPath(Excrement.MOD_ID, "block/sewage_flow");

    public static final DeferredHolder<Fluid, FlowingFluid> SEWAGE = REGISTER.register("sewage", () -> new BaseFlowingFluid.Source(makeProperties().tickRate(20)));
    public static final DeferredHolder<Fluid, FlowingFluid> FLOWING_SEWAGE = REGISTER.register("flowing_sewage", () -> new BaseFlowingFluid.Flowing(makeProperties()));

    private static BaseFlowingFluid.Properties makeProperties()
    {
        return new BaseFlowingFluid.Properties(ExcrementFluidTypes.SEWAGE, ExcrementFluids.SEWAGE, ExcrementFluids.FLOWING_SEWAGE).bucket(
                ExcrementItems.SEWAGE_BUCKET).block(ExcrementBlocks.SEWAGE);
    }

    public static void register(IEventBus bus)
    {
        REGISTER.register(bus);
    }


}
