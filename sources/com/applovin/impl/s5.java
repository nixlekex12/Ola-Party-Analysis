package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class s5 implements r4 {
    private final long a;
    private final long b;
    private final boolean c;

    public s5() {
        this.b = -9223372036854775807L;
        this.a = -9223372036854775807L;
        this.c = false;
    }

    private static void a(nh r5, long r6) {
        long r0 = r5.getCurrentPosition() + r6;
        long r7 = r5.getDuration();
        if (r7 == (-9223372036854775807L)) goto L5;
        r0 = Math.min(r0, r7);
    L5:
        r5.a(Math.max(r0, 0));
    }

    @Override // com.applovin.impl.r4
    public boolean a() {
        if (this.c == true) goto L5;
    L8:
        return true;
    L5:
        if (this.b > 0) goto L8;
        return false;
    }

    @Override // com.applovin.impl.r4
    public boolean a(nh r1) {
        r1.u();
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean a(nh r1, int r2) {
        r1.a(r2);
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean a(nh r1, int r2, long r3) {
        r1.a(r2, r3);
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean a(nh r1, boolean r2) {
        r1.b(r2);
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean b() {
        if (this.c == true) goto L5;
    L8:
        return true;
    L5:
        if (this.a > 0) goto L8;
        return false;
    }

    @Override // com.applovin.impl.r4
    public boolean b(nh r1) {
        r1.b();
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean b(nh r1, boolean r2) {
        r1.a(r2);
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean c(nh r3) {
        if (this.c == true) goto L6;
        r3.B();
        return true;
    L6:
        if (b() == true) goto L8;
        return true;
    L8:
        if (r3.y() == false) goto L14;
        a(r3, -this.a);
        return true;
    L14:
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean d(nh r3) {
        if (this.c == true) goto L6;
        r3.w();
        return true;
    L6:
        if (a() == true) goto L8;
        return true;
    L8:
        if (r3.y() == false) goto L14;
        a(r3, this.b);
        return true;
    L14:
        return true;
    }

    @Override // com.applovin.impl.r4
    public boolean e(nh r1) {
        r1.D();
        return true;
    }
}
