package com.inmobi.media;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class m7 extends Lambda implements Function1<g7, Unit> {
    public final /* synthetic */ n7 a;
    public final /* synthetic */ Context b;

    public m7(n7 r1, Context r2) {
        this.a = r1;
        this.b = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(g7 r4) {
        g7 r5 = r4;
        Intrinsics.checkNotNullParameter(r5, "it");
        n7 r0 = this.a;
        r0.a(this.b, r0.a, r5);
        return Unit.a;
    }
}
