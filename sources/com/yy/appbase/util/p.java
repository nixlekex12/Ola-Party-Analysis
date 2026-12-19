package com.yy.appbase.util;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public final class p<T extends Comparable<? super T>> {
    private final T a;
    private final T b;

    public p(T r2, T r3) {
        this.a = (T) com.bumptech.glide.util.l.e(r2, "lower must not be null");
        this.b = (T) com.bumptech.glide.util.l.e(r3, "upper must not be null");
        if (r2.compareTo(r3) > 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("lower must be less than or equal to upper");
    }

    public static <T extends Comparable<? super T>> p<T> b(T r1, T r2) {
        return new p(r1, r2);
    }

    public boolean a(T r5) {
        com.bumptech.glide.util.l.e(r5, "value must not be null");
        if (r5.compareTo(this.a) < 0) goto L5;
        boolean r0 = true;
    L7:
        if (r5.compareTo(this.b) > 0) goto L9;
        boolean r6 = true;
    L10:
        if (r0 == false) goto L13;
        if (r6 == false) goto L13;
        return true;
    L13:
        return false;
    L9:
        r6 = false;
        goto L10
    L5:
        r0 = false;
        goto L7
    }

    public T c() {
        return this.a;
    }

    public T d() {
        return this.b;
    }

    public p<T> e(p<T> r4) {
        com.bumptech.glide.util.l.e(r4, "range must not be null");
        int r0 = r4.a.compareTo(this.a);
        int r1 = r4.b.compareTo(this.b);
        if (r0 > 0) goto L6;
        if (r1 < 0) goto L6;
        return this;
    L6:
        if (r0 < 0) goto L9;
        if (r1 > 0) goto L9;
        return r4;
    L9:
        if (r0 > 0) goto L11;
        T r2 = this.a;
    L12:
        if (r1 < 0) goto L14;
        T r5 = this.b;
    L16:
        return b(r2, r5);
    L14:
        r5 = r4.b;
        goto L16
    L11:
        r2 = r4.a;
        goto L12
    }

    public boolean equals(Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof p) == false) goto L16;
        p r6 = (p) r5;
        if (this.a.equals(r6.a) == true) goto L13;
        return false;
    L13:
        if (this.b.equals(r6.b) == false) goto L18;
        return true;
    L18:
        return false;
    L16:
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public String toString() {
        return String.format("[%s, %s]", new Object[]{this.a, this.b});
    }
}
