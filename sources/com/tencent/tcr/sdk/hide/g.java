package com.tencent.tcr.sdk.hide;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes4.dex */
public final class g<T extends Comparable<? super T>> {
    public final T a;
    public final T b;

    public g(T r1, T r2) {
        this.a = r1;
        this.b = r2;
        if (r1.compareTo(r2) > 0) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("lower must be less than or equal to upper");
    }

    public T a(T r2) {
        if (r2.compareTo(this.a) >= 0) goto L7;
        return this.a;
    L7:
        if (r2.compareTo(this.b) > 0) goto L9;
        return r2;
    L9:
        return this.b;
    }

    public boolean b(T r5) {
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

    public boolean equals(Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (this != r5) goto L9;
        return true;
    L9:
        if ((r5 instanceof g) == false) goto L16;
        g r6 = (g) r5;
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
        int r4 = 1;
        Comparable[] r1 = {this.a, this.b};
        int r2 = 0;
    L3:
        if (r2 >= 2) goto L9;
        Comparable r5 = r1[r2];
        if (r5 != null) goto L7;
        int r6 = 0;
    L8:
        r4 = ((r4 << 5) - r4) ^ r6;
        r2 = r2 + 1;
        goto L3
    L7:
        r6 = r5.hashCode();
        goto L8
    L9:
        return r4;
    }

    public String toString() {
        return String.format("[%s, %s]", new Object[]{this.a, this.b});
    }
}
