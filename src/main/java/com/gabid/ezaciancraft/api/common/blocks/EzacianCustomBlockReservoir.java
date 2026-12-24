package com.gabid.ezaciancraft.api.common.blocks;

import static com.gabid.ezaciancraft.api.registry.EzacianCraftTypeRenders.CUSTOM_RESERVOIR_RENDER_ID;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomReservoirTE;

import lombok.Getter;
import lombok.Setter;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.common.blocks.BlockEssentiaReservoir;
import thaumcraft.common.config.ConfigBlocks;
import thaumcraft.common.config.ConfigItems;
import thaumcraft.common.items.ItemEssence;

@Getter
@Setter
public class EzacianCustomBlockReservoir extends BlockEssentiaReservoir {

    private final String materialNameReservoir;
    private final String modidRoot;
    protected int newEssentiaMaxAmount;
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
        this.usesCustomGlassTex = _usesCustomGlassTex;
        this.setCreativeTab(tabToRegister);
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
            this.icon = ir.registerIcon(res.toString());
        } else {
            super.registerBlockIcons(ir);
        }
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

    @Override
    public void onBlockHarvested(World world, int x, int y, int z, int meta, EntityPlayer player) {
        TileEntity te = world.getTileEntity(x, y, z);
        if (te instanceof EzacianCustomReservoirTE resTE && !player.capabilities.isCreativeMode) {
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
    }

    @Override
    public void breakBlock(World world, int x, int y, int z, Block par5, int par6) {}

    @Override
    public boolean onBlockActivated(World worldIn, int x, int y, int z, EntityPlayer player, int side, float subX,
        float subY, float subZ) {
        ItemStack heldItem = player.getHeldItem();
        TileEntity te = worldIn.getTileEntity(x, y, z);

        if (te instanceof EzacianCustomReservoirTE reservoirTE) {
            if (heldItem != null && heldItem.getItem() == ConfigItems.itemEssence) {
                return this.dealWithPhial(worldIn, player, x, y, z, reservoirTE);
            } else {
                return false;
            }
        }
        return false;
    }

    private boolean dealWithPhial(World world, EntityPlayer player, int x, int y, int z,
        EzacianCustomReservoirTE reservoirTE) {
        ItemStack heldItem = player.getHeldItem();
        // Store essentia from a filled phial into the reservoir (no draining back out).
        if (heldItem.getItemDamage() != 0) {
            final AspectList phialContent = ((ItemEssence) ConfigItems.itemEssence).getAspects(heldItem);
            if (phialContent != null && phialContent.size() == 1) {
                final Aspect phialAspect = phialContent.getAspects()[0];
                if (reservoirTE.getAspects()
                    .visSize() + 8 <= reservoirTE.maxAmount && reservoirTE.doesContainerAccept(phialAspect)) {
                    if (world.isRemote) {
                        player.swingItem();
                        return false;
                    }

                    if (reservoirTE.addToContainer(phialAspect, 8) == 0) {
                        world.markBlockForUpdate(x, y, z);
                        reservoirTE.markDirty();
                        heldItem.stackSize--;

                        // Drop on ground if there's no inventory space
                        if (!player.inventory.addItemStackToInventory(new ItemStack(ConfigItems.itemEssence, 1, 0))) {
                            world.spawnEntityInWorld(
                                new EntityItem(
                                    world,
                                    (float) x + 0.5F,
                                    (float) y + 0.5F,
                                    (float) z + 0.5F,
                                    new ItemStack(ConfigItems.itemEssence, 1, 0)));
                        }

                        world.playSoundAtEntity(player, "game.neutral.swim", 0.25F, 1.0F);
                        player.inventoryContainer.detectAndSendChanges();
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
