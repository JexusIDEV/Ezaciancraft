package com.gabid.ezaciancraft.common.blocks.machine;

import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_TUBE_PRESSURE_VALVE;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockPistonBase;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.IIcon;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.common.util.ForgeDirection;

import com.gabid.ezaciancraft.client.gui.ScreenTubePressureValve;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import thaumcraft.codechicken.lib.raytracer.RayTracer;
import thaumcraft.common.items.relics.ItemResonator;
import thaumcraft.common.items.wands.ItemWandCasting;

public class BlockTubePressureValve extends BlockContainer {

    public IIcon valveIcons;

    public BlockTubePressureValve() {
        super(Material.iron);
        this.setHardness(1.5f);
        this.setResistance(5.5f);
        this.setStepSound(Block.soundTypeMetal);
        this.setBlockBounds(0.25F, 0.25F, 0.0F, 0.75F, 0.75F, 1.0F);
        this.setHarvestLevel("pickaxe", 2);
        this.setBlockName(UNLOCALE_TUBE_PRESSURE_VALVE);
    }

    @Override
    public void getSubBlocks(Item itemIn, CreativeTabs tab, List<ItemStack> list) {
        list.add(new ItemStack(this, 1, 0));
    }

    @Override
    public void registerBlockIcons(IIconRegister reg) {
        this.valveIcons = reg.registerIcon(new ResourceLocation("thaumcraft", "pipe_1").toString());
    }

    @Override
    public IIcon getIcon(int side, int meta) {
        return this.valveIcons;
    }

    @Override
    public IIcon getIcon(IBlockAccess worldIn, int x, int y, int z, int side) {
        return this.valveIcons;
    }

    @Override
    public TileEntity createNewTileEntity(World worldIn, int meta) {
        return new TileEntityTubePressureValve();
    }

    @Override
    public void onBlockPlacedBy(World worldIn, int x, int y, int z, EntityLivingBase placer, ItemStack stack) {
        int facing = BlockPistonBase.determineOrientation(worldIn, x, y, z, placer);
        TileEntity te = worldIn.getTileEntity(x, y, z);
        if (te instanceof TileEntityTubePressureValve valve) {
            valve.metaFacing = facing;
            valve.facing = ForgeDirection.getOrientation(facing);
            valve.setSubRotationFacingValve(valve.getDefaultHandleSide(valve.facing));
            boolean powered = worldIn.isBlockIndirectlyGettingPowered(x, y, z);
            valve.hasRedstone = powered;
            valve.isValveClosed = powered;
            valve.markDirty();
            worldIn.markBlockForUpdate(x, y, z);
        }
    }

