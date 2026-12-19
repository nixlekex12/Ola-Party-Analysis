package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f1 extends Lambda implements Function1<fa, Unit> {
    public final /* synthetic */ e1 a;

    public f1(e1 r1) {
        this.a = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(fa r2) {
        fa r3 = r2;
        Intrinsics.checkNotNullParameter(r3, "response");
        if (r3.d() == false) goto L5;
        this.a.b.a(r3);
    L7:
        return Unit.a;
    L5:
        this.a.b.b(r3);
        goto L7
    }
}
