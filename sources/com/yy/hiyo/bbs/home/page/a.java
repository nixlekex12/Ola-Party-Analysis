package com.yy.hiyo.bbs.home.page;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    private long a;
    private long b;
    private long c;

    public a() {
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean c() {
        if (this.b >= this.c) goto L5;
        return true;
    L5:
        return false;
    }

    public final void d(long r1) {
        this.b = r1;
    }

    public final void e(long r1) {
        this.a = r1;
    }

    public final void f(long r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "DiscoveryPagingInfo(snap=" + this.a + ", offset=" + this.b + ", total=" + this.c + ')';
    }
}
