package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class wa implements o7 {
    private final yg a;
    private ro b;
    private boolean c;
    private long d;
    private int e;
    private int f;

    public wa() {
        this.a = new yg(10);
        this.d = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.c = false;
        this.d = -9223372036854775807L;
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if ((r5 & 4) != 0) goto L5;
        return;
    L5:
        this.c = true;
        if (r3 == (-9223372036854775807L)) goto L8;
        this.d = r3;
    L8:
        this.e = 0;
        this.f = 0;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r3, ep.d r4) {
        r4.a();
        ro r5 = r3.a(r4.c(), 5);
        this.b = r5;
        r5.a(new d9.b().c(r4.b()).f("application/id3").a());
    }

    @Override // com.applovin.impl.o7
    public void a(yg r8) {
        a1.b(this.b);
        if (this.c == true) goto L5;
        return;
    L5:
        int r0 = r8.a();
        int r1 = this.f;
        if (r1 >= 10) goto L19;
        int r2 = Math.min(r0, 10 - r1);
        System.arraycopy(r8.c(), r8.d(), this.a.c(), this.f, r2);
        if ((this.f + r2) != 10) goto L19;
        this.a.f(0);
        if (73 == this.a.w()) goto L12;
    L17:
        kc.d("Id3Reader", "Discarding invalid ID3 tag");
        this.c = false;
        return;
    L12:
        if (68 != this.a.w()) goto L17;
        if (51 != this.a.w()) goto L17;
        this.a.g(3);
        this.e = this.a.v() + 10;
    L19:
        int r3 = Math.min(r0, this.e - this.f);
        this.b.a(r8, r3);
        this.f += r3;
    }

    @Override // com.applovin.impl.o7
    public void b() {
        a1.b(this.b);
        if (this.c == false) goto L14;
        int r5 = this.e;
        if (r5 != 0) goto L7;
        return;
    L7:
        if (this.f != r5) goto L16;
        long r2 = this.d;
        if (r2 == (-9223372036854775807L)) goto L12;
        this.b.a(r2, 1, r5, 0, null);
    L12:
        this.c = false;
        return;
    L16:
        return;
    }
}
