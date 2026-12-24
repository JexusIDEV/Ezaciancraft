package com.gabid.ezaciancraft.api.registry;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_ALCHEMY_BLOCK_EXPERT;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_METAL_BLOCK;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_VOID_SEED_ORE;
import static com.gabid.ezaciancraft.api.registry.EzacianCraftCreativeTab.EZACIANCRAFT_DECORATIVES_TAB;
import static com.gabid.ezaciancraft.api.registry.EzacianCraftCreativeTab.EZACIANCRAFT_RESOURCES_TAB;
import static com.gabid.ezaciancraft.api.registry.EzacianCraftCreativeTab.EZACIANCRAFT_TAB;

import net.minecraft.block.Block;
import net.minecraft.block.BlockCompressed;
import net.minecraft.block.BlockOre;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;

import com.gabid.ezaciancraft.api.common.blocks.BaseGenericLightBlock;
import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockJar;
import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockReservoir;
import com.gabid.ezaciancraft.api.common.items.BasicNamedItemBlockWithMetadata;
import com.gabid.ezaciancraft.api.common.items.EzacianCustomItemBlockJar;
import com.gabid.ezaciancraft.api.common.items.EzacianCustomItemReservoir;
import com.gabid.ezaciancraft.common.blocks.BlockCrystalyiumJar;
import com.gabid.ezaciancraft.common.blocks.BlockMagicAlloyJar;
import com.gabid.ezaciancraft.common.blocks.BlockMagicAlloyReservoir;
import com.gabid.ezaciancraft.common.blocks.BlockShadowVoidMetalJar;
import com.gabid.ezaciancraft.common.blocks.BlockShadowVoidMetalReservoir;
import com.gabid.ezaciancraft.common.blocks.BlockStoneDecoratives;
import com.gabid.ezaciancraft.common.blocks.machine.BlockAdvancedEssentiaStorage;
import com.gabid.ezaciancraft.common.blocks.machine.BlockAlchemicalMixer;
import com.gabid.ezaciancraft.common.blocks.machine.BlockExtendedArcaneWorkbench;
import com.gabid.ezaciancraft.common.blocks.machine.BlockShadowAlchemyFurnace;
import com.gabid.ezaciancraft.common.blocks.machine.BlockTransparentTube;
import com.gabid.ezaciancraft.common.blocks.machine.BlockTubePressureValve;
import com.gabid.ezaciancraft.common.blocks.machine.BlockUpgradedBufferTube;
import com.gabid.ezaciancraft.common.blocks.machine.BlockWirelessEssentiaInterface;
import com.gabid.ezaciancraft.common.blocks.vegetal.BlockAspectCrop;
import com.gabid.ezaciancraft.common.items.block.ItemBlockTubePressureValve;
import com.gabid.ezaciancraft.common.items.block.ItemBlockWirelessEssentiaInterface;

import cpw.mods.fml.common.registry.GameRegistry;

public class EzacianCraftBlocks {

    // basic blocks
    public static Block ezacianStoneDecorativeBlocks;

    // functional block TE's
    public static Block alchemicalMixer;
    public static Block shadowAlchemyFurnace;
    public static Block wirelessEssentiaInterface;
    public static Block advancedEssentiaStorage;
    public static Block extendedArcaneWorkbench;
    public static Block transparentTube;
    public static Block upgradedBufferTube;
    public static Block tubePressureValve;
    public static Block etherealAccelerator;

    // extra void resources
    public static Block voidSeedOre;
    public static Block voidMetalBlock;
    public static Block alchemyBlockExpert;
    public static Block aspectCrop;

    public static EzacianCustomBlockJar crystalyiumJar;
    public static EzacianCustomBlockJar shadowVoidMetalJar;
    public static EzacianCustomBlockJar magicAlloyJar;

    public static EzacianCustomBlockReservoir shadowVoidMetalReservoir;
    public static EzacianCustomBlockReservoir magicAlloyReservoir;

