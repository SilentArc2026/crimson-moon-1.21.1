package crimsonmoon.mixin.client;

import com.google.common.collect.ImmutableMap;
import crimsonmoon.CrimsonMoon;
import crimsonmoon.block.custom.ModSkullTypes;
import net.minecraft.block.SkullBlock;
import net.minecraft.client.render.block.entity.SkullBlockEntityModel;
import net.minecraft.client.render.block.entity.SkullBlockEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.EntityModelLoader;
import net.minecraft.client.render.entity.model.SkullEntityModel;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;

@Mixin(SkullBlockEntityRenderer.class)
public class SkullBlockEntityRendererMixin {
    @Shadow @Final private static Map<SkullBlock.SkullType, Identifier> TEXTURES;

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void crimsonmoon$registerSkullTextures(CallbackInfo ci) {
        TEXTURES.put(ModSkullTypes.VILLAGER_SACRIFICE_SKULL,
                Identifier.of(CrimsonMoon.MOD_ID, "textures/entity/skull/13_villager_sacrifice_skull.png"));
        TEXTURES.put(ModSkullTypes.HEROBRINES_HEAD,
                Identifier.of(CrimsonMoon.MOD_ID, "textures/entity/skull/herobrines_head.png"));
    }

    @Inject(method = "getModels", at = @At("RETURN"), cancellable = true)
    private static void crimsonmoon$registerSkullModels(EntityModelLoader modelLoader,
                                                        CallbackInfoReturnable<Map<SkullBlock.SkullType, SkullBlockEntityModel>> cir) {
        ImmutableMap.Builder<SkullBlock.SkullType, SkullBlockEntityModel> builder = ImmutableMap.builder();
        builder.putAll(cir.getReturnValue());
        // EntityModelLayers.PLAYER_HEAD gives the standard 8x8x8 head with outer hat layer (64x64 UV)
        // Use EntityModelLayers.SKELETON_SKULL if your texture is 64x32 without a hat layer
        builder.put(ModSkullTypes.VILLAGER_SACRIFICE_SKULL,
                new SkullEntityModel(modelLoader.getModelPart(EntityModelLayers.PLAYER_HEAD)));
        builder.put(ModSkullTypes.HEROBRINES_HEAD,
                new SkullEntityModel(modelLoader.getModelPart(EntityModelLayers.PLAYER_HEAD)));
        cir.setReturnValue(builder.build());
    }
}
