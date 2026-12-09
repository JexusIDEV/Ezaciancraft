package com.gabid.ezaciancraft.api.common.items;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

import thaumcraft.common.items.armor.ItemVoidRobeArmor;

public class ItemCustomRobesArmor extends ItemVoidRobeArmor {

    protected final String modid;
    protected final int color;

    public ItemCustomRobesArmor(ArmorMaterial enumarmormaterial, int armorType, int render, String _modid, int _color) {
        super(enumarmormaterial, armorType, render);
        this.modid = _modid;
        this.color = _color;
    }

    @Override
    public int getColor(ItemStack par1ItemStack) {
        NBTTagCompound nbttagcompound = par1ItemStack.getTagCompound();
        if (nbttagcompound == null) {
            return this.color;
        } else {
            NBTTagCompound nbttagcompound1 = nbttagcompound.getCompoundTag("display");
            return nbttagcompound1 == null ? this.color
                : (nbttagcompound1.hasKey("color") ? nbttagcompound1.getInteger("color") : 6961280);
        }
    }
}
