package crimsonmoon.painting;

import crimsonmoon.CrimsonMoon;
import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModPaintings {

    public static final RegistryKey<PaintingVariant> A_FORGOTTEN_TOOL = of("a_forgotten_tool");
    public static final RegistryKey<PaintingVariant> BLUB = of("blub");
    public static final RegistryKey<PaintingVariant> THE_FINAL_RISE_OF_THE_CRIMSON_MOON = of("the_final_rise_of_the_crimson_moon");
    public static final RegistryKey<PaintingVariant> THE_FIRST_CRIMSON_MOON = of("the_first_crimson_moon");
    public static final RegistryKey<PaintingVariant> THE_FORGOTTEN_LEGEND = of("the_forgotten_legend");
    public static final RegistryKey<PaintingVariant> THE_SEVEN_FLOWERS = of("the_seven_flowers");
    public static final RegistryKey<PaintingVariant> THE_SEVEN_SOULS = of("the_seven_souls");
    public static final RegistryKey<PaintingVariant> THE_TRUE_HERO = of("the_true_hero");
    public static final RegistryKey<PaintingVariant> THE_WITHER_STORM = of("the_wither_storm");
    public static final RegistryKey<PaintingVariant> TORQUE_DAWG_DEATH = of("torque_dawg_death");
    public static final RegistryKey<PaintingVariant> REDHOOD = of("redhood");

    public static void bootstrap(Registerable<PaintingVariant> registry) {
        register(registry, A_FORGOTTEN_TOOL, 1, 1);
        register(registry, BLUB, 1, 1);
        register(registry, THE_FINAL_RISE_OF_THE_CRIMSON_MOON, 4, 3);
        register(registry, THE_FIRST_CRIMSON_MOON, 4, 3);
        register(registry, THE_FORGOTTEN_LEGEND, 5, 3);
        register(registry, THE_SEVEN_FLOWERS, 5, 3);
        register(registry, THE_SEVEN_SOULS, 4, 3);
        register(registry, THE_TRUE_HERO, 4, 3);
        register(registry, THE_WITHER_STORM, 3, 4);
        register(registry, TORQUE_DAWG_DEATH, 4, 3);
        register(registry, REDHOOD, 2, 2);
    }

    private static void register(Registerable<PaintingVariant> registry, RegistryKey<PaintingVariant> key, int widthInBlocks, int heightInBlocks) {
        registry.register(key, new PaintingVariant(widthInBlocks, heightInBlocks, key.getValue()));
    }

    private static RegistryKey<PaintingVariant> of(String name) {
        return RegistryKey.of(RegistryKeys.PAINTING_VARIANT, Identifier.of(CrimsonMoon.MOD_ID, name));
    }

    public static void registerPaintings() {
        CrimsonMoon.LOGGER.info("Registering Paintings for " + CrimsonMoon.MOD_ID);
    }
}
