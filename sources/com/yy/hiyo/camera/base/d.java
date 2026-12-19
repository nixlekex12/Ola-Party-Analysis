package com.yy.hiyo.camera.base;

import com.yy.appbase.permission.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    private final int a;
    private final float b;
    private boolean c;
    private boolean d;
    private boolean e;

    @Nullable
    private i f;

    public d(int r1, float r2) {
        this.a = r1;
        this.b = r2;
    }

    public final float a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean c() {
        return this.d;
    }

    @Nullable
    public final i d() {
        return this.f;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d) == true) goto L8;
        return false;
    L8:
        d r6 = (d) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Float.compare(this.b, r6.b) == 0) goto L14;
        return false;
    L14:
        return true;
    }

    public final boolean f() {
        return this.e;
    }

    public final void g(boolean r1) {
        this.d = r1;
    }

    public final void h(@Nullable i r1) {
        this.f = r1;
    }

    public int hashCode() {
        return (this.a * 31) + Float.floatToIntBits(this.b);
    }

    public final void i(boolean r1) {
        this.c = r1;
    }

    public final void j(boolean r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "OpenParams(from=" + this.a + ", cropRatio=" + this.b + ')';
    }
}
