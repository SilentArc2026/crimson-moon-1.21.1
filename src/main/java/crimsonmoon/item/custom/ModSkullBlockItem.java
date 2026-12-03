package crimsonmoon.item.custom;

import net.minecraft.block.Block;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Equipment;
import net.minecraft.item.VerticallyAttachableBlockItem;
import net.minecraft.util.math.Direction;

public class ModSkullBlockItem extends VerticallyAttachableBlockItem implements Equipment {
    public ModSkullBlockItem(Block standingBlock, Block wallBlock, Settings settings) {
        super(standingBlock, wallBlock, settings, Direction.DOWN);
    }

    @Override
    public EquipmentSlot getSlotType() {
        return EquipmentSlot.HEAD;
    }
}
