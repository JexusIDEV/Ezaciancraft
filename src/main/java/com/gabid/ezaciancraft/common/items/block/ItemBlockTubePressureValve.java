package com.gabid.ezaciancraft.common.items.block;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

public class ItemBlockTubePressureValve extends ItemBlock {

    public ItemBlockTubePressureValve(Block block) {
        super(block);
    }

    @Override
    public boolean placeBlockAt(ItemStack stack, EntityPlayer player, World world, int x, int y, int z, int side,
        float hitX, float hitY, float hitZ, int metadata) {
        TileEntity te = world.getTileEntity(x, y, z);

        if (te instanceof TileEntityTubePressureValve valve) {
            valve.facing = ForgeDirection.getOrientation(side)
                .getOpposite();
            valve.metaFacing = valve.facing.ordinal();
            valve.markDirty();
            world.markBlockForUpdate(x, y, z);
        }

        return super.placeBlockAt(stack, player, world, x, y, z, side, hitX, hitY, hitZ, metadata);
    }
}
