package com.yy.architecture;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class b<T> {

    @NonNull
    public final Status a;

    @Nullable
    public final T b;

    @Nullable
    public final String c;

    private b(@NonNull Status r1, @Nullable T r2, @Nullable String r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public static <T> b<T> a(String r2, @Nullable T r3) {
        return new b(Status.ERROR, r3, r2);
    }

    public static <T> b<T> b(@Nullable T r3) {
        return new b(Status.LOADING, r3, null);
    }

    public static <T> b<T> c(@Nullable T r3) {
        return new b(Status.SUCCESS, r3, null);
    }
}
