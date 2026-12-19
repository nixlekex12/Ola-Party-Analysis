package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1ySDK {
    public static void AFInAppEventParameterName(int r4, int r5, boolean r6, int r7, int[] r8, int[][] r9, int[] r10) {
        if (r6 == true) goto L4;
        values(r8);
    L4:
        int r1 = 0;
    L5:
        if (r1 >= r7) goto L7;
        int r11 = r4 ^ r8[r1];
        int r12 = r5 ^ AFKeystoreWrapper(r11, r9);
        r1 = r1 + 1;
        r5 = r11;
        r4 = r12;
        goto L5
    L7:
        int r13 = r4 ^ r8[r8.length - 2];
        int r14 = r5 ^ r8[r8.length - 1];
        if (r6 == true) goto L10;
        values(r8);
    L10:
        r10[0] = r14;
        r10[1] = r13;
    }

    private static int AFKeystoreWrapper(int r4, int[][] r5) {
        int r0 = r4 >>> 24;
        int r1 = (r4 >>> 16) & 255;
        int r2 = (r4 >>> 8) & 255;
        int r3 = (r5[0][r0] + r5[1][r1]) ^ r5[2][r2];
        int[] r6 = r5[3];
        return r3 + r6[r4 & 255];
    }

    private static void values(int[] r3) {
        int r0 = 0;
    L4:
        if (r0 >= (r3.length / 2)) goto L6;
        int r1 = r3[r0];
        r3[r0] = r3[(r3.length - r0) - 1];
        r3[(r3.length - r0) - 1] = r1;
        r0 = r0 + 1;
        goto L4
    }
}
