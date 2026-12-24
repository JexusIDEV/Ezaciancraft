package com.gabid.ezaciancraft.api.client.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.ResourceLocation;

import org.lwjgl.opengl.GL11;

public class EzacianBaseScreen extends GuiScreen {

    protected final ResourceLocation mainTexture;

    protected int leftPos;
    protected int topPos;

    protected int xSize = 176;
    protected int ySize = 166;

    public EzacianBaseScreen(ResourceLocation _mainTexture) {
        this.mainTexture = _mainTexture;
    }

    @Override
    public void initGui() {
        this.leftPos = (this.width - this.xSize) / 2;
        this.topPos = (this.height - this.ySize) / 2;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawGuiBackgroundLayer(partialTicks, mouseX, mouseY);
        super.drawScreen(mouseX, mouseY, partialTicks);
        this.drawGuiForegroundLayer(mouseX, mouseY);
    }

    protected void drawGuiBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
        this.mc.getTextureManager()
            .bindTexture(this.mainTexture);
        this.drawTexturedModalRect(this.leftPos, this.topPos, 0, 0, this.xSize, this.ySize);
    }

    protected void drawGuiForegroundLayer(int mouseX, int mouseY) {}

    @Override
    protected void keyTyped(char typedChar, int keyCode) {
        super.keyTyped(typedChar, keyCode);

        if (keyCode == 1 || keyCode == this.mc.gameSettings.keyBindInventory.getKeyCode()) {
            this.mc.thePlayer.closeScreen();
        }
    }
}
