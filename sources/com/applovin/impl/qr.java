package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class qr {
    public static int a(int r2, int r3) {
        if (r2 == 1) goto L14;
        if (r2 == 3) goto L10;
        if (r2 == 65534) goto L14;
        return 0;
    L10:
        if (r3 != 32) goto L15;
        return 4;
    L15:
        return 0;
    L14:
        return yp.d(r3);
    }
}
