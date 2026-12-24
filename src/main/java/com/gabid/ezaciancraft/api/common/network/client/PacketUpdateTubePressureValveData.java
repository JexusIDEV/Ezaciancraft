package com.gabid.ezaciancraft.api.common.network.client;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

import com.gabid.ezaciancraft.api.lib.network.EzacianBasePacket;
import com.gabid.ezaciancraft.common.blocks.tileentity.TileEntityTubePressureValve;

import io.netty.buffer.ByteBuf;
import thaumcraft.api.BlockCoordinates;

public class PacketUpdateTubePressureValveData extends EzacianBasePacket<PacketUpdateTubePressureValveData> {

    private BlockCoordinates blockCoords;

    private int currentPressure;

    public PacketUpdateTubePressureValveData() {

    }

    public PacketUpdateTubePressureValveData(BlockCoordinates _blockCoords, int _currentPressure) {
        this.blockCoords = _blockCoords;
        this.currentPressure = _currentPressure;
    }

    @Override
    public void handleClientSidePacket(PacketUpdateTubePressureValveData message, EntityPlayer player) {

    }

    @Override
    public void handleServerSidePacket(PacketUpdateTubePressureValveData message, EntityPlayer player) {
        if (message.blockCoords == null || player == null || player.worldObj == null) {
            return;
        }

        World world = player.worldObj;
        if (!world.blockExists(message.blockCoords.x, message.blockCoords.y, message.blockCoords.z)) {
            return;
        }

        TileEntity te = world.getTileEntity(message.blockCoords.x, message.blockCoords.y, message.blockCoords.z);
        if (te instanceof TileEntityTubePressureValve valve) {
            valve.setCurrentPressure(message.currentPressure);
            valve.markDirty();
            world.markBlockForUpdate(message.blockCoords.x, message.blockCoords.y, message.blockCoords.z);
            world.func_147453_f(
                message.blockCoords.x,
                message.blockCoords.y,
                message.blockCoords.z,
                world.getBlock(message.blockCoords.x, message.blockCoords.y, message.blockCoords.z));
        }
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        this.blockCoords = new BlockCoordinates(buf.readInt(), buf.readInt(), buf.readInt());
        this.currentPressure = buf.readInt();
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.blockCoords.x);
        buf.writeInt(this.blockCoords.y);
        buf.writeInt(this.blockCoords.z);
        buf.writeInt(this.currentPressure);
    }
}
