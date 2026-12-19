package com.applovin.impl;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ah extends IOException {
    public final boolean a;
    public final int b;

    protected ah(String r1, Throwable r2, boolean r3, int r4) {
        super(r1, r2);
        this.a = r3;
        this.b = r4;
    }

    public static ah a(String r4) {
        return new ah(r4, null, false, 1);
    }

    public static ah a(String r2, Throwable r3) {
        return new ah(r2, r3, true, 1);
    }

    public static ah b(String r3, Throwable r4) {
        return new ah(r3, r4, true, 0);
    }
}
