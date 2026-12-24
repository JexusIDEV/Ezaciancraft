package com.gabid.ezaciancraft.api.registry;

import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.*;

import net.minecraft.tileentity.TileEntity;

import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomJarFillableTE;
import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomReservoirTE;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityAdvancedEssentiaStorage;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityAdvancedEssentiaStorageInterface;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityAlchemicalMixer;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityEtherealAccelerator;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityExtendedArcaneWorkbench;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityShadowAlchemyFurnace;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTransparentTube;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityUpgradedBufferTube;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityWirelessEssentiaInterfaceInput;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityWirelessEssentiaInterfaceOutput;
import com.gabid.ezaciancraft.common.blocks.vegetal.TileEntityAspectCrop;

import cpw.mods.fml.common.registry.GameRegistry;

/// The tile entities of the mod
public class EzacianCraftTileEntities {

    public static void setupTileEntities() {
        registerTileEntity(TileEntityAlchemicalMixer.class, UNLOCALE_ALCHEMICAL_MIXER);
        registerTileEntity(TileEntityShadowAlchemyFurnace.class, UNLOCALE_SHADOW_ALCHEMY_FURNACE);
        registerTileEntity(TileEntityExtendedArcaneWorkbench.class, UNLOCALE_EXTENDED_ARCANE_WORKBENCH);
        registerTileEntity(
            TileEntityWirelessEssentiaInterfaceOutput.class,
            UNLOCALE_WIRELESS_ESSENTIA_INTERFACE_OUTPUT);
        registerTileEntity(TileEntityWirelessEssentiaInterfaceInput.class, UNLOCALE_WIRELESS_ESSENTIA_INTERFACE_INPUT);
        registerTileEntity(TileEntityAdvancedEssentiaStorage.class, UNLOCALE_ADVANCED_ESSENTIA_STORAGE);
        registerTileEntity(
            TileEntityAdvancedEssentiaStorageInterface.class,
            UNLOCALE_ADVANCED_ESSENTIA_STORAGE_INTERFACE);
        registerTileEntity(TileEntityUpgradedBufferTube.class, UNLOCALE_UPGRADED_BUFFER_TUBE);
        registerTileEntity(TileEntityTransparentTube.class, UNLOCALE_TRANSPARENT_TUBE);
        registerTileEntity(TileEntityTubePressureValve.class, UNLOCALE_TUBE_PRESSURE_VALVE);
        registerTileEntity(TileEntityEtherealAccelerator.class, UNLOCALE_ETHEREAL_ACCELERATOR);
        registerTileEntity(EzacianCustomJarFillableTE.class, UNLOCALE_CUSTOM_BASE_JAR);
        registerTileEntity(EzacianCustomReservoirTE.class, UNLOCALE_CUSTOM_BASE_RESERVOIR);

        registerTileEntity(TileEntityAspectCrop.class, UNLOCALE_ASPECT_CROP_BASENAME);
    }

    private static <T extends TileEntity> void registerTileEntity(Class<T> classTE, String unlocaleBlockName) {
        GameRegistry.registerTileEntity(classTE, "te_" + unlocaleBlockName);
    }
}
