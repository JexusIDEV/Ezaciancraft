package com.gabid.ezaciancraft.api.lib.math;

public class EzacianMathHelper {

    public static boolean isPowOfTwo(int value) {
        return value > 0 && (value & (value - 1)) == 0;
    }
}