    public static void setupBlocksRegistry() {
        // basicBlocks
        ezacianStoneDecorativeBlocks = new BlockStoneDecoratives();
        ezacianStoneDecorativeBlocks.setCreativeTab(EZACIANCRAFT_DECORATIVES_TAB);
        GameRegistry.registerBlock(
            ezacianStoneDecorativeBlocks,
            BasicNamedItemBlockWithMetadata.class,
            ezacianStoneDecorativeBlocks.getUnlocalizedName());

        // TE stuff
        alchemicalMixer = new BlockAlchemicalMixer();
        alchemicalMixer.setCreativeTab(EZACIANCRAFT_TAB);
        GameRegistry.registerBlock(alchemicalMixer, alchemicalMixer.getUnlocalizedName());

        shadowAlchemyFurnace = new BlockShadowAlchemyFurnace();
        shadowAlchemyFurnace.setCreativeTab(EZACIANCRAFT_TAB);
        GameRegistry.registerBlock(shadowAlchemyFurnace, ItemBlock.class, shadowAlchemyFurnace.getUnlocalizedName());

        wirelessEssentiaInterface = new BlockWirelessEssentiaInterface();
        wirelessEssentiaInterface.setCreativeTab(EZACIANCRAFT_TAB);
        GameRegistry.registerBlock(
            wirelessEssentiaInterface,
            ItemBlockWirelessEssentiaInterface.class,
            wirelessEssentiaInterface.getUnlocalizedName());

        advancedEssentiaStorage = new BlockAdvancedEssentiaStorage();
        GameRegistry.registerBlock(advancedEssentiaStorage, advancedEssentiaStorage.getUnlocalizedName());

        tubePressureValve = new BlockTubePressureValve();
        tubePressureValve.setCreativeTab(EZACIANCRAFT_TAB);
        GameRegistry
            .registerBlock(tubePressureValve, ItemBlockTubePressureValve.class, tubePressureValve.getUnlocalizedName());

        /*
         * etherealAccelerator = new EtherealAcceleratorBlock();
         * etherealAccelerator.setCreativeTab(EZACIANCRAFT_TAB);
         * GameRegistry.registerBlock(etherealAccelerator, etherealAccelerator.getUnlocalizedName());
         */

        extendedArcaneWorkbench = new BlockExtendedArcaneWorkbench();
        GameRegistry
            .registerBlock(extendedArcaneWorkbench, ItemBlock.class, extendedArcaneWorkbench.getUnlocalizedName());

        transparentTube = new BlockTransparentTube();
        transparentTube.setCreativeTab(EZACIANCRAFT_TAB);
        GameRegistry.registerBlock(transparentTube, ItemBlock.class, transparentTube.getUnlocalizedName());

        upgradedBufferTube = new BlockUpgradedBufferTube();
        upgradedBufferTube.setCreativeTab(EZACIANCRAFT_TAB);
        GameRegistry.registerBlock(upgradedBufferTube, ItemBlock.class, upgradedBufferTube.getUnlocalizedName());

        crystalyiumJar = new BlockCrystalyiumJar();
        GameRegistry
            .registerBlock(crystalyiumJar, EzacianCustomItemBlockJar.class, crystalyiumJar.getUnlocalizedName());
        shadowVoidMetalJar = new BlockShadowVoidMetalJar();
        GameRegistry.registerBlock(
            shadowVoidMetalJar,
            EzacianCustomItemBlockJar.class,
            shadowVoidMetalJar.getUnlocalizedName());
        magicAlloyJar = new BlockMagicAlloyJar();
        GameRegistry.registerBlock(magicAlloyJar, EzacianCustomItemBlockJar.class, magicAlloyJar.getUnlocalizedName());

        shadowVoidMetalReservoir = new BlockShadowVoidMetalReservoir();
        GameRegistry.registerBlock(
            shadowVoidMetalReservoir,
            EzacianCustomItemReservoir.class,
            shadowVoidMetalReservoir.getUnlocalizedName());

        magicAlloyReservoir = new BlockMagicAlloyReservoir();
        GameRegistry.registerBlock(
            magicAlloyReservoir,
            EzacianCustomItemReservoir.class,
            magicAlloyReservoir.getUnlocalizedName());

        // extra void resources
        voidSeedOre = new BlockOre();
        voidSeedOre.setBlockName(UNLOCALE_VOID_SEED_ORE);
        voidSeedOre.setBlockTextureName(new ResourceLocation(MODID, UNLOCALE_VOID_SEED_ORE).toString());
        voidSeedOre.setHardness(3.5f);
        voidSeedOre.setResistance(5f);
        voidSeedOre.setCreativeTab(EZACIANCRAFT_RESOURCES_TAB);
        GameRegistry.registerBlock(voidSeedOre, voidSeedOre.getUnlocalizedName());

        voidMetalBlock = new BlockCompressed(MapColor.purpleColor);
        voidMetalBlock.setBlockName(UNLOCALE_VOID_METAL_BLOCK);
        voidMetalBlock.setBlockTextureName(new ResourceLocation(MODID, UNLOCALE_VOID_METAL_BLOCK).toString());
        voidMetalBlock.setStepSound(Block.soundTypeMetal);
        voidMetalBlock.setHardness(5.25f);
        voidMetalBlock.setResistance(10.25f);
        voidMetalBlock.setCreativeTab(EZACIANCRAFT_RESOURCES_TAB);
        GameRegistry.registerBlock(voidMetalBlock, voidMetalBlock.getUnlocalizedName());

        alchemyBlockExpert = new BaseGenericLightBlock(
            Material.iron,
            UNLOCALE_ALCHEMY_BLOCK_EXPERT,
            3f,
            3f,
            Block.soundTypeMetal,
            EZACIANCRAFT_TAB,
            15);
        GameRegistry.registerBlock(alchemyBlockExpert, alchemyBlockExpert.getUnlocalizedName());
    }

    public static void setupLateRegistryBlocks() {
        aspectCrop = new BlockAspectCrop();
        GameRegistry.registerBlock(aspectCrop, aspectCrop.getUnlocalizedName());
    }
}
