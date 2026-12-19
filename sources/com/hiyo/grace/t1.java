package com.hiyo.grace;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class t1 {
    @NotNull
    public static final e a(@NotNull s1 r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        BufferedSource r1 = r2.i();
        Intrinsics.e(r1);
        return new e(r1, r2.c());
    }
}
