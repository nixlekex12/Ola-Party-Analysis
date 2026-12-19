package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d9 implements v9.a {
    public final /* synthetic */ a9 a;
    public final /* synthetic */ t9 b;

    public d9(a9 r1, t9 r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // com.inmobi.media.v9.a
    public void a(int r4) {
        i8 r0 = this.a.b;
        if (r0.s == false) goto L5;
        return;
    L5:
        if ((r0 instanceof s9) == false) goto L17;
        ((s9) r0).a(this.b, r4);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        a9 r1 = this.a;
        l5 r2 = r1.f;
        if (r2 == null) goto L19;
        String r3 = r1.g;
        Intrinsics.checkNotNullExpressionValue(r3, "TAG");
        r2.b(r3, Intrinsics.o("SDK encountered unexpected error in handling the onVideoError event; ", e.getMessage()));
        return;
    L19:
        return;
    }
}
