package com.gabid.ezaciancraft.client.renderer.tiles;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import org.lwjgl.opengl.GL11;

import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTransparentTube;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.blocks.BlockJar;
import thaumcraft.common.config.ConfigBlocks;
import thaumcraft.common.tiles.TileBellows;
import thaumcraft.common.tiles.TileTube;

@SideOnly(Side.CLIENT)
public class TransparentTubeTileEntityRenderer extends TileEntitySpecialRenderer {

    private static final float MIN = 0.45F;
    private static final float MAX = 0.55F;

    @Override
    public void renderTileEntityAt(TileEntity tile, double x, double y, double z, float partialTicks) {
        if (!(tile instanceof TileEntityTransparentTube tube)) {
            return;
        }

        World world = tube.getWorldObj();
        Block block = tube.getBlockType();
        if (world == null || block == null || this.field_147501_a.field_147553_e == null) {
            return;
        }

        Aspect aspect = tube.getDisplayAspect();
        if (aspect == null) {
            return;
        }

        int brightness = Math.max(200, block.getMixedBrightnessForBlock(world, tube.xCoord, tube.yCoord, tube.zCoord));
        IIcon icon = ((BlockJar) ConfigBlocks.blockJar).iconLiquid;
        RenderBlocks renderer = new RenderBlocks();
        Tessellator tessellator = Tessellator.instance;

        TileEntity[] flowingNeighbours = new TileEntity[6];
        int centreSkipMask = 0;
        for (ForgeDirection dir : ForgeDirection.VALID_DIRECTIONS) {
            if (!tube.hasFlowFrom(dir)) {
                continue;
            }
            TileEntity neighbour = this.getConnectedNeighbour(world, tube, dir);
            if (neighbour == null) {
                continue;
            }
            flowingNeighbours[dir.ordinal()] = neighbour;
            centreSkipMask |= bit(dir);
        }

        GL11.glPushMatrix();
        GL11.glTranslated(x, y, z);
        GL11.glDisable(GL11.GL_LIGHTING);
        GL11.glDisable(GL11.GL_CULL_FACE);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);

        this.field_147501_a.field_147553_e.bindTexture(TextureMap.locationBlocksTexture);

        tessellator.startDrawingQuads();
        tessellator.setColorOpaque_I(aspect.getColor());
        tessellator.setBrightness(brightness);

        this.renderLiquidBox(renderer, block, icon, MIN, MIN, MIN, MAX, MAX, MAX, centreSkipMask);

        for (ForgeDirection dir : ForgeDirection.VALID_DIRECTIONS) {
            TileEntity neighbour = flowingNeighbours[dir.ordinal()];
            if (neighbour == null) {
                continue;
            }

            float minX = MIN;
            float minY = MIN;
            float minZ = MIN;
            float maxX = MAX;
            float maxY = MAX;
            float maxZ = MAX;

            if (dir == ForgeDirection.DOWN) {
                minY = 0.0F;
                maxY = MIN;
            } else if (dir == ForgeDirection.UP) {
                minY = MAX;
                maxY = 1.0F;
            } else if (dir == ForgeDirection.NORTH) {
                minZ = 0.0F;
                maxZ = MIN;
            } else if (dir == ForgeDirection.SOUTH) {
                minZ = MAX;
                maxZ = 1.0F;
            } else if (dir == ForgeDirection.WEST) {
                minX = 0.0F;
                maxX = MIN;
            } else if (dir == ForgeDirection.EAST) {
                minX = MAX;
                maxX = 1.0F;
            }

            int skipMask = bit(dir.getOpposite());
            if (neighbour instanceof TileTube) {
                skipMask |= bit(dir);
            }

            this.renderLiquidBox(renderer, block, icon, minX, minY, minZ, maxX, maxY, maxZ, skipMask);
        }

        tessellator.draw();

        GL11.glEnable(GL11.GL_CULL_FACE);
        GL11.glDisable(GL11.GL_BLEND);
        GL11.glEnable(GL11.GL_LIGHTING);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glPopMatrix();
    }

    private void renderLiquidBox(RenderBlocks renderer, Block block, IIcon icon, float minX, float minY, float minZ,
        float maxX, float maxY, float maxZ, int skipMask) {
        renderer.setRenderBounds(minX, minY, minZ, maxX, maxY, maxZ);
        if ((skipMask & bit(ForgeDirection.DOWN)) == 0) {
            renderer.renderFaceYNeg(block, 0.0D, 0.0D, 0.0D, icon);
        }
        if ((skipMask & bit(ForgeDirection.UP)) == 0) {
            renderer.renderFaceYPos(block, 0.0D, 0.0D, 0.0D, icon);
        }
        if ((skipMask & bit(ForgeDirection.NORTH)) == 0) {
            renderer.renderFaceZNeg(block, 0.0D, 0.0D, 0.0D, icon);
        }
        if ((skipMask & bit(ForgeDirection.SOUTH)) == 0) {
            renderer.renderFaceZPos(block, 0.0D, 0.0D, 0.0D, icon);
        }
        if ((skipMask & bit(ForgeDirection.WEST)) == 0) {
            renderer.renderFaceXNeg(block, 0.0D, 0.0D, 0.0D, icon);
        }
        if ((skipMask & bit(ForgeDirection.EAST)) == 0) {
            renderer.renderFaceXPos(block, 0.0D, 0.0D, 0.0D, icon);
        }
    }

    private TileEntity getConnectedNeighbour(IBlockAccess world, TileEntityTransparentTube tube, ForgeDirection dir) {
        if (!tube.isConnectable(dir)) {
            return null;
        }

        TileEntity neighbour = ThaumcraftApiHelper
            .getConnectableTile(world, tube.xCoord, tube.yCoord, tube.zCoord, dir);
        if (neighbour == null || neighbour instanceof TileBellows) {
            return null;
        }

        return neighbour;
    }

    private static int bit(ForgeDirection dir) {
        return 1 << dir.ordinal();
    }
}
