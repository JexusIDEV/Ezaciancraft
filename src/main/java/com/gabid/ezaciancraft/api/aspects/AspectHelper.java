package com.gabid.ezaciancraft.api.aspects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import com.gabid.ezaciancraft.CoreMod;
import com.github.bsideup.jabel.Desugar;

import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;

/// @apiNote Helper class for general method which involves aspects of thaumcraft like logic, getting their color,
/// etc...
public class AspectHelper {

    public static Aspect getCompound(final Aspect aspect1, final Aspect aspect2) {
        final ArrayList<Aspect> compounds = Aspect.getCompoundAspects();
        for (final Aspect aspect3 : compounds) {
            if ((aspect3.getComponents()[0] == aspect1 || aspect3.getComponents()[0] == aspect2)
                && (aspect3.getComponents()[1] == aspect1 || aspect3.getComponents()[1] == aspect2)) {
                return aspect3;
            }
        }
        return null;
    }

    public static boolean compoundExists(final Aspect aspect1, final Aspect aspect2) {
        final ArrayList<Aspect> compounds = Aspect.getCompoundAspects();
        for (final Aspect aspect3 : compounds) {
            if ((aspect3.getComponents()[0] == aspect1 || aspect3.getComponents()[0] == aspect2)
                && (aspect3.getComponents()[1] == aspect1 || aspect3.getComponents()[1] == aspect2)) {
                return true;
            }
        }
        return false;
    }

    public static float getRed(final Aspect a) {
        return ((a.getColor() >> 16) & 0xFF) / 255.0f;
    }

    public static float getGreen(final Aspect a) {
        return ((a.getColor() >> 8) & 0xFF) / 255.0f;
    }

    public static float getBlue(final Aspect a) {
        return (a.getColor() & 0xFF) / 255.0f;
    }

    /// Adds the given aspects to an item that already has object aspects, keeping every aspect that was already
    /// registered. If an aspect is already present its amount is summed (existing + new).
    ///
    /// This exists because [ThaumcraftApi#registerObjectTag] replaces the whole aspect list and
    /// [ThaumcraftApi#registerComplexObjectTag] is broken in TC 4.2.3.5 for items that already have aspects
    /// (it reads the amount from the old list instead of the one you pass, so the requested amount is lost).
    ///
    /// Must be called after Thaumcraft's own `ConfigAspects.init()` (i.e. from postInit). EzacianCraft already
    /// declares `required-after:Thaumcraft`, so its postInit runs after Thaumcraft's.
    ///
    /// Note: Thaumcraft caps object aspect amounts at 64 when it reads them back
    /// (`ThaumcraftCraftingManager#getObjectTags`), so amounts are clamped to [1, 64] here.
    public static void addAspectsToObject(Item item, int meta, AspectList aspects) {
        mergeObjectAspects(item, meta, aspects, true);
    }

    /// Same as [#addAspectsToObject(Item, int, AspectList)] but the amounts you pass are set exactly, overriding
    /// the amount that already existed for those aspects instead of summing it.
    public static void setAspectsOnObject(Item item, int meta, AspectList aspects) {
        mergeObjectAspects(item, meta, aspects, false);
    }

    public static void addAspectsToObject(ItemStack stack, AspectList aspects) {
        if (stack == null) return;
        addAspectsToObject(stack.getItem(), stack.getItemDamage(), aspects);
    }

    public static void setAspectsOnObject(ItemStack stack, AspectList aspects) {
        if (stack == null) return;
        setAspectsOnObject(stack.getItem(), stack.getItemDamage(), aspects);
    }

    private static void mergeObjectAspects(Item item, int meta, AspectList aspects, boolean additive) {
        if (item == null || aspects == null || aspects.size() == 0) return;

        ResolvedTag resolved = resolveObjectTag(item, meta);
        AspectList merged;
        int registerMeta;

        if (resolved != null) {
            // Copy before mutating: the same AspectList instance may be shared by several keys (ore dict,
            // wildcard metas, grouped metas...).
            merged = resolved.aspects.copy();
            registerMeta = resolved.meta;
        } else {
            // No tag yet: let Thaumcraft generate the recipe based aspects first so we do not lose them.
            AspectList generated = ThaumcraftApiHelper.generateTags(item, meta);
            merged = generated != null ? generated.copy() : new AspectList();
            registerMeta = meta;
            if (merged.size() == 0) {
                CoreMod.LOG.warn(
                    "No object aspects found for {}:{} while adding {}. Was this called before Thaumcraft finished "
                        + "registering its own object tags?",
                    item.getUnlocalizedName(),
                    meta,
                    aspects.size());
            }
        }

        for (Aspect aspect : aspects.getAspects()) {
            if (aspect == null) continue;

            int amount = aspects.getAmount(aspect);
            if (amount <= 0) continue;
            if (amount > MAX_OBJECT_ASPECT_AMOUNT) {
                amount = MAX_OBJECT_ASPECT_AMOUNT;
                CoreMod.LOG.warn(
                    "Clamping {} amount for {}:{} to {} (Thaumcraft caps object aspects at this value).",
                    aspect.getTag(),
                    item.getUnlocalizedName(),
                    registerMeta,
                    MAX_OBJECT_ASPECT_AMOUNT);
            }

            if (additive) {
                int total = Math.min(MAX_OBJECT_ASPECT_AMOUNT, merged.getAmount(aspect) + amount);
                merged.remove(aspect);
                merged.add(aspect, total);
            } else {
                merged.remove(aspect);
                merged.add(aspect, amount);
            }
        }

        ThaumcraftApi.registerObjectTag(new ItemStack(item, 1, registerMeta), merged);
    }

    private static final int MAX_OBJECT_ASPECT_AMOUNT = 64;

    /// Resolves the key Thaumcraft would actually use for this item/meta, mirroring the lookup in
    /// `ThaumcraftCraftingManager.getObjectTags` plus the grouped meta normalisation done by `ScanManager`.
    private static ResolvedTag resolveObjectTag(Item item, int meta) {
        AspectList tag = ThaumcraftApi.objectTags.get(objectTagKey(item, meta));
        if (tag != null) return new ResolvedTag(meta, tag);

        int[] group = ThaumcraftApi.groupedObjectTags.get(objectTagKey(item, meta));
        if (group != null) {
            tag = ThaumcraftApi.objectTags.get(objectTagKey(item, group[0]));
            if (tag != null) return new ResolvedTag(group[0], tag);
        }

        tag = ThaumcraftApi.objectTags.get(objectTagKey(item, 32767));
        if (tag != null) return new ResolvedTag(32767, tag);

        if (meta == 32767) {
            for (int i = 0; i < 16; i++) {
                tag = ThaumcraftApi.objectTags.get(objectTagKey(item, i));
                if (tag != null) return new ResolvedTag(i, tag);
            }
        }

        return null;
    }

    private static List<Object> objectTagKey(Item item, int meta) {
        return Arrays.<Object>asList(item, meta);
    }

    @Desugar
    private record ResolvedTag(int meta, AspectList aspects) {}
}
