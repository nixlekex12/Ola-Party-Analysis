package com.applovin.impl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public abstract class y1 implements o1 {
    protected o1.a b;
    protected o1.a c;
    private o1.a d;
    private o1.a e;
    private ByteBuffer f;
    private ByteBuffer g;
    private boolean h;

    public y1() {
        ByteBuffer r0 = o1.a;
        this.f = r0;
        this.g = r0;
        o1.a r1 = o1.a.e;
        this.d = r1;
        this.e = r1;
        this.b = r1;
        this.c = r1;
    }

    @Override // com.applovin.impl.o1
    public final o1.a a(o1.a r1) {
        this.d = r1;
        this.e = b(r1);
        if (f() == false) goto L6;
        return this.e;
    L6:
        return o1.a.e;
    }

    protected final ByteBuffer a(int r2) {
        if (this.f.capacity() >= r2) goto L5;
        this.f = ByteBuffer.allocateDirect(r2).order(ByteOrder.nativeOrder());
    L6:
        ByteBuffer r3 = this.f;
        this.g = r3;
        return r3;
    L5:
        this.f.clear();
        goto L6
    }

    protected final boolean a() {
        return this.g.hasRemaining();
    }

    protected abstract o1.a b(o1.a r1);

    @Override // com.applovin.impl.o1
    public final void b() {
        this.g = o1.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        g();
    }

    @Override // com.applovin.impl.o1
    public boolean c() {
        if (this.h == true) goto L5;
    L7:
        return false;
    L5:
        if (this.g != o1.a) goto L7;
        return true;
    }

    @Override // com.applovin.impl.o1
    public ByteBuffer d() {
        ByteBuffer r0 = this.g;
        this.g = o1.a;
        return r0;
    }

    @Override // com.applovin.impl.o1
    public final void e() {
        this.h = true;
        h();
    }

    @Override // com.applovin.impl.o1
    public boolean f() {
        if (this.e == o1.a.e) goto L5;
        return true;
    L5:
        return false;
    }

    protected void g() {
    }

    protected void h() {
    }

    protected void i() {
    }

    @Override // com.applovin.impl.o1
    public final void reset() {
        b();
        this.f = o1.a;
        o1.a r0 = o1.a.e;
        this.d = r0;
        this.e = r0;
        this.b = r0;
        this.c = r0;
        i();
    }
}
