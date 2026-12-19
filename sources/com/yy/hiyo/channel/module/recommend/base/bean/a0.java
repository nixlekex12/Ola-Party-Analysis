package com.yy.hiyo.channel.module.recommend.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a0 {
    private int a;
    private int b;
    private int c;

    public a0() {
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final void d(int r1) {
        this.c = r1;
    }

    public final void e(int r1) {
        this.a = r1;
    }

    public final void f(int r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "ItemPositionInfo(position=" + this.a + ", row=" + this.b + ", column=" + this.c + ')';
    }
}
