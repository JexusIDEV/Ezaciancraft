package com.gabid.ezaciancraft.api.common.blocks;

import static com.gabid.ezaciancraft.registry.EzacianCraftTypeRenders.CUSTOM_RESERVOIR_RENDER_ID;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomReservoirTE;

import lombok.Getter;
import lombok.Setter;
import thaumcraft.common.blocks.BlockEssentiaReservoir;
import thaumcraft.common.config.ConfigBlocks;

@Getter
@Setter
public class EzacianCustomBlockReservoir extends BlockEssentiaReservoir {

    private final String materialNameReservoir;
    private final String modidRoot;
    protected int newEssentiaMaxAmount;
    protected IIcon glassIcon;
    private boolean usesCustomGlassTex;

    /// @param _newEssentiaMaxAmount how much can handle the reservoir within all the aspects stored
    /// @param _materialNameReservoir the main name to represent and locate the reservoir resources
    /// @param _modidRoot The mod id what locates the path of the texture to load
    /// @param _usesCustomGlassTex allow the use of a custom glass texture with the material name or use the thaumcraft
    /// one as fallback (uses the same mod id)
    /// @param tabToRegister where tab applied to register the item-block in creative mode
    public EzacianCustomBlockReservoir(int _newEssentiaMaxAmount, String _materialNameReservoir, String _modidRoot,
        CreativeTabs tabToRegister, boolean _usesCustomGlassTex) {
        this.newEssentiaMaxAmount = _newEssentiaMaxAmount;
        this.materialNameReservoir = _materialNameReservoir;
        this.modidRoot = _modidRoot;
        this.setCreativeTab(tabToRegister);
        this.usesCustomGlassTex = _usesCustomGlassTex;
    }

    @Override
    public int getRenderType() {
        return CUSTOM_RESERVOIR_RENDER_ID;
    }

    @Override
    public TileEntity createTileEntity(World world, int metadata) {
        EzacianCustomReservoirTE tile = new EzacianCustomReservoirTE();
        tile.setReservoirTexture(this.getReservoirTexture());
        return tile;
    }

    public ResourceLocation getReservoirTexture() {
        return new ResourceLocation(
            this.modidRoot,
            "textures/models/blocks/" + this.materialNameReservoir + "_essentiaReservoir.png");
    }

    @Override
    public void registerBlockIcons(IIconRegister ir) {
        if (this.usesCustomGlassTex) {
            ResourceLocation res = new ResourceLocation(
                this.modidRoot,
                this.materialNameReservoir + "_essentiaReservoirGlass");
            this.glassIcon = ir.registerIcon(res.toString());
        } else {
            this.glassIcon = ir.registerIcon("thaumcraft:essentiareservoir");
        }
    }

    @Override
    public IIcon getIcon(int side, int meta) {
        return this.glassIcon;
    }

    @Override
    public IIcon getIcon(IBlockAccess worldIn, int x, int y, int z, int side) {
        return this.glassIcon;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void getSubBlocks(Item item, CreativeTabs tabs, List list) {
        list.add(new ItemStack(item, 1, 0));
    }

    @Override
    public void onBlockPlacedBy(World world, int x, int y, int z, EntityLivingBase player, ItemStack stack) {
        TileEntity tile = world.getTileEntity(x, y, z);
        if (tile instanceof EzacianCustomReservoirTE resTE) {
            resTE.setMaxAmount(this.getNewEssentiaMaxAmount());
        }
    }

    @Override
    public int getComparatorInputOverride(World world, int x, int y, int z, int rs) {
        TileEntity tile = world.getTileEntity(x, y, z);
        if (tile instanceof EzacianCustomReservoirTE resTE) {
            int stored = resTE.getAspects()
                .visSize();
            float r = resTE.maxAmount > 0 ? (float) stored / resTE.maxAmount : 0.0F;
            return MathHelper.floor_float(r * 14.0F) + (stored > 0 ? 1 : 0);
        } else {
            return super.getComparatorInputOverride(world, x, y, z, rs);
        }
    }

    public void breakBlock(World world, int x, int y, int z, Block par5, int par6) {
        TileEntity te = world.getTileEntity(x, y, z);
        if (te instanceof EzacianCustomReservoirTE resTE) {
            int sz = resTE.getAspects()
                .visSize() / 16;
            int q = 0;
            if (sz > 0) {
                world.createExplosion(null, (double) x + 0.5D, (double) y + 0.5D, (double) z + 0.5D, 1.0F, false);

                for (int a = 0; a < 50; ++a) {
                    int xx = x + world.rand.nextInt(5) - world.rand.nextInt(5);
                    int yy = y + world.rand.nextInt(5) - world.rand.nextInt(5);
                    int zz = z + world.rand.nextInt(5) - world.rand.nextInt(5);
                    if (world.isAirBlock(xx, yy, zz)) {
                        if (yy < y) {
                            world.setBlock(xx, yy, zz, ConfigBlocks.blockFluxGoo, 8, 3);
                        } else {
                            world.setBlock(xx, yy, zz, ConfigBlocks.blockFluxGas, 8, 3);
                        }

                        if (q++ >= sz) {
                            break;
                        }
                    }
                }
            }
        }

        super.breakBlock(world, x, y, z, par5, par6);
    }
}
