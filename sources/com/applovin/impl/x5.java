package com.applovin.impl;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x5 implements a7 {
    private final Object a;
    private od.e b;
    private z6 c;
    private ma.b d;
    private String e;

    public x5() {
        this.a = new Object();
    }

    private z6 a(od.e r5) {
        ma.b r0 = this.d;
        if (r0 != null) goto L6;
        r0 = new b6.b().a(this.e);
    L6:
        Uri r2 = r5.b;
        if (r2 != null) goto L9;
        String r3 = null;
    L10:
        na r1 = new na(r3, r5.f, r0);
        qp r4 = r5.c.e().iterator();
    L12:
        if (r4.hasNext() == false) goto L14;
        Map.Entry r6 = (Map.Entry) r4.next();
        r1.a((String) r6.getKey(), (String) r6.getValue());
        goto L12
    L14:
        w5 r7 = new w5.b().a(r5.a, k9.d).a(r5.d).b(r5.e).a(pb.a(r5.g)).a(r1);
        r7.a(0, r5.b());
        return r7;
    L9:
        r3 = r2.toString();
        goto L10
    }

    @Override // com.applovin.impl.a7
    public z6 a(od r3) {
        a1.a(r3.b);
        od.e r4 = r3.b.c;
        if (r4 == null) goto L19;
        if (yp.a < 18) goto L19;
        Object r0 = this.a;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L10:
        if (yp.a(r4, this.b) == true) goto L12;
        this.b = r4;     // Catch: Throwable -> L15
        this.c = a(r4);     // Catch: Throwable -> L15
    L12:
        z6 r5 = (z6) a1.a(this.c);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r5;
    L19:
        return z6.a;
    }
}
