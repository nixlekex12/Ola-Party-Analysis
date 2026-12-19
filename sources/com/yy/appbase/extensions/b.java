package com.yy.appbase.extensions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    @NotNull
    public static final String a(@NotNull Object r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        String r2 = r1.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r2, "javaClass.simpleName");
        return r2;
    }
}
