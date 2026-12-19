package com.applovin.impl;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes.dex */
public final class z8 {
    private final SparseBooleanArray a;

    static /* synthetic */ class a {
    }

    public static final class b {
        private final SparseBooleanArray a;
        private boolean b;

        public b() {
            this.a = new SparseBooleanArray();
        }

        public b a(int r3) {
            a1.b(!this.b);
            this.a.append(r3, true);
            return this;
        }

        public b a(int r1, boolean r2) {
            if (r2 == true) goto L4;
            return this;
        L4:
            return a(r1);
        }

        public b a(z8 r3) {
            int r0 = 0;
        L4:
            if (r0 >= r3.a()) goto L6;
            a(r3.b(r0));
            r0 = r0 + 1;
            goto L4
        L6:
            return this;
        }

        public b a(int... r4) {
            int r0 = r4.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            a(r4[r1]);
            r1 = r1 + 1;
            goto L3
        L5:
            return this;
        }

        public z8 a() {
            a1.b(!this.b);
            this.b = true;
            return new z8(this.a, null);
        }
    }

    private z8(SparseBooleanArray r1) {
        this.a = r1;
    }

    /* synthetic */ z8(SparseBooleanArray r1, a r2) {
        this(r1);
    }

    public int a() {
        return this.a.size();
    }

    public boolean a(int r2) {
        return this.a.get(r2);
    }

    public boolean a(int... r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (a(r5[r2]) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public int b(int r3) {
        a1.a(r3, 0, a());
        return this.a.keyAt(r3);
    }

    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof z8) == true) goto L8;
        return false;
    L8:
        z8 r7 = (z8) r6;
        if (yp.a >= 24) goto L22;
        if (a() == r7.a()) goto L13;
        return false;
    L13:
        int r1 = 0;
    L15:
        if (r1 >= a()) goto L20;
        if (b(r1) != r7.b(r1)) goto L18;
        r1 = r1 + 1;
        goto L15
    L18:
        return false;
    L20:
        return true;
    L22:
        return this.a.equals(r7.a);
    }

    public int hashCode() {
        if (yp.a >= 24) goto L10;
        int r0 = a();
        int r1 = 0;
    L6:
        if (r1 >= a()) goto L8;
        r0 = (r0 * 31) + b(r1);
        r1 = r1 + 1;
        goto L6
    L8:
        return r0;
    L10:
        return this.a.hashCode();
    }
}
