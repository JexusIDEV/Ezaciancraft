package com.gabid.ezaciancraft.api.common.items;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockReservoir;
import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomReservoirTE;

import lombok.Getter;
import thaumcraft.common.blocks.BlockEssentiaReservoirItem;

@Getter
public class EzacianCustomItemReservoir extends BlockEssentiaReservoirItem {

    private final EzacianCustomBlockReservoir blockReservoir;

    public EzacianCustomItemReservoir(Block block) {
        this((EzacianCustomBlockReservoir) block);
    }

    public EzacianCustomItemReservoir(EzacianCustomBlockReservoir _blockReservoir) {
        super(_blockReservoir);
        this.blockReservoir = _blockReservoir;
        this.setUnlocalizedName(_blockReservoir.getUnlocalizedName());
        this.setMaxDamage(0);
        this.setHasSubtypes(true);
    }

    @Override
    public boolean placeBlockAt(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
        float hitX, float hitY, float hitZ, int metadata) {
        if (!world.setBlock(x, y, z, this.blockReservoir, metadata, 3) && this.blockReservoir != null) {
            return false;
        } else {
            if (world.getBlock(x, y, z) == this.blockReservoir) {
                this.blockReservoir.onBlockPlacedBy(world, x, y, z, player, stack);
                this.blockReservoir.onPostBlockPlaced(world, x, y, z, metadata);

                TileEntity tile = world.getTileEntity(x, y, z);
                if (tile instanceof EzacianCustomReservoirTE resTE) {
                    resTE.setFacing(
                        ForgeDirection.getOrientation(side)
                            .getOpposite());
                    resTE.markDirty();
                    world.markBlockForUpdate(x, y, z);
                }
            }
            return true;
        }
    }
}
