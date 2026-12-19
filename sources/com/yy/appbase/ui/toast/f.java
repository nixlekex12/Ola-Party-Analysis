package com.yy.appbase.ui.toast;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @Nullable
    private CharSequence a;
    private long b;
    private int c;
    private int d;
    private int e;
    private float f;

    public f() {
        this.a = "";
        this.d = -1;
        this.e = -1;
    }

    public final long a() {
        return this.b;
    }

    public final float b() {
        return this.f;
    }

    @Nullable
    public final CharSequence c() {
        return this.a;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r4) {
        if (r4 != this) goto L6;
        return true;
    L6:
        if ((r4 instanceof f) == false) goto L21;
        CharSequence r0 = this.a;
        CharSequence r2 = "";
        if (r0 != null) goto L10;
        r0 = "";
    L10:
        this.a = r0;
        f r5 = (f) r4;
        CharSequence r1 = r5.a;
        if (r1 == null) goto L14;
        r2 = r1;
    L14:
        r5.a = r2;
        if (Intrinsics.c(this.a, r2) == true) goto L18;
        return false;
    L18:
        if (this.e == r5.e) goto L20;
        return false;
    L20:
        float r6 = r5.f;
    L21:
        return false;
    }

    public final void f(long r1) {
        this.b = r1;
    }

    public final void g(float r1) {
        this.f = r1;
    }

    public final void h(@Nullable CharSequence r1) {
        this.a = r1;
    }

    public final void i(int r1) {
        this.c = r1;
    }

    public final void j(int r1) {
        this.e = r1;
    }
}
