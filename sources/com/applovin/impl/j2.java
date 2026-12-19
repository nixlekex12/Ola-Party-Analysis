package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class j2 {
    private int a;

    public j2() {
    }

    public void b() {
        this.a = 0;
    }

    public final void b(int r2) {
        this.a = r2 | this.a;
    }

    public final void c(int r2) {
        int r0 = this.a;
        this.a = (~r2) & r0;
    }

    public final boolean c() {
        return d(268435456);
    }

    public final boolean d() {
        return d(Integer.MIN_VALUE);
    }

    protected final boolean d(int r2) {
        if ((this.a & r2) != r2) goto L5;
        return true;
    L5:
        return false;
    }

    public final void e(int r1) {
        this.a = r1;
    }

    public final boolean e() {
        return d(4);
    }

    public final boolean f() {
        return d(1);
    }
}
