package me.almana.pipezlagfix;

import net.minecraft.core.Direction;

public interface IFluidPipeBackoff {

    long pipezlagfix$getFluidNextActiveTick(Direction side);

    void pipezlagfix$setFluidNextActiveTick(Direction side, long tick);

    int pipezlagfix$getFluidBackoffDelay(Direction side);

    void pipezlagfix$setFluidBackoffDelay(Direction side, int delay);

    boolean pipezlagfix$didTransferFluid(Direction side);

    void pipezlagfix$setTransferredFluid(Direction side, boolean transferred);
}
