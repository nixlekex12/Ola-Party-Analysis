package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class b3 extends y1 {
    private int[] i;
    private int[] j;

    b3() {
    }

    @Override // com.applovin.impl.o1
    public void a(ByteBuffer r8) {
        int[] r0 = (int[]) a1.a(this.j);
        int r1 = r8.position();
        int r2 = r8.limit();
        ByteBuffer r3 = a(((r2 - r1) / this.b.d) * this.c.d);
    L3:
        if (r1 >= r2) goto L8;
        int r4 = r0.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L7;
        r3.putShort(r8.getShort((r0[r5] * 2) + r1));
        r5 = r5 + 1;
        goto L5
    L7:
        r1 = r1 + this.b.d;
        goto L3
    L8:
        r8.position(r2);
        r3.flip();
    }

    public void a(int[] r1) {
        this.i = r1;
    }

    @Override // com.applovin.impl.y1
    public o1.a b(o1.a r9) {
        int[] r0 = this.i;
        if (r0 != null) goto L7;
        return o1.a.e;
    L7:
        if (r9.c != 2) goto L28;
        if (r9.b == r0.length) goto L11;
        boolean r1 = true;
    L12:
        int r3 = 0;
    L14:
        if (r3 >= r0.length) goto L23;
        int r6 = r0[r3];
        if (r6 >= r9.b) goto L22;
        if (r6 == r3) goto L19;
        boolean r7 = true;
    L20:
        r1 = r1 | r7;
        r3 = r3 + 1;
        goto L14
    L19:
        r7 = false;
        goto L20
    L22:
        throw new o1.b(r9);
    L23:
        if (r1 == false) goto L26;
        return new o1.a(r9.a, r0.length, 2);
    L26:
        return o1.a.e;
    L11:
        r1 = false;
        goto L12
    L28:
        throw new o1.b(r9);
    }

    @Override // com.applovin.impl.y1
    protected void g() {
        this.j = this.i;
    }

    @Override // com.applovin.impl.y1
    protected void i() {
        this.j = null;
        this.i = null;
    }
}
