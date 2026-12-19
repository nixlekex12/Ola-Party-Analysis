package com.applovin.impl;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class h5 extends IOException {
    public final int a;

    public h5(int r1) {
        this.a = r1;
    }

    public h5(String r1, int r2) {
        super(r1);
        this.a = r2;
    }

    public h5(String r1, Throwable r2, int r3) {
        super(r1, r2);
        this.a = r3;
    }

    public h5(Throwable r1, int r2) {
        super(r1);
        this.a = r2;
    }

    public static boolean a(IOException r2) {
    L2:
        if (r2 == null) goto L10;
        if ((r2 instanceof h5) == false) goto L9;
        if (((h5) r2).a != 2008) goto L9;
        return true;
    L9:
        Throwable r3 = r3.getCause();
        goto L2
    L10:
        return false;
    }
}
