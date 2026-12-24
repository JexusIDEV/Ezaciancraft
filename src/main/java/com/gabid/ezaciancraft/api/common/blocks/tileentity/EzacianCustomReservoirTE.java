package com.gabid.ezaciancraft.api.common.blocks.tileentity;

import java.awt.Color;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import com.gabid.ezaciancraft.api.lib.math.EzacianMathHelper;

import lombok.Getter;
import lombok.Setter;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.IAspectSource;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.wands.IWandable;

@Setter
@Getter
public class EzacianCustomReservoirTE extends EzacianCustomJarBaseTE
    implements IAspectSource, IEssentiaTransport, IWandable {

    public AspectList aspects;
    public Aspect colorAspectDummy;
    public int amount;
    public int maxAmount;
    public int facing;
    public ForgeDirection realFacing;
    private int count = 0;

    private ResourceLocation reservoirTexture;

    float tr = 1.0F;
    float tri = 0.0F;
    float tg = 1.0F;
    float tgi = 0.0F;
    float tb = 1.0F;
    float tbi = 0.0F;
    public float cr = 1.0F;
    public float cg = 1.0F;
    public float cb = 1.0F;

    public EzacianCustomReservoirTE() {
        this.aspects = new AspectList();
        this.colorAspectDummy = null;
        this.setFacing(ForgeDirection.DOWN);
    }

    public void setFacing(ForgeDirection direction) {
        if (direction == null || direction == ForgeDirection.UNKNOWN) {
            direction = ForgeDirection.DOWN;
        }
        this.realFacing = direction;
        this.facing = direction.ordinal();
    }

    public void setFacing(int orientation) {
        this.setFacing(ForgeDirection.getOrientation(orientation));
    }

    @Override
    public int getMinimumSuction() {
        return 24;
    }

    @Override
    public int getSuctionAmount(ForgeDirection loc) {
        return this.aspects.visSize() < this.maxAmount ? 24 : 0;
    }

    @Override
    public void readCustomNBT(NBTTagCompound nbttagcompound) {
        super.readCustomNBT(nbttagcompound);
        if (this.aspects != null) {
            this.aspects.readFromNBT(nbttagcompound);
        }
        this.maxAmount = nbttagcompound.getInteger("MaxAmount");

        int storedFacing = nbttagcompound.hasKey("facing") ? nbttagcompound.getByte("facing") : this.facing;
        this.setFacing(storedFacing);
        this.amount = this.aspects.visSize();
    }

    @Override
    public void writeCustomNBT(NBTTagCompound nbttagcompound) {
        super.writeCustomNBT(nbttagcompound);
        if (this.aspects != null) {
            this.aspects.writeToNBT(nbttagcompound);
        }
        nbttagcompound.setInteger("MaxAmount", this.maxAmount);
        nbttagcompound.setByte("facing", (byte) this.facing);
    }

    @Override
    public AspectList getAspects() {
        if (this.aspects == null) {
            this.aspects = new AspectList();
        }
        return this.aspects;
    }

    @Override
    public void setAspects(AspectList aspects) {
        this.aspects = aspects == null ? new AspectList() : aspects.copy();
        this.amount = this.aspects.visSize();
        this.markDirty();
    }

    @Override
    public int addToContainer(Aspect aspect, int amount) {
        if (aspect == null || amount <= 0) {
            return amount;
        }
        int space = this.maxAmount - this.aspects.visSize();
        if (space <= 0) {
            return amount;
        }
        int added = Math.min(amount, space);
        this.aspects.add(aspect, added);
        this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
        this.markDirty();
        return amount - added;
    }

    @Override
    public boolean takeFromContainer(Aspect aspect, int amount) {
        if (aspect == null || amount <= 0 || this.aspects.getAmount(aspect) < amount) {
            return false;
        }
        this.aspects.remove(aspect, amount);
        this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
        this.markDirty();
        return true;
    }

    @Override
    public boolean takeFromContainer(AspectList ot) {
        if (ot == null) {
            return false;
        }
        for (Aspect aspect : ot.getAspects()) {
            if (this.aspects.getAmount(aspect) < ot.getAmount(aspect)) {
                return false;
            }
        }
        for (Aspect aspect : ot.getAspects()) {
            this.aspects.remove(aspect, ot.getAmount(aspect));
        }
        this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
        this.markDirty();
        return true;
    }

    @Override
    public boolean doesContainerContainAmount(Aspect tag, int amt) {
        return this.aspects.getAmount(tag) >= amt;
    }

    @Override
    public boolean doesContainerContain(AspectList ot) {
        if (ot == null) {
            return true;
        }
        for (Aspect aspect : ot.getAspects()) {
            if (this.aspects.getAmount(aspect) < ot.getAmount(aspect)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int containerContains(Aspect tag) {
        return this.aspects.getAmount(tag);
    }

    @Override
    public boolean doesContainerAccept(Aspect tag) {
        return tag != null;
    }

    @Override
    public boolean isConnectable(ForgeDirection face) {
        return face == this.realFacing;
    }

    @Override
    public boolean canInputFrom(ForgeDirection face) {
        return face == this.realFacing;
    }

    @Override
    public boolean canOutputTo(ForgeDirection face) {
        return face == this.realFacing;
    }

    @Override
    public void setSuction(Aspect aspect, int amount) {}

    @Override
    public boolean renderExtendedTube() {
        return false;
    }

    @Override
    public Aspect getSuctionType(ForgeDirection loc) {
        return null;
    }

    @Override
    public Aspect getEssentiaType(ForgeDirection loc) {
        Aspect[] stored = this.aspects.getAspects();
        if (stored != null && stored.length > 0 && loc == ForgeDirection.UNKNOWN) {
            return stored[0];
        }
        return null;
    }

    @Override
    public int getEssentiaAmount(ForgeDirection loc) {
        return this.aspects.visSize();
    }

    @Override
    public int takeEssentia(Aspect aspect, int amount, ForgeDirection face) {
        return this.canOutputTo(face) && this.takeFromContainer(aspect, amount) ? amount : 0;
    }

    @Override
    public int addEssentia(Aspect aspect, int amount, ForgeDirection face) {
        return this.canInputFrom(face) ? amount - this.addToContainer(aspect, amount) : 0;
    }

    @Override
    public void updateEntity() {
        super.updateEntity();
        ++this.count;

        if (!this.worldObj.isRemote && this.count % 5 == 0 && this.aspects.visSize() < this.maxAmount) {
            this.fillReservoir();
        }

        if (this.worldObj.isRemote) {
            if (this.amount > 0) {
                int bound = (this.maxAmount * 2) - this.amount;
                if (bound > 0 && this.worldObj.rand.nextInt(bound) == 0) {
                    this.worldObj.playSound(
                        (double) this.xCoord + 0.5D,
                        (double) this.yCoord + 0.5D,
                        (double) this.zCoord + 0.5D,
                        "thaumcraft:creak",
                        1.0F,
                        1.4F + this.worldObj.rand.nextFloat() * 0.2F,
                        false);
                }

                if (this.count % 20 == 0 && this.amount > 0) {
                    this.colorAspectDummy = this.aspects.getAspects()[this.count / 20 % this.aspects.size()];
                    Color c = new Color(this.colorAspectDummy.getColor());
                    this.tr = (float) c.getRed() / 255.0F;
                    this.tg = (float) c.getGreen() / 255.0F;
                    this.tb = (float) c.getBlue() / 255.0F;
                    this.tri = (this.cr - this.tr) / 20.0F;
                    this.tgi = (this.cg - this.tg) / 20.0F;
                    this.tbi = (this.cb - this.tb) / 20.0F;
                }

                if (this.colorAspectDummy == null) {
                    this.tr = this.tg = this.tb = 1.0F;
                    this.tri = this.tgi = this.tbi = 0.0F;
                } else {
                    this.cr -= this.tri;
                    this.cg -= this.tgi;
                    this.cb -= this.tbi;
                }
            }
        }
    }

    @Override
    public int onWandRightClick(World world, ItemStack wandstack, EntityPlayer player, int x, int y, int z, int side,
        int md) {
        this.setFacing(
            player.isSneaking() ? ForgeDirection.getOrientation(side)
                : ForgeDirection.getOrientation(side)
                    .getOpposite());
        player.swingItem();
        player.worldObj.playSound(
            (double) x + 0.5D,
            (double) y + 0.5D,
            (double) z + 0.5D,
            "thaumcraft:tool",
            0.5F,
            0.9F + player.worldObj.rand.nextFloat() * 0.2F,
            false);
        this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
        this.markDirty();

        return 0;
    }

    @Override
    public ItemStack onWandRightClick(World world, ItemStack wandstack, EntityPlayer player) {
        return null;
    }

    @Override
    public void onUsingWandTick(ItemStack wandstack, EntityPlayer player, int count) {}

    @Override
    public void onWandStoppedUsing(ItemStack wandstack, World world, EntityPlayer player, int count) {}

    protected void fillReservoir() {
        TileEntity te = ThaumcraftApiHelper
            .getConnectableTile(this.worldObj, this.xCoord, this.yCoord, this.zCoord, this.realFacing);
        if (!(te instanceof IEssentiaTransport transport)) {
            return;
        }
        ForgeDirection sourceSide = this.realFacing.getOpposite();
        if (!transport.canOutputTo(sourceSide)) {
            return;
        }

        Aspect aspect = null;
        if (transport.getEssentiaAmount(sourceSide) > 0
            && transport.getSuctionAmount(sourceSide) < this.getSuctionAmount(this.realFacing)
            && this.getSuctionAmount(this.realFacing) >= transport.getMinimumSuction()) {
            aspect = transport.getEssentiaType(sourceSide);
        }

        if (aspect != null && transport.getSuctionAmount(sourceSide) < this.getSuctionAmount(this.realFacing)) {
            this.addToContainer(aspect, transport.takeEssentia(aspect, 1, sourceSide));
        }
    }

    public void setMaxAmount(int newMaxAmount) {
        if (!EzacianMathHelper.isPowOfTwo(newMaxAmount)) {
            throw new IllegalStateException("The new Max Amount must be a value of a pow of two...");
        }
        this.maxAmount = newMaxAmount;
        if (this.aspects.visSize() > this.maxAmount) {
            this.aspects = new AspectList();
            this.amount = 0;
            this.markDirty();
        }
    }
}
