package com.yy.hiyo.channel.component.setting.data;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class j {
    private long a;
    private long b;
    private long c;

    public j() {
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
        return "PageData(snap=" + this.a + ", offset=" + this.b + ", total=" + this.c + ')';
    }
}
