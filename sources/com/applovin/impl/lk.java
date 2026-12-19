package com.applovin.impl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class lk implements o1 {
    private int b;
    private float c;
    private float d;
    private o1.a e;
    private o1.a f;
    private o1.a g;
    private o1.a h;
    private boolean i;
    private kk j;
    private ByteBuffer k;
    private ShortBuffer l;
    private ByteBuffer m;
    private long n;
    private long o;
    private boolean p;

    public lk() {
        this.c = 1.0f;
        this.d = 1.0f;
        o1.a r0 = o1.a.e;
        this.e = r0;
        this.f = r0;
        this.g = r0;
        this.h = r0;
        ByteBuffer r1 = o1.a;
        this.k = r1;
        this.l = r1.asShortBuffer();
        this.m = r1;
        this.b = -1;
    }

    public long a(long r16) {
        if (this.o < 1024) goto L10;
        long r7 = this.n - ((long) ((kk) a1.a(this.j)).c());
        int r1 = this.h.a;
        int r2 = this.g.a;
        if (r1 != r2) goto L8;
        return yp.c(r16, r7, this.o);
    L8:
        return yp.c(r16, r7 * ((long) r1), this.o * ((long) r2));
    L10:
        return (long) (((double) this.c) * r16);
    }

    @Override // com.applovin.impl.o1
    public o1.a a(o1.a r4) {
        if (r4.c != 2) goto L10;
        int r0 = this.b;
        if (r0 != (-1)) goto L7;
        r0 = r4.a;
    L7:
        this.e = r4;
        o1.a r2 = new o1.a(r0, r4.b, 2);
        this.f = r2;
        this.i = true;
        return r2;
    L10:
        throw new o1.b(r4);
    }

    public void a(float r2) {
        if (this.d == r2) goto L6;
        this.d = r2;
        this.i = true;
        return;
    }

    @Override // com.applovin.impl.o1
    public void a(ByteBuffer r8) {
        if (r8.hasRemaining() == true) goto L5;
        return;
    L5:
        kk r0 = (kk) a1.a(this.j);
        ShortBuffer r1 = r8.asShortBuffer();
        int r2 = r8.remaining();
        this.n += (long) r2;
        r0.b(r1);
        r8.position(r8.position() + r2);
    }

    @Override // com.applovin.impl.o1
    public void b() {
        if (f() == false) goto L10;
        o1.a r0 = this.e;
        this.g = r0;
        o1.a r1 = this.f;
        this.h = r1;
        if (this.i == false) goto L7;
        this.j = new kk(r0.a, r0.b, this.c, this.d, r1.a);
        goto L10
    L7:
        kk r2 = this.j;
        if (r2 == null) goto L10;
        r2.a();
    L10:
        this.m = o1.a;
        this.n = 0;
        this.o = 0;
        this.p = false;
    }

    public void b(float r2) {
        if (this.c == r2) goto L6;
        this.c = r2;
        this.i = true;
        return;
    }

    @Override // com.applovin.impl.o1
    public boolean c() {
        if (this.p == false) goto L9;
        kk r0 = this.j;
        if (r0 != null) goto L7;
    L8:
        return true;
    L7:
        if (r0.b() == 0) goto L8;
    L9:
        return false;
    }

    @Override // com.applovin.impl.o1
    public ByteBuffer d() {
        kk r0 = this.j;
        if (r0 == null) goto L11;
        int r1 = r0.b();
        if (r1 <= 0) goto L11;
        if (this.k.capacity() >= r1) goto L9;
        ByteBuffer r2 = ByteBuffer.allocateDirect(r1).order(ByteOrder.nativeOrder());
        this.k = r2;
        this.l = r2.asShortBuffer();
    L10:
        r0.a(this.l);
        this.o += (long) r1;
        this.k.limit(r1);
        this.m = this.k;
        goto L11
    L9:
        this.k.clear();
        this.l.clear();
    L11:
        ByteBuffer r3 = this.m;
        this.m = o1.a;
        return r3;
    }

    @Override // com.applovin.impl.o1
    public void e() {
        kk r0 = this.j;
        if (r0 == null) goto L5;
        r0.e();
    L5:
        this.p = true;
    }

    @Override // com.applovin.impl.o1
    public boolean f() {
        if (this.f.a != (-1)) goto L5;
    L11:
        return false;
    L5:
        if (Math.abs(this.c - 1.0f) < 1.0E-4f) goto L7;
    L10:
        return true;
    L7:
        if (Math.abs(this.d - 1.0f) >= 1.0E-4f) goto L10;
        if (this.f.a == this.e.a) goto L11;
        goto L10
    }

    @Override // com.applovin.impl.o1
    public void reset() {
        this.c = 1.0f;
        this.d = 1.0f;
        o1.a r0 = o1.a.e;
        this.e = r0;
        this.f = r0;
        this.g = r0;
        this.h = r0;
        ByteBuffer r1 = o1.a;
        this.k = r1;
        this.l = r1.asShortBuffer();
        this.m = r1;
        this.b = -1;
        this.i = false;
        this.j = null;
        this.n = 0;
        this.o = 0;
        this.p = false;
    }
}
