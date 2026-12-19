package com.yy.hiyo.user.profile.bbs;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class e {
    private long a;
    private long b;
    private long c;

    public e() {
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final boolean d() {
        if (this.b >= this.c) goto L5;
        return true;
    L5:
        return false;
    }

    public final void e(long r1) {
        this.b = r1;
    }

    public final void f(long r1) {
        this.a = r1;
    }

    public final void g(long r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "NewPagingInfo(snap=" + this.a + ", offset=" + this.b + ", total=" + this.c + ')';
    }
}
