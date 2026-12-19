package org.chromium.base.task;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class o {
    public static final o g = null;
    public static final o h = null;
    public static final o i = null;
    public static final o j = null;
    public static final o k = null;
    public static final o l = null;
    public static final o m = null;
    public static final o n = null;
    public static final o o = null;
    public static final o p = null;
    public static final o q = null;
    int a;
    boolean b;
    boolean c;
    byte d;
    byte[] e;
    boolean f;

    static {
        o r0 = new o().c(0);
        g = r0;
        h = r0.b();
        o r1 = new o().c(1);
        i = r1;
        j = r1.b();
        o r2 = new o().c(2);
        k = r2;
        l = r2.b();
        o r3 = new o();
        m = r3;
        r3.f = true;
        o r4 = new o().d().c(2);
        n = r4;
        o = r4.c(2);
        p = r4.c(1);
        q = r4.c(0);
    }

    private o() {
        this.a = 2;
    }

    private o(o r2) {
        this.a = r2.a;
        this.b = r2.b;
        this.c = r2.c;
        this.d = r2.d;
        this.e = r2.e;
    }

    public boolean a() {
        if (this.d == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public o b() {
        o r0 = new o(this);
        r0.b = true;
        return r0;
    }

    public o c(int r2) {
        o r0 = new o(this);
        r0.a = r2;
        return r0;
    }

    public o d() {
        o r0 = new o(this);
        r0.c = true;
        return r0;
    }

    public o e() {
        if (this.c == false) goto L5;
    L8:
        return this;
    L5:
        if (a() == true) goto L8;
        return d();
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof o) == false) goto L22;
        o r6 = (o) r5;
        if (this.a == r6.a) goto L10;
    L20:
        return false;
    L10:
        if (this.b != r6.b) goto L20;
        if (this.c != r6.c) goto L20;
        if (this.d != r6.d) goto L20;
        if (Arrays.equals(this.e, r6.e) == false) goto L20;
        if (this.f != r6.f) goto L20;
        return true;
    L22:
        return false;
    }

    public int hashCode() {
        return ((((((((((1147 + this.a) * 37) + (!this.b ? 1 : 0)) * 37) + (!this.c ? 1 : 0)) * 37) + this.d) * 37) + Arrays.hashCode(this.e)) * 37) + (!this.f ? 1 : 0);
    }
}
