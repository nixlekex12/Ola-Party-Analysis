package com.yy.hiyo.relation.base.addfriend;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    private long a;
    private long b;
    private long c;
    private long d;

    public b(long r1, long r3, long r5, long r7) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
    }

    public /* synthetic */ b(long r10, long r12, long r14, long r16, int r18, DefaultConstructorMarker r19) {
        long r1 = 0;
        if ((r18 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r18 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r18 & 4) == 0) goto L13;
        long r7 = 0;
    L15:
        if ((r18 & 8) != 0) goto L18;
        r1 = r16;
    L18:
        this(r3, r5, r7, r1);
        return;
    L13:
        r7 = r14;
        goto L15
    L9:
        r5 = r12;
        goto L11
    L5:
        r3 = r10;
        goto L7
    }

    public final long a() {
        return this.a;
    }

    public final long b() {
        return this.c;
    }

    public final long c() {
        return this.b;
    }

    public final long d() {
        return this.d;
    }

    public final void e(long r1) {
        this.a = r1;
    }

    public final void f(long r1) {
        this.c = r1;
    }

    public final void g(long r1) {
        this.b = r1;
    }

    public final void h(long r1) {
        this.d = r1;
    }
}
