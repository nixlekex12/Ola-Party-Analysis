package com.yy.base.ref;

import android.annotation.SuppressLint;
import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a<T> {

    @NotNull
    private SoftReference<T> a;

    public a(@NotNull Function0<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "initializer");
        this.a = new SoftReference(r2.invoke());
    }

    @SuppressLint({"LogUsage"})
    @Nullable
    public final T a(@Nullable Object r1, @NotNull l<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "property");
        return this.a.get();
    }
}
