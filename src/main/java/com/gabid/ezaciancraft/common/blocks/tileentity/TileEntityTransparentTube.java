package com.gabid.ezaciancraft.common.blocks.tileentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.ForgeDirection;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.tiles.TileTube;

public class TileEntityTransparentTube extends TileTube {

    private static final int LINGER_TICKS = 10;

    private Aspect displayAspect;
    private int displayTicks;
    private final int[] flowTicks = new int[6];
    private int flowSides;

    public TileEntityTransparentTube() {}

    @Override
    public int addEssentia(Aspect aspect, int amount, ForgeDirection face) {
        int added = super.addEssentia(aspect, amount, face);
        if (added > 0) {
            this.markFlowSide(face);
            this.syncContents();
        }
        return added;
    }

    @Override
    public int takeEssentia(Aspect aspect, int amount, ForgeDirection face) {
        int taken = super.takeEssentia(aspect, amount, face);
        if (taken > 0) {
            this.markFlowSide(face);
            this.syncContents();
        }
        return taken;
    }

    @Override
    public void writeCustomNBT(NBTTagCompound tag) {
        super.writeCustomNBT(tag);
        tag.setInteger("flowSides", this.flowSides);
    }

    @Override
    public void readCustomNBT(NBTTagCompound tag) {
        super.readCustomNBT(tag);
        this.flowSides = tag.getInteger("flowSides");
        if (this.getEssentiaType(ForgeDirection.UNKNOWN) != null) {
            this.displayAspect = this.getEssentiaType(ForgeDirection.UNKNOWN);
            this.displayTicks = LINGER_TICKS;
        } else if (this.displayAspect != null) {
            this.displayTicks = LINGER_TICKS;
        }
    }

    @Override
    public void updateEntity() {
        super.updateEntity();
        if (this.worldObj == null) {
            return;
        }

        if (this.worldObj.isRemote) {
            if (this.displayTicks > 0 && --this.displayTicks <= 0) {
                this.displayAspect = null;
            }
        } else {
            int previous = this.flowSides;
            for (int side = 0; side < 6; ++side) {
                if (this.flowTicks[side] > 0 && --this.flowTicks[side] == 0) {
                    this.flowSides &= ~(1 << side);
                }
            }
            if (this.flowSides != previous) {
                this.syncContents();
            }
        }
    }

    private void markFlowSide(ForgeDirection face) {
        if (face == null || face == ForgeDirection.UNKNOWN) {
            return;
        }
        this.flowTicks[face.ordinal()] = LINGER_TICKS;
        this.flowSides |= 1 << face.ordinal();
    }

    private void syncContents() {
        if (this.worldObj != null && !this.worldObj.isRemote) {
            this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
        }
    }

    public Aspect getDisplayAspect() {
        Aspect current = this.getEssentiaType(ForgeDirection.UNKNOWN);
        return current != null ? current : this.displayAspect;
    }

    public boolean hasFlowFrom(ForgeDirection side) {
        return side != null && side != ForgeDirection.UNKNOWN && (this.flowSides & (1 << side.ordinal())) != 0;
    }
}
