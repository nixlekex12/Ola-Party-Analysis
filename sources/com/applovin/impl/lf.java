package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class lf extends bk {
    private final yg o;

    public lf() {
        super("Mp4WebvttDecoder");
        this.o = new yg();
    }

    private static z4 a(yg r7, int r8) {
        CharSequence r1 = null;
        z4.b r2 = null;
    L3:
        if (r8 <= 0) goto L14;
        if (r8 < 8) goto L13;
        int r4 = r7.j();
        int r5 = r7.j();
        int r6 = r4 - 8;
        String r3 = yp.a(r7.c(), r7.d(), r6);
        r7.g(r6);
        r8 = (r8 - 8) - r6;
        if (r5 == 1937011815) goto L8;
        if (r5 != 1885436268) goto L3;
        r1 = yr.a(null, r3.trim(), Collections.emptyList());
        goto L3
    L8:
        r2 = yr.c(r3);
        goto L3
    L13:
        throw new ml("Incomplete vtt cue box header found.");
    L14:
        if (r1 != null) goto L16;
        r1 = "";
    L16:
        if (r2 == null) goto L19;
        return r2.a(r1).a();
    L19:
        return yr.a(r1);
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r2, int r3, boolean r4) {
        this.o.a(r2, r3);
        ArrayList r5 = new ArrayList();
    L4:
        if (this.o.a() <= 0) goto L14;
        if (this.o.a() < 8) goto L12;
        int r6 = this.o.j();
        if (this.o.j() == 1987343459) goto L9;
        this.o.g(r6 - 8);
        goto L4
    L9:
        r5.add(a(this.o, r6 - 8));
        goto L4
    L12:
        throw new ml("Incomplete Mp4Webvtt Top Level box header found.");
    L14:
        return new mf(r5);
    }
}
