package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c9 implements v9.b {
    public final /* synthetic */ a9 a;
    public final /* synthetic */ t9 b;

    public c9(a9 r1, t9 r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.inmobi.media.v9.b
    public void a(byte r6) {
        i8 r0 = this.a.b;
        if (r0.s == false) goto L5;
        return;
    L5:
        if ((r0 instanceof s9) == true) goto L7;
        return;
    L7:
        if (r6 != 4) goto L36;
        return;
    L36:
        if (r6 != 0) goto L18;
        ye r1 = ((s9) r0).o;     // Catch: Exception -> L15
        if (r1 == null) goto L35;
        r1.a((byte) 5);     // Catch: Exception -> L15
    L35:
        return;
    L18:
        if (r6 != 1) goto L21;
        ((s9) r0).g(this.b);     // Catch: Exception -> L15
        goto L35
    L21:
        if (r6 != 2) goto L24;
        ((s9) r0).f(this.b);     // Catch: Exception -> L15
        goto L35
    L24:
        if (r6 != 3) goto L26;
        ((s9) r0).h(this.b);     // Catch: Exception -> L15
        goto L35
    L26:
        if (r6 != 5) goto L41;
        ((s9) r0).d(this.b);     // Catch: Exception -> L15
        goto L35
    L41:
        return;
    L15:
        e = move-exception;
        a9 r2 = this.a;
        l5 r3 = r2.f;
        if (r3 == null) goto L33;
        String r4 = r2.g;
        Intrinsics.checkNotNullExpressionValue(r4, "TAG");
        r3.b(r4, "SDK encountered unexpected error in handling (" + r6 + ") event; " + e.getMessage());
    L33:
        w5.a.a(new g2(e));
    }
}
