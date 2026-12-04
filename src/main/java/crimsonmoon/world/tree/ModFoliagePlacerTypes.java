package crimsonmoon.world.tree;

import crimsonmoon.CrimsonMoon;
import crimsonmoon.mixin.FoliagePlacerTypeInvoker;
import crimsonmoon.world.tree.custom.PalmFoliagePlacer;
import net.minecraft.world.gen.foliage.FoliagePlacerType;

public class ModFoliagePlacerTypes {
    public static final FoliagePlacerType<?> PALM_FOLIAGE_PLACER = FoliagePlacerTypeInvoker.callRegister(
            "palm_foliage_placer", PalmFoliagePlacer.CODEC);

    public static void register() {
        CrimsonMoon.LOGGER.info("Registering the Foliage Placers for " + CrimsonMoon.MOD_ID);
    }
}
