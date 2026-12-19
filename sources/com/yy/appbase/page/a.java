package com.yy.appbase.page;

import common.Page;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a<T> {

    @Nullable
    private T a;
    private boolean b;

    @Nullable
    private Page c;

    @Nullable
    private Page d;

    public a() {
    }

    @Nullable
    public final T a() {
        return this.a;
    }

    @Nullable
    public final Page b() {
        return this.d;
    }

    public final boolean c() {
        Page r0 = this.d;
        Long r1 = null;
        if (r0 == null) goto L5;
        Long r2 = r0.offset;
    L6:
        if (r0 == null) goto L9;
        r1 = r0.total;
    L9:
        return Intrinsics.c(r2, r1);
    L5:
        r2 = null;
        goto L6
    }

    public final void d(@Nullable T r1) {
        this.a = r1;
    }

    public final void e(@Nullable Page r1) {
        this.c = r1;
    }

    public final void f(@Nullable Page r1) {
        this.d = r1;
    }

    public final void g(boolean r1) {
        this.b = r1;
    }
}
