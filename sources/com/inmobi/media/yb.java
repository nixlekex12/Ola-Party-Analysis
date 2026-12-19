package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class yb extends we<ub> {
    public yb(@NotNull ub r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        super(r2, r3);
    }

    @Override // com.inmobi.media.we
    public void a(ub r4) {
        ub r5 = r4;
        if (r5 == null) goto L11;
        l5 r0 = r5.j;
        if (r0 == null) goto L9;
        String r1 = ub.P0;
        Intrinsics.checkNotNullExpressionValue(r1, "TAG");
        r0.c(r1, Intrinsics.o("deferredDestroy ", r5));
    L9:
        r5.destroy();
        return;
    }
}
