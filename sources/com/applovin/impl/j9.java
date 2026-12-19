package com.applovin.impl;

import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class j9 implements x4 {
    public static final boolean d = false;
    public final UUID a;
    public final byte[] b;
    public final boolean c;

    static {
        if ("Amazon".equals(yp.c) == false) goto L9;
        String r0 = yp.d;
        if ("AFTM".equals(r0) == false) goto L7;
    L8:
        boolean r1 = true;
    L10:
        d = r1;
        return;
    L7:
        if ("AFTB".equals(r0) == true) goto L8;
    L9:
        r1 = false;
        goto L10
    }

    public j9(UUID r1, byte[] r2, boolean r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }
}
