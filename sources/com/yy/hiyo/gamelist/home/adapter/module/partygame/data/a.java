package com.yy.hiyo.gamelist.home.adapter.module.partygame.data;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private long a;
    private long b;
    private long c;

    public a() {
        this(0, 0, 0);
    }

    public a(long r1, long r3, long r5) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
    }

    public final void a() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }

    public final long b() {
        return this.b;
    }

    public final long c() {
        return this.a;
    }

    public final long d() {
        return this.c;
    }

    public final boolean e() {
        long r0 = this.b;
        long r2 = this.c;
        if (r0 < r2) goto L5;
    L7:
        return false;
    L5:
        if ((r2 - r0) < 3) goto L7;
        return true;
    }

    public final void f(long r1) {
        this.b = r1;
    }

    public final void g(long r1) {
        this.a = r1;
    }

    public final void h(long r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "PagingInfo(snap=" + this.a + ", offset=" + this.b + ", total=" + this.c + ')';
    }
}
