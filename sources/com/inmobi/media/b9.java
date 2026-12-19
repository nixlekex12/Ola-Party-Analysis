package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class b9 implements v9.c {
    public final /* synthetic */ a9 a;
    public final /* synthetic */ t9 b;

    public b9(a9 r1, t9 r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.inmobi.media.v9.c
    public void a(byte r9) {
        i8 r0 = this.a.b;
        if (r0.s == false) goto L5;
        return;
    L5:
        if ((r0 instanceof s9) == false) goto L63;
        s9 r1 = (s9) r0;
        t9 r2 = this.b;
        Intrinsics.checkNotNullParameter(r2, "videoAsset");
        if (r1.s == true) goto L51;
        Boolean r3 = null;
        if (r9 != 0) goto L21;
        r2.a("firstQuartile", r1.j(r2), null, r1.V);
        l5 r4 = r1.V;
        if (r4 == null) goto L15;
        String r5 = r1.W;
        Intrinsics.checkNotNullExpressionValue(r5, "TAG");
        r4.a(r5, "onVideoQuartileEvent(Q1)");
    L15:
        ye r6 = r1.o;
        if (r6 == null) goto L51;
        byte r7 = 9;
    L19:
        r6.a(r7);
        goto L51
    L21:
        if (r9 != 1) goto L31;
        r2.a("midpoint", r1.j(r2), null, r1.V);
        l5 r8 = r1.V;
        if (r8 == null) goto L26;
        String r10 = r1.W;
        Intrinsics.checkNotNullExpressionValue(r10, "TAG");
        r8.a(r10, "onVideoQuartileEvent(Q2)");
    L26:
        r6 = r1.o;
        if (r6 == null) goto L51;
        r7 = 10;
        goto L19
    L31:
        if (r9 != 2) goto L40;
        r2.a("thirdQuartile", r1.j(r2), null, r1.V);
        l5 r11 = r1.V;
        if (r11 == null) goto L36;
        String r12 = r1.W;
        Intrinsics.checkNotNullExpressionValue(r12, "TAG");
        r11.a(r12, "onVideoQuartileEvent(Q3)");
    L36:
        r6 = r1.o;
        if (r6 == null) goto L51;
        r7 = 11;
        goto L19
    L40:
        if (r9 != 3) goto L47;
        Object r13 = r2.t.get("didQ4Fire");
        if ((r13 instanceof Boolean) == false) goto L45;
        r3 = (Boolean) r13;
    L45:
        if (Intrinsics.c(r3, Boolean.FALSE) == false) goto L51;
        r1.d(r2);
        goto L51
    L47:
        l5 r14 = r1.V;
        if (r14 == null) goto L51;
        String r15 = r1.W;
        Intrinsics.checkNotNullExpressionValue(r15, "TAG");
        r14.b(r15, "Unhandled quartileEvent ( " + r9 + " ) for Native Video");
    L51:
        if (3 != r9) goto L64;
        ((s9) this.a.b).c(this.b);     // Catch: Exception -> L54
        return;
    L54:
        e = move-exception;
        a9 r16 = this.a;
        l5 r17 = r16.f;
        if (r17 == null) goto L66;
        String r18 = r16.g;
        Intrinsics.checkNotNullExpressionValue(r18, "TAG");
        r17.b(r18, Intrinsics.o("SDK encountered unexpected error in handling the onVideoCompleted event; ", e.getMessage()));
        return;
    L66:
        return;
    L64:
        return;
    }
}
