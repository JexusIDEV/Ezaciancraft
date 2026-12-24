package com.gabid.ezaciancraft.client.renderer.items.blocks;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.world.IBlockAccess;

import org.lwjgl.opengl.GL11;

import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockReservoir;
import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomReservoirTE;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import lombok.Getter;
import thaumcraft.client.renderers.block.BlockRenderer;
import thaumcraft.common.blocks.BlockEssentiaReservoir;

@Getter
public class EzacianCustomItemReservoirRenderer extends BlockRenderer implements ISimpleBlockRenderingHandler {

    private final int id;

    public EzacianCustomItemReservoirRenderer(int _id) {
        this.id = _id;
    }

    public void renderInventoryBlock(Block block, int metadata, int modelID, RenderBlocks renderer) {
        block.setBlockBounds(W2, W2, W2, W14, W14, W14);
        renderer.setRenderBoundsFromBlock(block);
        drawFaces(renderer, block, ((BlockEssentiaReservoir) block).icon, true);
        GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
        EzacianCustomReservoirTE tile = new EzacianCustomReservoirTE();
        tile.setReservoirTexture(((EzacianCustomBlockReservoir) block).getReservoirTexture());
        TileEntityRendererDispatcher.instance.renderTileEntityAt(tile, 0.0D, 0.0D, 0.0D, 0.0F);
        GL11.glEnable(32826); // GL_RESCALE_NORMAL
    }

    public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId,
        RenderBlocks renderer) {
        block.setBlockBounds(W2, W2, W2, W14, W14, W14);
        renderer.setRenderBoundsFromBlock(block);
        renderer.renderStandardBlock(block, x, y, z);
        renderer.clearOverrideBlockTexture();
        block.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
        renderer.setRenderBoundsFromBlock(block);
        return true;
    }

    public boolean shouldRender3DInInventory(int modelId) {
        return true;
    }

    @Override
    public int getRenderId() {
        return this.id;
    }

}
