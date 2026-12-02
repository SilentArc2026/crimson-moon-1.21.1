package crimsonmoon.world.tree;

import crimsonmoon.CrimsonMoon;
import crimsonmoon.world.ModConfiguredFeatures;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.util.Identifier;

import java.util.Optional;

public class ModSaplingGenerators {
    public static final SaplingGenerator ACIDIC_MUSHROOM = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "acidic_mushroom").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.ACIDIC_MUSHROOM_KEY),
            Optional.empty()
    );
    public static final SaplingGenerator ACIDIC = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "acidic").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.ACIDIC_KEY),
            Optional.empty()
    );public static final SaplingGenerator BLACKENED_MUSHROOM = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "blackened_mushroom").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.BLACKENED_MUSHROOM_KEY),
            Optional.empty()
    );public static final SaplingGenerator CHARRED = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "charred").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.CHARRED_KEY),
            Optional.empty()
    );public static final SaplingGenerator CORRUPTED_MUSHROOM = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "corrupted_mushroom").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.CORRUPTED_MUSHROOM_KEY),
            Optional.empty()
    );public static final SaplingGenerator CORRUPTED = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "corrupted").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.CORRUPTED_KEY),
            Optional.empty()
    );public static final SaplingGenerator PALM = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "palm").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.PALM_KEY),
            Optional.empty()
    );public static final SaplingGenerator WITHERED = new SaplingGenerator(
            Identifier.of(CrimsonMoon.MOD_ID, "withered").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.WITHERED_KEY),
            Optional.empty()
    );
}
