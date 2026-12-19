package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public abstract class nc {
    public static int a(long r2) {
        return (int) (r2 ^ (r2 >>> 32));
    }

    public static int a(long r1, long r3) {
        if (r1 >= r3) goto L5;
        return -1;
    L5:
        if (r1 <= r3) goto L7;
        return 1;
    L7:
        return 0;
    }

    public static long a(long... r6) {
        int r2 = 1;
        if (r6.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0);
        long r1 = r6[0];
    L8:
        if (r2 >= r6.length) goto L13;
        long r3 = r6[r2];
        if (r3 <= r1) goto L12;
        r1 = r3;
    L12:
        r2 = r2 + 1;
        goto L8
    L13:
        return r1;
    L5:
        r0 = false;
        goto L6
    }
}
