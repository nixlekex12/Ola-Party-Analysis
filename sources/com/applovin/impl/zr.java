package com.applovin.impl;

import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zr extends bk {
    private final yg o;
    private final vr p;

    public zr() {
        super("WebvttDecoder");
        this.o = new yg();
        this.p = new vr();
    }

    private static int a(yg r5) {
        int r2 = -1;
        int r3 = 0;
    L3:
        if (r2 != (-1)) goto L14;
        r3 = r5.d();
        String r4 = r5.l();
        if (r4 == null) goto L6;
        if ("STYLE".equals(r4) == true) goto L9;
        if (r4.startsWith("NOTE") == true) goto L12;
        r2 = 3;
        goto L3
    L12:
        r2 = 1;
        goto L3
    L9:
        r2 = 2;
        goto L3
    L6:
        r2 = 0;
        goto L3
    L14:
        r5.f(r3);
        return r2;
    }

    private static void b(yg r1) {
    L3:
        if (TextUtils.isEmpty(r1.l()) == false) goto L3;
    }

    @Override // com.applovin.impl.bk
    protected kl a(byte[] r2, int r3, boolean r4) {
        this.o.a(r2, r3);
        ArrayList r5 = new ArrayList();
        as.b(this.o);     // Catch: ah -> L27
    L5:
        if (TextUtils.isEmpty(this.o.l()) == false) goto L5;
        ArrayList r6 = new ArrayList();
    L8:
        int r7 = a(this.o);
        if (r7 == 0) goto L26;
        if (r7 == 1) goto L12;
        if (r7 == 2) goto L16;
        if (r7 != 3) goto L8;
        xr r8 = yr.a(this.o, r5);
        if (r8 == null) goto L8;
        r6.add(r8);
        goto L8
    L16:
        if (r6.isEmpty() == false) goto L19;
        this.o.l();
        r5.addAll(this.p.c(this.o));
        goto L8
    L19:
        throw new ml("A style block was found after the first cue.");
    L12:
        b(this.o);
        goto L8
    L26:
        return new bs(r6);
    L27:
        e = move-exception;
        throw new ml(e);
    }
}
