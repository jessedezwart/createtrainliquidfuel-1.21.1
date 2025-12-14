package nl.slappez.createtrainliquidfuel;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue LAVA_BUCKET_BURN_TICKS = BUILDER
            .comment("Burn time (in ticks) granted per bucket of lava")
            .defineInRange("lavaBucketBurnTicks", 20000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue LAVA_BUCKET_DRAIN_MB = BUILDER
            .comment("How many mB to drain per fuel use (1000 = 1 bucket)")
            .defineInRange("lavaBucketDrainMb", 1000, 1, Integer.MAX_VALUE);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private Config() {
    }
}
