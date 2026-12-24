package com.gabid.ezaciancraft.client.renderer.tiles;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_TUBE_PRESSURE_VALVE;

import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

import com.gabid.ezaciancraft.client.renderer.models.ModelTubePressureValve;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

public class TubePressureValveTER extends TileEntitySpecialRenderer {

    private final ResourceLocation texturePath = new ResourceLocation(
        MODID,
        "textures/blocks/" + UNLOCALE_TUBE_PRESSURE_VALVE + "Atlas.png");
    public ModelTubePressureValve model = new ModelTubePressureValve();

    public TubePressureValveTER() {}

    public void render(TileEntityTubePressureValve te, double x, double y, double z, float ticks) {
        int teDirection = te.metaFacing;
        GL11.glPushMatrix();
        GL11.glTranslated(x + 0.5D, y + 0.5D, z + 0.5D);
        this.rotateBlockByOrientation(teDirection);
        this.rotateValveAroundAxis(te);
        GL11.glTranslated(0.0D, -1.0D, 0.0D);
        this.bindTexture(this.texturePath);
        this.model.renderBase();
        GL11.glPopMatrix();

        GL11.glPushMatrix();
        GL11.glTranslated(x + 0.5D, y + 0.5D, z + 0.5D);
        this.rotateBlockByOrientation(teDirection);
        this.rotateValveAroundAxis(te);
        GL11.glTranslated(0.0D, -1.0D, 0.0D);
        GL11.glTranslatef(0.0F, 1.5F, 0.0F);
        GL11.glRotatef(te.valveRotation, 0.0F, 1.0F, 0.0F);
        GL11.glTranslatef(0.0F, -1.5F, 0.0F);
        // Slide the key down/up depending on open/closed state.
        GL11.glTranslatef(0.0F, te.valvePosition, 0.0F);
        this.model.renderValveKey();
        GL11.glPopMatrix();
    }

    @Override
    public void renderTileEntityAt(TileEntity te, double x, double y, double z, float ticks) {
        this.render((TileEntityTubePressureValve) te, x, y, z, ticks);
    }

    private void rotateBlockByOrientation(int metaFacing) {
        // Model default axis runs along Z (north/south). Rotate around block center for all 6 directions.
        switch (metaFacing) {
            case 0: // DOWN
                GL11.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
                break;
            case 1: // UP
                GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
                break;
            case 2: // NORTH
                GL11.glRotatef(0.0F, 0.0F, 1.0F, 0.0F);
                break;
            case 3: // SOUTH
                GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
                break;
            case 4: // WEST
                GL11.glRotatef(90.0F, 0.0F, 1.0F, 0.0F);
                break;
            case 5: // EAST
                GL11.glRotatef(270.0F, 0.0F, 1.0F, 0.0F);
                break;
            default:
                break;
        }
    }

    private void rotateValveAroundAxis(TileEntityTubePressureValve te) {
        float rot = te.getHandleRotationDegrees();
        if (rot != 0.0F) {
            GL11.glRotatef(rot, 0.0F, 0.0F, 1.0F);
        }
    }
}
