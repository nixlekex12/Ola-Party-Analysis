package com.squareup.wire.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class _PlatformKt {
    @NotNull
    public static final String format(@NotNull String r1, @NotNull Object... r2) {
        Intrinsics.g(r1, "$this$format");
        Intrinsics.g(r2, "args");
        d0 r0 = d0.a;
        Object[] r3 = Arrays.copyOf(r2, r2.length);
        String r4 = String.format(r1, Arrays.copyOf(r3, r3.length));
        Intrinsics.d(r4, "java.lang.String.format(format, *args)");
        return r4;
    }

    @NotNull
    public static final <T> List<T> toUnmodifiableList(@NotNull List<T> r1) {
        Intrinsics.g(r1, "$this$toUnmodifiableList");
        List<T> r2 = Collections.unmodifiableList(r1);
        Intrinsics.d(r2, "Collections.unmodifiableList(this)");
        return r2;
    }

    @NotNull
    public static final <K, V> Map<K, V> toUnmodifiableMap(@NotNull Map<K, V> r1) {
        Intrinsics.g(r1, "$this$toUnmodifiableMap");
        Map<K, V> r2 = Collections.unmodifiableMap(r1);
        Intrinsics.d(r2, "Collections.unmodifiableMap(this)");
        return r2;
    }
}
