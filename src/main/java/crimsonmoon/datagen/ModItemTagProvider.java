package crimsonmoon.datagen;

import crimsonmoon.block.ModBlocks;
import crimsonmoon.item.ModItems;
import crimsonmoon.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import java.util.concurrent.CompletableFuture;

import static com.blackgear.vanillabackport.core.data.tags.ModItemTags.SPEARS;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.DARKSTEEL_HELMET, ModItems.DARKSTEEL_CHESTPLATE, ModItems.DARKSTEEL_LEGGINGS, ModItems.DARKSTEEL_BOOTS, ModItems.CRIMSON_HELMET, ModItems.CRIMSON_CHESTPLATE, ModItems.CRIMSON_LEGGINGS, ModItems.CRIMSON_BOOTS, ModItems.VAMPYRITE_BOOTS, ModItems.VAMPYRITE_LEGGINGS, ModItems.VAMPYRITE_CHESTPLATE, ModItems.VAMPYRITE_HELMET, ModItems.SOLARIUM_BOOTS, ModItems.SOLARIUM_LEGGINGS, ModItems.SOLARIUM_CHESTPLATE, ModItems.SOLARIUM_HELMET, ModItems.TURQITE_BOOTS, ModItems.TURQITE_LEGGINGS, ModItems.TURQITE_CHESTPLATE, ModItems.TURQITE_HELMET);
        getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.STRIPPED_CHARRED_WOOD.asItem(), ModBlocks.STRIPPED_CHARRED_LOG.asItem(), ModBlocks.CHARRED_WOOD.asItem(), ModBlocks.CHARRED_LOG.asItem(), ModBlocks.CORRUPTED_LOG.asItem(), ModBlocks.CORRUPTED_WOOD.asItem(), ModBlocks.STRIPPED_CORRUPTED_LOG.asItem(), ModBlocks.STRIPPED_CORRUPTED_WOOD.asItem(), ModBlocks.STRIPPED_ACIDIC_WOOD.asItem(), ModBlocks.STRIPPED_ACIDIC_LOG.asItem(), ModBlocks.ACIDIC_LOG.asItem(), ModBlocks.ACIDIC_WOOD.asItem(), ModBlocks.PALM_LOG.asItem(), ModBlocks.PALM_WOOD.asItem(), ModBlocks.STRIPPED_PALM_LOG.asItem(), ModBlocks.STRIPPED_PALM_WOOD.asItem(), ModBlocks.WITHERED_PALM_LOG.asItem(), ModBlocks.WITHERED_PALM_WOOD.asItem(), ModBlocks.STRIPPED_WITHERED_PALM_LOG.asItem(), ModBlocks.STRIPPED_WITHERED_PALM_WOOD.asItem());
        getOrCreateTagBuilder(ItemTags.PLANKS)
                .add(ModBlocks.CORRUPTED_PLANKS.asItem(), ModBlocks.ACIDIC_PLANKS.asItem(), ModBlocks.CHARRED_PLANKS.asItem(), ModBlocks.PALM_PLANKS.asItem(), ModBlocks.WITHERED_PALM_PLANKS.asItem());
        getOrCreateTagBuilder(ItemTags.WOODEN_SLABS)
                .add(ModBlocks.ACIDIC_SLAB.asItem(), ModBlocks.CORRUPTED_SLAB.asItem(), ModBlocks.CHARRED_SLAB.asItem(), ModBlocks.PALM_SLAB.asItem(), ModBlocks.WITHERED_PALM_SLAB.asItem());
        getOrCreateTagBuilder(ItemTags.SMALL_FLOWERS)
                .add(ModBlocks.DEAD_BLOOD_BUSH.asItem(), ModBlocks.FIRE_FLOWER.asItem(), ModBlocks.WITHERED_CAT_TAILS.asItem(), ModBlocks.WITHERED_WEEDS.asItem(), ModBlocks.WITHERED_BUSH.asItem(), ModBlocks.WITHERED_WILD_BUSH.asItem(), ModBlocks.WEEDS.asItem(), ModBlocks.BUSH.asItem(), ModBlocks.WILD_BUSH.asItem(), ModBlocks.PINK_FLOWER.asItem(), ModBlocks.CORRUPTED_POPPY.asItem(), ModBlocks.ACID_FLOWER.asItem(), ModBlocks.CORRUPTED_OPEN_EYEBLOSSOM.asItem(), ModBlocks.CORRUPTED_WITHER_ROSE.asItem());
        getOrCreateTagBuilder(ItemTags.DAMPENS_VIBRATIONS)
                .add(ModBlocks.BLOOD_SCULK_SENSOR.asItem());
        getOrCreateTagBuilder(ItemTags.ARMOR_ENCHANTABLE)
                .add(ModItems.LEATHER_BRACERS, ModItems.CHAIN_FISHNETS, ModItems.IRON_BRACERS,
                        ModItems.GOLD_BRACERS, ModItems.DIAMOND_BRACERS, ModItems.NETHERITE_BRACERS,
                        ModItems.COPPER_BRACERS, ModItems.VAMPYRITE_BRACERS, ModItems.TURQITE_BRACERS,
                        ModItems.CRIMSON_BRACERS, ModItems.DARKSTEEL_BRACERS, ModItems.SOLARIUM_BRACERS);
        getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ModItems.LEATHER_BRACERS, ModItems.CHAIN_FISHNETS, ModItems.IRON_BRACERS,
                        ModItems.GOLD_BRACERS, ModItems.DIAMOND_BRACERS, ModItems.NETHERITE_BRACERS,
                        ModItems.COPPER_BRACERS, ModItems.VAMPYRITE_BRACERS, ModItems.TURQITE_BRACERS,
                        ModItems.CRIMSON_BRACERS, ModItems.DARKSTEEL_BRACERS, ModItems.SOLARIUM_BRACERS);
        getOrCreateTagBuilder(ItemTags.EQUIPPABLE_ENCHANTABLE)
                .add(ModItems.LEATHER_BRACERS, ModItems.CHAIN_FISHNETS, ModItems.IRON_BRACERS,
                        ModItems.GOLD_BRACERS, ModItems.DIAMOND_BRACERS, ModItems.NETHERITE_BRACERS,
                        ModItems.COPPER_BRACERS, ModItems.VAMPYRITE_BRACERS, ModItems.TURQITE_BRACERS,
                        ModItems.CRIMSON_BRACERS, ModItems.DARKSTEEL_BRACERS, ModItems.SOLARIUM_BRACERS);

        getOrCreateTagBuilder(ModTags.Items.CHARRED_LOGS)
                .add(ModBlocks.CHARRED_LOG.asItem(), ModBlocks.CHARRED_WOOD.asItem(), ModBlocks.STRIPPED_CHARRED_LOG.asItem(), ModBlocks.STRIPPED_CHARRED_WOOD.asItem());
        getOrCreateTagBuilder(ModTags.Items.CORRUPTED_LOGS)
                .add(ModBlocks.CORRUPTED_LOG.asItem(), ModBlocks.CORRUPTED_WOOD.asItem(), ModBlocks.STRIPPED_CORRUPTED_LOG.asItem(), ModBlocks.STRIPPED_CORRUPTED_WOOD.asItem());
        getOrCreateTagBuilder(ModTags.Items.ACIDIC_LOGS)
                .add(ModBlocks.ACIDIC_LOG.asItem(), ModBlocks.ACIDIC_WOOD.asItem(), ModBlocks.STRIPPED_ACIDIC_LOG.asItem(), ModBlocks.STRIPPED_ACIDIC_WOOD.asItem());
        getOrCreateTagBuilder(ModTags.Items.PALM_LOGS)
                .add(ModBlocks.PALM_LOG.asItem(), ModBlocks.PALM_WOOD.asItem(), ModBlocks.STRIPPED_PALM_LOG.asItem(), ModBlocks.STRIPPED_PALM_WOOD.asItem());
        getOrCreateTagBuilder(ModTags.Items.WITHERED_PALM_LOGS)
                .add(ModBlocks.WITHERED_PALM_LOG.asItem(), ModBlocks.WITHERED_PALM_WOOD.asItem(), ModBlocks.STRIPPED_WITHERED_PALM_LOG.asItem(), ModBlocks.STRIPPED_WITHERED_PALM_WOOD.asItem());
        getOrCreateTagBuilder(SPEARS)
                .add(ModItems.VAMPYRITE_SPEAR)
                .add(ModItems.TURQITE_SPEAR)
                .add(ModItems.CRIMSON_SPEAR)
                .add(ModItems.DARKSTEEL_PIKE)
                .add(ModItems.SOLARIUM_SPEAR);

    }

}