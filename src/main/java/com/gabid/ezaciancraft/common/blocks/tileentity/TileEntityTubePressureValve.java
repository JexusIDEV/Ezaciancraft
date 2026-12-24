package com.gabid.ezaciancraft.common.blocks.tileentity;

import static com.gabid.ezaciancraft.api.EzacianCraftNBTConstants.TE_META_FACING;
import static com.gabid.ezaciancraft.config.EzacianCraftConfiguration.tubePressureValveMaxPumping;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ForgeDirection;

import lombok.Getter;
import lombok.Setter;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.TileThaumcraft;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.api.wands.IWandable;

@Getter
@Setter
public class TileEntityTubePressureValve extends TileThaumcraft implements IEssentiaTransport, IWandable {

    public int maxPressure = tubePressureValveMaxPumping; // max configurable pressure (suction)
    public int currentPressure = 0; // configured pressure used when pulling from the input network

    public boolean isValveClosed = false;
    public boolean hasRedstone = false;

    public int metaFacing;
    public ForgeDirection facing = ForgeDirection.UNKNOWN;
    public int metaSubRotationFacingValve;
    public ForgeDirection subRotationFacingValve = ForgeDirection.UNKNOWN;

    private Aspect essentiaType = null;
    private int essentiaAmount = 0;
    private final int maxAmount = 1;
    private int tickCounter = 0;

    // Client-side animation for the valve handle.
    public float valveRotation = 0.0F;
    public float valvePosition = 0.0F;

    public TileEntityTubePressureValve() {}

    @Override
    public void writeCustomNBT(NBTTagCompound nbttagcompound) {
        super.writeCustomNBT(nbttagcompound);
        nbttagcompound.setInteger("currentPressure", this.currentPressure);

        nbttagcompound.setBoolean("isValveClosed", this.isValveClosed);
        nbttagcompound.setBoolean("hasRedstone", this.hasRedstone);

        nbttagcompound.setInteger(TE_META_FACING, this.metaFacing);
        nbttagcompound.setInteger("metaSubRotationFacingValve", this.metaSubRotationFacingValve);

        nbttagcompound.setInteger("essentiaAmount", this.essentiaAmount);
        if (this.essentiaType != null) {
            nbttagcompound.setString("essentiaType", this.essentiaType.getTag());
        }
    }

    @Override
    public void readCustomNBT(NBTTagCompound nbttagcompound) {
        super.readCustomNBT(nbttagcompound);
        this.currentPressure = nbttagcompound.getInteger("currentPressure");

        this.isValveClosed = nbttagcompound.getBoolean("isValveClosed");
        this.hasRedstone = nbttagcompound.getBoolean("hasRedstone");

        this.metaFacing = nbttagcompound.getInteger(TE_META_FACING);
        this.facing = ForgeDirection.getOrientation(this.metaFacing);

        if (nbttagcompound.hasKey("metaSubRotationFacingValve")) {
            this.metaSubRotationFacingValve = nbttagcompound.getInteger("metaSubRotationFacingValve");
            this.subRotationFacingValve = ForgeDirection.getOrientation(this.metaSubRotationFacingValve);
        } else {
            this.metaSubRotationFacingValve = -1;
            this.subRotationFacingValve = ForgeDirection.UNKNOWN;
        }
        if (!this.isValidHandleSide(this.subRotationFacingValve)) {
            this.setSubRotationFacingValve(this.getDefaultHandleSide(this.facing));
        }

        this.essentiaAmount = nbttagcompound.getInteger("essentiaAmount");
        this.essentiaType = nbttagcompound.hasKey("essentiaType")
            ? Aspect.getAspect(nbttagcompound.getString("essentiaType"))
            : null;
        if (this.essentiaType == null || this.essentiaAmount <= 0) {
            this.essentiaType = null;
            this.essentiaAmount = 0;
        }
    }

    public void setFacing(ForgeDirection direction) {
        if (direction == null || direction == ForgeDirection.UNKNOWN) {
            direction = ForgeDirection.DOWN;
        }
        this.facing = direction;
        this.metaFacing = direction.ordinal();

        // Keep handle rotation valid for the new axis.
        if (!this.isValidHandleSide(this.subRotationFacingValve)) {
            this.setSubRotationFacingValve(this.getDefaultHandleSide(direction));
        }
    }

