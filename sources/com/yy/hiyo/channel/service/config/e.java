package com.yy.hiyo.channel.service.config;

import com.yy.base.utils.ResultException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class e {

    @Nullable
    private volatile Integer a;

    @Nullable
    private volatile Integer b;

    @Nullable
    private volatile ResultException c;
    private volatile boolean d;
    private volatile boolean e;

    public e() {
    }

    public final boolean a() {
        return this.e;
    }

    @Nullable
    public final Integer b() {
        return this.b;
    }

    @Nullable
    public final Integer c() {
        return this.a;
    }

    @Nullable
    public final ResultException d() {
        return this.c;
    }

    public final boolean e() {
        return this.d;
    }

    public final void f(boolean r1) {
        this.d = r1;
    }

    public final void g(boolean r1) {
        this.e = r1;
    }

    public final void h(@Nullable Integer r1) {
        this.b = r1;
    }

    public final void i(@Nullable Integer r1) {
        this.a = r1;
    }

    public final void j(@Nullable ResultException r1) {
        this.c = r1;
    }
}
