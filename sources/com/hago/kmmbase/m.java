package com.hago.kmmbase;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class m {
    public static final boolean a(@NotNull byte[] r1, @Nullable byte[] r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Arrays.equals(r1, r2);
    }

    public static final int b(@NotNull byte[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Arrays.hashCode(r1);
    }

    @NotNull
    public static final String c(@NotNull byte[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return kotlin.text.h.t(r1);
    }

    @NotNull
    public static final byte[] d(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        byte[] r2 = r1.getBytes(kotlin.text.b.b);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String).getBytes(charset)");
        return r2;
    }

    @NotNull
    public static final byte[] e(@NotNull byte[] r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return r1;
    }
}
