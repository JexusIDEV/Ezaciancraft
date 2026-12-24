package com.gabid.ezaciancraft.client.renderer.items.blocks;

import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.IItemRenderer;
import net.minecraftforge.common.util.ForgeDirection;

import org.lwjgl.opengl.GL11;

import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

// this is really for itemBlock...
public class TubePressureValveItemBlockRender implements IItemRenderer {

    public TubePressureValveItemBlockRender() {

    }

    @Override
    public boolean handleRenderType(ItemStack item, ItemRenderType type) {
        return true;
    }

    @Override
    public boolean shouldUseRenderHelper(ItemRenderType type, ItemStack item, ItemRendererHelper helper) {
        return true;
    }

    @Override
    public void renderItem(ItemRenderType type, ItemStack item, Object... data) {
        TileEntityTubePressureValve te = new TileEntityTubePressureValve();
        te.metaFacing = 2; // NORTH (default model orientation)
        te.facing = ForgeDirection.NORTH;
        te.isValveClosed = false;

        GL11.glPushMatrix();
        switch (type) {
            case ENTITY:
                // Dropped item: center the model on the entity.
                GL11.glScalef(1.25F, 1.25F, 1.25F);
                GL11.glTranslatef(-0.5F, -0.4F, -0.5F);
                break;
            case EQUIPPED:
                GL11.glScalef(1.1f, 1.1f, 1.1f);
                break;
            case EQUIPPED_FIRST_PERSON:
                GL11.glScalef(1.25f, 1.25f, 1.25f);
                break;
            case INVENTORY:
            default:
                // Inventory slot: align the TE's block-centered render to the slot origin.
                GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
                GL11.glScalef(1.25f, 1.25f, 1.25f);
                break;
        }

        TileEntityRendererDispatcher.instance.renderTileEntityAt(te, 0.0D, 0.0D, 0.0D, 0.0F);
        GL11.glPopMatrix();
    }
}
