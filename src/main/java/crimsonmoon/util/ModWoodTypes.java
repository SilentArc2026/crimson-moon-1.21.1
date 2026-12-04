package crimsonmoon.util;

import crimsonmoon.CrimsonMoon;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.WoodType;
import net.minecraft.util.Identifier;

public class ModWoodTypes {
    public static final WoodType CORRUPTED = new WoodTypeBuilder().register(Identifier.of(CrimsonMoon.MOD_ID, "corrupted"), BlockSetType.OAK);
    public static final WoodType WITHERED = new WoodTypeBuilder().register(Identifier.of(CrimsonMoon.MOD_ID, "withered"), BlockSetType.OAK);
    public static final WoodType CHARRED = new WoodTypeBuilder().register(Identifier.of(CrimsonMoon.MOD_ID, "charred"), BlockSetType.OAK);
    public static final WoodType ACIDIC = new WoodTypeBuilder().register(Identifier.of(CrimsonMoon.MOD_ID, "acidic"), BlockSetType.OAK);
    public static final WoodType PALM = new WoodTypeBuilder().register(Identifier.of(CrimsonMoon.MOD_ID, "palm"), BlockSetType.OAK);
}
