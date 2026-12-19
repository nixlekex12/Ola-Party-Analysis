package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class qk extends ak {
    private final yg a;
    private final xg b;
    private io c;

    public qk() {
        this.a = new yg();
        this.b = new xg();
    }

    @Override // com.applovin.impl.ak
    protected we a(ze r7, ByteBuffer r8) {
        io r0 = this.c;
        if (r0 != null) goto L5;
    L6:
        io r1 = new io(r7.f);
        this.c = r1;
        r1.a(r7.f - r7.j);
    L7:
        byte[] r9 = r8.array();
        int r10 = r8.limit();
        this.a.a(r9, r10);
        this.b.a(r9, r10);
        this.b.d(39);
        long r2 = (((long) this.b.a(1)) << 32) | ((long) this.b.a(32));
        this.b.d(20);
        int r11 = this.b.a(12);
        int r3 = this.b.a(8);
        we.b r4 = null;
        this.a.g(14);
        if (r3 != 0) goto L10;
        r4 = new sk();
    L24:
        if (r4 != null) goto L27;
        return new we(new we.b[0]);
    L27:
        return new we(new we.b[]{r4});
    L10:
        if (r3 != 255) goto L12;
        r4 = vh.a(this.a, r11, r2);
        goto L24
    L12:
        if (r3 != 4) goto L14;
        r4 = tk.a(this.a);
        goto L24
    L14:
        if (r3 != 5) goto L16;
        r4 = rk.a(this.a, r2, this.c);
        goto L24
    L16:
        if (r3 != 6) goto L24;
        r4 = eo.a(this.a, r2, this.c);
        goto L24
    L5:
        if (r7.j == r0.c()) goto L7;
        goto L6
    }
}
