package com.yy.hiyo.wallet.ad.v3;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    @NotNull
    public static final com.yy.hiyo.wallet.ad.config.e a(@NotNull a r3, @Nullable Integer r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        com.yy.hiyo.wallet.ad.config.e.b r5 = com.yy.hiyo.wallet.ad.config.e.q().u(r3.g()).s(r3.b()).z(r3.l());
        if (r4 == null) goto L5;
        r5.y(r4.intValue());
    L5:
        com.yy.hiyo.wallet.ad.config.e r6 = r5.t();
        Intrinsics.checkNotNullExpressionValue(r6, "newBuilder()\n        .co…       }\n        .build()");
        return r6;
    }
}