    public void setSubRotationFacingValve(ForgeDirection direction) {
        if (!this.isValidHandleSide(direction)) {
            direction = this.getDefaultHandleSide(this.facing);
        }
        this.subRotationFacingValve = direction;
        this.metaSubRotationFacingValve = direction == null ? -1 : direction.ordinal();
    }

    public boolean isValidHandleSide(ForgeDirection direction) {
        return direction != null && direction != ForgeDirection.UNKNOWN
            && this.isValidFacing()
            && direction != this.facing
            && direction != this.facing.getOpposite();
    }

    public ForgeDirection getDefaultHandleSide(ForgeDirection axisFacing) {
        if (axisFacing == ForgeDirection.DOWN) {
            return ForgeDirection.NORTH;
        }
        if (axisFacing == ForgeDirection.UP) {
            return ForgeDirection.SOUTH;
        }
        return ForgeDirection.UP;
    }

    /**
     * Extra rotation (degrees) around model Z axis (tube axis) to place the handle on the requested side.
     * Base model handle points to model +Y.
     */
    public float getHandleRotationDegrees() {
        ForgeDirection side = this.isValidHandleSide(this.subRotationFacingValve) ? this.subRotationFacingValve
            : this.getDefaultHandleSide(this.facing);
        return getHandleRotationDegrees(this.metaFacing, side);
    }

    public static float getHandleRotationDegrees(int metaFacing, ForgeDirection side) {
        if (side == null || side == ForgeDirection.UNKNOWN) {
            return 0.0F;
        }
        return switch (metaFacing) {
            case 0 -> // DOWN, default NORTH
                switch (side) {
                    case WEST -> 90.0F;
                    case SOUTH -> 180.0F;
                    case EAST -> 270.0F;
                    default -> 0.0F;
                };
            case 1 -> // UP, default SOUTH
                switch (side) {
                    case WEST -> 90.0F;
                    case NORTH -> 180.0F;
                    case EAST -> 270.0F;
                    default -> 0.0F;
                };
            case 2 -> // NORTH, default UP
                switch (side) {
                    case WEST -> 90.0F;
                    case DOWN -> 180.0F;
                    case EAST -> 270.0F;
                    default -> 0.0F;
                };
            case 3 -> // SOUTH, default UP
                switch (side) {
                    case EAST -> 90.0F;
                    case DOWN -> 180.0F;
                    case WEST -> 270.0F;
                    default -> 0.0F;
                };
            case 4 -> // WEST, default UP
                switch (side) {
                    case SOUTH -> 90.0F;
                    case DOWN -> 180.0F;
                    case NORTH -> 270.0F;
                    default -> 0.0F;
                };
            case 5 -> // EAST, default UP
                switch (side) {
                    case NORTH -> 90.0F;
                    case DOWN -> 180.0F;
                    case SOUTH -> 270.0F;
                    default -> 0.0F;
                };
            default -> 0.0F;
        };
    }

    /**
     * Rotates the valve handle around the tube axis so it faces the given side (if perpendicular).
     */
    public boolean setHandleSideFromHit(int side) {
        return this.setHandleSideFromHit(ForgeDirection.getOrientation(side));
    }

    public boolean setHandleSideFromHit(ForgeDirection side) {
        if (!this.isValidHandleSide(side)) {
            return false;
        }
        this.setSubRotationFacingValve(side);
        return true;
    }

    private boolean isValidFacing() {
        return this.facing != null && this.facing != ForgeDirection.UNKNOWN;
    }

    private int getConfiguredPressure() {
        if (this.isValveClosed || this.currentPressure <= 0) {
            return 0;
        }
        return Math.min(this.currentPressure, this.maxPressure);
    }

    @Override
    public boolean isConnectable(ForgeDirection face) {
        return this.isValidFacing() && (face == this.facing || face == this.facing.getOpposite());
    }

