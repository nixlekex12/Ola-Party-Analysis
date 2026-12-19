package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class fh implements ep {
    private final o7 a;
    private final xg b;
    private int c;
    private int d;
    private io e;
    private boolean f;
    private boolean g;
    private boolean h;
    private int i;
    private int j;
    private boolean k;
    private long l;

    public fh(o7 r2) {
        this.a = r2;
        this.b = new xg(new byte[10]);
        this.c = 0;
    }

    private void a(int r1) {
        this.c = r1;
        this.d = 0;
    }

    private boolean a(yg r4, byte[] r5, int r6) {
        int r0 = Math.min(r4.a(), r6 - this.d);
        if (r0 > 0) goto L5;
        return true;
    L5:
        if (r5 != null) goto L7;
        r4.g(r0);
    L8:
        int r7 = this.d + r0;
        this.d = r7;
        if (r7 == r6) goto L13;
        return false;
    L13:
        return true;
    L7:
        r4.a(r5, this.d, r0);
        goto L8
    }

    private boolean b() {
        this.b.c(0);
        int r0 = this.b.a(24);
        if (r0 == 1) goto L6;
        kc.d("PesReader", "Unexpected start code prefix: " + r0);
        this.j = -1;
        return false;
    L6:
        this.b.d(8);
        int r1 = this.b.a(16);
        this.b.d(5);
        this.k = this.b.f();
        this.b.d(2);
        this.f = this.b.f();
        this.g = this.b.f();
        this.b.d(6);
        int r2 = this.b.a(8);
        this.i = r2;
        if (r1 != 0) goto L9;
    L8:
        this.j = -1;
    L12:
        return true;
    L9:
        int r3 = (r1 - 3) - r2;
        this.j = r3;
        if (r3 >= 0) goto L12;
        kc.d("PesReader", "Found negative packet payload size: " + this.j);
        goto L8
    }

    private void c() {
        this.b.c(0);
        this.l = -9223372036854775807L;
        if (this.f == false) goto L11;
        this.b.d(4);
        long r3 = ((long) this.b.a(3)) << 30;
        this.b.d(1);
        long r4 = r3 | ((long) (this.b.a(15) << 15));
        this.b.d(1);
        long r5 = r4 | ((long) this.b.a(15));
        this.b.d(1);
        if (this.h == false) goto L7;
    L9:
        this.l = this.e.b(r5);
        return;
    L7:
        if (this.g == false) goto L9;
        this.b.d(4);
        long r0 = ((long) this.b.a(3)) << 30;
        this.b.d(1);
        long r1 = r0 | ((long) (this.b.a(15) << 15));
        this.b.d(1);
        long r2 = r1 | ((long) this.b.a(15));
        this.b.d(1);
        this.e.b(r2);
        this.h = true;
        goto L9
    }

    @Override // com.applovin.impl.ep
    public final void a() {
        this.c = 0;
        this.d = 0;
        this.h = false;
        this.a.a();
    }

    @Override // com.applovin.impl.ep
    public void a(io r1, k8 r2, ep.d r3) {
        this.e = r1;
        this.a.a(r2, r3);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007a -> B:35:0x007c). Please report as a decompilation issue!!! */
    @Override // com.applovin.impl.ep
    public final void a(yg r8, int r9) {
        a1.b(this.e);
        if ((r9 & 1) == 0) goto L18;
        int r0 = this.c;
        if (r0 == 0) goto L16;
        if (r0 == 1) goto L16;
        if (r0 == 2) goto L15;
        if (r0 != 3) goto L14;
        if (this.j == (-1)) goto L35;
        kc.d("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
    L35:
        this.a.b();
        goto L16
    L14:
        throw new IllegalStateException();
    L15:
        kc.d("PesReader", "Unexpected start indicator reading extended header");
    L16:
        a(1);
    L18:
        if (r8.a() <= 0) goto L53;
        int r1 = this.c;
        if (r1 != 0) goto L21;
        r8.g(r8.a());
        goto L18
    L21:
        int r5 = 0;
        if (r1 != 1) goto L23;
        if (a(r8, this.b.a, 9) == false) goto L18;
        if (b() == false) goto L51;
        r5 = 2;
    L51:
        a(r5);
        goto L18
    L23:
        if (r1 != 2) goto L24;
        if (a(r8, this.b.a, Math.min(10, this.i)) == false) goto L18;
        if (a(r8, null, this.i) == false) goto L18;
        c();
        if (this.k == false) goto L45;
        r5 = 4;
    L45:
        r9 = r9 | r5;
        this.a.a(this.l, r9);
        a(3);
        goto L18
    L24:
        if (r1 != 3) goto L37;
        int r2 = r8.a();
        int r6 = this.j;
        if (r6 == (-1)) goto L29;
        r5 = r2 - r6;
    L29:
        if (r5 <= 0) goto L31;
        r2 = r2 - r5;
        r8.e(r8.d() + r2);
    L31:
        this.a.a(r8);
        int r7 = this.j;
        if (r7 == (-1)) goto L18;
        int r10 = r7 - r2;
        this.j = r10;
        if (r10 != 0) goto L18;
    L37:
        throw new IllegalStateException();
    }
}
