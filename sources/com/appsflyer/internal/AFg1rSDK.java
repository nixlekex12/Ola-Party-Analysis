package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final class AFg1rSDK {
    static long[] values(int r8, int r9) {
        long[] r1 = new long[4];
        r1[0] = (((long) r9) & 4294967295L) | ((((long) r8) & 4294967295L) << 32);
        int r10 = 1;
    L3:
        if (r10 >= 4) goto L5;
        long r2 = r1[r10 - 1];
        r1[r10] = ((r2 ^ (r2 >> 30)) * 1812433253) + ((long) r10);
        r10 = r10 + 1;
        goto L3
    L5:
        return r1;
    }
}
