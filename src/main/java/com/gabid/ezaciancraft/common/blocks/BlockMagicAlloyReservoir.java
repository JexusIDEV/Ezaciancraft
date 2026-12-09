package com.gabid.ezaciancraft.common.blocks;

import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockReservoir;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_MAGIC_ALLOY_RESERVOIR;
import static com.gabid.ezaciancraft.registry.EzacianCraftCreativeTab.EZACIANCRAFT_TAB;

public class BlockMagicAlloyReservoir extends EzacianCustomBlockReservoir {

    public BlockMagicAlloyReservoir() {
        super(16384, "magicAlloy", MODID, EZACIANCRAFT_TAB, true);
        this.setBlockName(UNLOCALE_MAGIC_ALLOY_RESERVOIR);
    }
}
