package com.gabid.ezaciancraft.api;

import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_ADVANCED_ESSENTIA_STORAGE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_ADVANCED_PRIMAL_STAFF_WAND_ROD;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_ALCHEMICAL_MIXER;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_ALCHEMY_BLOCK_EXPERT;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_CRUDE_CRYSTALYIUM;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_CRYSTALYIUM_JAR;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_EZACIAN_STONE_DECORATIVE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_FORTRESS_ARMOR_CHESTPLATE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_FORTRESS_ARMOR_HELMET;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_FORTRESS_ARMOR_LEGGINGS;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_JAR;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_RESERVOIR;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_TRAVELLER_BOOTS;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_ALCHEMY_FURNACE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL_JAR;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL_RESERVOIR;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL_ROBES_ARMOR_CHESTPLATE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL_ROBES_ARMOR_HELMET;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL_ROBES_ARMOR_LEGGINGS;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_STAFF_OF_PRIMAL_RECONSTRUCTOR;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_TRANSPARENT_TUBE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_TUBE_PRESSURE_VALVE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_UPGRADED_BUFFER_TUBE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_CORE_PICKAXE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_GROWTH_HOE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_SEED_ORE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_STREAM_AXE;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_TERRA_SHATTER_SHOVEL;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_ZEPHYR_SWORD;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_WIRELESS_ESSENTIA_INTERFACE;

import java.util.HashMap;

public class EzacianCraftRecipeIds {

    // ARCANE WORKBENCH
    public static final String CRYSTALYIUM_JAR_VOID_RECIPE_ID = UNLOCALE_CRYSTALYIUM_JAR + "Void";
    public static final String SHADOW_VOID_METAL_JAR_VOID_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL_JAR + "Void";
    public static final String MAGIC_ALLOY_JAR_VOID_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL_JAR + "Void";

    public static final String DECORATIVE_BLOCK_EZACIAN_SYMBOL_RECIPE_ID = UNLOCALE_EZACIAN_STONE_DECORATIVE + "_0";

    public static final String MAGIC_ALLOY_RECIPE_ID = UNLOCALE_MAGIC_ALLOY;

    public static final String MAGIC_ALLOY_TRAVELLER_BOOTS_RECIPE_ID = UNLOCALE_MAGIC_ALLOY_TRAVELLER_BOOTS;

    public static final String TRANSPARENT_TUBE_RECIPE_ID = UNLOCALE_TRANSPARENT_TUBE;
    public static final String TRANSPARENT_TUBE_CONVERSION_RECIPE_ID = UNLOCALE_TRANSPARENT_TUBE + "Conversion";

    public static final String UPGRADED_BUFFER_TUBE_RECIPE_ID = UNLOCALE_UPGRADED_BUFFER_TUBE;

    public static final String MAGIC_ALLOY_CAP_INTERT_RECIPE_ID = UNLOCALE_MAGIC_ALLOY + "Cap";

    // CRUCIBLE
    public static final String CRYSTALYIUM_CLUSTER_RECIPE_ID = UNLOCALE_CRUDE_CRYSTALYIUM + "Cluster";
    public static final String CRYSTALYIUM_DUPLICATION_RECIPE_ID = UNLOCALE_CRUDE_CRYSTALYIUM + "Dupe";

    public static final String CAULDRON_SHADOW_VOID_METAL_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL + "Cauldron";

    public static final String CAULDRON_SHADOW_VOID_METAL_ORE_TO_CLUSTER_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL
        + "Cluster";

    public static final String VOID_SEED_CONVERSION_RECIPE_ID = UNLOCALE_VOID_SEED_ORE + "ConversionRecipe";

    // stored all the recipe ids generated on the recipe registry
    public static final HashMap<String, String> ASPECT_SEED_REGISTERED_RECIPE_IDS = new HashMap<>();

    public static final String MERCURIAL_EXCHANGE_IRON_RECIPE_ID = "mercurialExchangeIron";
    public static final String MERCURIAL_EXCHANGE_GOLD_RECIPE_ID = "mercurialExchangeGold";

    // Arcane Infusion
    public static final String ALCHEMICAL_MIXER_RECIPE_ID = UNLOCALE_ALCHEMICAL_MIXER;

