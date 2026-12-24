package com.gabid.ezaciancraft.client.renderer.blocks;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;

import com.gabid.ezaciancraft.common.blocks.machine.BlockTransparentTube;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.client.renderers.block.BlockRenderer;
import thaumcraft.common.blocks.BlockJar;
import thaumcraft.common.tiles.TileBellows;
import thaumcraft.common.tiles.TileTube;

/**
 * World renderer for the transparent essentia tube.
 * <p>
 * The geometry mirrors Thaumcraft's own tube renderer: an arm is drawn toward every connected side and a small centre
 * piece fills the middle. The difference is that the tube is see-through, so the arms stop at the centre piece instead
 * of running through it and the outer end caps are left open. That keeps the pipe texture from forming a wall where
 * two tubes meet, while every part of the tube is drawn exactly once so there is no overlapping geometry to z-fight.
 */
public class BlockTransparentTubeRenderer extends BlockRenderer implements ISimpleBlockRenderingHandler {

    private static final float RING = 0.03125F;

    private final int renderId;

    public BlockTransparentTubeRenderer(int renderId) {
        this.renderId = renderId;
    }

    @Override
    public void renderInventoryBlock(Block block, int metadata, int modelId, RenderBlocks renderer) {
        IIcon pipeIcon = ((BlockTransparentTube) block).icon[0];

        // Straight segment.
        block.setBlockBounds(W7, 0.0F, W7, W9, W7, W9);
        renderer.setRenderBoundsFromBlock(block);
        drawFaces(renderer, block, pipeIcon, false);

        // Centre cross.
        block.setBlockBounds(W7 - RING, W7 - RING, W7 - RING, W9 + RING, W9 + RING, W9 + RING);
        renderer.setRenderBoundsFromBlock(block);
        drawFaces(renderer, block, pipeIcon, false);

        block.setBlockBounds(W7, W7, W7, W9, 1.0F, W9);
        renderer.setRenderBoundsFromBlock(block);
        drawFaces(renderer, block, pipeIcon, false);

        block.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        renderer.setRenderBoundsFromBlock(block);
    }

