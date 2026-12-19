package com.hago.kmmbase;

import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class p<T> {

    @NotNull
    private final WeakReference<T> a;

    public p(@NotNull T r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.a = new WeakReference(r2);
    }

    @Nullable
    public final T a() {
        return this.a.get();
    }
}
