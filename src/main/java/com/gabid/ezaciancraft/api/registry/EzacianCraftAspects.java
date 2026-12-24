package com.gabid.ezaciancraft.api.registry;

import java.util.function.Function;

import com.gabid.ezaciancraft.api.aspects.ChangeableColoredAspect;
import com.gabid.ezaciancraft.api.aspects.EzacianAspect;
import com.gabid.ezaciancraft.config.EzacianCraftConfiguration;

import thaumcraft.api.aspects.Aspect;

public class EzacianCraftAspects {

    // base general aspects (some aspects are part of other mods...)
    public static Aspect TEMPUS;
    public static Aspect SPAZIO;
    public static Aspect REPLICATIO;

    // and interesting way for alchemy
    public static Aspect MAGICUS;

    public static Aspect AERUM;
    public static Aspect IGNUS;
    public static Aspect AQUEUS;
    public static Aspect TERRUM;
    public static Aspect ORDOS;
    public static Aspect PERDOTOS;

    // the true compound needs a complex machine to produce it
    public static Aspect PRIMORDIUM;

    public static void initAspects() {
        TEMPUS = registerAspect(
            "tempus",
            TEMPUS,
            EzacianCraftConfiguration.allowAspectTempus,
            12566463,
            new Aspect[] { Aspect.MOTION, Aspect.VOID });
        SPAZIO = registerAspect(
            "spazio",
            SPAZIO,
            EzacianCraftConfiguration.allowAspectSpazio,
            7566195,
            new Aspect[] { Aspect.VOID, Aspect.ORDER });
        REPLICATIO = registerAspect(
            "replicatio",
            REPLICATIO,
            EzacianCraftConfiguration.allowAspectReplicatio,
            13421772,
            new Aspect[] { Aspect.EXCHANGE, Aspect.MAGIC });
        MAGICUS = registerAspect(
            "magicus",
            MAGICUS,
            EzacianCraftConfiguration.allowAspectMagicus,
            7995536,
            new Aspect[] { Aspect.MAGIC, Aspect.TAINT });

        AERUM = registerAspect(
            "aerum",
            AERUM,
            EzacianCraftConfiguration.allowAspectAerum,
            16777120,
            new Aspect[] { MAGICUS, Aspect.AIR });
        IGNUS = registerAspect(
            "ignus",
            IGNUS,
            EzacianCraftConfiguration.allowAspectIgnus,
            16742430,
            new Aspect[] { MAGICUS, Aspect.FIRE });
        AQUEUS = registerAspect(
            "aqueus",
            AQUEUS,
            EzacianCraftConfiguration.allowAspectAqueus,
            11200255,
            new Aspect[] { MAGICUS, Aspect.WATER });
        TERRUM = registerAspect(
            "terrum",
            TERRUM,
            EzacianCraftConfiguration.allowAspectTerrum,
            7848006,
            new Aspect[] { MAGICUS, Aspect.EARTH });
        ORDOS = registerAspect(
            "ordos",
            ORDOS,
            EzacianCraftConfiguration.allowAspectOrdos,
            15527148,
            new Aspect[] { MAGICUS, Aspect.ORDER });
        PERDOTOS = registerAspect(
            "perdotos",
            PERDOTOS,
            EzacianCraftConfiguration.allowAspectPerdotos,
            5328976,
            new Aspect[] { MAGICUS, Aspect.ENTROPY });

        PRIMORDIUM = registerSpecialAspect(
            "primordium",
            PRIMORDIUM,
            EzacianCraftConfiguration.allowAspectPrimordium,
            0x000000,
            null,
            ChangeableColoredAspect.SOFT_RAINBOW);
    }

    // allowing the user disable the aspect via configuration or in case of another registered already, use that aspect
    // instead as fallback
    public static Aspect registerAspect(String aspectName, Aspect container, boolean configRegister, int decimalColor,
        Aspect[] aspects) {
        return registerAspect(aspectName, container, configRegister, decimalColor, aspects, 1);
    }

    public static Aspect registerAspect(String aspectName, Aspect container, boolean configRegister, int decimalColor,
        Aspect[] aspects, int blend) {
        if (configRegister) {
            if (Aspect.getAspect(aspectName) != null) {
                container = Aspect.getAspect(aspectName);
            } else {
                container = new EzacianAspect(aspectName, decimalColor, aspects, blend);
            }
        }
        return container;
    }

    /// @apiNote registers aspects with custom color effects like primordium
    public static Aspect registerSpecialAspect(String aspectName, Aspect container, boolean configRegister,
        int baseColor, Aspect[] aspects, Function<EzacianAspect, Integer> colorEffect) {
        return registerSpecialAspect(aspectName, container, configRegister, baseColor, aspects, 1, colorEffect);
    }

    public static Aspect registerSpecialAspect(String aspectName, Aspect container, boolean configRegister,
        int baseColor, Aspect[] aspects, int blend, Function<EzacianAspect, Integer> colorEffect) {
        if (configRegister) {
            if (Aspect.getAspect(aspectName) != null) {
                container = Aspect.getAspect(aspectName);
            } else {
                container = new ChangeableColoredAspect(aspectName, baseColor, aspects, blend, colorEffect);
            }
        }
        return container;
    }
}
