package com.applovin.impl;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
final class nk {
    private int a;
    private final SparseArray b;
    private final p4 c;

    public nk(p4 r2) {
        this.b = new SparseArray();
        this.c = r2;
        this.a = -1;
    }

    public void a() {
        int r0 = 0;
    L4:
        if (r0 >= this.b.size()) goto L6;
        this.c.accept(this.b.valueAt(r0));
        r0 = r0 + 1;
        goto L4
    L6:
        this.a = -1;
        this.b.clear();
    }

    public void a(int r4) {
        int r0 = this.b.size() - 1;
    L3:
        if (r0 < 0) goto L8;
        if (r4 >= this.b.keyAt(r0)) goto L8;
        this.c.accept(this.b.valueAt(r0));
        this.b.removeAt(r0);
        r0 = r0 - 1;
    L8:
        if (this.b.size() <= 0) goto L10;
        int r5 = Math.min(this.a, this.b.size() - 1);
    L11:
        this.a = r5;
        return;
    L10:
        r5 = -1;
        goto L11
    }

    public void a(int r5, Object r6) {
        boolean r1 = false;
        if (this.a != (-1)) goto L10;
        if (this.b.size() != 0) goto L7;
        boolean r0 = true;
    L8:
        a1.b(r0);
        this.a = 0;
        goto L10
    L7:
        r0 = false;
    L10:
        if (this.b.size() <= 0) goto L17;
        SparseArray r2 = this.b;
        int r3 = r2.keyAt(r2.size() - 1);
        if (r5 < r3) goto L14;
        r1 = true;
    L14:
        a1.a(r1);
        if (r3 != r5) goto L17;
        p4 r4 = this.c;
        SparseArray r7 = this.b;
        r4.accept(r7.valueAt(r7.size() - 1));
    L17:
        this.b.append(r5, r6);
    }

    public Object b() {
        SparseArray r0 = this.b;
        return r0.valueAt(r0.size() - 1);
    }

    public void b(int r5) {
        int r0 = 0;
    L4:
        if (r0 >= (this.b.size() - 1)) goto L11;
        int r2 = r0 + 1;
        if (r5 < this.b.keyAt(r2)) goto L16;
        this.c.accept(this.b.valueAt(r0));
        this.b.removeAt(r0);
        int r1 = this.a;
        if (r1 <= 0) goto L10;
        this.a = r1 - 1;
    L10:
        r0 = r2;
        goto L4
    L16:
        return;
    }

    public Object c(int r3) {
        if (this.a != (-1)) goto L6;
        this.a = 0;
    L6:
        int r0 = this.a;
        if (r0 <= 0) goto L12;
        if (r3 >= this.b.keyAt(r0)) goto L12;
        this.a--;
    L12:
        if (this.a >= (this.b.size() - 1)) goto L17;
        if (r3 < this.b.keyAt(this.a + 1)) goto L17;
        this.a++;
    L17:
        return this.b.valueAt(this.a);
    }

    public boolean c() {
        if (this.b.size() != 0) goto L5;
        return true;
    L5:
        return false;
    }
}
