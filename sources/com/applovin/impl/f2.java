package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class f2 extends n5 {
    private long j;
    private int k;
    private int l;

    public f2() {
        super(2);
        this.l = 32;
    }

    private boolean b(n5 r5) {
        if (m() == true) goto L6;
        return true;
    L6:
        if (this.k < this.l) goto L9;
        return false;
    L9:
        if (r5.d() == d()) goto L11;
        return false;
    L11:
        ByteBuffer r6 = r5.c;
        if (r6 == null) goto L18;
        ByteBuffer r0 = this.c;
        if (r0 == null) goto L18;
        if ((r0.position() + r6.remaining()) <= 3072000) goto L18;
        return false;
    L18:
        return true;
    }

    public boolean a(n5 r5) {
        a1.a(!r5.h());
        a1.a(!r5.c());
        a1.a(!r5.e());
        if (b(r5) == true) goto L6;
        return false;
    L6:
        int r0 = this.k;
        this.k = r0 + 1;
        if (r0 != 0) goto L12;
        this.f = r5.f;
        if (r5.f() == false) goto L12;
        e(1);
    L12:
        if (r5.d() == false) goto L14;
        e(Integer.MIN_VALUE);
    L14:
        ByteBuffer r1 = r5.c;
        if (r1 == null) goto L17;
        g(r1.remaining());
        this.c.put(r1);
    L17:
        this.j = r5.f;
        return true;
    }

    @Override // com.applovin.impl.n5, com.applovin.impl.j2
    public void b() {
        super.b();
        this.k = 0;
    }

    public void i(int r2) {
        if (r2 <= 0) goto L4;
        boolean r0 = true;
    L5:
        a1.a(r0);
        this.l = r2;
        return;
    L4:
        r0 = false;
        goto L5
    }

    public long j() {
        return this.f;
    }

    public long k() {
        return this.j;
    }

    public int l() {
        return this.k;
    }

    public boolean m() {
        if (this.k <= 0) goto L5;
        return true;
    L5:
        return false;
    }
}