    @Override
    public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId,
        RenderBlocks renderer) {
        BlockTransparentTube tubeBlock = (BlockTransparentTube) block;
        IIcon pipeIcon = tubeBlock.icon[0];
        IIcon fittingIcon = tubeBlock.icon[1];

        TileEntity tile = world.getTileEntity(x, y, z);
        TileTube tube = tile instanceof TileTube ? (TileTube) tile : null;

        boolean[] connected = new boolean[6];
        boolean[] extended = new boolean[6];
        boolean meetsMachine = false;

        for (ForgeDirection dir : ForgeDirection.VALID_DIRECTIONS) {
            if (tube != null && !tube.isConnectable(dir)) {
                continue;
            }

            TileEntity neighbour = ThaumcraftApiHelper.getConnectableTile(world, x, y, z, dir);
            if (neighbour == null || neighbour instanceof TileBellows) {
                continue;
            }

            connected[dir.ordinal()] = true;
            if (neighbour instanceof IEssentiaTransport && ((IEssentiaTransport) neighbour).renderExtendedTube()) {
                extended[dir.ordinal()] = true;
            }
            if (!(neighbour instanceof TileTube)) {
                meetsMachine = true;
            }
        }

        boolean anyConnected = false;
        for (boolean side : connected) {
            anyConnected |= side;
        }

        // The fitting is used when the tube touches a machine or nothing at all; otherwise the cross is drawn.
        boolean machineFitting = meetsMachine || !anyConnected;
        double centerMin = machineFitting ? W6 : W7 - RING;
        double centerMax = machineFitting ? W10 : W9 + RING;

        boolean ambientOcclusion = renderer.enableAO;
        renderer.clearOverrideBlockTexture();
        renderer.enableAO = false;
        renderer.renderFromInside = false;
        renderer.flipTexture = false;
        renderer.uvRotateEast = 0;
        renderer.uvRotateWest = 0;
        renderer.uvRotateSouth = 0;
        renderer.uvRotateNorth = 0;
        renderer.uvRotateTop = 0;
        renderer.uvRotateBottom = 0;
        renderer.field_152631_f = true;

        // One arm per connected side. It starts at the centre piece and ends at the block edge. When the neighbour is
        // a machine that asks for an extended tube, a second box is drawn from the neighbour's side so the pipe keeps
        // reaching into the machine without any of its render bounds leaving 0..1.
        for (ForgeDirection dir : ForgeDirection.VALID_DIRECTIONS) {
            if (!connected[dir.ordinal()]) {
                continue;
            }

            boolean positive = dir.offsetX + dir.offsetY + dir.offsetZ > 0;
            double inner = positive ? centerMax : centerMin;

            renderArm(world, x, y, z, block, renderer, pipeIcon, dir, inner, positive ? 1.0D : 0.0D);

            if (extended[dir.ordinal()]) {
                // RenderBlocks clamps a face to the whole sprite as soon as its bounds leave 0..1, which stretches the
                // transparent pipe texture over the extended arm. Starting a new box at the neighbour keeps every
                // bound inside the block while still drawing the piece that goes into the machine.
                int neighbourX = x + dir.offsetX;
                int neighbourY = y + dir.offsetY;
                int neighbourZ = z + dir.offsetZ;
                double reach = extensionReach(world.getBlock(neighbourX, neighbourY, neighbourZ), dir);

                if (reach > 0.0D) {
                    if (positive) {
                        renderArm(
                            world,
                            neighbourX,
                            neighbourY,
                            neighbourZ,
                            block,
                            renderer,
                            pipeIcon,
                            dir,
                            0.0D,
                            reach,
                            x,
                            y,
                            z);
                    } else {
                        renderArm(
                            world,
                            neighbourX,
                            neighbourY,
                            neighbourZ,
                            block,
                            renderer,
                            pipeIcon,
                            dir,
                            1.0D,
                            1.0D - reach,
                            x,
                            y,
                            z);
                    }
                }
            }
        }

        // The centre is always drawn in full, including the faces that point into a connection. The arms end against
        // those faces, so no face is duplicated and none of the centre is culled.
        if (machineFitting) {
            renderBox(world, x, y, z, block, renderer, W6, W6, W6, W10, W10, W10, fittingIcon, 0);
        } else {
            renderBox(
                world,
                x,
                y,
                z,
                block,
                renderer,
                W7 - RING,
                W7 - RING,
                W7 - RING,
                W9 + RING,
                W9 + RING,
                W9 + RING,
                pipeIcon,
                0);
        }

        renderer.field_152631_f = false;
        renderer.enableAO = ambientOcclusion;
        renderer.clearOverrideBlockTexture();
        block.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        renderer.setRenderBoundsFromBlock(block);
        return true;
    }

    /**
     * How far the arm may reach into the neighbour block, measured from the shared block boundary.
     * <p>
     * Opaque machines draw in render pass 0 and write depth, so the arm can run the full {@code W6} into them and be
     * hidden correctly. Jars draw in render pass 1 with the depth mask off, so anything drawn inside the jar is
     * painted over its glass instead of being hidden behind it. For those the arm stops on the jar's visible surface,
     * which keeps the pipe touching the jar without overlapping it.
     */
    private static double extensionReach(Block neighbour, ForgeDirection dir) {
        if (neighbour == null || neighbour.getRenderBlockPass() == 0) {
            return W6;
        }
        if (neighbour instanceof BlockJar) {
            switch (dir) {
                case DOWN:
                    // Pipe above the jar: stop on top of the neck instead of running through it into the body.
                    return 1.0D - W14;
                case UP:
                    // Pipe below the jar: the body already reaches the block boundary.
                    return 0.0D;
                default:
                    // Side connection: stop on the jar body's outer wall.
                    return W3;
            }
        }
        // Unknown translucent machine: keep the pipe out of its block so it cannot be painted over it.
        return 0.0D;
    }

    /**
     * Draws an arm along {@code dir} from the centre piece ({@code inner}) to the outer end ({@code outer}). Both caps
     * are skipped: the inner one is covered by the centre piece and the outer one meets the neighbour.
     */
    private void renderArm(IBlockAccess world, int x, int y, int z, Block block, RenderBlocks renderer, IIcon icon,
        ForgeDirection dir, double inner, double outer) {
        renderArm(world, x, y, z, block, renderer, icon, dir, inner, outer, x, y, z);
    }

    /**
     * Same as {@link #renderArm(IBlockAccess, int, int, int, Block, RenderBlocks, IIcon, ForgeDirection, double,
     * double)}, but geometry and lighting are anchored separately. This lets an extended arm be anchored on the
     * neighbour (so its bounds stay inside 0..1) while keeping the tube's own brightness.
     */
    private void renderArm(IBlockAccess world, int x, int y, int z, Block block, RenderBlocks renderer, IIcon icon,
        ForgeDirection dir, double inner, double outer, int lightX, int lightY, int lightZ) {
        double minX = W7;
        double minY = W7;
        double minZ = W7;
        double maxX = W9;
        double maxY = W9;
        double maxZ = W9;

        switch (dir) {
            case EAST:
                minX = inner;
                maxX = outer;
                break;
            case WEST:
                minX = outer;
                maxX = inner;
                break;
            case UP:
                minY = inner;
                maxY = outer;
                break;
            case DOWN:
                minY = outer;
                maxY = inner;
                break;
            case SOUTH:
                minZ = inner;
                maxZ = outer;
                break;
            case NORTH:
                minZ = outer;
                maxZ = inner;
                break;
            default:
                return;
        }

        renderBox(
            world,
            x,
            y,
            z,
            lightX,
            lightY,
            lightZ,
            block,
            renderer,
            minX,
            minY,
            minZ,
            maxX,
            maxY,
            maxZ,
            icon,
            bit(dir) | bit(dir.getOpposite()));
    }

    /**
     * Draws a box one face at a time so individual faces can be skipped. Brightness and shading copy vanilla's
     * standard block rendering.
     */
    private void renderBox(IBlockAccess world, int x, int y, int z, Block block, RenderBlocks renderer, double minX,
        double minY, double minZ, double maxX, double maxY, double maxZ, IIcon icon, int skipMask) {
        renderBox(world, x, y, z, x, y, z, block, renderer, minX, minY, minZ, maxX, maxY, maxZ, icon, skipMask);
    }

    /**
     * Draws a box one face at a time so individual faces can be skipped. {@code lightX/Y/Z} selects the position used
     * for brightness, while {@code x/y/z} places the geometry.
     */
    private void renderBox(IBlockAccess world, int x, int y, int z, int lightX, int lightY, int lightZ, Block block,
        RenderBlocks renderer, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, IIcon icon,
        int skipMask) {
        renderer.setRenderBounds(minX, minY, minZ, maxX, maxY, maxZ);
        Tessellator tessellator = Tessellator.instance;
        int brightness = block.getMixedBrightnessForBlock(world, lightX, lightY, lightZ);

        if ((skipMask & bit(ForgeDirection.DOWN)) == 0) {
            tessellator.setBrightness(
                minY > 0.0D ? brightness : block.getMixedBrightnessForBlock(world, lightX, lightY - 1, lightZ));
            tessellator.setColorOpaque_F(0.5F, 0.5F, 0.5F);
            tessellator.setNormal(0.0F, -1.0F, 0.0F);
            renderer.renderFaceYNeg(block, x, y, z, icon);
        }

        if ((skipMask & bit(ForgeDirection.UP)) == 0) {
            tessellator.setBrightness(
                maxY < 1.0D ? brightness : block.getMixedBrightnessForBlock(world, lightX, lightY + 1, lightZ));
            tessellator.setColorOpaque_F(1.0F, 1.0F, 1.0F);
            tessellator.setNormal(0.0F, 1.0F, 0.0F);
            renderer.renderFaceYPos(block, x, y, z, icon);
        }

        if ((skipMask & bit(ForgeDirection.NORTH)) == 0) {
            tessellator.setBrightness(
                minZ > 0.0D ? brightness : block.getMixedBrightnessForBlock(world, lightX, lightY, lightZ - 1));
            tessellator.setColorOpaque_F(0.8F, 0.8F, 0.8F);
            tessellator.setNormal(0.0F, 0.0F, -1.0F);
            renderer.renderFaceZNeg(block, x, y, z, icon);
        }

        if ((skipMask & bit(ForgeDirection.SOUTH)) == 0) {
            tessellator.setBrightness(
                maxZ < 1.0D ? brightness : block.getMixedBrightnessForBlock(world, lightX, lightY, lightZ + 1));
            tessellator.setColorOpaque_F(0.8F, 0.8F, 0.8F);
            tessellator.setNormal(0.0F, 0.0F, 1.0F);
            renderer.renderFaceZPos(block, x, y, z, icon);
        }

        if ((skipMask & bit(ForgeDirection.WEST)) == 0) {
            tessellator.setBrightness(
                minX > 0.0D ? brightness : block.getMixedBrightnessForBlock(world, lightX - 1, lightY, lightZ));
            tessellator.setColorOpaque_F(0.6F, 0.6F, 0.6F);
            tessellator.setNormal(-1.0F, 0.0F, 0.0F);
            renderer.renderFaceXNeg(block, x, y, z, icon);
        }

        if ((skipMask & bit(ForgeDirection.EAST)) == 0) {
            tessellator.setBrightness(
                maxX < 1.0D ? brightness : block.getMixedBrightnessForBlock(world, lightX + 1, lightY, lightZ));
            tessellator.setColorOpaque_F(0.6F, 0.6F, 0.6F);
            tessellator.setNormal(1.0F, 0.0F, 0.0F);
            renderer.renderFaceXPos(block, x, y, z, icon);
        }
    }

    private static int bit(ForgeDirection dir) {
        return 1 << dir.ordinal();
    }

    @Override
    public boolean shouldRender3DInInventory(int modelId) {
        return true;
    }

    @Override
    public int getRenderId() {
        return this.renderId;
    }
}
