package com.duowan.hiyo.dress.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final long a;
    private final boolean b;
    private final boolean c;
    private final boolean d;
    private final boolean e;

    public b(long r1, boolean r3, boolean r4, boolean r5, boolean r6) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ b(long r8, boolean r10, boolean r11, boolean r12, boolean r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 1) == 0) goto L5;
        r8 = com.yy.appbase.account.b.n();
    L5:
        long r1 = r8;
        if ((r14 & 2) == 0) goto L8;
        boolean r3 = false;
    L10:
        if ((r14 & 4) == 0) goto L12;
        boolean r4 = false;
    L14:
        if ((r14 & 8) == 0) goto L16;
        boolean r5 = false;
    L18:
        if ((r14 & 16) == 0) goto L20;
        boolean r6 = false;
    L21:
        this(r1, r3, r4, r5, r6);
        return;
    L20:
        r6 = r13;
        goto L21
    L16:
        r5 = r12;
        goto L18
    L12:
        r4 = r11;
        goto L14
    L8:
        r3 = r10;
        goto L10
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean d() {
        return this.d;
    }

    public final long e() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "(uid=" + this.a + ", check_paid=" + this.b + ", check_new=" + this.c + ", check_wish_guide=" + this.d + ", check_exist=" + this.e + ')';
    }
}
