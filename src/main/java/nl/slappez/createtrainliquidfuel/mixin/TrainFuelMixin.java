package nl.slappez.createtrainliquidfuel.mixin;

import com.simibubi.create.content.trains.entity.Carriage;
import com.simibubi.create.content.trains.entity.Train;
import nl.slappez.createtrainliquidfuel.Config;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Adds lava as a fluid fuel source for Create trains by consuming buckets-worth
 * of lava from attached fluid tanks when no item fuel was found.
 */
@Mixin(Train.class)
@SuppressWarnings({ "deprecation" })
public class TrainFuelMixin {
    private static final ResourceLocation LAVA_ID = ResourceLocation.parse("minecraft:lava");

    @Inject(method = "burnFuel", at = @At("TAIL"))
    private void createtrainliquidfuel$consumeLavaFluid(CallbackInfo ci) {
        Train self = (Train) (Object) this;
        if (self.fuelTicks > 0) {
            return;
        }
        // Iterate carriages and try consuming 1 bucket (1000 mB) of lava from any tank
        for (Carriage carriage : self.carriages) {
            IFluidHandler fluids = carriage.storage.getFluids();
            if (fluids == null)
                continue;
            int tanks = fluids.getTanks();
            for (int i = 0; i < tanks; i++) {
                FluidStack fs = fluids.getFluidInTank(i);
                if (fs.isEmpty())
                    continue;
                // Check registry id matches lava (avoid direct Fluid reference)
                var key = fs.getFluid().builtInRegistryHolder().key().location();
                if (!LAVA_ID.equals(key))
                    continue;
                int drainMb = Config.LAVA_BUCKET_DRAIN_MB.get();
                // Attempt to drain configured amount (default 1000 mB)
                FluidStack drained = fluids.drain(new FluidStack(fs.getFluid(), drainMb),
                        IFluidHandler.FluidAction.EXECUTE);
                if (!drained.isEmpty() && drained.getAmount() == drainMb) {
                    self.fuelTicks += Config.LAVA_BUCKET_BURN_TICKS.get();
                    return; // consumed one bucket, stop
                }
            }
        }
    }
}
