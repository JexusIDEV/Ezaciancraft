package com.gabid.ezaciancraft.client.renderer.tiles;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.AdvancedModelLoader;
import net.minecraftforge.client.model.IModelCustom;

import org.lwjgl.opengl.GL11;

import com.gabid.ezaciancraft.api.common.blocks.EzacianCustomBlockReservoir;
import com.gabid.ezaciancraft.api.common.blocks.tileentity.EzacianCustomReservoirTE;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import thaumcraft.client.renderers.block.BlockRenderer;
import thaumcraft.common.blocks.BlockJar;
import thaumcraft.common.config.ConfigBlocks;

@SideOnly(Side.CLIENT)
public class EzacianCustomReservoirTileEntityRenderer extends TileEntitySpecialRenderer {

    private static final ResourceLocation MODEL = new ResourceLocation("thaumcraft", "textures/models/reservoir.obj");
    private static final ResourceLocation FALLBACK_TEXTURE = new ResourceLocation(
        "thaumcraft",
        "textures/models/reservoir.png");

    private final IModelCustom reservoir = AdvancedModelLoader.loadModel(MODEL);

    public EzacianCustomReservoirTileEntityRenderer() {}

    private void bindReservoirTexture(EzacianCustomReservoirTE te) {
        this.bindTexture(this.resolveReservoirTexture(te));
    }

    private ResourceLocation resolveReservoirTexture(EzacianCustomReservoirTE te) {
        if (te.getWorldObj() != null) {
            Block block = te.getWorldObj()
                .getBlock(te.xCoord, te.yCoord, te.zCoord);
            if (block instanceof EzacianCustomBlockReservoir reservoir) {
                return reservoir.getReservoirTexture();
            }
        }

        ResourceLocation texture = te.getReservoirTexture();
        return texture != null ? texture : FALLBACK_TEXTURE;
    }

    private void renderReservoir(EzacianCustomReservoirTE te, double x, double y, double z, float ticks) {
        GL11.glPushMatrix();
        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_COLOR_BUFFER_BIT);
        this.translateFromOrientation(x, y, z, te.facing);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        GL11.glEnable(GL11.GL_ALPHA_TEST);
        GL11.glAlphaFunc(GL11.GL_GREATER, 0.1F);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        this.bindReservoirTexture(te);
        this.reservoir.renderAll();
        GL11.glPopAttrib();
        GL11.glPopMatrix();

        GL11.glPushMatrix();
        GL11.glTranslated(x, y - 0.5D, z);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.renderLiquid(te, x, y, z, ticks);
        GL11.glPopMatrix();
    }

    public void renderLiquid(EzacianCustomReservoirTE te, double x, double y, double z, float f) {
        if (this.field_147501_a.field_147553_e != null && te.colorAspectDummy != null && te.aspects.visSize() != 0) {
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            RenderBlocks renderBlocks = new RenderBlocks();
            GL11.glDisable(2896);
            float level = (float) te.aspects.visSize() / (float) te.maxAmount;
            Tessellator t = Tessellator.instance;
            renderBlocks.setRenderBounds(
                BlockRenderer.W3,
                BlockRenderer.W3,
                BlockRenderer.W3,
                BlockRenderer.W13,
                BlockRenderer.W3 + BlockRenderer.W10 * level,
                BlockRenderer.W13);
            t.startDrawingQuads();
            t.setColorRGBA_F(te.cr, te.cg, te.cb, 0.9F);
            t.setBrightness(200);
            IIcon icon = ((BlockJar) ConfigBlocks.blockJar).iconLiquid;
            this.field_147501_a.field_147553_e.bindTexture(TextureMap.locationBlocksTexture);
            renderBlocks.renderFaceYNeg(ConfigBlocks.blockEssentiaReservoir, 0.0D, 0.5D, 0.0D, icon);
            renderBlocks.renderFaceYPos(ConfigBlocks.blockEssentiaReservoir, 0.0D, 0.5D, 0.0D, icon);
            renderBlocks.renderFaceZNeg(ConfigBlocks.blockEssentiaReservoir, 0.0D, 0.5D, 0.0D, icon);
            renderBlocks.renderFaceZPos(ConfigBlocks.blockEssentiaReservoir, 0.0D, 0.5D, 0.0D, icon);
            renderBlocks.renderFaceXNeg(ConfigBlocks.blockEssentiaReservoir, 0.0D, 0.5D, 0.0D, icon);
            renderBlocks.renderFaceXPos(ConfigBlocks.blockEssentiaReservoir, 0.0D, 0.5D, 0.0D, icon);
            t.draw();
            GL11.glEnable(2896);
            GL11.glDisable(3042);
            GL11.glPopMatrix();
        }
    }

    private void translateFromOrientation(double x, double y, double z, int orientation) {
        GL11.glTranslated(x + 0.5D, y + 0.5D, z + 0.5D);
        if (orientation == 0) {
            GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
        } else if (orientation == 1) {
            GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
        } else if (orientation != 2) {
            if (orientation == 3) {
                GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
            } else if (orientation == 4) {
                GL11.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
            } else if (orientation == 5) {
                GL11.glRotatef(-90.0F, 0.0F, 1.0F, 0.0F);
            }
        }
        GL11.glTranslated(0.0D, 0.0D, -0.5D);
    }

    @Override
    public void renderTileEntityAt(TileEntity te, double x, double y, double z, float ticks) {
        this.renderReservoir((EzacianCustomReservoirTE) te, x, y, z, ticks);
    }
}
