package com.gabid.ezaciancraft.proxy;

import net.minecraft.entity.player.EntityPlayer;

import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

public abstract class EzacianCommonProxy {

    public abstract void preInit(FMLPreInitializationEvent event);

    public abstract void init(FMLInitializationEvent event);

    public abstract void postInit(FMLPostInitializationEvent event);

    public abstract EntityPlayer getClientPlayer();

    public abstract void registerDisplayClientStuff();

    public abstract void openTubePressureValveGui(TileEntityTubePressureValve valve);

    public abstract void sendBlockDiggingPacket(int x, int y, int z);
}
