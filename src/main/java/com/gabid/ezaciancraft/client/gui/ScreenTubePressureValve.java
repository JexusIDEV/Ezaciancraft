package com.gabid.ezaciancraft.client.gui;

import static com.gabid.ezaciancraft.CoreMod.MODID;
import static com.gabid.ezaciancraft.api.EzacianCraftGeneralLang.UNLOCALE_TUBE_PRESSURE_VALVE;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.ResourceLocation;

import com.gabid.ezaciancraft.api.client.gui.EzacianBaseWithTitleScreen;
import com.gabid.ezaciancraft.api.common.network.client.PacketUpdateTubePressureValveData;
import com.gabid.ezaciancraft.api.registry.EzacianCraftNetworkHandler;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

import thaumcraft.api.BlockCoordinates;

public class ScreenTubePressureValve extends EzacianBaseWithTitleScreen {

    protected TileEntityTubePressureValve valveTE;

    public ScreenTubePressureValve(TileEntityTubePressureValve _valveTE) {
        super(
            new ResourceLocation(MODID, "textures/gui/" + UNLOCALE_TUBE_PRESSURE_VALVE + "_gui.png"),
            UNLOCALE_TUBE_PRESSURE_VALVE);
        this.valveTE = _valveTE;
        this.xSize = 128;
        this.ySize = 68;
    }

    @Override
    public void initGui() {
        super.initGui();
        this.buttonList.clear();
        this.buttonList.add(new GuiButton(0, this.leftPos + 76, this.topPos + 41, 18, 18, "+"));
        this.buttonList.add(new GuiButton(1, this.leftPos + 36, this.topPos + 41, 18, 18, "-"));
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        switch (button.id) {
            case 0:
                if (this.valveTE != null) {
                    int step = isShiftKeyDown() ? 5 : isCtrlKeyDown() ? 10 : 1;
                    int newVal = Math.min(this.valveTE.maxPressure, this.valveTE.getCurrentPressure() + step);
                    if (newVal == this.valveTE.getCurrentPressure()) {
                        return;
                    }
                    this.valveTE.setCurrentPressure(newVal);
                    EzacianCraftNetworkHandler.sendToServer(
                        new PacketUpdateTubePressureValveData(
                            new BlockCoordinates(this.valveTE.xCoord, this.valveTE.yCoord, this.valveTE.zCoord),
                            this.valveTE.currentPressure));
                    this.valveTE.markDirty();
                }
                break;
            case 1:
                if (this.valveTE != null) {
                    int step = isShiftKeyDown() ? 5 : isCtrlKeyDown() ? 10 : 1;
                    int newVal = Math.max(this.valveTE.getCurrentPressure() - step, 0);
                    if (newVal == this.valveTE.getCurrentPressure()) {
                        return;
                    }
                    this.valveTE.setCurrentPressure(newVal);
                    EzacianCraftNetworkHandler.sendToServer(
                        new PacketUpdateTubePressureValveData(
                            new BlockCoordinates(this.valveTE.xCoord, this.valveTE.yCoord, this.valveTE.zCoord),
                            this.valveTE.currentPressure));
                    this.valveTE.markDirty();
                }
                break;
        }
    }

    @Override
    protected void drawGuiForegroundLayer(int mouseX, int mouseY) {
        this.drawCenteredString(
            this.fontRendererObj,
            String.valueOf(this.valveTE.getCurrentPressure()),
            this.leftPos + 64,
            this.topPos + 21,
            0x8D00CE);

        int step = 1;

        if (isShiftKeyDown()) {
            step = 5;
        } else if (isCtrlKeyDown()) {
            step = 10;
        }

        this.drawCenteredString(
            this.fontRendererObj,
            String.valueOf(step),
            this.leftPos + 64,
            this.topPos + 45,
            0xE6E6E6);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    @Override
    public void onGuiClosed() {
        super.onGuiClosed();
        if (this.valveTE != null) {
            EzacianCraftNetworkHandler.sendToServer(
                new PacketUpdateTubePressureValveData(
                    new BlockCoordinates(this.valveTE.xCoord, this.valveTE.yCoord, this.valveTE.zCoord),
                    this.valveTE.currentPressure));
            this.valveTE.markDirty();
        }
    }
}
