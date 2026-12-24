package com.gabid.ezaciancraft.api.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;

public class EzacianBaseWithTitleScreen extends EzacianBaseScreen {

    protected String name;
    protected int titleTexColor;

    public EzacianBaseWithTitleScreen(ResourceLocation _mainTexture, String _name, int _titleTexColor) {
        super(_mainTexture);
        this.name = _name;
        this.titleTexColor = _titleTexColor;
    }

    public EzacianBaseWithTitleScreen(ResourceLocation _mainTexture, String _titleLocation) {
        this(_mainTexture, _titleLocation, 0xffffff);
    }

    @Override
    protected void drawGuiBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        super.drawGuiBackgroundLayer(partialTicks, mouseX, mouseY);
        this.drawCenteredString(
            Minecraft.getMinecraft().fontRenderer,
            StatCollector.translateToLocal("gui." + this.name + ".title"),
            this.leftPos + (this.xSize / 2),
            this.topPos + 6,
            this.titleTexColor);
    }
}
