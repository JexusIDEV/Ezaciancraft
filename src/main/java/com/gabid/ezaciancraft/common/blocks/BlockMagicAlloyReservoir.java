package com.gabid.ezaciancraft.common.blocks;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_RESERVOIR;
import static com.gabid.ezaciancraft.api.registry.EzacianCraftCreativeTab.EZACIANCRAFT_TAB;

import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockReservoir;

public class BlockMagicAlloyReservoir extends EzacianCustomBlockReservoir {

    public BlockMagicAlloyReservoir() {
        super(16384, "magicAlloy", MODID, EZACIANCRAFT_TAB, true);
        this.setBlockName(UNLOCALE_MAGIC_ALLOY_RESERVOIR);
    }
}
