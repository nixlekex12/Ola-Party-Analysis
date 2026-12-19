package com.hiyo.grace.components.config;

import kotlin.Metadata;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class g {
    private int a;
    private int b;
    private int c;
    private int d;

    public g() {
        this.a = -1;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.d;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.b;
    }

    public final boolean e(int r5) {
        int r0 = this.c + 1;
        if (r5 > this.d) goto L6;
        if (r0 > r5) goto L6;
        return true;
    L6:
        return false;
    }

    public final void f(int r1) {
        this.a = r1;
    }

    public final void g(int r1) {
        this.d = r1;
    }

    public final void h(int r1) {
        this.c = r1;
    }

    public final void i(int r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return h.f("\n            mIndex: " + this.a + "\n            mOriginPercent: " + this.b + "\n            mIntervalMin: " + this.c + "\n            mIntervalMax: " + this.d + "\n            \n            ");
    }
}
