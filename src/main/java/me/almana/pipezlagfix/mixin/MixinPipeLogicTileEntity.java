package me.almana.pipezlagfix.mixin;

import de.maxhenkel.pipez.blocks.tileentity.PipeLogicTileEntity;
import me.almana.pipezlagfix.IFluidPipeBackoff;
import me.almana.pipezlagfix.IItemPipeBackoff;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(PipeLogicTileEntity.class)
public class MixinPipeLogicTileEntity implements IItemPipeBackoff, IFluidPipeBackoff {

    @Unique
    private final long[] pipezlagfix$nextActiveTick = new long[6];

    @Unique
    private final int[] pipezlagfix$backoffDelay = new int[6];

    @Unique
    private final long[] pipezlagfix$fluidNextActiveTick = new long[6];

    @Unique
    private final int[] pipezlagfix$fluidBackoffDelay = new int[6];

    @Unique
    private final boolean[] pipezlagfix$transferredFluid = new boolean[6];

    @Override
    public long pipezlagfix$getNextActiveTick(Direction side) {
        return pipezlagfix$nextActiveTick[side.ordinal()];
    }

    @Override
    public void pipezlagfix$setNextActiveTick(Direction side, long tick) {
        pipezlagfix$nextActiveTick[side.ordinal()] = tick;
    }

    @Override
    public int pipezlagfix$getBackoffDelay(Direction side) {
        return pipezlagfix$backoffDelay[side.ordinal()];
    }

    @Override
    public void pipezlagfix$setBackoffDelay(Direction side, int delay) {
        pipezlagfix$backoffDelay[side.ordinal()] = delay;
    }

    @Override
    public long pipezlagfix$getFluidNextActiveTick(Direction side) {
        return pipezlagfix$fluidNextActiveTick[side.ordinal()];
    }

    @Override
    public void pipezlagfix$setFluidNextActiveTick(Direction side, long tick) {
        pipezlagfix$fluidNextActiveTick[side.ordinal()] = tick;
    }

    @Override
    public int pipezlagfix$getFluidBackoffDelay(Direction side) {
        return pipezlagfix$fluidBackoffDelay[side.ordinal()];
    }

    @Override
    public void pipezlagfix$setFluidBackoffDelay(Direction side, int delay) {
        pipezlagfix$fluidBackoffDelay[side.ordinal()] = delay;
    }

    @Override
    public boolean pipezlagfix$didTransferFluid(Direction side) {
        return pipezlagfix$transferredFluid[side.ordinal()];
    }

    @Override
    public void pipezlagfix$setTransferredFluid(Direction side, boolean transferred) {
        pipezlagfix$transferredFluid[side.ordinal()] = transferred;
    }
}
