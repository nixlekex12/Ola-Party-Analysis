package com.opensource.svgaplayer.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    @NonNull
    public static <T> T a(@Nullable T r1) {
        return (T) b(r1, "Argument must not be null");
    }

    @NonNull
    public static <T> T b(@Nullable T r0, @NonNull String r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(r1);
    }
}
