package com.hiyo.hgimage.preload;

import com.bumptech.glide.request.target.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class c<T> implements b<T> {

    @NotNull
    private final k<?> a;

    @NotNull
    private final Object b;

    @Nullable
    private d<T> c;

    public c(@NotNull k<?> r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "target");
        Intrinsics.checkNotNullParameter(r3, "model");
        this.a = r2;
        this.b = r3;
    }

    public final void a() {
        d<T> r0 = this.c;
        if (r0 == null) goto L5;
        r0.onFailure();
    L5:
        d<T> r1 = this.c;
        if (r1 == null) goto L9;
        r1.onFinish();
        return;
    }

    public final void b(T r2) {
        d<T> r0 = this.c;
        if (r0 == null) goto L5;
        r0.onSuccess(r2);
    L5:
        d<T> r3 = this.c;
        if (r3 == null) goto L9;
        r3.onFinish();
        return;
    }
}
