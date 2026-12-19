package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class pi {
    public static int a(int r3, int r4) {
        int r0 = 1;
    L4:
        if (r0 > 2) goto L9;
        int r1 = (r3 + r0) % 3;
        if (b(r1, r4) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r1;
    L9:
        return r3;
    }

    public static boolean b(int r3, int r4) {
        if (r3 != 0) goto L5;
        return true;
    L5:
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L10;
        return false;
    L10:
        if ((r4 & 2) != 0) goto L19;
        return false;
    L19:
        return true;
    L15:
        if ((r4 & 1) != 0) goto L21;
        return false;
    L21:
        return true;
    }
}
