package com.yy.base.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 {
    public static final <A, B, C> void a(@Nullable A r1, @Nullable B r2, @Nullable C r3, @NotNull kotlin.jvm.functions.n<? super A, ? super B, ? super C, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "notNull");
        if (r1 == null) goto L8;
        if (r2 == null) goto L9;
        if (r3 == null) goto L10;
        r4.invoke(r1, r2, r3);
        return;
    L10:
        return;
    L9:
        return;
    }

    public static final <A, B> void b(@Nullable A r1, @Nullable B r2, @NotNull Function2<? super A, ? super B, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "bothNotNull");
        if (r1 == null) goto L7;
        if (r2 == null) goto L8;
        r3.invoke(r1, r2);
        return;
    L8:
        return;
    }
}
