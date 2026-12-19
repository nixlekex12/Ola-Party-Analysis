package com.yy.hiyo.mvp.base;

import androidx.lifecycle.Lifecycle;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class w {

    @NotNull
    private final x a;

    public w() {
        this.a = new x(null, 1, null);
    }

    public final void a() {
        this.a.E0(Lifecycle.Event.ON_DESTROY);
    }

    @NotNull
    public final androidx.lifecycle.n b() {
        return this.a;
    }

    public final void c() {
        this.a.E0(Lifecycle.Event.ON_START);
        this.a.E0(Lifecycle.Event.ON_RESUME);
    }

    public final void d() {
        this.a.E0(Lifecycle.Event.ON_PAUSE);
        this.a.E0(Lifecycle.Event.ON_STOP);
    }
}
