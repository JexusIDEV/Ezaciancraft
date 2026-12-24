package com.gabid.ezaciancraft.common.blocks.machine;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_TRANSPARENT_TUBE;
import static com.gabid.ezaciancraft.api.registry.EzacianCraftTypeRenders.TRANSPARENT_TUBE_RENDER_ID;

import java.util.Arrays;
import java.util.List;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTransparentTube;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import thaumcraft.common.blocks.BlockTube;

public class BlockTransparentTube extends BlockTube {

    public BlockTransparentTube() {
        this.setBlockName(UNLOCALE_TRANSPARENT_TUBE);
    }

    @Override
    public TileEntity createTileEntity(World world, int metadata) {
        return new TileEntityTransparentTube();
    }

    @Override
    public TileEntity createNewTileEntity(World worldIn, int meta) {
        return new TileEntityTransparentTube();
    }

    @SuppressWarnings("unchecked")
    @SideOnly(Side.CLIENT)
    @Override
    public void getSubBlocks(Item item, CreativeTabs tab, List list) {
        list.add(new ItemStack(item, 1, 0));
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerBlockIcons(IIconRegister reg) {
        IIcon pipeIcon = reg.registerIcon(new ResourceLocation(MODID, "transparent_pipe").toString());
        IIcon fittingIcon = reg.registerIcon(new ResourceLocation(MODID, "transparent_pipe_1").toString());
        IIcon standardPipeIcon = reg.registerIcon(new ResourceLocation("thaumcraft", "pipe_1").toString());

        Arrays.fill(this.icon, pipeIcon);
        this.icon[1] = fittingIcon;
        this.icon[2] = standardPipeIcon;
        this.iconValve = pipeIcon;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(int side, int meta) {
        return this.icon[0];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(IBlockAccess worldIn, int x, int y, int z, int side) {
        return this.icon[0];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getRenderBlockPass() {
        return 1;
    }

    @Override
    public int getRenderType() {
        return TRANSPARENT_TUBE_RENDER_ID;
    }

    @Override
    public int onBlockPlaced(World worldIn, int x, int y, int z, int side, float subX, float subY, float subZ,
        int meta) {
        return 0;
    }

    @Override
    public int damageDropped(int metadata) {
        return 0;
    }
}
