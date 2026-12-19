package com.yy.hiyo.channel.module.recommend.friendbroadcast.data;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private long a;
    private long b;
    private long c;

    public b() {
        this(0, 0, 0);
    }

    public b(long r1, long r3, long r5) {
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
        if (this.b >= this.c) goto L5;
        return true;
    L5:
        return false;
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
