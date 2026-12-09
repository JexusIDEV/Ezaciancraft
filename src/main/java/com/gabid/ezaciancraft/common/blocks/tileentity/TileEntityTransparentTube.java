package com.gabid.ezaciancraft.common.blocks.tileentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.ForgeDirection;

import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.tiles.TileTube;

public class TileEntityTransparentTube extends TileTube {

    private static final int LINGER_TICKS = 10;

    private Aspect displayAspect;
    private int displayTicks;

    public TileEntityTransparentTube() {}

    @Override
    public int addEssentia(Aspect aspect, int amount, ForgeDirection face) {
        int added = super.addEssentia(aspect, amount, face);
        if (added > 0) {
            this.syncContents();
        }
        return added;
    }

    @Override
    public int takeEssentia(Aspect aspect, int amount, ForgeDirection face) {
        int taken = super.takeEssentia(aspect, amount, face);
        if (taken > 0) {
            this.syncContents();
        }
        return taken;
    }

    @Override
    public void readCustomNBT(NBTTagCompound tag) {
        super.readCustomNBT(tag);
        if (this.getEssentiaType(ForgeDirection.UNKNOWN) != null) {
            this.displayAspect = this.getEssentiaType(ForgeDirection.UNKNOWN);
            this.displayTicks = LINGER_TICKS;
        } else if (this.displayAspect != null) {
            // The tube just emptied, keep the last aspect visible for a moment.
            this.displayTicks = LINGER_TICKS;
        }
    }

    @Override
    public void updateEntity() {
        super.updateEntity();
        if (this.worldObj != null && this.worldObj.isRemote && this.displayTicks > 0 && --this.displayTicks <= 0) {
            this.displayAspect = null;
        }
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
}
