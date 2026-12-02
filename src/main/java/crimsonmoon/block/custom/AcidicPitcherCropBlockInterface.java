package crimsonmoon.block.custom;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;

public interface AcidicPitcherCropBlockInterface {
    boolean isFertilizable(WorldView world, BlockPos pos, BlockState state, boolean isClient);
}
