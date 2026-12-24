package com.gabid.ezaciancraft.api.client.gui;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class EzacianBasePlayerInventoryScreen extends EzacianBaseScreen {

    protected InventoryPlayer playerInv;

    public EzacianBasePlayerInventoryScreen(InventoryPlayer _playerInv, ResourceLocation _mainTexture) {
        super(_mainTexture);
        this.playerInv = _playerInv;
    }
}
