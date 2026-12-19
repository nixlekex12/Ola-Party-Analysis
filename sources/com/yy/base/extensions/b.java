package com.yy.base.extensions;

import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b {
    @NotNull
    public static final <T extends Number> T a(@NotNull Number r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Integer.valueOf(w0.d(r1.floatValue()));
    }

    public static final int b(@Nullable Integer r0) {
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.intValue();
    }

    @NotNull
    public static final <T extends Number> T c(@NotNull Number r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Integer.valueOf(w0.k(r1.intValue()));
    }
}
