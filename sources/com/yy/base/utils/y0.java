package com.yy.base.utils;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y0<T> {
    private boolean a;

    @Nullable
    private T b;
    private Throwable c;

    public y0(int r2, String r3) {
        this(new ResultException(r2, r3));
    }

    public y0(@Nullable T r1) {
        this.b = r1;
        this.a = true;
    }

    public y0(@Nullable Throwable r1) {
        this.c = r1;
    }

    @Nullable
    public T a() {
        return this.b;
    }

    public boolean b() {
        return this.a;
    }

    public y0<T> c(androidx.core.util.a<Throwable> r2) {
        if (this.a == true) goto L5;
        r2.accept(this.c);
    L5:
        return this;
    }

    public y0<T> d(androidx.core.util.a<T> r2) {
        if (this.a == false) goto L5;
        r2.accept(this.b);
    L5:
        return this;
    }
}
