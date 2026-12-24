package com.gabid.ezaciancraft.mixin;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

import thaumcraft.client.lib.ClientTickEventsFML;
import thaumcraft.common.config.Config;
import thaumcraft.common.items.wands.ItemWandCasting;

/// @apiNote Thaumcraft's wand vis dial is anchored in a screen corner and spreads one vis tube per aspect at a
/// fixed 24 degree step. Extra primal aspects such as EzacianCraft's primordium add another tube that sweeps past
/// the screen edge. Shift the whole dial inward when more than the 6 vanilla primals are present, keeping the
/// original layout untouched for vanilla wands.
@Mixin(value = ClientTickEventsFML.class, remap = false)
public class MixinCorrectWandStatusRender {

    @Unique
    private static final int VANILLA_PRIMAL_ASPECTS = 6;
    @Unique
    private static final float INWARD_SHIFT_PER_EXTRA_ASPECT = 16.0F;

    @ModifyArgs(
        method = "renderCastingWandHud",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glTranslatef(FFF)V", ordinal = 0))
    private void shiftWandVisDial(Args args, Float partialTicks, EntityPlayer player, long time, ItemStack wandstack) {
        ItemWandCasting wand = (ItemWandCasting) wandstack.getItem();
        assert wand != null;
        int aspectCount = wand.getAllVis(wandstack)
            .getAspects().length;
        int extraAspects = aspectCount - VANILLA_PRIMAL_ASPECTS;
        if (extraAspects <= 0) {
            return;
        }

        float shift = extraAspects * INWARD_SHIFT_PER_EXTRA_ASPECT;
        args.set(0, args.<Float>get(0) + shift);
        if (Config.dialBottom) {
            args.set(1, args.<Float>get(1) - shift);
        }
    }
}
