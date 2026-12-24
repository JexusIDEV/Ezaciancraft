package com.gabid.ezaciancraft.api.registry;

import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_CRUDE_CRYSTALYIUM;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL;
import static com.gabid.ezaciancraft.api.registry.EzacianCraftCreativeTab.EZACIANCRAFT_RESOURCES_TAB;

import net.minecraft.block.material.MapColor;

import com.gabid.ezaciancraft.api.registry.helper.ResourceMaterialBuilder;

/// set of register materials of the mod
public class EzacianCraftResources {

    public static ResourceMaterialBuilder shadowVoidMetalResources;
    public static ResourceMaterialBuilder crudeCrystalyiumResources;

    public static void setupResources() {
        shadowVoidMetalResources = ResourceMaterialBuilder
            .createAFullSet(UNLOCALE_SHADOW_VOID_METAL, 1f, 0.25f, 4f, MapColor.blackColor, EZACIANCRAFT_RESOURCES_TAB);

        crudeCrystalyiumResources = ResourceMaterialBuilder
            .createAFullSet(UNLOCALE_CRUDE_CRYSTALYIUM, 1f, 1f, 8f, MapColor.magentaColor, EZACIANCRAFT_RESOURCES_TAB);
    }
}
