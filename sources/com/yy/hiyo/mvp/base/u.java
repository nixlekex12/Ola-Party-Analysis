package com.yy.hiyo.mvp.base;

import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class u {
    @Deprecated
    @NotNull
    public static final k a(@NotNull com.yy.hiyo.proto.r r1, @NotNull com.yy.hiyo.mvp.base.callback.a r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "destroyable");
        return new v(r2);
    }

    public static /* synthetic */ k b(com.yy.hiyo.proto.r r0, com.yy.hiyo.mvp.base.callback.a r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = s.a;
    L6:
        return a(r0, r1);
    }
}
