package com.applovin.impl;

import com.inmobi.commons.core.configs.CrashConfig;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class h6 implements gg {
    private final fg a;
    private final long b;
    private final long c;
    private final dl d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;
    private long k;
    private long l;

    static /* synthetic */ class a {
    }

    private final class b implements ej {
        final /* synthetic */ h6 a;

        private b(h6 r1) {
            this.a = r1;
        }

        /* synthetic */ b(h6 r1, a r2) {
            this(r1);
        }

        @Override // com.applovin.impl.ej
        public ej.a b(long r11) {
            long r0 = h6.a(this.a).b(r11);
            return new ej.a(new gj(r11, yp.b((h6.b(this.a) + ((r0 * (h6.c(this.a) - h6.b(this.a))) / h6.d(this.a))) - CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, h6.b(this.a), h6.c(this.a) - 1)));
        }

        @Override // com.applovin.impl.ej
        public boolean b() {
            return true;
        }

        @Override // com.applovin.impl.ej
        public long d() {
            return h6.a(this.a).a(h6.d(this.a));
        }
    }

    public h6(dl r5, long r6, long r8, long r10, long r12, boolean r14) {
        if (r6 >= 0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        a1.a(r1);
        this.d = r5;
        this.b = r6;
        this.c = r8;
        if (r10 == (r8 - r6)) goto L13;
        if (r14 == true) goto L13;
        this.e = 0;
    L14:
        this.a = new fg();
        return;
    L13:
        this.f = r12;
        this.e = 4;
        goto L14
    L5:
        if (r8 <= r6) goto L7;
        r1 = true;
        goto L8
    }

    static /* synthetic */ dl a(h6 r0) {
        return r0.d;
    }

    static /* synthetic */ long b(h6 r2) {
        return r2.b;
    }

    private long b(j8 r18) {
        if (this.i != this.j) goto L5;
        return -1;
    L5:
        long r2 = r18.f();
        if (this.a.a(r18, this.j) == true) goto L12;
        long r4 = this.i;
        if (r4 == r2) goto L11;
        return r4;
    L11:
        throw new IOException("No ogg page can be found.");
    L12:
        this.a.a(r18, false);
        r18.b();
        long r5 = this.h;
        fg r8 = this.a;
        long r9 = r8.c;
        long r6 = r5 - r9;
        int r11 = r8.h + r8.i;
        if (0 > r6) goto L18;
        if (r6 >= 72000) goto L18;
        return -1;
    L18:
        if (r6 >= 0) goto L20;
        this.j = r2;
        this.l = r9;
    L21:
        long r3 = this.j;
        long r7 = this.i;
        if ((r3 - r7) >= 100000) goto L25;
        this.j = r7;
        return r7;
    L25:
        long r10 = r11;
        if (r6 > 0) goto L28;
        long r12 = 2;
    L29:
        long r13 = r18.f() - (r10 * r12);
        long r1 = this.j;
        long r14 = this.i;
        return yp.b(r13 + ((r6 * (r1 - r14)) / (this.l - this.k)), r14, r1 - 1);
    L28:
        r12 = 1;
        goto L29
    L20:
        this.i = r18.f() + ((long) r11);
        this.k = this.a.c;
        goto L21
    }

    static /* synthetic */ long c(h6 r2) {
        return r2.c;
    }

    static /* synthetic */ long d(h6 r2) {
        return r2.f;
    }

    private void d(j8 r7) {
    L2:
        this.a.a(r7);
        this.a.a(r7, false);
        fg r0 = this.a;
        if (r0.c > this.h) goto L4;
        r7.a(r0.h + r0.i);
        this.i = r7.f();
        this.k = this.a.c;
        goto L2
    L4:
        r7.b();
    }

    @Override // com.applovin.impl.gg
    public long a(j8 r8) {
        int r0 = this.e;
        if (r0 == 0) goto L18;
        if (r0 != 1) goto L6;
    L21:
        this.f = c(r8);
        this.e = 4;
        return this.g;
    L6:
        if (r0 == 2) goto L12;
        if (r0 == 3) goto L16;
        if (r0 != 4) goto L11;
        return -1;
    L11:
        throw new IllegalStateException();
    L16:
        d(r8);
        this.e = 4;
        return -(this.k + 2);
    L12:
        long r1 = b(r8);
        if (r1 == (-1)) goto L15;
        return r1;
    L15:
        this.e = 3;
        goto L16
    L18:
        long r3 = r8.f();
        this.g = r3;
        this.e = 1;
        long r2 = this.c - 65307;
        if (r2 <= r3) goto L21;
        return r2;
    }

    @Override // com.applovin.impl.gg
    public /* bridge */ /* synthetic */ ej a() {
        return b();
    }

    @Override // com.applovin.impl.gg
    public void a(long r11) {
        this.h = yp.b(r11, 0, this.f - 1);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0;
        this.l = this.f;
    }

    public b b() {
        a r2 = null;
        if (this.f != 0) goto L5;
        return null;
    L5:
        return new b(this, r2);
    }

    long c(j8 r8) {
        this.a.a();
        if (this.a.a(r8) == false) goto L17;
        this.a.a(r8, false);
        fg r0 = this.a;
        r8.a(r0.h + r0.i);
    L5:
        long r1 = this.a.c;
        fg r2 = this.a;
        if ((r2.b & 4) == 4) goto L15;
        if (r2.a(r8) == false) goto L15;
        if (r8.f() >= this.c) goto L15;
        if (this.a.a(r8, true) == false) goto L15;
        fg r3 = this.a;
        if (l8.a(r8, r3.h + r3.i) == true) goto L5;
    L15:
        return r1;
    L17:
        throw new EOFException();
    }
}
