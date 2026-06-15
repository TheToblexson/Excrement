package net.toblexson.excrement.fluids;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.WaterFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.toblexson.excrement.registers.ExcrementFluidTypes;
import net.toblexson.excrement.registers.ExcrementFluids;
import net.toblexson.excrement.registers.ExcrementItems;

public abstract class SewageFluid extends WaterFluid
{
    public SewageFluid() {}

    @Override
    public FluidType getFluidType()
    {
        return ExcrementFluidTypes.SEWAGE.get();
    }

    @Override
    public Fluid getFlowing()
    {
        return ExcrementFluids.FLOWING_SEWAGE.get();
    }

    @Override
    public Fluid getSource()
    {
        return ExcrementFluids.SEWAGE.get();
    }

    @Override
    public Item getBucket()
    {
        return ExcrementItems.SEWAGE_BUCKET.get();
    }

    @Override
    protected boolean canConvertToSource(ServerLevel level)
    {
        return false;
    }

    @Override
    public boolean isSame(Fluid other)
    {
        return other == ExcrementFluids.SEWAGE.get() || other == ExcrementFluids.FLOWING_SEWAGE.get();
    }

    public static class Flowing extends SewageFluid
    {
        public Flowing() {}

        protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
            super.createFluidStateDefinition(builder);
            builder.add(LEVEL);
        }

        public int getAmount(FluidState fluidState) {
            return fluidState.getValue(LEVEL);
        }

        public boolean isSource(FluidState fluidState) {
            return false;
        }
    }

    public static class Source extends SewageFluid {
        public Source() {
        }

        public int getAmount(FluidState fluidState) {
            return 8;
        }

        public boolean isSource(FluidState fluidState) {
            return true;
        }
    }
}