    @Override
    public boolean canInputFrom(ForgeDirection face) {
        return !this.isValveClosed && this.isValidFacing() && face == this.facing.getOpposite();
    }

    @Override
    public boolean canOutputTo(ForgeDirection face) {
        return !this.isValveClosed && this.isValidFacing() && face == this.facing;
    }

    @Override
    public void setSuction(Aspect asp, int suction) {}

    @Override
    public Aspect getSuctionType(ForgeDirection face) {
        if (this.isValveClosed || !this.isValidFacing()) {
            return null;
        }
        if (face == this.facing.getOpposite() && this.essentiaAmount < this.maxAmount) {
            return this.essentiaType;
        }
        return null;
    }

    @Override
    public int getSuctionAmount(ForgeDirection face) {
        if (this.isValveClosed || !this.isValidFacing()) {
            return this.getMinimumSuction();
        }
        int pressure = this.getConfiguredPressure();
        if (pressure <= 0) {
            return this.getMinimumSuction();
        }

        if (face == this.facing.getOpposite()) {
            return this.essentiaAmount >= this.maxAmount ? 0 : pressure;
        }
        return this.getMinimumSuction();
    }

    @Override
    public int takeEssentia(Aspect asp, int amount, ForgeDirection face) {
        if (this.isValveClosed || !this.canOutputTo(face)
            || amount <= 0
            || this.essentiaAmount <= 0
            || this.essentiaType == null) {
            return 0;
        }
        if (asp != this.essentiaType) {
            return 0;
        }
        int taken = Math.min(amount, this.essentiaAmount);
        this.essentiaAmount -= taken;
        if (this.essentiaAmount <= 0) {
            this.essentiaAmount = 0;
            this.essentiaType = null; // allow a different aspect to be pulled next
        }
        this.markDirtyAndSync();
        return taken;
    }

    @Override
    public int addEssentia(Aspect asp, int amount, ForgeDirection face) {
        if (this.isValveClosed || !this.canInputFrom(face) || asp == null || amount <= 0) {
            return 0;
        }
        if (this.essentiaAmount >= this.maxAmount) {
            return 0;
        }
        if (this.essentiaType != null && this.essentiaType != asp) {
            return 0;
        }
        int canAccept = Math.min(amount, this.maxAmount - this.essentiaAmount);
        if (canAccept <= 0) {
            return 0;
        }
        this.essentiaType = asp;
        this.essentiaAmount += canAccept;
        this.markDirtyAndSync();
        return canAccept;
    }

    @Override
    public Aspect getEssentiaType(ForgeDirection face) {
        if (!this.isValidFacing()) {
            return null;
        } else if (face == this.facing || face == this.facing.getOpposite() || face == ForgeDirection.UNKNOWN) {
            return this.essentiaType;
        }
        return null;
    }

    @Override
    public int getEssentiaAmount(ForgeDirection face) {
        if (!this.isValidFacing()) {
            return 0;
        }
        if (face == this.facing || face == this.facing.getOpposite() || face == ForgeDirection.UNKNOWN) {
            return this.essentiaAmount;
        }
        return 0;
    }

    @Override
    public int getMinimumSuction() {
        return 0;
    }

    @Override
    public boolean renderExtendedTube() {
        return true;
    }

    @Override
    public void updateEntity() {
        super.updateEntity();
        if (this.worldObj == null) {
            return;
        }

        if (this.worldObj.isRemote) {
            float targetRot = this.isValveClosed ? 270.0F : 0.0F;
            float targetPosition = this.isValveClosed ? -0.0625F * 2 : 0.0F; // 1 model-pixel down when closed

            if (this.valveRotation < targetRot) {
                this.valveRotation = Math.min(targetRot, this.valveRotation + 20.0F);
            } else if (this.valveRotation > targetRot) {
                this.valveRotation = Math.max(targetRot, this.valveRotation - 20.0F);
            }

            if (this.valvePosition < targetPosition) {
                this.valvePosition = Math.min(targetPosition, this.valvePosition + 0.01F);
            } else if (this.valvePosition > targetPosition) {
                this.valvePosition = Math.max(targetPosition, this.valvePosition - 0.01F);
            }

            return;
        }

        // Defensive cleanup: if empty, don't keep an old aspect locked.
        if (this.essentiaAmount <= 0 && this.essentiaType != null) {
            this.essentiaAmount = 0;
            this.essentiaType = null;
            this.markDirtyAndSync();
        }

        this.tickCounter++;

        if (this.tickCounter % 5 == 0) {
            int pressure = this.getConfiguredPressure();
            if (pressure <= 0 || !this.isValidFacing() || this.essentiaAmount >= this.maxAmount) {
                return;
            }

            this.drawEssentiaFromInput(pressure);
        }
    }

