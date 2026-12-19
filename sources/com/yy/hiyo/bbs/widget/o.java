package com.yy.hiyo.bbs.widget;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
final class o {
    private int a;
    private int b;
    private int c;

    public o(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public /* synthetic */ o(int r1, int r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        this(r1, r2, r3);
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
}
