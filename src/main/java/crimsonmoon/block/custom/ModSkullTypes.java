package crimsonmoon.block.custom;

import crimsonmoon.CrimsonMoon;
import net.minecraft.block.SkullBlock;

public enum ModSkullTypes implements SkullBlock.SkullType {
    VILLAGER_SACRIFICE_SKULL(CrimsonMoon.MOD_ID + ":13_villager_sacrifice_skull"),
    HEROBRINES_HEAD(CrimsonMoon.MOD_ID + ":herobrines_head");

    private final String id;

    ModSkullTypes(String id) {
        this.id = id;
        SkullBlock.SkullType.TYPES.put(id, this);
    }

    @Override
    public String asString() {
        return this.id;
    }
}
