package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class n2 extends Lambda implements Function1<e2, Unit> {
    public static final n2 a = null;

    static {
        a = new n2();
    }

    public n2() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(e2 r4) {
        e2 r5 = r4;
        Intrinsics.checkNotNullParameter(r5, "it");
        int r0 = r5.a;
        if (r0 != 1) goto L5;
    L17:
        Intrinsics.checkNotNullExpressionValue(m2.f(), "TAG");
        m2.e().set(false);
    L19:
        return Unit.a;
    L5:
        if (r0 == 2) goto L17;
        if (r0 == 10) goto L15;
        if (r0 == 11) goto L12;
        Intrinsics.checkNotNullExpressionValue(m2.f(), "TAG");
        Intrinsics.o("event received - ", Integer.valueOf(r5.a));
        goto L19
    L12:
        if (Boolean.parseBoolean(r5.b) == true) goto L19;
    L16:
        m2.a.g();
        goto L19
    L15:
        if (Intrinsics.c("available", r5.b) == false) goto L19;
        goto L16
    }
}
