package crimsonmoon;

import crimsonmoon.block.ModBlocks;
import crimsonmoon.block.entity.ModBlockEntities;
import crimsonmoon.entity.ModBoats;
import crimsonmoon.item.ModInstruments;
import crimsonmoon.item.ModItemGroup;
import crimsonmoon.item.ModItems;
import crimsonmoon.painting.ModPaintings;
import crimsonmoon.sounds.ModSounds;
import crimsonmoon.world.feature.ModFeatures;
import crimsonmoon.world.gen.ModWorldGeneration;
import crimsonmoon.world.tree.ModFoliagePlacerTypes;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.TillableBlockRegistry;
import net.minecraft.block.Blocks;
import net.minecraft.item.HoeItem;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrimsonMoon implements ModInitializer {
	public static final String MOD_ID = "crimson-moon";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroup.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		ModWorldGeneration.generateModWorldGeneration();

		ModPaintings.registerPaintings();

		ModBlockEntities.registerBlockEntities();

		ModBoats.registerBoats();

		ModFeatures.registerModFeatures();

		ModFoliagePlacerTypes.register();

		ModSounds.registerSounds();
		ModInstruments.registerInstruments();

		TillableBlockRegistry.register(ModBlocks.CORRUPTED_GRASS_BLOCK, HoeItem::canTillFarmland, HoeItem.createTillAction(Blocks.FARMLAND.getDefaultState()));
		TillableBlockRegistry.register(ModBlocks.CORRUPTED_DIRT, HoeItem::canTillFarmland, HoeItem.createTillAction(Blocks.FARMLAND.getDefaultState()));
		TillableBlockRegistry.register(ModBlocks.ACIDIC_GRASS_BLOCK, HoeItem::canTillFarmland, HoeItem.createTillAction(Blocks.FARMLAND.getDefaultState()));
		TillableBlockRegistry.register(ModBlocks.ACIDIC_DIRT, HoeItem::canTillFarmland, HoeItem.createTillAction(Blocks.FARMLAND.getDefaultState()));

		CompostingChanceRegistry.INSTANCE.add(ModBlocks.BUSH, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.WILD_BUSH, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.WEEDS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CAT_TAILS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.WITHERED_BUSH, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.WITHERED_WILD_BUSH, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.WITHERED_WEEDS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.WITHERED_CAT_TAILS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_TORCHFLOWER, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.ACID_FLOWER, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.PINK_FLOWER, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_WITHER_ROSE, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.ACIDIC_LILAC, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.ACIDIC_PITCHER, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.ACIDIC_SAPLING, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_SAPLING, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.PALM_SAPLING, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.WITHERED_PALM_SAPLING, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CHARRED_FUNGUS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CHARRED_WART_BLOCK, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_CLOSED_EYEBLOSSOM, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_OPEN_EYEBLOSSOM, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.ACIDIC_GRASS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.ACIDIC_TALL_GRASS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_GRASS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_TALL_GRASS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_POPPY, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CHARRED_VINES, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.FIRE_FLOWER, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.GLOOM_BERRIES, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModItems.ACIDIC_PITCHER_POD, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.ACIDIC_MUSHROOM, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CORRUPTED_MUSHROOM, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.BLACKENED_MUSHROOM, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.CHARRED_FUNGUS, 0.3f);
		CompostingChanceRegistry.INSTANCE.add(ModBlocks.DEAD_BLOOD_BUSH, 0.3f);
	}
}
