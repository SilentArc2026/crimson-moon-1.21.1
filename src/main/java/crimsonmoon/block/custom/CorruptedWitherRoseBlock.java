package crimsonmoon.block.custom;

import net.minecraft.block.BlockState;
import net.minecraft.block.WitherRoseBlock;
import net.minecraft.component.type.SuspiciousStewEffectsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Difficulty;
import net.minecraft.world.World;

public class CorruptedWitherRoseBlock extends WitherRoseBlock {
    private final RegistryEntry<StatusEffect> customEffect;
    private final int duration;
    private final int amplifier;

    public CorruptedWitherRoseBlock(SuspiciousStewEffectsComponent suspiciousStewEffect,
                                    RegistryEntry<StatusEffect> customEffect, int duration, int amplifier, Settings settings) {
        super(suspiciousStewEffect, settings);
        this.customEffect = customEffect;
        this.duration = duration;
        this.amplifier = amplifier;
    }

    public CorruptedWitherRoseBlock(RegistryEntry<StatusEffect> stewEffect, float stewDurationSeconds,
                                    RegistryEntry<StatusEffect> customEffect, int duration, int amplifier, Settings settings) {
        super(stewEffect, stewDurationSeconds, settings);
        this.customEffect = customEffect;
        this.duration = duration;
        this.amplifier = amplifier;
    }

    @Override
    public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (!world.isClient && world.getDifficulty() != Difficulty.PEACEFUL) {
            if (entity instanceof LivingEntity livingEntity) {
                if (!livingEntity.isInvulnerableTo(world.getDamageSources().wither())) {
                    livingEntity.addStatusEffect(
                            new StatusEffectInstance(this.customEffect, this.duration, this.amplifier)
                    );
                }
            }
        }
    }
}
