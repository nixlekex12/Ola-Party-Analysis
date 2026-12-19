package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
final class pr implements ej {
    private final nr a;
    private final int b;
    private final long c;
    private final long d;
    private final long e;

    public pr(nr r1, int r2, long r3, long r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        long r6 = (r5 - r3) / ((long) r1.e);
        this.d = r6;
        this.e = c(r6);
    }

    private long c(long r9) {
        return yp.c(r9 * ((long) this.b), 1000000, this.a.c);
    }

    @Override // com.applovin.impl.ej
    public ej.a b(long r11) {
        long r0 = yp.b((((long) this.a.c) * r11) / (((long) this.b) * 1000000), 0, this.d - 1);
        long r4 = this.c + (((long) this.a.e) * r0);
        long r6 = c(r0);
        gj r8 = new gj(r6, r4);
        if (r6 >= r11) goto L10;
        if (r0 == (this.d - 1)) goto L10;
        long r1 = r0 + 1;
        long r12 = this.c + (((long) this.a.e) * r1);
        return new ej.a(r8, new gj(c(r1), r12));
    L10:
        return new ej.a(r8);
    }

    @Override // com.applovin.impl.ej
    public boolean b() {
        return true;
    }

    @Override // com.applovin.impl.ej
    public long d() {
        return this.e;
    }
}
