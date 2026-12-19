package com.applovin.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public abstract class gi implements m2 {
    public static final m2.a a = null;

    static {
        a = new tx();
    }

    gi() {
    }

    private static gi a(Bundle r3) {
        int r0 = r3.getInt(a(0), -1);
        if (r0 != 0) goto L5;
        m2.a r1 = ja.d;
    L12:
        return (gi) r1.a(r3);
    L5:
        if (r0 != 1) goto L7;
        r1 = dh.c;
        goto L12
    L7:
        if (r0 != 2) goto L9;
        r1 = zk.d;
        goto L12
    L9:
        if (r0 != 3) goto L14;
        r1 = Cdo.d;
        goto L12
    L14:
        throw new IllegalArgumentException("Encountered unknown rating type: " + r0);
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ gi c(Bundle r0) {
        return a(r0);
    }
}