    private void drawEssentiaFromInput(int pressure) {
        ForgeDirection inputDir = this.facing.getOpposite();
        TileEntity te = ThaumcraftApiHelper
            .getConnectableTile(this.worldObj, this.xCoord, this.yCoord, this.zCoord, inputDir);
        if (!(te instanceof IEssentiaTransport transport)) {
            return;
        }

        ForgeDirection opposite = inputDir.getOpposite();
        if (!transport.canOutputTo(opposite)) {
            return;
        }
        if (pressure < transport.getMinimumSuction()) {
            return;
        }
        if (transport.getSuctionAmount(opposite) >= pressure) {
            return;
        }

        Aspect targetAspect = this.essentiaType;
        if (targetAspect == null) {
            targetAspect = transport.getEssentiaType(opposite);
            if (targetAspect == null) {
                targetAspect = transport.getEssentiaType(ForgeDirection.UNKNOWN);
            }
        }
        if (targetAspect == null) {
            return;
        }
        if (transport.getEssentiaAmount(opposite) <= 0) {
            return;
        }

        int taken = transport.takeEssentia(targetAspect, 1, opposite);
        if (taken > 0) {
            if (this.essentiaType == null) {
                this.essentiaType = targetAspect;
            }
            this.essentiaAmount = Math.min(this.maxAmount, this.essentiaAmount + taken);
            this.markDirtyAndSync();
        }
    }

    public void markDirtyAndSync() {
        this.markDirty();
        if (this.worldObj != null) {
            this.worldObj.markBlockForUpdate(this.xCoord, this.yCoord, this.zCoord);
            this.worldObj.notifyBlocksOfNeighborChange(this.xCoord, this.yCoord, this.zCoord, this.getBlockType());
        }
    }

    @Override
    public int onWandRightClick(World world, ItemStack wandStack, EntityPlayer player, int x, int y, int z, int side,
        int mt) {
        this.setFacing(
            player.isSneaking() ? ForgeDirection.getOrientation(side)
                : ForgeDirection.getOrientation(side)
                    .getOpposite());
        player.swingItem();
        world.playSoundEffect(
            (double) x + 0.5D,
            (double) y + 0.5D,
            (double) z + 0.5D,
            "thaumcraft:tool",
            0.5F,
            0.9F + world.rand.nextFloat() * 0.2F);
        this.markDirtyAndSync();

        return 0;
    }

    /**
     * Wand left-click (attack): rotate the handle around the tube axis to the clicked side.
     */
    public boolean onWandLeftClick(EntityPlayer player, ItemStack wandStack, int side) {
        if (this.worldObj == null || this.worldObj.isRemote) {
            return false;
        }
        if (this.setHandleSideFromHit(side)) {
            this.worldObj.playSoundEffect(
                (double) this.xCoord + 0.5D,
                (double) this.yCoord + 0.5D,
                (double) this.zCoord + 0.5D,
                "thaumcraft:tool",
                0.3F,
                1.2F + this.worldObj.rand.nextFloat() * 0.2F);
            this.markDirtyAndSync();
            return true;
        }
        return false;
    }

    @Override
    public ItemStack onWandRightClick(World world, ItemStack wandStack, EntityPlayer player) {
        return null;
    }

    @Override
    public void onUsingWandTick(ItemStack wandStack, EntityPlayer player, int count) {

    }

    @Override
    public void onWandStoppedUsing(ItemStack wandStack, World world, EntityPlayer player, int count) {

    }
}
