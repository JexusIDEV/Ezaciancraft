package com.gabid.ezaciancraft.proxy;

import net.minecraft.entity.player.EntityPlayer;

import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

public class EzacianServerProxy extends EzacianCommonProxy {

    @Override
    public void preInit(FMLPreInitializationEvent event) {}

    @Override
    public void init(FMLInitializationEvent event) {}

    @Override
    public void postInit(FMLPostInitializationEvent event) {}

    @Override
    public EntityPlayer getClientPlayer() {
        return null;
    }

    @Override
    public void registerDisplayClientStuff() {}

    @Override
    public void openTubePressureValveGui(TileEntityTubePressureValve valve) {}

    @Override
    public void sendBlockDiggingPacket(int x, int y, int z) {}
}
