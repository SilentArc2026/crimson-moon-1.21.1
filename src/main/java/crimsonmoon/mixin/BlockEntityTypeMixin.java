package crimsonmoon.mixin;

import crimsonmoon.block.ModBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityType.class)
public class BlockEntityTypeMixin {

    @Inject(method = "supports", at = @At("HEAD"), cancellable = true)
    private void supportBloodSculkBlocks(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (BlockEntityType.SCULK_CATALYST.equals(this) && state.isOf(ModBlocks.BLOOD_SCULK_CATALYST)) {
            cir.setReturnValue(true);
        } else if (BlockEntityType.SCULK_SENSOR.equals(this) && state.isOf(ModBlocks.BLOOD_SCULK_SENSOR)) {
            cir.setReturnValue(true);
        } else if (BlockEntityType.SCULK_SHRIEKER.equals(this) && state.isOf(ModBlocks.BLOOD_SCULK_SHRIEKER)) {
            cir.setReturnValue(true);
        }
    }
    @Inject(method = "supports", at = @At("HEAD"), cancellable = true)
    private void crimsonmoon$supportCustomSkulls(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this == BlockEntityType.SKULL) {
            if (state.isOf(ModBlocks.VILLAGER_SACRIFICE_SKULL)
                    || state.isOf(ModBlocks.VILLAGER_SACRIFICE_WALL_SKULL)
                    || state.isOf(ModBlocks.HEROBRINES_HEAD)
                    || state.isOf(ModBlocks.HEROBRINES_WALL_HEAD)) {
                cir.setReturnValue(true);
            }
        }
    }
}