    @Override
    public void onNeighborBlockChange(World worldIn, int x, int y, int z, Block neighbor) {
        TileEntity te = worldIn.getTileEntity(x, y, z);
        if (te instanceof TileEntityTubePressureValve valve) {
            boolean powered = worldIn.isBlockIndirectlyGettingPowered(x, y, z);
            // Only react to actual redstone state changes; don't override manual toggles on unrelated neighbor updates.
            if (valve.hasRedstone != powered) {
                valve.hasRedstone = powered;
                valve.isValveClosed = powered;
                worldIn.playSoundEffect(
                    (double) x + 0.5D,
                    (double) y + 0.5D,
                    (double) z + 0.5D,
                    "thaumcraft:squeek",
                    0.7F,
                    0.9F + worldIn.rand.nextFloat() * 0.2F);
                valve.markDirtyAndSync();
            }
        }
        super.onNeighborBlockChange(worldIn, x, y, z, neighbor);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess worldIn, int x, int y, int z) {
        this.applyMainBoundsForFacing(this.getFacing(worldIn, x, y, z));
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBoxFromPool(World worldIn, int x, int y, int z) {
        this.applyMainBoundsForFacing(this.getFacing(worldIn, x, y, z));
        return super.getCollisionBoundingBoxFromPool(worldIn, x, y, z);
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBoxFromPool(World worldIn, int x, int y, int z) {
        this.applyMainBoundsForFacing(this.getFacing(worldIn, x, y, z));
        return super.getSelectedBoundingBoxFromPool(worldIn, x, y, z);
    }

    @Override
    public void addCollisionBoxesToList(World worldIn, int x, int y, int z, AxisAlignedBB mask,
        List<AxisAlignedBB> list, Entity collider) {
        int facing = this.getFacing(worldIn, x, y, z);
        for (AxisAlignedBB local : this.getLocalPartBounds(facing)) {
            AxisAlignedBB bb = AxisAlignedBB.getBoundingBox(
                x + local.minX,
                y + local.minY,
                z + local.minZ,
                x + local.maxX,
                y + local.maxY,
                z + local.maxZ);
            if (mask == null || mask.intersectsWith(bb)) {
                list.add(bb);
            }
        }
    }

    private int getFacing(IBlockAccess worldIn, int x, int y, int z) {
        TileEntity te = worldIn.getTileEntity(x, y, z);
        if (te instanceof TileEntityTubePressureValve valve) {
            return valve.metaFacing;
        }
        return 2;
    }

    /** Main tube part bounds (default NORTH orientation), matching the model's core tube. */
    private AxisAlignedBB getMainLocalBounds(int facing) {
        return switch (facing) { // DOWN
            case 0, 1 -> // UP
                AxisAlignedBB.getBoundingBox(0.25D, 0.0D, 0.25D, 0.75D, 1.0D, 0.75D); // WEST
            case 4, 5 -> // EAST
                AxisAlignedBB.getBoundingBox(0.0D, 0.25D, 0.25D, 1.0D, 0.75D, 0.75D); // NORTH
            // SOUTH
            default -> AxisAlignedBB.getBoundingBox(0.25D, 0.25D, 0.0D, 0.75D, 0.75D, 1.0D);
        };
    }

    /** Handle/knob part bounds, placed on the selected perpendicular side of the tube axis. */
    private AxisAlignedBB getHandleLocalBounds(int facing) {
        return this.getHandleLocalBounds(facing, ForgeDirection.UNKNOWN);
    }

    private AxisAlignedBB getHandleLocalBounds(int facing, ForgeDirection handleSide) {
        ForgeDirection axis = ForgeDirection.getOrientation(facing);
        ForgeDirection hs = handleSide;
        if (hs == null || hs == ForgeDirection.UNKNOWN || hs == axis || hs == axis.getOpposite()) {
            hs = (axis == ForgeDirection.DOWN) ? ForgeDirection.NORTH
                : (axis == ForgeDirection.UP ? ForgeDirection.SOUTH : ForgeDirection.UP);
        }

        double minX = 0.3125D, minY = 0.3125D, minZ = 0.3125D;
        double maxX = 0.6875D, maxY = 0.6875D, maxZ = 0.6875D;
        switch (hs) {
            case DOWN:
                minY = 0.0D;
                maxY = 0.3125D;
                break;
            case UP:
                minY = 0.6875D;
                maxY = 1.0D;
                break;
            case NORTH:
                minZ = 0.0D;
                maxZ = 0.3125D;
                break;
            case SOUTH:
                minZ = 0.6875D;
                maxZ = 1.0D;
                break;
            case WEST:
                minX = 0.0D;
                maxX = 0.3125D;
                break;
            case EAST:
                minX = 0.6875D;
                maxX = 1.0D;
                break;
            default:
                break;
        }
        return AxisAlignedBB.getBoundingBox(minX, minY, minZ, maxX, maxY, maxZ);
    }

    private List<AxisAlignedBB> getLocalPartBounds(int facing) {
        // Used for collision; use default handle orientation.
        return this.getLocalPartBounds(facing, ForgeDirection.UNKNOWN);
    }

    private List<AxisAlignedBB> getLocalPartBounds(int facing, ForgeDirection handleSide) {
        List<AxisAlignedBB> boxes = new ArrayList<AxisAlignedBB>(2);
        boxes.add(this.getMainLocalBounds(facing));
        boxes.add(this.getHandleLocalBounds(facing, handleSide));
        return boxes;
    }

    private void applyMainBoundsForFacing(int facing) {
        AxisAlignedBB b = this.getMainLocalBounds(facing);
        this.setBlockBounds(
            (float) b.minX,
            (float) b.minY,
            (float) b.minZ,
            (float) b.maxX,
            (float) b.maxY,
            (float) b.maxZ);
    }

    @Override
    public boolean hasComparatorInputOverride() {
        return true;
    }

    @Override
    public int getComparatorInputOverride(World worldIn, int x, int y, int z, int side) {
        TileEntity te = worldIn.getTileEntity(x, y, z);
        if (te instanceof TileEntityTubePressureValve valve && valve.maxPressure > 0) {
            int current = Math.max(0, Math.min(valve.currentPressure, valve.maxPressure));
            return Math.min(15, 1 + (current * 14) / valve.maxPressure);
        }
        return 0;
    }

    @Override
    public int getRenderType() {
        return -1;
    }

    @Override
    public boolean renderAsNormalBlock() {
        return false;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public MovingObjectPosition collisionRayTrace(World worldIn, int x, int y, int z, Vec3 startVec, Vec3 endVec) {
        int facing = this.getFacing(worldIn, x, y, z);
        ForgeDirection handleSide = this.getHandleSide(worldIn, x, y, z);
        MovingObjectPosition closest = null;
        double closestDist = Double.MAX_VALUE;
        AxisAlignedBB hitBounds = null;

        for (AxisAlignedBB local : this.getLocalPartBounds(facing, handleSide)) {
            this.setBlockBounds(
                (float) local.minX,
                (float) local.minY,
                (float) local.minZ,
                (float) local.maxX,
                (float) local.maxY,
                (float) local.maxZ);
            MovingObjectPosition hit = super.collisionRayTrace(worldIn, x, y, z, startVec, endVec);
            if (hit != null) {
                double dist = hit.hitVec.distanceTo(startVec);
                if (dist < closestDist) {
                    closestDist = dist;
                    closest = hit;
                    hitBounds = local;
                }
            }
        }

        if (hitBounds != null) {
            this.setBlockBounds(
                (float) hitBounds.minX,
                (float) hitBounds.minY,
                (float) hitBounds.minZ,
                (float) hitBounds.maxX,
                (float) hitBounds.maxY,
                (float) hitBounds.maxZ);
        } else {
            this.applyMainBoundsForFacing(facing);
        }

        return closest;
    }

    private ForgeDirection getHandleSide(IBlockAccess worldIn, int x, int y, int z) {
        TileEntity te = worldIn.getTileEntity(x, y, z);
        if (te instanceof TileEntityTubePressureValve valve) {
            return valve.subRotationFacingValve;
        }
        return ForgeDirection.UNKNOWN;
    }

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onBlockHighlight(DrawBlockHighlightEvent event) {
        RayTracer.retraceBlock(
            event.player.worldObj,
            event.player,
            event.target.blockX,
            event.target.blockY,
            event.target.blockZ);
    }

    @Override
    public void onBlockClicked(World worldIn, int x, int y, int z, EntityPlayer player) {
        if (!worldIn.isRemote) {
            ItemStack held = player.getHeldItem();
            if (held != null && held.getItem() instanceof ItemWandCasting) {
                TileEntity te = worldIn.getTileEntity(x, y, z);
                if (te instanceof TileEntityTubePressureValve valve) {
                    MovingObjectPosition hit = RayTracer.retraceBlock(worldIn, player, x, y, z);
                    if (hit != null) {
                        valve.onWandLeftClick(player, held, hit.sideHit);
                    }
                }
            }
        }
        super.onBlockClicked(worldIn, x, y, z, player);
    }

    @Override
    public boolean onBlockActivated(World worldIn, int x, int y, int z, EntityPlayer player, int side, float subX,
        float subY, float subZ) {
        ItemStack handStack = player.getCurrentEquippedItem();
        TileEntity te = worldIn.getTileEntity(x, y, z);

        if (te instanceof TileEntityTubePressureValve valve) {
            if (worldIn.isRemote) {
                if (handStack != null) {
                    if (handStack.getItem() instanceof ItemWandCasting) {
                        // only put for animation, the TE manages the wand functionality
                        return true;
                    } else if (handStack.getItem() instanceof ItemResonator) {
                        return false;
                    }
                } else {
                    if (!this.isHandleHit(valve, side, subX, subY, subZ)) {
                        Minecraft.getMinecraft()
                            .displayGuiScreen(new ScreenTubePressureValve(valve));
                    }
                    return true;
                }
            } else {
                // Clicking the handle/knob toggles the valve open/closed.
                if (this.isHandleHit(valve, side, subX, subY, subZ)) {
                    valve.isValveClosed = !valve.isValveClosed;
                    valve.markDirtyAndSync();
                    worldIn.playSoundEffect(
                        (double) x + 0.5D,
                        (double) y + 0.5D,
                        (double) z + 0.5D,
                        "thaumcraft:squeek",
                        0.7F,
                        0.9F + worldIn.rand.nextFloat() * 0.2F);
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    private boolean isHandleHit(TileEntityTubePressureValve valve, int side, float hitX, float hitY, float hitZ) {
        // Fast path: clicked the face the handle is currently on.
        if (side == valve.metaSubRotationFacingValve) {
            return true;
        }
        AxisAlignedBB handle = this.getHandleLocalBounds(valve.metaFacing, valve.subRotationFacingValve);
        final double e = 0.001D;
        return hitX >= handle.minX - e && hitX <= handle.maxX + e
            && hitY >= handle.minY - e
            && hitY <= handle.maxY + e
            && hitZ >= handle.minZ - e
            && hitZ <= handle.maxZ + e;
    }
}
