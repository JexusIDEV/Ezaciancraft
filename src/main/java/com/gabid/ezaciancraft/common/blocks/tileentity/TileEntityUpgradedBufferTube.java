package com.gabid.ezaciancraft.common.blocks.tileentity;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;

import com.gabid.ezaciancraft.common.blocks.machine.BlockUpgradedBufferTube;

import lombok.Getter;
import lombok.Setter;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.common.tiles.TileTubeBuffer;

@Setter
@Getter
public class TileEntityUpgradedBufferTube extends TileTubeBuffer {

    public int maxAmount = 32;
    protected int ticks;

    public TileEntityUpgradedBufferTube() {}

    @Override
    public int addToContainer(Aspect aspect, int amount) {
        if (amount != 1) {
            return amount;
        } else if (this.aspects.visSize() < this.maxAmount) {
            this.aspects.add(aspect, amount);
            this.markDirty();
            this.syncContents();
            return 0;
        } else {
            return amount;
        }
    }

    @Override
    public void updateEntity() {
        ++this.ticks;
        if (this.ticks < 0) {
            this.ticks = 0;
        }
        if (this.ticks % 20 == 0) {
            this.getBellows();
        }

        if (!this.worldObj.isRemote && this.ticks % 5 == 0 && this.aspects.visSize() < this.maxAmount) {
            this.fillFromNeighbours();
        }
    }

    private void fillFromNeighbours() {
        for (ForgeDirection dir : ForgeDirection.VALID_DIRECTIONS) {
            TileEntity tile = ThaumcraftApiHelper
                .getConnectableTile(this.worldObj, this.xCoord, this.yCoord, this.zCoord, dir);
            if (tile instanceof IEssentiaTransport) {
                IEssentiaTransport transport = (IEssentiaTransport) tile;
                if (transport.getEssentiaAmount(dir.getOpposite()) > 0
                    && transport.getSuctionAmount(dir.getOpposite()) < this.getSuctionAmount(dir)
                    && this.getSuctionAmount(dir) >= transport.getMinimumSuction()) {
                    Aspect aspect = transport.getEssentiaType(dir.getOpposite());
                    this.addToContainer(aspect, transport.takeEssentia(aspect, 1, dir.getOpposite()));
                    return;
                }
            }
        }
    }

    private void syncContents() {
        if (this.worldObj != null && !this.worldObj.isRemote) {
            this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
        }
    }
}
