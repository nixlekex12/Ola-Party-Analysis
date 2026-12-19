package com.duowan.hiyo.dress.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;

    public c() {
        this(false, false, false, false, 15, null);
    }

    public c(boolean r1, boolean r2, boolean r3, boolean r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public /* synthetic */ c(boolean r2, boolean r3, boolean r4, boolean r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = false;
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = false;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = false;
    L14:
        this(r2, r3, r4, r5);
    }

    public final boolean a() {
        return this.d;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean d() {
        return this.c;
    }

    public final void e(boolean r1) {
        this.d = r1;
    }

    public final void f(boolean r1) {
        this.b = r1;
    }

    public final void g(boolean r1) {
        this.a = r1;
    }

    public final void h(boolean r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "(paid=" + this.a + ", new=" + this.b + ", wish_guide=" + this.c + ", exist=" + this.d + ')';
    }
}
