package nl.slappez.createtrainliquidfuel;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CreateTrainLiquidFuel.MODID)
public class CreateTrainLiquidFuel {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "createtrainliquidfuel";

    // The constructor for the mod class is the first code that is run when your mod
    // is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and
    // pass them in automatically.
    public CreateTrainLiquidFuel(ModContainer modContainer) {
        // Register common config so values are loaded before gameplay code runs
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
