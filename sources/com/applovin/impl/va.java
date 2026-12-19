package com.applovin.impl;

import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
public final class va {
    private final yg a;

    public va() {
        this.a = new yg(10);
    }

    public we a(j8 r8, ta.a r9) {
        we r1 = null;
        int r2 = 0;
    L15:
        r8.c(this.a.c(), 0, 10);     // Catch: EOFException -> L14
        this.a.f(0);
        if (this.a.z() != 4801587) goto L12;
        this.a.g(3);
        int r3 = this.a.v();
        int r5 = r3 + 10;
        if (r1 != null) goto L10;
        byte[] r4 = new byte[r5];
        System.arraycopy(this.a.c(), 0, r4, 0, 10);
        r8.c(r4, 10, r3);
        r1 = new ta(r9).a(r4, r5);
    L11:
        r2 = r2 + r5;
        goto L15
    L10:
        r8.c(r3);
    L12:
        r8.b();
        r8.c(r2);
        return r1;
    }
}
