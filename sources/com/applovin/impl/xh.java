package com.applovin.impl;

import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class xh implements rd, k8, jc.b, jc.f, xi.d {
    private static final Map N = null;
    private static final d9 O = null;
    private long A;
    private boolean B;
    private int C;
    private boolean D;
    private boolean E;
    private int F;
    private long G;
    private long H;
    private long I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f832J;
    private int K;
    private boolean L;
    private boolean M;
    private final Uri a;
    private final g5 b;
    private final z6 c;
    private final hc d;
    private final xd.a f;
    private final y6.a g;
    private final b h;
    private final n0 i;
    private final String j;
    private final long k;
    private final jc l;
    private final wh m;
    private final a4 n;
    private final Runnable o;
    private final Runnable p;
    private final Handler q;
    private rd.a r;
    private ra s;
    private xi[] t;
    private d[] u;
    private boolean v;
    private boolean w;
    private boolean x;
    private e y;
    private ej z;

    final class a implements jc.e, pa.a {
        private final long a;
        private final Uri b;
        private final cl c;
        private final wh d;
        private final k8 e;
        private final a4 f;
        private final qh g;
        private volatile boolean h;
        private boolean i;
        private long j;
        private j5 k;
        private long l;
        private ro m;
        private boolean n;
        final /* synthetic */ xh o;

        public a(xh r1, Uri r2, g5 r3, wh r4, k8 r5, a4 r6) {
            this.o = r1;
            this.b = r2;
            this.c = new cl(r3);
            this.d = r4;
            this.e = r5;
            this.f = r6;
            this.g = new qh();
            this.i = true;
            this.l = -1;
            this.a = ic.a();
            this.k = a(0);
        }

        static /* synthetic */ cl a(a r0) {
            return r0.c;
        }

        private j5 a(long r3) {
            return new j5.b().a(this.b).a(r3).a(xh.d(this.o)).a(6).a(xh.i()).a();
        }

        private void a(long r2, long r4) {
            this.g.a = r2;
            this.j = r4;
            this.i = true;
            this.n = false;
        }

        static /* synthetic */ void a(a r0, long r1, long r3) {
            r0.a(r1, r3);
        }

        static /* synthetic */ long b(a r2) {
            return r2.a;
        }

        static /* synthetic */ j5 c(a r0) {
            return r0.k;
        }

        static /* synthetic */ long d(a r2) {
            return r2.j;
        }

        static /* synthetic */ long e(a r2) {
            return r2.l;
        }

        @Override // com.applovin.impl.jc.e
        public void a() {
            int r2 = 0;
        L3:
            if (r2 != 0) goto L44;
            if (this.h == true) goto L59;
            long r13 = this.g.a;     // Catch: Throwable -> L37
            j5 r6 = a(r13);     // Catch: Throwable -> L37
            this.k = r6;     // Catch: Throwable -> L37
            long r7 = this.c.a(r6);     // Catch: Throwable -> L37
            this.l = r7;     // Catch: Throwable -> L37
            if (r7 == (-1)) goto L10;
            this.l = r7 + r13;     // Catch: Throwable -> L37
        L10:
            xh.a(this.o, ra.a(this.c.e()));     // Catch: Throwable -> L37
            e5 r8 = this.c;     // Catch: Throwable -> L37
            if (xh.e(this.o) != null) goto L13;
        L15:
            wh r9 = this.d;     // Catch: Throwable -> L37
            long r4 = r13;
            r9.a(r8, this.b, this.c.e(), r13, this.l, this.e);     // Catch: Throwable -> L37
            if (xh.e(this.o) == null) goto L19;
            this.d.c();     // Catch: Throwable -> L37
        L19:
            if (this.i == false) goto L21;
            this.d.a(r4, this.j);     // Catch: Throwable -> L37
            this.i = false;     // Catch: Throwable -> L37
        L21:
            long r14 = r4;
        L22:
            if (r2 != 0) goto L31;
            if (this.h == true) goto L31;
            this.f.a();     // Catch: InterruptedException -> L29 Throwable -> L37
            r2 = this.d.a(this.g);     // Catch: Throwable -> L37
            r4 = this.d.b();     // Catch: Throwable -> L37
            if (r4 <= (xh.f(this.o) + r14)) goto L22;
            this.f.c();     // Catch: Throwable -> L37
            xh.b(this.o).post(xh.a(this.o));     // Catch: Throwable -> L37
            goto L21
        L30:
            throw new InterruptedIOException();     // Catch: Throwable -> L37
        L31:
            if (r2 != 1) goto L34;
            r2 = 0;
        L36:
            yp.a(this.c);
            goto L3
        L34:
            if (this.d.b() == (-1)) goto L36;
            qh r3 = this.g;
            r3.a = this.d.b();
            goto L36
        L13:
            if (xh.e(this.o).g == (-1)) goto L15;
            r8 = new pa(this.c, xh.e(this.o).g, this);     // Catch: Throwable -> L37
            ro r10 = this.o.o();     // Catch: Throwable -> L37
            this.m = r10;     // Catch: Throwable -> L37
            r10.a(xh.j());     // Catch: Throwable -> L37
        L37:
            th = move-exception;
            if (r2 != 1) goto L40;
        L42:
            yp.a(this.c);
            throw th;
        L40:
            if (this.d.b() == (-1)) goto L42;
            qh r5 = this.g;
            r5.a = this.d.b();
            goto L42
        L59:
            return;
        }

        @Override // com.applovin.impl.pa.a
        public void a(yg r10) {
            if (this.n == true) goto L5;
            long r0 = this.j;
        L6:
            long r3 = r0;
            int r6 = r10.a();
            ro r2 = (ro) a1.a(this.m);
            r2.a(r10, r6);
            r2.a(r3, 1, r6, 0, null);
            this.n = true;
            return;
        L5:
            r0 = Math.max(xh.c(this.o), this.j);
            goto L6
        }

        @Override // com.applovin.impl.jc.e
        public void b() {
            this.h = true;
        }
    }

    interface b {
        void a(long r1, boolean r3, boolean r4);
    }

    private final class c implements yi {
        private final int a;
        final /* synthetic */ xh b;

        public c(xh r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        static /* synthetic */ int a(c r0) {
            return r0.a;
        }

        @Override // com.applovin.impl.yi
        public int a(long r3) {
            return this.b.a(this.a, r3);
        }

        @Override // com.applovin.impl.yi
        public int a(e9 r3, n5 r4, int r5) {
            return this.b.a(this.a, r3, r4, r5);
        }

        @Override // com.applovin.impl.yi
        public void a() {
            this.b.d(this.a);
        }

        @Override // com.applovin.impl.yi
        public boolean d() {
            return this.b.a(this.a);
        }
    }

    private static final class d {
        public final int a;
        public final boolean b;

        public d(int r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if (d.class != r5.getClass()) goto L17;
            d r6 = (d) r5;
            if (this.a == r6.a) goto L13;
        L15:
            return false;
        L13:
            if (this.b != r6.b) goto L15;
            return true;
        }

        public int hashCode() {
            return (this.a * 31) + (this.b ? 1 : 0);
        }
    }

    private static final class e {
        public final qo a;
        public final boolean[] b;
        public final boolean[] c;
        public final boolean[] d;

        public e(qo r1, boolean[] r2) {
            this.a = r1;
            this.b = r2;
            int r3 = r1.a;
            this.c = new boolean[r3];
            this.d = new boolean[r3];
        }
    }

    static {
        N = l();
        O = new d9.b().c("icy").f("application/x-icy").a();
    }

    public xh(Uri r1, g5 r2, wh r3, z6 r4, y6.a r5, hc r6, xd.a r7, b r8, n0 r9, String r10, int r11) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.g = r5;
        this.d = r6;
        this.f = r7;
        this.h = r8;
        this.i = r9;
        this.j = r10;
        this.k = r11;
        this.l = new jc("ProgressiveMediaPeriod");
        this.m = r3;
        this.n = new a4();
        this.o = new z90(this);
        this.p = new aa0(this);
        this.q = yp.a();
        this.u = new d[0];
        this.t = new xi[0];
        this.I = -9223372036854775807L;
        this.G = -1;
        this.A = -9223372036854775807L;
        this.C = 1;
    }

    static /* synthetic */ ra a(xh r0, ra r1) {
        r0.s = r1;
        return r1;
    }

    private ro a(d r6) {
        int r0 = this.t.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r6.equals(this.u[r1]) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return this.t[r1];
    L9:
        xi r2 = xi.a(this.i, this.q.getLooper(), this.c, this.g);
        r2.a(this);
        int r3 = r0 + 1;
        d[] r4 = (d[]) Arrays.copyOf(this.u, r3);
        r4[r0] = r6;
        this.u = (d[]) yp.a(r4);
        xi[] r7 = (xi[]) Arrays.copyOf(this.t, r3);
        r7[r0] = r2;
        this.t = (xi[]) yp.a(r7);
        return r2;
    }

    static /* synthetic */ Runnable a(xh r0) {
        return r0.p;
    }

    private void a(a r6) {
        if (this.G != (-1)) goto L6;
        this.G = a.e(r6);
        return;
    }

    private boolean a(a r7, int r8) {
        if (this.G != (-1)) goto L20;
        ej r0 = this.z;
        if (r0 != null) goto L7;
    L9:
        int r1 = 0;
        if (this.w == true) goto L12;
    L15:
        this.E = this.w;
        this.H = 0;
        this.K = 0;
        xi[] r9 = this.t;
        int r2 = r9.length;
    L16:
        if (r1 >= r2) goto L18;
        r9[r1].n();
        r1 = r1 + 1;
        goto L16
    L18:
        a.a(r7, 0, 0);
        return true;
    L12:
        if (v() == true) goto L15;
        this.f832J = true;
        return false;
    L7:
        if (r0.d() == (-9223372036854775807L)) goto L9;
    L20:
        this.K = r8;
        return true;
    }

    private boolean a(boolean[] r5, long r6) {
        int r0 = this.t.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L12;
        if (this.t[r2].b(r6, false) == true) goto L11;
        if (r5[r2] == true) goto L10;
        if (this.x == true) goto L11;
    L10:
        return false;
    L11:
        r2 = r2 + 1;
        goto L3
    L12:
        return true;
    }

    static /* synthetic */ Handler b(xh r0) {
        return r0.q;
    }

    private void b(int r11) {
        k();
        e r0 = this.y;
        boolean[] r1 = r0.d;
        if (r1[r11] == true) goto L6;
        d9 r5 = r0.a.a(r11).a(0);
        this.f.a(df.e(r5.m), r5, 0, null, this.H);
        r1[r11] = true;
        return;
    }

    private /* synthetic */ void b(ej r1) {
        c(r1);
    }

    static /* synthetic */ long c(xh r2) {
        return r2.n();
    }

    private void c(int r4) {
        k();
        boolean[] r0 = this.y.b;
        if (this.f832J == true) goto L5;
        return;
    L5:
        if (r0[r4] == false) goto L16;
        xi r5 = this.t[r4];
        int r1 = 0;
        if (r5.a(false) == true) goto L17;
        this.I = 0;
        this.f832J = false;
        this.E = true;
        this.H = 0;
        this.K = 0;
        xi[] r6 = this.t;
        int r2 = r6.length;
    L10:
        if (r1 >= r2) goto L12;
        r6[r1].n();
        r1 = r1 + 1;
        goto L10
    L12:
        ((rd.a) a1.a(this.r)).a(this);
        return;
    L17:
        return;
    }

    private void c(ej r9) {
        if (this.s != null) goto L5;
        ej r0 = r9;
    L6:
        this.z = r0;
        this.A = r9.d();
        int r1 = 1;
        if (this.G == (-1)) goto L9;
    L11:
        boolean r2 = false;
    L12:
        this.B = r2;
        if (r2 == false) goto L15;
        r1 = 7;
    L15:
        this.C = r1;
        this.h.a(this.A, r9.b(), this.B);
        if (this.w == true) goto L19;
        r();
        return;
    L19:
        return;
    L9:
        if (r9.d() != (-9223372036854775807L)) goto L11;
        r2 = true;
        goto L12
    L5:
        r0 = new ej.b(-9223372036854775807L);
        goto L6
    }

    static /* synthetic */ String d(xh r0) {
        return r0.j;
    }

    static /* synthetic */ ra e(xh r0) {
        return r0.s;
    }

    static /* synthetic */ long f(xh r2) {
        return r2.k;
    }

    public static /* synthetic */ void g(xh r0) {
        r0.r();
    }

    public static /* synthetic */ void h(xh r0) {
        r0.q();
    }

    static /* synthetic */ Map i() {
        return N;
    }

    public static /* synthetic */ void i(xh r0, ej r1) {
        r0.b(r1);
    }

    static /* synthetic */ d9 j() {
        return O;
    }

    private void k() {
        a1.b(this.w);
        a1.a(this.y);
        a1.a(this.z);
    }

    private static Map l() {
        HashMap r0 = new HashMap();
        r0.put("Icy-MetaData", "1");
        return Collections.unmodifiableMap(r0);
    }

    private int m() {
        xi[] r0 = this.t;
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r3 = r3 + r0[r2].g();
        r2 = r2 + 1;
        goto L3
    L5:
        return r3;
    }

    private long n() {
        xi[] r0 = this.t;
        int r1 = r0.length;
        long r2 = Long.MIN_VALUE;
        int r4 = 0;
    L3:
        if (r4 >= r1) goto L5;
        r2 = Math.max(r2, r0[r4].c());
        r4 = r4 + 1;
        goto L3
    L5:
        return r2;
    }

    private boolean p() {
        if (this.I == (-9223372036854775807L)) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void q() {
        if (this.M == true) goto L6;
        ((rd.a) a1.a(this.r)).a(this);
        return;
    }

    private void r() {
        if (this.M == false) goto L5;
        return;
    L5:
        if (this.w == false) goto L7;
        return;
    L7:
        if (this.v == true) goto L9;
        return;
    L9:
        if (this.z == null) goto L60;
        xi[] r0 = this.t;
        int r1 = r0.length;
        int r3 = 0;
    L12:
        if (r3 >= r1) goto L17;
        if (r0[r3].f() == null) goto L15;
        r3 = r3 + 1;
        goto L12
    L15:
        return;
    L17:
        this.n.c();
        int r2 = this.t.length;
        po[] r4 = new po[r2];
        boolean[] r5 = new boolean[r2];
        int r6 = 0;
    L19:
        if (r6 >= r2) goto L46;
        d9 r7 = (d9) a1.a(this.t[r6].f());
        String r8 = r7.m;
        boolean r9 = df.g(r8);
        if (r9 == false) goto L23;
    L26:
        boolean r10 = true;
    L27:
        r5[r6] = r10;
        this.x = r10 | this.x;
        ra r11 = this.s;
        if (r11 == null) goto L45;
        if (r9 == false) goto L31;
    L32:
        we r12 = r7.k;
        if (r12 != null) goto L35;
        we r13 = new we(new we.b[]{r11});
    L36:
        r7 = r7.a().a(r13).a();
    L37:
        if (r9 == false) goto L45;
        if (r7.g != (-1)) goto L45;
        if (r7.h != (-1)) goto L45;
        if (r11.a == (-1)) goto L45;
        r7 = r7.a().b(r11.a).a();
        goto L45
    L35:
        r13 = r12.a(new we.b[]{r11});
        goto L36
    L31:
        if (this.u[r6].b == false) goto L37;
    L45:
        r4[r6] = new po(new d9[]{r7.a(this.c.a(r7))});
        r6 = r6 + 1;
        goto L19
    L23:
        if (df.i(r8) == true) goto L26;
        r10 = false;
        goto L27
    L46:
        this.y = new e(new qo(r4), r5);
        this.w = true;
        ((rd.a) a1.a(this.r)).a(this);
        return;
    }

    private void u() {
        a r8 = new a(this, this.a, this.b, this.m, this, this.n);
        if (this.w == false) goto L14;
        a1.b(p());
        long r0 = this.A;
        if (r0 != (-9223372036854775807L)) goto L7;
    L10:
        a.a(r8, ((ej) a1.a(this.z)).b(this.I).a.b, this.I);
        xi[] r1 = this.t;
        int r2 = r1.length;
        int r4 = 0;
    L11:
        if (r4 >= r2) goto L13;
        r1[r4].c(this.I);
        r4 = r4 + 1;
        goto L11
    L13:
        this.I = -9223372036854775807L;
        goto L14
    L7:
        if (this.I <= r0) goto L10;
        this.L = true;
        this.I = -9223372036854775807L;
        return;
    L14:
        this.K = m();
        long r13 = this.l.a(r8, this, this.d.a(this.C));
        j5 r12 = a.c(r8);
        this.f.c(new ic(a.b(r8), r12, r13), 1, -1, null, 0, null, a.d(r8), this.A);
    }

    private boolean v() {
        if (this.E == false) goto L5;
    L8:
        return true;
    L5:
        if (p() == true) goto L8;
        return false;
    }

    int a(int r3, long r4) {
        if (v() == false) goto L6;
        return 0;
    L6:
        b(r3);
        xi r0 = this.t[r3];
        int r5 = r0.a(r4, this.L);
        r0.f(r5);
        if (r5 != 0) goto L9;
        c(r3);
    L9:
        return r5;
    }

    int a(int r4, e9 r5, n5 r6, int r7) {
        if (v() == false) goto L5;
        return -3;
    L5:
        b(r4);
        int r8 = this.t[r4].a(r5, r6, r7, this.L);
        if (r8 != (-3)) goto L8;
        c(r4);
    L8:
        return r8;
    }

    @Override // com.applovin.impl.rd
    public long a(long r5) {
        k();
        boolean[] r0 = this.y.b;
        if (this.z.b() == true) goto L6;
        r5 = 0;
    L6:
        int r1 = 0;
        this.E = false;
        this.H = r5;
        if (p() == false) goto L11;
        this.I = r5;
        return r5;
    L11:
        if (this.C != 7) goto L13;
    L15:
        this.f832J = false;
        this.I = r5;
        this.L = false;
        if (this.l.d() == false) goto L21;
        xi[] r2 = this.t;
        int r3 = r2.length;
    L18:
        if (r1 >= r3) goto L20;
        r2[r1].b();
        r1 = r1 + 1;
        goto L18
    L20:
        this.l.a();
    L24:
        return r5;
    L21:
        this.l.b();
        xi[] r4 = this.t;
        int r6 = r4.length;
    L22:
        if (r1 >= r6) goto L24;
        r4[r1].n();
        r1 = r1 + 1;
        goto L22
    L13:
        if (a(r0, r5) == false) goto L15;
        return r5;
    }

    @Override // com.applovin.impl.rd
    public long a(long r10, fj r12) {
        k();
        if (this.z.b() == true) goto L6;
        return 0;
    L6:
        ej.a r0 = this.z.b(r10);
        return r12.a(r10, r0.a.a, r0.b.a);
    }

    @Override // com.applovin.impl.rd
    public long a(f8[] r9, boolean[] r10, yi[] r11, boolean[] r12, long r13) {
        k();
        e r0 = this.y;
        qo r1 = r0.a;
        boolean[] r2 = r0.c;
        int r3 = this.F;
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r5 >= r9.length) goto L14;
        yi r6 = r11[r5];
        if (r6 == null) goto L12;
        if (r9[r5] != null) goto L10;
    L11:
        int r7 = c.a((c) r6);
        a1.b(r2[r7]);
        this.F--;
        r2[r7] = false;
        r11[r5] = null;
        goto L12
    L10:
        if (r10[r5] == false) goto L11;
    L12:
        r5 = r5 + 1;
        goto L4
    L14:
        if (this.D == false) goto L18;
        if (r3 == 0) goto L19;
    L20:
        boolean r14 = false;
    L21:
        int r8 = 0;
    L23:
        if (r8 >= r9.length) goto L46;
        if (r11[r8] != null) goto L44;
        f8 r15 = r9[r8];
        if (r15 == null) goto L44;
        if (r15.b() != 1) goto L31;
        boolean r16 = true;
    L32:
        a1.b(r16);
        if (r15.b(0) != 0) goto L35;
        boolean r17 = true;
    L36:
        a1.b(r17);
        int r18 = r1.a(r15.a());
        a1.b(!r2[r18]);
        this.F++;
        r2[r18] = true;
        r11[r8] = new c(this, r18);
        r12[r8] = true;
        if (r14 == true) goto L44;
        xi r19 = this.t[r18];
        if (r19.b(r13, true) == false) goto L41;
    L43:
        r14 = false;
        goto L44
    L41:
        if (r19.e() == 0) goto L43;
        r14 = true;
        goto L44
    L35:
        r17 = false;
        goto L36
    L31:
        r16 = false;
    L44:
        r8 = r8 + 1;
        goto L23
    L46:
        if (this.F != 0) goto L56;
        this.f832J = false;
        this.E = false;
        if (this.l.d() == false) goto L53;
        xi[] r20 = this.t;
        int r110 = r20.length;
    L50:
        if (r4 >= r110) goto L52;
        r20[r4].b();
        r4 = r4 + 1;
        goto L50
    L52:
        this.l.a();
    L64:
        this.D = true;
        return r13;
    L53:
        xi[] r21 = this.t;
        int r111 = r21.length;
    L54:
        if (r4 >= r111) goto L64;
        r21[r4].n();
        r4 = r4 + 1;
        goto L54
    L56:
        if (r14 == false) goto L64;
        r13 = a(r13);
    L59:
        if (r4 >= r11.length) goto L64;
        if (r11[r4] == null) goto L63;
        r12[r4] = true;
    L63:
        r4 = r4 + 1;
    L19:
        r14 = true;
        goto L21
    L18:
        if (r13 == 0) goto L20;
        goto L19
    }

    @Override // com.applovin.impl.jc.b
    public /* bridge */ /* synthetic */ jc.c a(jc.e r1, long r2, long r4, IOException r6, int r7) {
        return a((a) r1, r2, r4, r6, r7);
    }

    public jc.c a(a r26, long r27, long r29, IOException r31, int r32) {
        a(r26);
        cl r1 = a.a(r26);
        ic r14 = new ic(a.b(r26), a.c(r26), r1.h(), r1.i(), r27, r29, r1.g());
        long r2 = this.d.a(new hc.a(r14, new pd(1, -1, null, 0, null, r2.b(a.d(r26)), r2.b(this.A)), r31, r32));
        if (r2 != (-9223372036854775807L)) goto L5;
        jc.c r3 = jc.g;
    L13:
        boolean r16 = !r3.a();
        this.f.a(r14, 1, -1, null, 0, null, a.d(r26), this.A, r31, r16);
        if (r16 == false) goto L16;
        this.d.a(a.b(r26));
    L16:
        return r3;
    L5:
        int r4 = m();
        if (r4 <= this.K) goto L8;
        boolean r5 = true;
    L10:
        if (a(r26, r4) == false) goto L12;
        r3 = jc.a(r5, r2);
        goto L13
    L12:
        r3 = jc.f;
        goto L13
    L8:
        r5 = false;
        goto L10
    }

    @Override // com.applovin.impl.k8
    public ro a(int r2, int r3) {
        return a(new d(r2, false));
    }

    @Override // com.applovin.impl.rd
    public void a(long r6, boolean r8) {
        k();
        if (p() == false) goto L5;
        return;
    L5:
        boolean[] r0 = this.y.c;
        int r1 = this.t.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L8;
        this.t[r2].b(r6, r8, r0[r2]);
        r2 = r2 + 1;
        goto L6
    }

    @Override // com.applovin.impl.xi.d
    public void a(d9 r2) {
        this.q.post(this.o);
    }

    @Override // com.applovin.impl.k8
    public void a(final ej r3) {
        this.q.post(new ba0(this, r3));
    }

    @Override // com.applovin.impl.jc.b
    public /* bridge */ /* synthetic */ void a(jc.e r1, long r2, long r4) {
        a((a) r1, r2, r4);
    }

    @Override // com.applovin.impl.jc.b
    public /* bridge */ /* synthetic */ void a(jc.e r1, long r2, long r4, boolean r6) {
        a((a) r1, r2, r4, r6);
    }

    @Override // com.applovin.impl.rd
    public void a(rd.a r1, long r2) {
        this.r = r1;
        this.n.e();
        u();
    }

    public void a(a r16, long r17, long r19) {
        if (this.A != (-9223372036854775807L)) goto L11;
        ej r1 = this.z;
        if (r1 == null) goto L11;
        boolean r2 = r1.b();
        long r3 = n();
        if (r3 != Long.MIN_VALUE) goto L9;
        long r4 = 0;
    L10:
        this.A = r4;
        this.h.a(r4, r2, this.B);
        goto L11
    L9:
        r4 = r3 + 10000;
    L11:
        cl r5 = a.a(r16);
        ic r14 = new ic(a.b(r16), a.c(r16), r5.h(), r5.i(), r17, r19, r5.g());
        this.d.a(a.b(r16));
        this.f.b(r14, 1, -1, null, 0, null, a.d(r16), this.A);
        a(r16);
        this.L = true;
        ((rd.a) a1.a(this.r)).a(this);
    }

    public void a(a r16, long r17, long r19, boolean r21) {
        cl r1 = a.a(r16);
        ic r14 = new ic(a.b(r16), a.c(r16), r1.h(), r1.i(), r17, r19, r1.g());
        this.d.a(a.b(r16));
        this.f.a(r14, 1, -1, null, 0, null, a.d(r16), this.A);
        if (r21 == true) goto L12;
        a(r16);
        xi[] r2 = this.t;
        int r3 = r2.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L8;
        r2[r4].n();
        r4 = r4 + 1;
        goto L5
    L8:
        if (this.F <= 0) goto L13;
        ((rd.a) a1.a(this.r)).a(this);
        return;
    L13:
        return;
    }

    @Override // com.applovin.impl.rd
    public boolean a() {
        if (this.l.d() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.n.d() == false) goto L7;
        return true;
    }

    boolean a(int r2) {
        if (v() == false) goto L5;
    L7:
        return false;
    L5:
        if (this.t[r2].a(this.L) == false) goto L7;
        return true;
    }

    @Override // com.applovin.impl.rd
    public qo b() {
        k();
        return this.y.a;
    }

    @Override // com.applovin.impl.rd
    public boolean b(long r1) {
        if (this.L == false) goto L5;
        return false;
    L5:
        if (this.l.c() == false) goto L7;
        return false;
    L7:
        if (this.f832J == false) goto L9;
        return false;
    L9:
        if (this.w == true) goto L11;
    L13:
        boolean r2 = this.n.e();
        if (this.l.d() == true) goto L19;
        u();
        return true;
    L19:
        return r2;
    L11:
        if (this.F != 0) goto L13;
        return false;
    }

    @Override // com.applovin.impl.k8
    public void c() {
        this.v = true;
        this.q.post(this.o);
    }

    @Override // com.applovin.impl.rd
    public void c(long r1) {
    }

    @Override // com.applovin.impl.jc.f
    public void d() {
        xi[] r0 = this.t;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2].l();
        r2 = r2 + 1;
        goto L3
    L5:
        this.m.a();
    }

    void d(int r2) {
        this.t[r2].j();
        s();
    }

    @Override // com.applovin.impl.rd
    public long e() {
        k();
        boolean[] r0 = this.y.b;
        if (this.L == false) goto L6;
        return Long.MIN_VALUE;
    L6:
        if (p() == false) goto L10;
        return this.I;
    L10:
        if (this.x == false) goto L19;
        int r1 = this.t.length;
        int r6 = 0;
        long r7 = Long.MAX_VALUE;
    L12:
        if (r6 >= r1) goto L21;
        if (r0[r6] == false) goto L18;
        if (this.t[r6].i() == true) goto L18;
        r7 = Math.min(r7, this.t[r6].c());
    L18:
        r6 = r6 + 1;
    L21:
        if (r7 != Long.MAX_VALUE) goto L24;
        r7 = n();
    L24:
        if (r7 == Long.MIN_VALUE) goto L26;
        return r7;
    L26:
        return this.H;
    L19:
        r7 = Long.MAX_VALUE;
        goto L21
    }

    @Override // com.applovin.impl.rd
    public void f() {
        s();
        if (this.L == true) goto L5;
        return;
    L5:
        if (this.w == false) goto L8;
        return;
    L8:
        throw ah.a("Loading finished before preparation is complete.", null);
    }

    @Override // com.applovin.impl.rd
    public long g() {
        if (this.F != 0) goto L6;
        return Long.MIN_VALUE;
    L6:
        return e();
    }

    @Override // com.applovin.impl.rd
    public long h() {
        if (this.E == true) goto L5;
        return -9223372036854775807L;
    L5:
        if (this.L == false) goto L7;
    L8:
        this.E = false;
        return this.H;
    L7:
        if (m() > this.K) goto L8;
        return -9223372036854775807L;
    }

    ro o() {
        return a(new d(0, true));
    }

    void s() {
        this.l.a(this.d.a(this.C));
    }

    public void t() {
        if (this.w == false) goto L7;
        xi[] r0 = this.t;
        int r1 = r0.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L7;
        r0[r2].k();
        r2 = r2 + 1;
    L7:
        this.l.a(this);
        this.q.removeCallbacksAndMessages(null);
        this.r = null;
        this.M = true;
    }
}
