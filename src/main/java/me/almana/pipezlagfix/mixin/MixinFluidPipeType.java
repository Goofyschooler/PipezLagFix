package me.almana.pipezlagfix.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import de.maxhenkel.pipez.blocks.tileentity.PipeLogicTileEntity;
import de.maxhenkel.pipez.blocks.tileentity.PipeTileEntity;
import de.maxhenkel.pipez.blocks.tileentity.types.FluidPipeType;
import me.almana.pipezlagfix.Backoff;
import me.almana.pipezlagfix.Config;
import me.almana.pipezlagfix.IFluidPipeBackoff;
import net.minecraft.core.Direction;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(FluidPipeType.class)
public class MixinFluidPipeType {

    @ModifyExpressionValue(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lde/maxhenkel/pipez/blocks/tileentity/PipeLogicTileEntity;shouldWork(Lnet/minecraft/core/Direction;Lde/maxhenkel/pipez/blocks/tileentity/types/PipeType;)Z"
            )
    )
    private boolean pipezlagfix$shouldTransferFluid(boolean shouldWork, PipeLogicTileEntity tileEntity,
                                                     @Local Direction side) {
        if (!(tileEntity instanceof IFluidPipeBackoff backoff)) {
            return shouldWork;
        }
        if (!Config.fluidEnabled) {
            pipezlagfix$resetFluidBackoff(backoff, side);
            return shouldWork;
        }
        if (!shouldWork) {
            return false;
        }
        return tileEntity.getLevel().getGameTime() >= backoff.pipezlagfix$getFluidNextActiveTick(side);
    }

    @Inject(method = {"insertEqually", "insertOrdered"}, at = @At("HEAD"))
    private void pipezlagfix$startFluidTransfer(PipeLogicTileEntity tileEntity, Direction side,
                                                List<PipeTileEntity.Connection> connections,
                                                IFluidHandler fluidHandler, CallbackInfo ci) {
        if (!(tileEntity instanceof IFluidPipeBackoff backoff)) {
            return;
        }
        if (!Config.fluidEnabled) {
            pipezlagfix$resetFluidBackoff(backoff, side);
            return;
        }
        backoff.pipezlagfix$setTransferredFluid(side, false);
    }

    @ModifyExpressionValue(
            method = {"insertEqually", "insertOrdered"},
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/neoforged/neoforge/fluids/FluidUtil;tryFluidTransfer(Lnet/neoforged/neoforge/fluids/capability/IFluidHandler;Lnet/neoforged/neoforge/fluids/capability/IFluidHandler;Lnet/neoforged/neoforge/fluids/FluidStack;Z)Lnet/neoforged/neoforge/fluids/FluidStack;"
            )
    )
    private FluidStack pipezlagfix$trackFluidTransfer(FluidStack transferred, PipeLogicTileEntity tileEntity,
                                                       Direction side) {
        if (!transferred.isEmpty() && tileEntity instanceof IFluidPipeBackoff backoff) {
            backoff.pipezlagfix$setTransferredFluid(side, true);
        }
        return transferred;
    }

    @Inject(method = {"insertEqually", "insertOrdered"}, at = @At("RETURN"))
    private void pipezlagfix$finishFluidTransfer(PipeLogicTileEntity tileEntity, Direction side,
                                                 List<PipeTileEntity.Connection> connections,
                                                 IFluidHandler fluidHandler, CallbackInfo ci) {
        if (!Config.fluidEnabled || !(tileEntity instanceof IFluidPipeBackoff backoff)) {
            return;
        }
        if (backoff.pipezlagfix$didTransferFluid(side)) {
            pipezlagfix$resetFluidBackoff(backoff, side);
            return;
        }

        int delay = Backoff.nextDelay(backoff.pipezlagfix$getFluidBackoffDelay(side),
                Config.fluidBaseBackoffTicks, Config.fluidMaxBackoffTicks);
        backoff.pipezlagfix$setFluidBackoffDelay(side, delay);
        backoff.pipezlagfix$setFluidNextActiveTick(side, tileEntity.getLevel().getGameTime() + delay + 1L);
    }

    @Unique
    private static void pipezlagfix$resetFluidBackoff(IFluidPipeBackoff backoff, Direction side) {
        backoff.pipezlagfix$setFluidBackoffDelay(side, 0);
        backoff.pipezlagfix$setFluidNextActiveTick(side, 0L);
        backoff.pipezlagfix$setTransferredFluid(side, false);
    }
}
