package com.gabid.ezaciancraft.common.blocks;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_SHADOW_VOID_METAL_RESERVOIR;
import static com.gabid.ezaciancraft.api.registry.EzacianCraftCreativeTab.EZACIANCRAFT_TAB;

import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockReservoir;

public class BlockShadowVoidMetalReservoir extends EzacianCustomBlockReservoir {

    public BlockShadowVoidMetalReservoir() {
        super(8192, "shadowVoidMetal", MODID, EZACIANCRAFT_TAB, true);
        this.setBlockName(UNLOCALE_SHADOW_VOID_METAL_RESERVOIR);
    }
}
