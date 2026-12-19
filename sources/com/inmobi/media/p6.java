package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class p6 extends Lambda implements Function1<fa, Unit> {
    public final /* synthetic */ Function1<ca, Unit> a;

    /* JADX WARN: Multi-variable type inference failed */
    public p6(Function1<? super ca, Unit> r1) {
        this.a = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(fa r2) {
        fa r3 = r2;
        Intrinsics.checkNotNullParameter(r3, "it");
        this.a.invoke(r3.c);
        return Unit.a;
    }
}
