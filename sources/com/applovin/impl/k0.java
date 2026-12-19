package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements o7 {
    private static final byte[] v = null;
    private final boolean a;
    private final xg b;
    private final yg c;
    private final String d;
    private String e;
    private ro f;
    private ro g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private long q;
    private int r;
    private long s;
    private ro t;
    private long u;

    static {
        v = new byte[]{73, 68, 51};
    }

    public k0(boolean r2) {
        this(r2, null);
    }

    public k0(boolean r4, String r5) {
        this.b = new xg(new byte[7]);
        this.c = new yg(Arrays.copyOf(v, 10));
        i();
        this.m = -1;
        this.n = -1;
        this.q = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.a = r4;
        this.d = r5;
    }

    private void a(ro r2, long r3, int r5, int r6) {
        this.h = 4;
        this.i = r5;
        this.t = r2;
        this.u = r3;
        this.r = r6;
    }

    private boolean a(byte r1, byte r2) {
        return a(((r1 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    public static boolean a(int r1) {
        if ((r1 & 65526) != 65520) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean a(yg r9, int r10) {
        r9.f(r10 + 1);
        if (b(r9, this.b.a, 1) == true) goto L5;
        return false;
    L5:
        this.b.c(4);
        int r0 = this.b.a(1);
        int r4 = this.m;
        if (r4 == (-1)) goto L10;
        if (r0 == r4) goto L10;
        return false;
    L10:
        if (this.n == (-1)) goto L19;
        if (b(r9, this.b.a, 1) == true) goto L14;
        return true;
    L14:
        this.b.c(2);
        if (this.b.a(4) == this.n) goto L17;
        return false;
    L17:
        r9.f(r10 + 2);
    L19:
        if (b(r9, this.b.a, 4) == true) goto L21;
        return true;
    L21:
        this.b.c(14);
        int r3 = this.b.a(13);
        if (r3 >= 7) goto L24;
        return false;
    L24:
        byte[] r5 = r9.c();
        int r11 = r9.e();
        int r12 = r10 + r3;
        if (r12 < r11) goto L27;
        return true;
    L27:
        byte r6 = r5[r12];
        if (r6 != (-1)) goto L40;
        int r13 = r12 + 1;
        if (r13 != r11) goto L33;
        return true;
    L33:
        if (a((byte) -1, r5[r13]) == true) goto L35;
    L37:
        return false;
    L35:
        if (((r5[r13] & 8) >> 3) != r0) goto L37;
        return true;
    L40:
        if (r6 == 73) goto L42;
        return false;
    L42:
        int r1 = r12 + 1;
        if (r1 != r11) goto L46;
        return true;
    L46:
        if (r5[r1] == 68) goto L48;
        return false;
    L48:
        int r14 = r12 + 2;
        if (r14 != r11) goto L52;
        return true;
    L52:
        if (r5[r14] == 51) goto L57;
        return false;
    L57:
        return true;
    }

    private boolean a(yg r3, byte[] r4, int r5) {
        int r0 = Math.min(r3.a(), r5 - this.i);
        r3.a(r4, this.i, r0);
        int r6 = this.i + r0;
        this.i = r6;
        if (r6 != r5) goto L5;
        return true;
    L5:
        return false;
    }

    private void b(yg r3) {
        if (r3.a() != 0) goto L5;
        return;
    L5:
        this.b.a[0] = r3.c()[r3.d()];
        this.b.c(2);
        int r4 = this.b.a(4);
        int r0 = this.n;
        if (r0 == (-1)) goto L11;
        if (r4 == r0) goto L11;
        g();
        return;
    L11:
        if (this.l == true) goto L13;
        this.l = true;
        this.m = this.o;
        this.n = r4;
    L13:
        j();
    }

    private boolean b(yg r3, byte[] r4, int r5) {
        if (r3.a() >= r5) goto L5;
        return false;
    L5:
        r3.a(r4, 0, r5);
        return true;
    }

    private void c() {
        a1.a(this.f);
        yp.a(this.t);
        yp.a(this.g);
    }

    private void c(yg r10) {
        byte[] r0 = r10.c();
        int r1 = r10.d();
        int r2 = r10.e();
    L3:
        if (r1 >= r2) goto L40;
        int r3 = r1 + 1;
        byte r4 = r0[r1];
        int r5 = r4 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (this.j == 512) goto L7;
    L22:
        int r6 = this.j;
        int r7 = r5 | r6;
        if (r7 == 329) goto L37;
        if (r7 == 511) goto L36;
        if (r7 == 836) goto L35;
        if (r7 == 1075) goto L33;
        if (r6 != 256) goto L32;
    L39:
        r1 = r3;
        goto L3
    L32:
        this.j = 256;
        goto L3
    L33:
        k();
        r10.f(r3);
        return;
    L35:
        int r8 = Segment.SHARE_MINIMUM;
    L38:
        this.j = r8;
        goto L39
    L36:
        this.j = 512;
        goto L39
    L37:
        r8 = 768;
        goto L38
    L7:
        if (a((byte) -1, (byte) r5) == false) goto L22;
        if (this.l == true) goto L12;
        if (a(r10, r1 - 1) == false) goto L22;
    L12:
        this.o = (r4 & 8) >> 3;
        boolean r9 = true;
        if ((r4 & 1) == 0) goto L16;
        r9 = false;
    L16:
        this.k = r9;
        if (this.l == true) goto L19;
        h();
    L20:
        r10.f(r3);
        return;
    L19:
        j();
        goto L20
    L40:
        r10.f(r1);
    }

    private void d(yg r8) {
        int r0 = Math.min(r8.a(), this.r - this.i);
        this.t.a(r8, r0);
        int r9 = this.i + r0;
        this.i = r9;
        int r4 = this.r;
        if (r9 != r4) goto L9;
        long r1 = this.s;
        if (r1 == (-9223372036854775807L)) goto L7;
        this.t.a(r1, 1, r4, 0, null);
        this.s += this.u;
    L7:
        i();
        return;
    }

    private void e() {
        this.b.c(0);
        if (this.p == true) goto L9;
        int r1 = 2;
        int r0 = this.b.a(2) + 1;
        if (r0 == 2) goto L7;
        kc.d("AdtsReader", "Detected audio object type: " + r0 + ", but assuming AAC LC.");
    L8:
        this.b.d(5);
        byte[] r2 = a.a(r1, this.n, this.b.a(3));
        a.b r3 = a.a(r2);
        d9 r4 = new d9.b().c(this.e).f("audio/mp4a-latm").a(r3.c).c(r3.b).n(r3.a).a(Collections.singletonList(r2)).e(this.d).a();
        this.q = 1024000000 / ((long) r4.A);
        this.f.a(r4);
        this.p = true;
    L10:
        this.b.d(4);
        int r5 = this.b.a(13);
        int r6 = r5 - 7;
        if (this.k == false) goto L13;
        r6 = r5 - 9;
    L13:
        a(this.f, this.q, 0, r6);
        return;
    L7:
        r1 = r0;
        goto L8
    L9:
        this.b.d(10);
        goto L10
    }

    private void f() {
        this.g.a(this.c, 10);
        this.c.f(6);
        a(this.g, 0, 10, this.c.v() + 10);
    }

    private void g() {
        this.l = false;
        i();
    }

    private void h() {
        this.h = 1;
        this.i = 0;
    }

    private void i() {
        this.h = 0;
        this.i = 0;
        this.j = 256;
    }

    private void j() {
        this.h = 3;
        this.i = 0;
    }

    private void k() {
        this.h = 2;
        this.i = v.length;
        this.r = 0;
        this.c.f(0);
    }

    @Override // com.applovin.impl.o7
    public void a() {
        this.s = -9223372036854775807L;
        g();
    }

    @Override // com.applovin.impl.o7
    public void a(long r3, int r5) {
        if (r3 == (-9223372036854775807L)) goto L6;
        this.s = r3;
        return;
    }

    @Override // com.applovin.impl.o7
    public void a(k8 r3, ep.d r4) {
        r4.a();
        this.e = r4.b();
        ro r0 = r3.a(r4.c(), 1);
        this.f = r0;
        this.t = r0;
        if (this.a == false) goto L5;
        r4.a();
        ro r5 = r3.a(r4.c(), 5);
        this.g = r5;
        r5.a(new d9.b().c(r4.b()).f("application/id3").a());
        return;
    L5:
        this.g = new g7();
    }

    @Override // com.applovin.impl.o7
    public void a(yg r3) {
        c();
    L4:
        if (r3.a() <= 0) goto L30;
        int r0 = this.h;
        if (r0 != 0) goto L8;
        c(r3);
        goto L4
    L8:
        if (r0 != 1) goto L10;
        b(r3);
        goto L4
    L10:
        if (r0 != 2) goto L12;
        if (a(r3, this.c.c(), 10) == false) goto L4;
        f();
        goto L4
    L12:
        if (r0 != 3) goto L14;
        if (this.k == false) goto L21;
        int r1 = 7;
    L23:
        if (a(r3, this.b.a, r1) == false) goto L4;
        e();
        goto L4
    L21:
        r1 = 5;
        goto L23
    L14:
        if (r0 != 4) goto L17;
        d(r3);
        goto L4
    L17:
        throw new IllegalStateException();
    }

    @Override // com.applovin.impl.o7
    public void b() {
    }

    public long d() {
        return this.q;
    }
}
