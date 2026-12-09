package com.gabid.ezaciancraft.common.blocks.machine;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_UPGRADED_BUFFER_TUBE;

import java.util.Arrays;
import java.util.List;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;

import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityUpgradedBufferTube;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import thaumcraft.codechicken.lib.raytracer.RayTracer;
import thaumcraft.common.blocks.BlockTube;
import thaumcraft.common.items.relics.ItemResonator;
import thaumcraft.common.items.wands.ItemWandCasting;

public class BlockUpgradedBufferTube extends BlockTube {

    public BlockUpgradedBufferTube() {
        this.setBlockName(UNLOCALE_UPGRADED_BUFFER_TUBE);
    }

    @SuppressWarnings("unchecked")
    @SideOnly(Side.CLIENT)
    @Override
    public void getSubBlocks(Item item, CreativeTabs tabs, List list) {
        list.add(new ItemStack(item, 1, 4));
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerBlockIcons(IIconRegister register) {
        IIcon bufferIcon = register.registerIcon(new ResourceLocation(MODID, "upgraded_pipe_buffer").toString());
        Arrays.fill(this.icon, bufferIcon);
        this.iconValve = bufferIcon;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IIcon getIcon(int side, int meta) {
        return this.icon[0];
    }

    @Override
    public TileEntity createTileEntity(World world, int metadata) {
        return new TileEntityUpgradedBufferTube();
    }

    @Override
    public TileEntity createNewTileEntity(World world, int metadata) {
        return new TileEntityUpgradedBufferTube();
    }

    @Override
    public int onBlockPlaced(World world, int x, int y, int z, int side, float hitX, float hitY, float hitZ,
        int metadata) {
        return 4;
    }

    @Override
    public int damageDropped(int metadata) {
        return 4;
    }
}
