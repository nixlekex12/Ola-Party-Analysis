package com.applovin.impl;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class e4 {
    public static List a(com.applovin.impl.sdk.k r4) {
        if (r4.t().k() == true) goto L6;
        return null;
    L6:
        if (r4.t().e() != g4.a.c) goto L12;
        Boolean r0 = y3.c().b(com.applovin.impl.sdk.k.k());
        if (r0 == null) goto L12;
        if (r0.booleanValue() == false) goto L12;
        return null;
    L12:
        boolean r1 = r4.w0();
        Boolean r2 = (Boolean) r4.a(qj.o, Boolean.FALSE);
        if (r1 == false) goto L20;
        if (r2.booleanValue() == true) goto L17;
        return null;
    L17:
        return b(r4);
    L20:
        return b(r4);
    }

    private static List b(com.applovin.impl.sdk.k r1) {
        if (r1.t().i() == null) goto L7;
        return m4.b(r1);
    L7:
        return m4.a(r1);
    }

    public static List c(com.applovin.impl.sdk.k r1) {
        if (r1.t().k() == true) goto L7;
        return null;
    L7:
        return m4.c(r1);
    }
}
