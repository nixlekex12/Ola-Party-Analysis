package com.bytedance.sdk.component.utils;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class Mxy {
    private static final byte[] Jd = null;
    private static final byte[] NB = null;
    private static final byte[] icD = null;
    private static final byte[] pvs = null;
    private static final byte[] sUS = null;
    private static final byte[] vG = null;
    private static final int yiw = 0;

    static {
        byte[] r1 = {-1, -40, -1};
        pvs = r1;
        byte[] r2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        icD = r2;
        byte[] r4 = {0, 0, 1, 0};
        vG = r4;
        byte[] r5 = pvs("BM");
        Jd = r5;
        NB = pvs("GIF87a");
        sUS = pvs("GIF89a");
        yiw = ((Integer) Collections.max(Arrays.asList(new Integer[]{Integer.valueOf(r1.length), Integer.valueOf(r2.length), Integer.valueOf(r4.length), Integer.valueOf(r5.length), 6}))).intValue();
    }

    private static boolean Jd(byte[] r2) {
        if (r2.length < 6) goto L7;
        if (pvs(r2, NB) == false) goto L7;
        return true;
    L7:
        if (pvs(r2, sUS) == true) goto L12;
        return false;
    L12:
        return true;
    }

    private static boolean NB(byte[] r3) {
        int r0 = r3.length;
        byte[] r1 = Jd;
        if (r0 >= r1.length) goto L5;
        return false;
    L5:
        if (pvs(r3, r1) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean icD(byte[] r3) {
        int r0 = r3.length;
        byte[] r1 = pvs;
        if (r0 >= r1.length) goto L5;
        return false;
    L5:
        if (pvs(r3, r1) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static int pvs() {
        return yiw;
    }

    public static final String pvs(byte[] r1) {
        if (icD(r1) == false) goto L7;
        return "jpeg";
    L7:
        if (vG(r1) == false) goto L11;
        return "png";
    L11:
        if (Jd(r1) == false) goto L15;
        return "gif";
    L15:
        if (NB(r1) == false) goto L19;
        return "bmp";
    L19:
        if (sUS(r1) == false) goto L22;
        return "ico";
    L22:
        return "other";
    }

    private static boolean pvs(byte[] r1, byte[] r2) {
        return pvs(r1, r2, 0);
    }

    private static boolean pvs(byte[] r4, byte[] r5, int r6) {
        if ((r5.length + r6) <= r4.length) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= r5.length) goto L12;
        if (r4[r6 + r0] != r5[r0]) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    private static byte[] pvs(String r2) {
        return r2.getBytes("ASCII");
    L4:
        e = move-exception;
        throw new RuntimeException("ASCII not found!", e);
    }

    private static boolean sUS(byte[] r3) {
        int r0 = r3.length;
        byte[] r1 = vG;
        if (r0 >= r1.length) goto L5;
        return false;
    L5:
        if (pvs(r3, r1) == false) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean vG(byte[] r3) {
        int r0 = r3.length;
        byte[] r1 = icD;
        if (r0 >= r1.length) goto L5;
        return false;
    L5:
        if (pvs(r3, r1) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
