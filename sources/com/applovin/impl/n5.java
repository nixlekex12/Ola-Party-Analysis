package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class n5 extends j2 {
    public final y4 b;
    public ByteBuffer c;
    public boolean d;
    public long f;
    public ByteBuffer g;
    private final int h;
    private final int i;

    public static final class a extends IllegalStateException {
        public final int a;
        public final int b;

        public a(int r3, int r4) {
            super("Buffer too small (" + r3 + " < " + r4 + ")");
            this.a = r3;
            this.b = r4;
        }
    }

    public n5(int r2) {
        this(r2, 0);
    }

    public n5(int r2, int r3) {
        this.b = new y4();
        this.h = r2;
        this.i = r3;
    }

    private ByteBuffer f(int r3) {
        int r0 = this.h;
        if (r0 != 1) goto L7;
        return ByteBuffer.allocate(r3);
    L7:
        if (r0 == 2) goto L9;
        ByteBuffer r1 = this.c;
        if (r1 != null) goto L13;
        int r2 = 0;
    L15:
        throw new a(r2, r3);
    L13:
        r2 = r1.capacity();
        goto L15
    L9:
        return ByteBuffer.allocateDirect(r3);
    }

    public static n5 i() {
        return new n5(0);
    }

    @Override // com.applovin.impl.j2
    public void b() {
        super.b();
        ByteBuffer r0 = this.c;
        if (r0 == null) goto L5;
        r0.clear();
    L5:
        ByteBuffer r1 = this.g;
        if (r1 == null) goto L8;
        r1.clear();
    L8:
        this.d = false;
    }

    public final void g() {
        ByteBuffer r0 = this.c;
        if (r0 == null) goto L5;
        r0.flip();
    L5:
        ByteBuffer r1 = this.g;
        if (r1 == null) goto L9;
        r1.flip();
        return;
    }

    public void g(int r4) {
        int r5 = r4 + this.i;
        ByteBuffer r0 = this.c;
        if (r0 != null) goto L6;
        this.c = f(r5);
        return;
    L6:
        int r1 = r0.capacity();
        int r2 = r0.position();
        int r6 = r5 + r2;
        if (r1 < r6) goto L10;
        this.c = r0;
        return;
    L10:
        ByteBuffer r7 = f(r6);
        r7.order(r0.order());
        if (r2 <= 0) goto L13;
        r0.flip();
        r7.put(r0);
    L13:
        this.c = r7;
    }

    public void h(int r2) {
        ByteBuffer r0 = this.g;
        if (r0 != null) goto L5;
    L8:
        this.g = ByteBuffer.allocate(r2);
        return;
    L5:
        if (r0.capacity() < r2) goto L8;
        this.g.clear();
    }

    public final boolean h() {
        return d(1073741824);
    }
}
