package com.inmobi.media;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class o5 extends Lambda implements Function1<c6, Unit> {
    public final /* synthetic */ List<e6> a;

    public o5(List<e6> r1) {
        this.a = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public Unit invoke(c6 r3) {
        c6 r4 = r3;
        Intrinsics.checkNotNullParameter(r4, "it");
        this.a.add(new f6(r4));
        return Unit.a;
    }
}
