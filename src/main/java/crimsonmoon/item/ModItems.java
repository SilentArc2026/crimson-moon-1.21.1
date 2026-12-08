package crimsonmoon.item;

import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import com.terraformersmc.terraform.boat.api.item.TerraformBoatItemHelper;
import crimsonmoon.CrimsonMoon;
import crimsonmoon.block.ModBlocks;
import crimsonmoon.entity.ModBoats;
import crimsonmoon.item.custom.BladeItem;
import crimsonmoon.item.custom.BracerItem;
import crimsonmoon.item.custom.ModSkullBlockItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModItems {
    public static final Item ACIDIC_LEATHER = registerItem("acidic_leather",
            new Item(new Item.Settings()));
    public static final Item FOOL = registerItem("0_fool",
            new Item(new Item.Settings()));
    public static final Item MAGICIAN = registerItem("1_magician",
            new Item(new Item.Settings()));
    public static final Item PRIESTESS = registerItem("2_priestess",
            new Item(new Item.Settings()));
    public static final Item EMPRESS = registerItem("3_empress",
            new Item(new Item.Settings()));
    public static final Item EMPEROR = registerItem("4_emperor",
            new Item(new Item.Settings()));
    public static final Item HIEROPHANT = registerItem("5_hierophant",
            new Item(new Item.Settings()));
    public static final Item LOVERS = registerItem("6_lovers",
            new Item(new Item.Settings()));
    public static final Item CHARIOT = registerItem("7_chariot",
            new Item(new Item.Settings()));
    public static final Item JUSTICE = registerItem("8_justice",
            new Item(new Item.Settings()));
    public static final Item HERMIT = registerItem("9_hermit",
            new Item(new Item.Settings()));
    public static final Item FORTUNE = registerItem("10_fortune",
            new Item(new Item.Settings()));
    public static final Item STRENGTH = registerItem("11_strength",
            new Item(new Item.Settings()));
    public static final Item HANGED_MAN = registerItem("12_hanged_man",
            new Item(new Item.Settings()));
    public static final Item DEATH = registerItem("13_death",
            new Item(new Item.Settings()));
    public static final Item UNIVERSE = registerItem("21_universe",
            new Item(new Item.Settings()));
    public static final Item ROSE = registerItem("0_rose",
            new Item(new Item.Settings()));
    public static final Item WAND = registerItem("1_wand",
            new Item(new Item.Settings()));
    public static final Item CRESCENT_MOON = registerItem("2_crescent_moon",
            new Item(new Item.Settings()));
    public static final Item CROWN_OF_STARS = registerItem("3_crown_of_stars",
            new Item(new Item.Settings()));
    public static final Item SCEPTER = registerItem("4_scepter",
            new Item(new Item.Settings()));
    public static final Item PAPAL_CROSS = registerItem("5_papal_cross",
            new Item(new Item.Settings()));
    public static final Item TREE_OF_LIFE = registerItem("6_tree_of_life",
            new Item(new Item.Settings()));
    public static final Item STAR_CANOPY = registerItem("7_star_canopy",
            new Item(new Item.Settings()));
    public static final Item SCALES = registerItem("8_scales",
            new Item(new Item.Settings()));
    public static final Item STAR_LANTERN = registerItem("9_star_lantern",
            new Item(new Item.Settings()));
    public static final Item WHEEL_OF_FORTUNE = registerItem("10_wheel_of_fortune",
            new Item(new Item.Settings()));
    public static final Item FLORAL_GARLAND = registerItem("11_floral_garland",
            new Item(new Item.Settings()));
    public static final Item HALO = registerItem("12_halo",
            new Item(new Item.Settings()));
    public static final Item VILLAGER_SACRIFICE_SKULL = registerItem("13_villager_sacrifice_skull",
            new ModSkullBlockItem(ModBlocks.VILLAGER_SACRIFICE_SKULL, ModBlocks.VILLAGER_SACRIFICE_WALL_SKULL,
                    new Item.Settings().rarity(Rarity.UNCOMMON)));
    public static final Item GLOBE = registerItem("21_globe",
            new Item(new Item.Settings()));
    public static final Item DARKSTEEL_INGOT = registerItem("darksteel_ingot",
            new Item(new Item.Settings().fireproof()));
    public static final Item DARKSTEEL_NUGGET = registerItem("darksteel_nugget",
            new Item(new Item.Settings().fireproof()));
    public static final Item THE_BEHEMOTHS_HORN = registerItem("the_behemoths_horn",
            new GoatHornItem(new Item.Settings().maxCount(1), ModInstruments.BEHEMOTH_HORNS));
    public static final Item ACIDIC_LEATHER_HORSE_ARMOR = registerItem("acidic_leather_horse_armor",
            new AnimalArmorItem(ModArmorMaterials.ACIDIC_LEATHER, AnimalArmorItem.Type.EQUESTRIAN, false, new Item.Settings().maxCount(1)));
    public static final Item DARKSTEEL_HORSE_ARMOR = registerItem("darksteel_horse_armor",
            new AnimalArmorItem(ModArmorMaterials.DARKSTEEL, AnimalArmorItem.Type.EQUESTRIAN, false, new Item.Settings().maxCount(1)));
    public static final Item ACIDIC_SADDLE = registerItem("acidic_saddle",
            new SaddleItem(new Item.Settings().maxCount(1)));
    public static final Item CORRUPTED_STAR = registerItem("corrupted_star",
            new Item(new Item.Settings()));
    public static final Item PLUME_OF_CRIMSON = registerItem("plume_of_crimson",
            new Item(new Item.Settings()));
    public static final Item RAW_ACIDIC_BEEF = registerItem("raw_acidic_beef",
            new Item(new Item.Settings().food(ModFoodComponents.RAW_ACIDIC_BEEF)));
    public static final Item Crimsonite_Ingot = registerItem("crimsonite_ingot",
            new Item(new Item.Settings().fireproof()));
    public static final Item Crimsonite_upgrade_smithing_template = registerItem("crimsonite_upgrade_smithing_template",
            new Item(new Item.Settings().fireproof()));
    public static final Item Crimsonite_Plate = registerItem("crimsonite_plate",
            new Item(new Item.Settings().fireproof()));
    public static final Item SOLAR_STAR = registerItem("solar_star",
            new Item(new Item.Settings().fireproof()));
    public static final Item SOLARIUM_UPGRADE_SMITHING_TEMPLATE = registerItem("solarium_upgrade_smithing_template",
            new Item(new Item.Settings().fireproof()));
    public static final Item DIAMOND_ROD = registerItem("diamond_rod",
            new Item(new Item.Settings()));
    public static final Item RAW_VAMPYRITE = registerItem("raw_vampyrite",
            new Item(new Item.Settings()));
    public static final Item SOLARIUM_INGOT = registerItem("solarium_ingot",
            new Item(new Item.Settings().fireproof()));
    public static final Item VAMPYRITE_INGOT = registerItem("vampyrite_ingot",
            new Item(new Item.Settings()));
    public static final Item REFINED_TURQITE = registerItem("refined_turqite",
            new Item(new Item.Settings()));
    public static final Item TURQITE_UPGRADE_SMITHING_TEMPLATE = registerItem("turqite_upgrade_smithing_template",
            new Item(new Item.Settings()));
    public static final Item HEAVENLY_UPGRADE_SMITHING_TEMPLATE = registerItem("heavenly_upgrade_smithing_template",
            new Item(new Item.Settings().fireproof()));
    public static final Item TURQITE_CRYSTAL = registerItem("turqite_crystal",
            new Item(new Item.Settings()));
    public static final Item CRIMSON_HELMET = registerItem("crimson_helmet",
            new ArmorItem(ModArmorMaterials.CRIMSON, ArmorItem.Type.HELMET,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(40))));
    public static final Item CRIMSON_CHESTPLATE = registerItem("crimson_chestplate",
            new ArmorItem(ModArmorMaterials.CRIMSON, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(40))));
    public static final Item CRIMSON_LEGGINGS = registerItem("crimson_leggings",
            new ArmorItem(ModArmorMaterials.CRIMSON, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(40))));
    public static final Item CRIMSON_BOOTS = registerItem("crimson_boots",
            new ArmorItem(ModArmorMaterials.CRIMSON, ArmorItem.Type.BOOTS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(40))));

    public static final Item VAMPYRITE_HELMET = registerItem("vampyrite_helmet",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.HELMET,
                    new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(35))));
    public static final Item VAMPYRITE_CHESTPLATE = registerItem("vampyrite_chestplate",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(35))));
    public static final Item VAMPYRITE_LEGGINGS = registerItem("vampyrite_leggings",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(35))));
    public static final Item VAMPYRITE_BOOTS = registerItem("vampyrite_boots",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.BOOTS,
                    new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(35))));

    public static final Item TURQITE_HELMET = registerItem("turqite_helmet",
            new ArmorItem(ModArmorMaterials.TURQITE, ArmorItem.Type.HELMET,
                    new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(38))));
    public static final Item TURQITE_CHESTPLATE = registerItem("turqite_chestplate",
            new ArmorItem(ModArmorMaterials.TURQITE, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(38))));
    public static final Item TURQITE_LEGGINGS = registerItem("turqite_leggings",
            new ArmorItem(ModArmorMaterials.TURQITE, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(38))));
    public static final Item TURQITE_BOOTS = registerItem("turqite_boots",
            new ArmorItem(ModArmorMaterials.TURQITE, ArmorItem.Type.BOOTS,
                    new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(38))));

    public static final Item SOLARIUM_HELMET = registerItem("solarium_helmet",
            new ArmorItem(ModArmorMaterials.SOLARIUM, ArmorItem.Type.HELMET,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(60))));
    public static final Item SOLARIUM_CHESTPLATE = registerItem("solarium_chestplate",
            new ArmorItem(ModArmorMaterials.SOLARIUM, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(60))));
    public static final Item SOLARIUM_LEGGINGS = registerItem("solarium_leggings",
            new ArmorItem(ModArmorMaterials.SOLARIUM, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(60))));
    public static final Item SOLARIUM_BOOTS = registerItem("solarium_boots",
            new ArmorItem(ModArmorMaterials.SOLARIUM, ArmorItem.Type.BOOTS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(60))));

    public static final Item DARKSTEEL_HELMET = registerItem("darksteel_helmet",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.HELMET,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(50))));
    public static final Item DARKSTEEL_CHESTPLATE = registerItem("darksteel_chestplate",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(50))));
    public static final Item DARKSTEEL_LEGGINGS = registerItem("darksteel_leggings",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(50))));
    public static final Item DARKSTEEL_BOOTS = registerItem("darksteel_boots",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.BOOTS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(50))));


    public static final Item VAMPYRITE_SPEAR = registerItem("vampyrite_spear",
            new SpearItem(
                    ModToolMaterial.VAMPYRITE,
                    1.05F, 1.075F, 0.50F,
                    2.00F, 7.00F, 5.00F, 4.80F,
                    8.50F, 4.30F, new Item.Settings()));

    public static final Item TURQITE_SPEAR = registerItem("turqite_spear",
            new SpearItem(
                    ModToolMaterial.TURQITE,
                    1.10F, 1.15F, 0.50F,
                    1.80F, 6.80F, 4.75F, 4.60F,
                    8.25F, 4.10F, new Item.Settings()));

    public static final Item CRIMSON_SPEAR = registerItem("crimson_spear",
            new SpearItem(
                    ModToolMaterial.CRIMSON,
                    1.15F, 1.20F, 0.45F,
                    1.75F, 6.50F, 4.50F, 4.50F,
                    8.00F, 4.00F, new Item.Settings().fireproof()));

    public static final Item DARKSTEEL_PIKE = registerItem("darksteel_pike",
            new SpearItem(
                    ModToolMaterial.DARKSTEEL,
                    1.15F, 1.25F, 0.45F,
                    1.60F, 6.20F, 4.25F, 4.30F,
                    7.75F, 3.80F, new Item.Settings().fireproof()));

    public static final Item SOLARIUM_SPEAR = registerItem("solarium_spear",
            new SpearItem(
                    ModToolMaterial.SOLARIUM,
                    1.20F, 1.30F, 0.40F,
                    1.50F, 6.00F, 4.00F, 4.10F,
                    7.50F, 3.60F, new Item.Settings().fireproof()));




    public static final Item HEROBRINES_HEAD = registerItem("herobrines_head",
            new ModSkullBlockItem(ModBlocks.HEROBRINES_HEAD, ModBlocks.HEROBRINES_WALL_HEAD,
                    new Item.Settings().rarity(Rarity.UNCOMMON)));

    public static final Item ACIDIC_SIGN = registerItem("acidic_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.ACIDIC_SIGN, ModBlocks.ACIDIC_WALL_SIGN));
    public static final Item ACIDIC_HANGING_SIGN = registerItem("acidic_hanging_sign",
            new HangingSignItem(ModBlocks.ACIDIC_HANGING_SIGN, ModBlocks.ACIDIC_HANGING_WALL_SIGN, new Item.Settings().maxCount(16)));
    public static final Item CORRUPTED_SIGN = registerItem("corrupted_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.CORRUPTED_SIGN, ModBlocks.CORRUPTED_WALL_SIGN));
    public static final Item CORRUPTED_HANGING_SIGN = registerItem("corrupted_hanging_sign",
            new HangingSignItem(ModBlocks.CORRUPTED_HANGING_SIGN, ModBlocks.CORRUPTED_HANGING_WALL_SIGN, new Item.Settings().maxCount(16)));
    public static final Item CHARRED_SIGN = registerItem("charred_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.CHARRED_SIGN, ModBlocks.CHARRED_WALL_SIGN));
    public static final Item CHARRED_HANGING_SIGN = registerItem("charred_hanging_sign",
            new HangingSignItem(ModBlocks.CHARRED_HANGING_SIGN, ModBlocks.CHARRED_HANGING_WALL_SIGN, new Item.Settings().maxCount(16)));
    public static final Item PALM_SIGN = registerItem("palm_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.PALM_SIGN, ModBlocks.PALM_WALL_SIGN));
    public static final Item PALM_HANGING_SIGN = registerItem("palm_hanging_sign",
            new HangingSignItem(ModBlocks.PALM_HANGING_SIGN, ModBlocks.PALM_HANGING_WALL_SIGN, new Item.Settings().maxCount(16)));
    public static final Item WITHERED_PALM_SIGN = registerItem("withered_palm_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.WITHERED_PALM_SIGN, ModBlocks.WITHERED_PALM_WALL_SIGN));
    public static final Item WITHERED_PALM_HANGING_SIGN = registerItem("withered_palm_hanging_sign",
            new HangingSignItem(ModBlocks.WITHERED_PALM_HANGING_SIGN, ModBlocks.WITHERED_PALM_HANGING_WALL_SIGN, new Item.Settings().maxCount(16)));

    public static final Item CORRUPTED_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CORRUPTED_BOAT_ID, ModBoats.CORRUPTED_BOAT_KEY, false);
    public static final Item CORRUPTED_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CORRUPTED_CHEST_BOAT_ID, ModBoats.CORRUPTED_BOAT_KEY, true);
    public static final Item ACIDIC_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.ACIDIC_BOAT_ID, ModBoats.ACIDIC_BOAT_KEY, false);
    public static final Item ACIDIC_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.ACIDIC_CHEST_BOAT_ID, ModBoats.ACIDIC_BOAT_KEY, true);
    public static final Item CHARRED_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CHARRED_BOAT_ID, ModBoats.CHARRED_BOAT_KEY, false);
    public static final Item CHARRED_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CHARRED_CHEST_BOAT_ID, ModBoats.CHARRED_BOAT_KEY, true);
    public static final Item PALM_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.PALM_BOAT_ID, ModBoats.PALM_BOAT_KEY, false);
    public static final Item PALM_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.PALM_CHEST_BOAT_ID, ModBoats.PALM_BOAT_KEY, true);
    public static final Item WITHERED_PALM_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.WITHERED_PALM_BOAT_ID, ModBoats.WITHERED_PALM_BOAT_KEY, false);
    public static final Item WITHERED_PALM_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.WITHERED_PALM_CHEST_BOAT_ID, ModBoats.WITHERED_PALM_BOAT_KEY, true);

    public static final Item GLOOM_BERRIES = registerItem("gloom_berries",
            new AliasedBlockItem(ModBlocks.CHARRED_VINES, new Item.Settings()
                    .food(new FoodComponent.Builder().nutrition(2).saturationModifier(0.1F).build())));

    public static final Item ACIDIC_PITCHER_POD = registerItem("acidic_pitcher_pod",
            new AliasedBlockItem(ModBlocks.ACIDIC_PITCHER_CROP, new Item.Settings()));

    public static final Item CORRUPTED_TORCHFLOWER_SEEDS = registerItem("corrupted_torchflower_seeds",
            new AliasedBlockItem(ModBlocks.CORRUPTED_TORCHFLOWER_CROP, new Item.Settings()));

    public static final Item CHAIN_FISHNETS = registerItem("chain_fishnets",
            new BracerItem(ArmorMaterials.CHAIN, 1, 2, new Item.Settings(), 15));
    public static final Item CRIMSON_BRACERS = registerItem("crimson_bracers",
            new BracerItem(ModArmorMaterials.CRIMSON, 3, 4, new Item.Settings().fireproof(), 40));
    public static final Item DARKSTEEL_BRACERS = registerItem("darksteel_bracers",
            new BracerItem(ModArmorMaterials.DARKSTEEL, 4, 5, new Item.Settings().fireproof(), 50));
    public static final Item DIAMOND_BRACERS = registerItem("diamond_bracers",
            new BracerItem(ArmorMaterials.DIAMOND, 3, 3, new Item.Settings(), 33));
    public static final Item GOLD_BRACERS = registerItem("gold_bracers",
            new BracerItem(ArmorMaterials.GOLD, 2, 1, new Item.Settings(), 7));
    public static final Item IRON_BRACERS = registerItem("iron_bracers",
            new BracerItem(ArmorMaterials.IRON, 2, 2, new Item.Settings(), 15));
    public static final Item LEATHER_BRACERS = registerItem("leather_bracers",
            new BracerItem(ArmorMaterials.LEATHER, 1, 1, new Item.Settings(), 5));
    public static final Item NETHERITE_BRACERS = registerItem("netherite_bracers",
            new BracerItem(ArmorMaterials.NETHERITE, 4, 4, new Item.Settings().fireproof(), 37));
    public static final Item SOLARIUM_BRACERS = registerItem("solarium_bracers",
            new BracerItem(ModArmorMaterials.SOLARIUM, 5, 6, new Item.Settings().fireproof(), 60));
    public static final Item TURQITE_BRACERS = registerItem("turqite_bracers",
            new BracerItem(ModArmorMaterials.TURQITE, 3, 3, new Item.Settings(), 38));
    public static final Item VAMPYRITE_BRACERS = registerItem("vampyrite_bracers",
            new BracerItem(ModArmorMaterials.VAMPYRITE, 2, 2, new Item.Settings(), 35));
    public static final Item COPPER_BRACERS = registerItem("copper_bracers",
            new BracerItem(ModArmorMaterials.COPPER, 2, 1, new Item.Settings(), 11));

    // DARKSTEEL TOOLS
    public static final Item DARKSTEEL_DAGGER = registerItem("darksteel_dagger",
            new SwordItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 2, -2.0F))));
    public static final Item DARKSTEEL_PICKAXE = registerItem("darksteel_pickaxe",
            new PickaxeItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 1.0F, -2.8F))));
    public static final Item DARKSTEEL_HATCHET = registerItem("darksteel_hatchet",
            new AxeItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 5.0F, -3.0F))));
    public static final Item DARKSTEEL_SPADE = registerItem("darksteel_spade",
            new ShovelItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 1.5F, -3.0F))));
    public static final Item DARKSTEEL_TROWEL = registerItem("darksteel_trowel",
            new HoeItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, -ModToolMaterial.DARKSTEEL.getAttackDamage(), 0.0F))));

    // CRIMSON TOOLS & SWORD
    public static final Item CRIMSON_SWORD = registerItem("crimson_sword",
            new SwordItem(ModToolMaterial.CRIMSON, new Item.Settings().fireproof()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.CRIMSON, 3, -2.4F))));
    public static final Item Crimson_Pickaxe = registerItem("crimson_pickaxe",
            new PickaxeItem(ModToolMaterial.CRIMSON, new Item.Settings().fireproof()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.CRIMSON, 1.0F, -2.8F))));
    public static final Item Crimson_Axe = registerItem("crimson_axe",
            new AxeItem(ModToolMaterial.CRIMSON, new Item.Settings().fireproof()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.CRIMSON, 5.0F, -3.0F))));
    public static final Item Crimson_Shovel = registerItem("crimson_shovel",
            new ShovelItem(ModToolMaterial.CRIMSON, new Item.Settings().fireproof()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterial.CRIMSON, 1.5F, -3.0F))));
    public static final Item Crimson_Hoe = registerItem("crimson_hoe",
            new HoeItem(ModToolMaterial.CRIMSON, new Item.Settings().fireproof()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterial.CRIMSON, -ModToolMaterial.CRIMSON.getAttackDamage(), 0.0F))));

    // VAMPYRITE TOOLS & SWORD
    public static final Item VAMPYRITE_SWORD = registerItem("vampyrite_sword",
            new SwordItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 3, -2.4F))));
    public static final Item VAMPYRITE_PICKAXE = registerItem("vampyrite_pickaxe",
            new PickaxeItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 1.0F, -2.8F))));
    public static final Item VAMPYRITE_AXE = registerItem("vampyrite_axe",
            new AxeItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 5.0F, -3.0F))));
    public static final Item VAMPYRITE_SHOVEL = registerItem("vampyrite_shovel",
            new ShovelItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 1.5F, -3.0F))));
    public static final Item VAMPYRITE_HOE = registerItem("vampyrite_hoe",
            new HoeItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, -ModToolMaterial.VAMPYRITE.getAttackDamage(), 0.0F))));

    // TURQITE TOOLS & SWORD
    public static final Item TURQITE_SWORD = registerItem("turqite_sword",
            new SwordItem(ModToolMaterial.TURQITE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.TURQITE, 3, -2.4F))));
    public static final Item TURQITE_PICKAXE = registerItem("turqite_pickaxe",
            new PickaxeItem(ModToolMaterial.TURQITE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.TURQITE, 1.0F, -2.8F))));
    public static final Item TURQITE_AXE = registerItem("turqite_axe",
            new AxeItem(ModToolMaterial.TURQITE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.TURQITE, 5.0F, -3.0F))));
    public static final Item TURQITE_SHOVEL = registerItem("turqite_shovel",
            new ShovelItem(ModToolMaterial.TURQITE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterial.TURQITE, 1.5F, -3.0F))));
    public static final Item TURQITE_HOE = registerItem("turqite_hoe",
            new HoeItem(ModToolMaterial.TURQITE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterial.TURQITE, -ModToolMaterial.TURQITE.getAttackDamage(), 0.0F))));

    // SOLARIUM TOOLS & SWORD
    public static final Item SOLARIUM_SWORD = registerItem("solarium_sword",
            new SwordItem(ModToolMaterial.SOLARIUM, new Item.Settings().fireproof()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.SOLARIUM, 3, -2.4F))));
    public static final Item SOLARIUM_PICKAXE = registerItem("solarium_pickaxe",
            new PickaxeItem(ModToolMaterial.SOLARIUM, new Item.Settings().fireproof()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.SOLARIUM, 1.0F, -2.8F))));
    public static final Item SOLARIUM_AXE = registerItem("solarium_axe",
            new AxeItem(ModToolMaterial.SOLARIUM, new Item.Settings().fireproof()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.SOLARIUM, 5.0F, -3.0F))));
    public static final Item SOLARIUM_SHOVEL = registerItem("solarium_shovel",
            new ShovelItem(ModToolMaterial.SOLARIUM, new Item.Settings().fireproof()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterial.SOLARIUM, 1.5F, -3.0F))));
    public static final Item SOLARIUM_HOE = registerItem("solarium_hoe",
            new HoeItem(ModToolMaterial.SOLARIUM, new Item.Settings().fireproof()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterial.SOLARIUM, -ModToolMaterial.SOLARIUM.getAttackDamage(), 0.0F))));

    // SPECIALTY SWORDS
    public static final Item Blood_Blade = registerItem("blood_blade",
            new BladeItem(ModToolMaterial.CRIMSON, 7, -2.4F, new Item.Settings().fireproof()));

    public static final Item HEAVENLY_BLADE = registerItem("heavenly_blade",
            new BladeItem(ModToolMaterial.HEAVENLY, 10, -2.4F, new Item.Settings().fireproof()));




    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(CrimsonMoon.MOD_ID, name), item);
    }

    private static void itemGroupIngredients(FabricItemGroupEntries entries) {

    }

    public static void registerModItems() {
        CrimsonMoon.LOGGER.info("Registering Mod Items for " + CrimsonMoon.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::itemGroupIngredients);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(LEATHER_BRACERS);
            entries.add(CHAIN_FISHNETS);
            entries.add(COPPER_BRACERS);
            entries.add(IRON_BRACERS);
            entries.add(GOLD_BRACERS);
            entries.add(DIAMOND_BRACERS);
            entries.add(NETHERITE_BRACERS);
        });
    }
}
