package com.yy.hiyo.im.session.bean;

import androidx.annotation.Nullable;
import androidx.lifecycle.u;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c<T> implements u<T> {
    private int a;

    public c() {
    }

    public abstract void a(T r1, int r2);

    public abstract int b(T r1);

    @Override // androidx.lifecycle.u
    public final void onChanged(@Nullable T r2) {
        a(r2, this.a);
        this.a = b(r2);
    }
}