    public static final String WIRELESS_ESSENTIA_OUT_RECIPE_ID = UNLOCALE_WIRELESS_ESSENTIA_INTERFACE + "Out";
    public static final String WIRELESS_ESSENTIA_IN_RECIPE_ID = UNLOCALE_WIRELESS_ESSENTIA_INTERFACE + "In";

    public static final String TUBE_PRESSURE_VALVE_RECIPE_ID = UNLOCALE_TUBE_PRESSURE_VALVE;

    public static final String SHADOW_ALCHEMY_FURNACE_RECIPE_ID = UNLOCALE_SHADOW_ALCHEMY_FURNACE;

    public static final String ELEMENTAL_VOID_PICKAXE_RECIPE_ID = UNLOCALE_VOID_CORE_PICKAXE;
    public static final String ELEMENTAL_VOID_SHOVEL_RECIPE_ID = UNLOCALE_VOID_TERRA_SHATTER_SHOVEL;
    public static final String ELEMENTAL_VOID_AXE_RECIPE_ID = UNLOCALE_VOID_STREAM_AXE;
    public static final String ELEMENTAL_VOID_HOE_RECIPE_ID = UNLOCALE_VOID_GROWTH_HOE;
    public static final String ELEMENTAL_VOID_SWORD_RECIPE_ID = UNLOCALE_VOID_ZEPHYR_SWORD;

    public static final String SHADOW_VOID_METAL_ROBES_HELMET_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL_ROBES_ARMOR_HELMET;
    public static final String SHADOW_VOID_METAL_ROBES_CHESTPLATE_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL_ROBES_ARMOR_CHESTPLATE;
    public static final String SHADOW_VOID_METAL_ROBES_LEGGINGS_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL_ROBES_ARMOR_LEGGINGS;

    public static final String STAFF_OF_PRIMAL_RECONSTRUCTOR_RECIPE_ID = UNLOCALE_STAFF_OF_PRIMAL_RECONSTRUCTOR;

    public static final String SHADOW_VOID_METAL_CAP_INERT_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL + "Cap";
    public static final String SHADOW_VOID_METAL_CAP_CHARGED_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL + "CapCharged";

    public static final String ADVANCED_PRIMAL_WAND_RECIPE_ID = UNLOCALE_ADVANCED_PRIMAL_STAFF_WAND_ROD + "Wand";
    public static final String ADVANCED_PRIMAL_STAFF_RECIPE_ID = UNLOCALE_ADVANCED_PRIMAL_STAFF_WAND_ROD + "Staff";

    public static final String CRYSTALYIUM_JAR_RECIPE_ID = UNLOCALE_CRYSTALYIUM_JAR;
    public static final String SHADOW_VOID_METAL_JAR_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL_JAR;
    public static final String MAGIC_ALLOY_JAR_RECIPE_ID = UNLOCALE_MAGIC_ALLOY_JAR;

    public static final String SHADOW_VOID_METAL_RESERVOIR_RECIPE_ID = UNLOCALE_SHADOW_VOID_METAL_RESERVOIR;
    public static final String MAGIC_ALLOY_RESERVOIR_RECIPE_ID = UNLOCALE_MAGIC_ALLOY_RESERVOIR;

    public static final String MAGIC_ALLOY_CAP_CHARGED_RECIPE_ID = UNLOCALE_MAGIC_ALLOY + "CapCharged";

    public static final String MAGIC_ALLOY_FORTRESS_ARMOR_HELMET_RECIPE_ID = UNLOCALE_MAGIC_ALLOY_FORTRESS_ARMOR_HELMET;
    public static final String MAGIC_ALLOY_FORTRESS_ARMOR_CHESTPLATE_RECIPE_ID = UNLOCALE_MAGIC_ALLOY_FORTRESS_ARMOR_CHESTPLATE;
    public static final String MAGIC_ALLOY_FORTRESS_ARMOR_LEGGINGS_RECIPE_ID = UNLOCALE_MAGIC_ALLOY_FORTRESS_ARMOR_LEGGINGS;

    public static final String ALCHEMY_BLOCK_EXPERT_RECIPE_ID = UNLOCALE_ALCHEMY_BLOCK_EXPERT;

    // Multiblock
    public static final String ADVANCED_ARCANE_WORKBENCH_MUTLIBLOCK_ID = "advancedArcaneWorkbenchMulti";

    public static final String ADVANCED_ESSENTIA_STORAGE_MUTLIBLOCK_ID = UNLOCALE_ADVANCED_ESSENTIA_STORAGE + "Multi";

}
