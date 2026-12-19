package com.yy.hiyo.bbs.bussiness.tag.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v {
    private long a;
    private long b;
    private long c;
    private long d;

    public v() {
        this.d = 10;
    }

    public final long a() {
        return this.d;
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
        if (this.b >= this.c) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean f() {
        if (this.b != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void g(long r1) {
        this.b = r1;
    }

    public final void h(long r1) {
        this.a = r1;
    }

    public final void i(long r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "PagingInfo(snap=" + this.a + ", offset=" + this.b + ", total=" + this.c + ", limit=" + this.d + ')';
    }
}
