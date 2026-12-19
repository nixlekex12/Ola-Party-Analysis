package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Doubles;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class f {
    private long a;
    private double b;
    private double c;
    private double d;
    private double e;

    public f() {
        this.d = Double.NaN;
        this.e = Double.NaN;
    }

    static double g(double r1, double r3) {
        if (Doubles.f(r1) == false) goto L6;
        return r3;
    L6:
        if (Doubles.f(r3) == false) goto L8;
        return r1;
    L8:
        if (r1 == r3) goto L13;
        return Double.NaN;
    L13:
        return r1;
    }

    public void a(double r10) {
        long r0 = this.a;
        if (r0 != 0) goto L7;
        this.a = 1;
        this.b = r10;
        this.d = r10;
        this.e = r10;
        if (Doubles.f(r10) == true) goto L15;
        this.c = Double.NaN;
        return;
    L15:
        return;
    L7:
        this.a = r0 + 1;
        if (Doubles.f(r10) == true) goto L10;
    L12:
        this.b = g(this.b, r10);
        this.c = Double.NaN;
    L13:
        this.d = Math.min(this.d, r10);
        this.e = Math.max(this.e, r10);
        return;
    L10:
        if (Doubles.f(this.b) == false) goto L12;
        double r1 = this.b;
        double r2 = r10 - r1;
        double r3 = r1 + (r2 / this.a);
        this.b = r3;
        this.c += r2 * (r10 - r3);
        goto L13
    }

    public void b(Iterable<? extends Number> r3) {
        Iterator<? extends Number> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        a(r4.next().doubleValue());
        goto L4
    }

    public void c(Iterator<? extends Number> r3) {
    L3:
        if (r3.hasNext() == false) goto L5;
        a(r3.next().doubleValue());
        goto L3
    }

    public void d(double... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        a(r5[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public void e(int... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        a(r5[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public void f(long... r5) {
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        a(r5[r1]);
        r1 = r1 + 1;
        goto L3
    }

    public Stats h() {
        return new Stats(this.a, this.b, this.c, this.d, this.e);
    }
}
