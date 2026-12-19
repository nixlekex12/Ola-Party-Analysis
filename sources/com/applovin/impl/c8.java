package com.applovin.impl;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Supplier;
import com.facebook.ads.AdError;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
final class c8 implements Handler.Callback, rd.a, wo.a, ae.d, f6.a, oh.a {
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private int F;
    private boolean G;
    private boolean H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f820J;
    private int K;
    private h L;
    private long M;
    private int N;
    private boolean O;
    private y7 P;
    private long Q;
    private final li[] a;
    private final Set b;
    private final mi[] c;
    private final wo d;
    private final xo f;
    private final gc g;
    private final x1 h;
    private final ha i;
    private final HandlerThread j;
    private final Looper k;
    private final go.d l;
    private final go.b m;
    private final long n;
    private final boolean o;
    private final f6 p;
    private final ArrayList q;
    private final j3 r;
    private final f s;
    private final vd t;
    private final ae u;
    private final fc v;
    private final long w;
    private fj x;
    private lh y;
    private e z;

    class a implements li.a {
        final /* synthetic */ c8 a;

        a(c8 r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.li.a
        public void a() {
            c8.a(this.a).c(2);
        }

        @Override // com.applovin.impl.li.a
        public void a(long r4) {
            if (r4 < 2000) goto L6;
            c8.a(this.a, true);
            return;
        }
    }

    private static final class b {
        private final List a;
        private final tj b;
        private final int c;
        private final long d;

        private b(List r1, tj r2, int r3, long r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        /* synthetic */ b(List r1, tj r2, int r3, long r4, a r6) {
            this(r1, r2, r3, r4);
        }

        static /* synthetic */ int a(b r0) {
            return r0.c;
        }

        static /* synthetic */ List b(b r0) {
            return r0.a;
        }

        static /* synthetic */ tj c(b r0) {
            return r0.b;
        }

        static /* synthetic */ long d(b r2) {
            return r2.d;
        }
    }

    private static class c {
    }

    private static final class d implements Comparable {
        public final oh a;
        public int b;
        public long c;
        public Object d;

        public d(oh r1) {
            this.a = r1;
        }

        public int a(d r6) {
            Object r0 = this.d;
            if (r0 != null) goto L5;
            boolean r3 = true;
        L7:
            if (r6.d != null) goto L9;
            boolean r4 = true;
        L10:
            if (r3 == r4) goto L14;
            if (r0 == null) goto L21;
            return -1;
        L21:
            return 1;
        L14:
            if (r0 != null) goto L16;
            return 0;
        L16:
            int r1 = this.b - r6.b;
            if (r1 == 0) goto L20;
            return r1;
        L20:
            return yp.a(this.c, r6.c);
        L9:
            r4 = false;
            goto L10
        L5:
            r3 = false;
            goto L7
        }

        public void a(int r1, long r2, Object r4) {
            this.b = r1;
            this.c = r2;
            this.d = r4;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return a((d) r1);
        }
    }

    public static final class e {
        private boolean a;
        public lh b;
        public int c;
        public boolean d;
        public int e;
        public boolean f;
        public int g;

        public e(lh r1) {
            this.b = r1;
        }

        static /* synthetic */ boolean a(e r0) {
            return r0.a;
        }

        public void a(int r3) {
            boolean r0 = this.a;
            if (r3 <= 0) goto L5;
            boolean r1 = true;
        L6:
            this.a = r0 | r1;
            this.c += r3;
            return;
        L5:
            r1 = false;
            goto L6
        }

        public void a(lh r3) {
            boolean r0 = this.a;
            if (this.b == r3) goto L5;
            boolean r1 = true;
        L6:
            this.a = r0 | r1;
            this.b = r3;
            return;
        L5:
            r1 = false;
            goto L6
        }

        public void b(int r2) {
            this.a = true;
            this.f = true;
            this.g = r2;
        }

        public void c(int r4) {
            boolean r1 = true;
            if (this.d == true) goto L5;
        L11:
            this.a = true;
            this.d = true;
            this.e = r4;
            return;
        L5:
            if (this.e == 5) goto L11;
            if (r4 == 5) goto L9;
            r1 = false;
        L9:
            a1.a(r1);
        }
    }

    public interface f {
        void a(e r1);
    }

    private static final class g {
        public final wd.a a;
        public final long b;
        public final long c;
        public final boolean d;
        public final boolean e;
        public final boolean f;

        public g(wd.a r1, long r2, long r4, boolean r6, boolean r7, boolean r8) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r6;
            this.e = r7;
            this.f = r8;
        }
    }

    private static final class h {
        public final go a;
        public final int b;
        public final long c;

        public h(go r1, int r2, long r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    public c8(li[] r12, wo r13, xo r14, gc r15, x1 r16, int r17, boolean r18, r0 r19, fj r20, fc r21, long r22, boolean r24, Looper r25, j3 r26, f r27) {
        this.s = r27;
        this.a = r12;
        this.d = r13;
        this.f = r14;
        this.g = r15;
        this.h = r16;
        this.F = r17;
        this.G = r18;
        this.x = r20;
        this.v = r21;
        this.w = r22;
        this.Q = r22;
        this.B = r24;
        this.r = r26;
        this.n = r15.d();
        this.o = r15.a();
        lh r5 = lh.a(r14);
        this.y = r5;
        this.z = new e(r5);
        this.c = new mi[r12.length];
        int r6 = 0;
    L4:
        if (r6 >= r12.length) goto L6;
        r12[r6].b(r6);
        this.c[r6] = r12[r6].n();
        r6 = r6 + 1;
        goto L4
    L6:
        this.p = new f6(this, r26);
        this.q = new ArrayList();
        this.b = nj.b();
        this.l = new go.d();
        this.m = new go.b();
        r13.a(this, r16);
        this.O = true;
        Handler r1 = new Handler(r25);
        this.t = new vd(r19, r1);
        this.u = new ae(this, r19, r1);
        com.yy.base.taskexecutor.hook.b r2 = new com.yy.base.taskexecutor.hook.b("ExoPlayer:Playback", -16, "\u200bcom.applovin.impl.c8", "com.applovin.impl.c8#<init>");
        this.j = r2;
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.applovin.impl.c8").start();
        Looper r3 = r2.getLooper();
        this.k = r3;
        this.i = r26.a(r3, this);
    }

    private void A() {
        float r0 = this.p.a().a;
        sd r1 = this.t.e();
        sd r2 = this.t.f();
        boolean r3 = true;
    L3:
        if (r1 == null) goto L44;
        if (r1.d == false) goto L56;
        xo r13 = r1.b(r0, this.y.a);
        if (r13.a(r1.i()) == false) goto L9;
        if (r1 != r2) goto L43;
        r3 = false;
    L43:
        r1 = r1.d();
        goto L3
    L9:
        vd r4 = this.t;
        if (r3 == false) goto L33;
        sd r6 = r4.e();
        boolean r16 = this.t.a(r6);
        boolean[] r7 = new boolean[this.a.length];
        long r12 = r6.a(r13, this.y.s, r16, r7);
        lh r5 = this.y;
        if (r5.e != 4) goto L14;
    L16:
        boolean r14 = false;
    L17:
        lh r8 = this.y;
        this.y = a(r8.b, r12, r8.c, r8.d, r14, 5);
        if (r14 == false) goto L20;
        c(r12);
    L20:
        boolean[] r9 = new boolean[this.a.length];
        int r10 = 0;
    L21:
        li[] r11 = this.a;
        if (r10 >= r11.length) goto L32;
        li r15 = r11[r10];
        boolean r17 = c(r15);
        r9[r10] = r17;
        yi r18 = r6.c[r10];
        if (r17 == false) goto L31;
        if (r18 == r15.o()) goto L29;
        a(r15);
        goto L31
    L29:
        if (r7[r10] == false) goto L31;
        r15.a(this.M);
    L31:
        r10 = r10 + 1;
        goto L21
    L32:
        a(r9);
    L36:
        a(true);
        if (this.y.e == 4) goto L55;
        m();
        K();
        this.i.c(2);
        return;
    L55:
        return;
    L14:
        if (r12 == r5.s) goto L16;
        r14 = true;
        goto L17
    L33:
        r4.a(r1);
        if (r1.d == false) goto L36;
        r1.a(r13, Math.max(r1.f.b, r1.d(this.M)), false);
        goto L36
    L56:
        return;
    }

    private void B() {
        sd r0 = this.t.e();
        if (r0 != null) goto L5;
    L9:
        boolean r1 = false;
    L10:
        this.C = r1;
        return;
    L5:
        if (r0.f.h == false) goto L9;
        if (this.B == false) goto L9;
        r1 = true;
        goto L10
    }

    private boolean C() {
        if (E() == true) goto L6;
        return false;
    L6:
        if (this.C == false) goto L8;
        return false;
    L8:
        sd r0 = this.t.e();
        if (r0 != null) goto L11;
        return false;
    L11:
        sd r1 = r0.d();
        if (r1 != null) goto L14;
        return false;
    L14:
        if (this.M >= r1.g()) goto L16;
        return false;
    L16:
        if (r1.g == false) goto L21;
        return true;
    L21:
        return false;
    }

    private boolean D() {
        if (j() == true) goto L6;
        return false;
    L6:
        sd r0 = this.t.d();
        long r6 = b(r0.e());
        if (r0 != this.t.e()) goto L9;
        long r4 = r0.d(this.M);
    L11:
        return this.g.a(r4, r6, this.p.a().a);
    L9:
        r4 = r0.d(this.M) - r0.f.b;
        goto L11
    }

    private boolean E() {
        lh r0 = this.y;
        if (r0.l == true) goto L5;
    L7:
        return false;
    L5:
        if (r0.m != 0) goto L7;
        return true;
    }

    private void F() {
        int r0 = 0;
        this.D = false;
        this.p.b();
        li[] r1 = this.a;
        int r2 = r1.length;
    L3:
        if (r0 >= r2) goto L8;
        li r3 = r1[r0];
        if (c(r3) == false) goto L7;
        r3.start();
    L7:
        r0 = r0 + 1;
        goto L3
    }

    private void H() {
        this.p.c();
        li[] r0 = this.a;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        li r3 = r0[r2];
        if (c(r3) == false) goto L7;
        b(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    private void I() {
        sd r0 = this.t.d();
        if (this.E == true) goto L9;
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L10:
        lh r2 = this.y;
        if (r1 == r2.g) goto L14;
        this.y = r2.a(r1);
        return;
    L14:
        return;
    L6:
        if (r0.a.a() == false) goto L8;
    L9:
        r1 = true;
        goto L10
    }

    private void J() {
        if (this.y.a.c() == false) goto L5;
        return;
    L5:
        if (this.u.d() == false) goto L10;
        o();
        q();
        r();
        p();
        return;
    }

    private void K() {
        sd r0 = this.t.e();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.d == false) goto L8;
        long r6 = r0.a.h();
    L10:
        if (r6 == (-9223372036854775807L)) goto L14;
        c(r6);
        if (r6 == this.y.s) goto L19;
        lh r1 = this.y;
        this.y = a(r1.b, r6, r1.c, r6, true, 5);
    L19:
        sd r2 = this.t.d();
        this.y.q = r2.c();
        this.y.r = h();
        lh r3 = this.y;
        if (r3.l == true) goto L22;
        return;
    L22:
        if (r3.e == 3) goto L24;
        return;
    L24:
        if (a(r3.a, r3.b) == true) goto L26;
        return;
    L26:
        if (this.y.n.a != 1.0f) goto L34;
        float r4 = this.v.a(e(), h());
        if (this.p.a().a == r4) goto L35;
        this.p.a(this.y.n.a(r4));
        a(this.y.n, this.p.a().a, false, false);
        return;
    L35:
        return;
    L34:
        return;
    L14:
        f6 r5 = this.p;
        if (r0 == this.t.f()) goto L17;
        boolean r7 = true;
    L18:
        long r8 = r5.b(r7);
        this.M = r8;
        long r9 = r0.d(r8);
        b(this.y.s, r9);
        this.y.s = r9;
        goto L19
    L17:
        r7 = false;
        goto L18
    L8:
        r6 = -9223372036854775807L;
        goto L10
    }

    private long a(go r5, Object r6, long r7) {
        r5.a(r5.a(r6, this.m).c, this.l);
        go.d r8 = this.l;
        if (r8.g != (-9223372036854775807L)) goto L5;
    L11:
        return -9223372036854775807L;
    L5:
        if (r8.e() == false) goto L11;
        go.d r9 = this.l;
        if (r9.j == false) goto L11;
        return r2.a(r9.a() - this.l.g) - (r7 + this.m.e());
    }

    private long a(wd.a r8, long r9, boolean r11) {
        if (this.t.e() == this.t.f()) goto L5;
        boolean r5 = true;
    L7:
        return a(r8, r9, r5, r11);
    L5:
        r5 = false;
        goto L7
    }

    private long a(wd.a r7, long r8, boolean r10, boolean r11) {
        H();
        this.D = false;
        if (r11 == false) goto L5;
    L6:
        c(2);
    L7:
        sd r12 = this.t.e();
        sd r2 = r12;
    L8:
        if (r2 == null) goto L14;
        if (r7.equals(r2.f.a) == true) goto L14;
        r2 = r2.d();
    L14:
        if (r10 == true) goto L19;
        if (r12 != r2) goto L19;
        if (r2 != null) goto L18;
    L27:
        vd r9 = this.t;
        if (r2 == null) goto L36;
        r9.a(r2);
        if (r2.d == true) goto L33;
        r2.f = r2.f.b(r8);
    L35:
        c(r8);
        m();
    L37:
        a(false);
        this.i.c(2);
        return r8;
    L33:
        if (r2.e == false) goto L35;
        long r13 = r2.a.a(r8);
        r2.a.a(r13 - this.n, this.o);
        r8 = r13;
        goto L35
    L36:
        r9.c();
        c(r8);
        goto L37
    L18:
        if (r2.e(r8) >= 0) goto L27;
    L19:
        li[] r14 = this.a;
        int r15 = r14.length;
        int r16 = 0;
    L20:
        if (r16 >= r15) goto L22;
        a(r14[r16]);
        r16 = r16 + 1;
        goto L20
    L22:
        if (r2 == null) goto L27;
    L24:
        if (this.t.e() == r2) goto L26;
        this.t.a();
        goto L24
    L26:
        this.t.a(r2);
        r2.c(0);
        d();
        goto L27
    L5:
        if (this.y.e != 3) goto L7;
        goto L6
    }

    private Pair a(go r10) {
        long r1 = 0;
        if (r10.c() == true) goto L5;
        int r6 = r10.a(this.G);
        Pair r0 = r10.a(this.l, this.m, r6, -9223372036854775807L);
        wd.a r3 = this.t.a(r10, r0.first, 0);
        long r4 = ((Long) r0.second).longValue();
        if (r3.a() == false) goto L11;
        r10.a(r3.a, this.m);
        if (r3.c != this.m.d(r3.b)) goto L13;
        r1 = this.m.b();
    L13:
        return Pair.create(r3, Long.valueOf(r1));
    L11:
        r1 = r4;
        goto L13
    L5:
        return Pair.create(lh.a(), 0L);
    }

    private static Pair a(go r12, h r13, boolean r14, int r15, boolean r16, go.d r17, go.b r18) {
        go r1 = r13.a;
        if (r12.c() == false) goto L6;
        return null;
    L6:
        if (r1.c() == false) goto L8;
        go r10 = r12;
    L29:
        go r2 = r10;
        Pair r3 = r2.a(r17, r18, r13.b, r13.c);     // Catch: IndexOutOfBoundsException -> L28
        if (r12.equals(r10) == false) goto L14;
        return r3;
    L14:
        if (r12.a(r3.first) == (-1)) goto L22;
        if (r10.a(r3.first, r18).g == true) goto L18;
        return r3;
    L18:
        if (r10.a(r18.c, r17).p == r10.a(r3.first)) goto L20;
        return r3;
    L20:
        return r12.a(r17, r18, r12.a(r3.first, r18).c, r13.c);
    L22:
        if (r14 == false) goto L27;
        Object r0 = a(r17, r18, r15, r16, r3.first, r10, r12);
        if (r0 == null) goto L27;
        return r12.a(r17, r18, r12.a(r0, r18).c, -9223372036854775807L);
    L27:
        return null;
    L8:
        r10 = r1;
        goto L29
    }

    private ab a(f8[] r8) {
        ab.a r0 = new ab.a();
        int r1 = r8.length;
        int r3 = 0;
        boolean r4 = false;
    L3:
        if (r3 >= r1) goto L11;
        f8 r5 = r8[r3];
        if (r5 == null) goto L10;
        we r6 = r5.a(0).k;
        if (r6 != null) goto L9;
        r0.b(new we(new we.b[0]));
        goto L10
    L9:
        r0.b(r6);
        r4 = true;
    L10:
        r3 = r3 + 1;
        goto L3
    L11:
        if (r4 == false) goto L14;
        return r0.a();
    L14:
        return ab.h();
    }

    private static g a(go r30, lh r31, h r32, vd r33, int r34, boolean r35, go.d r36, go.b r37) {
        if (r30.c() == true) goto L5;
        wd.a r12 = r31.b;
        Object r13 = r12.a;
        boolean r14 = a(r31, r37);
        if (r31.b.a() == true) goto L11;
        if (r14 == true) goto L11;
        long r0 = r31.s;
    L12:
        long r15 = r0;
        boolean r19 = false;
        if (r32 == null) goto L26;
        wd.a r21 = r12;
        int r16 = -1;
        Pair r1 = a(r30, r32, true, r34, r35, r36, r37);
        if (r1 != null) goto L18;
        int r3 = r30.a(r35);
        r21 = r21;
        boolean r27 = false;
        boolean r28 = true;
    L30:
        boolean r29 = false;
    L49:
        if (r3 == r16) goto L51;
        Pair r2 = r30.a(r36, r37, r3, -9223372036854775807L);
        r13 = r2.first;
        r15 = ((Long) r2.second).longValue();
        long r25 = -9223372036854775807L;
    L52:
        wd.a r4 = r33.a(r30, r13, r15);
        if (r4.e == r16) goto L60;
        int r5 = r21.e;
        if (r5 != r16) goto L57;
    L59:
        boolean r6 = false;
    L61:
        boolean r7 = r21.a.equals(r13);
        if (r7 == true) goto L64;
    L69:
        boolean r8 = false;
    L70:
        r30.a(r13, r37);
        if (r7 == false) goto L84;
        if (r14 == true) goto L84;
        if (r15 != r25) goto L84;
        if (r4.a() == false) goto L80;
        if (r37.f(r4.b) == false) goto L80;
    L83:
        r19 = true;
    L80:
        if (r21.a() == false) goto L84;
        if (r37.f(r21.b) == true) goto L83;
    L84:
        if (r8 == true) goto L86;
        if (r19 == true) goto L86;
    L88:
        if (r4.a() == false) goto L97;
        if (r4.equals(r21) == false) goto L92;
        r15 = r31.s;
        goto L97
    L92:
        r30.a(r4.a, r37);
        if (r4.c != r37.d(r4.b)) goto L95;
        r15 = r37.b();
        goto L97
    L95:
        r15 = 0;
    L97:
        return new g(r4, r15, r25, r27, r28, r29);
    L86:
        r4 = r21;
        goto L88
    L64:
        if (r21.a() == true) goto L69;
        if (r4.a() == true) goto L69;
        if (r6 == false) goto L69;
        r8 = true;
        goto L70
    L57:
        if (r4.b < r5) goto L59;
    L60:
        r6 = true;
        goto L61
    L51:
        r25 = r15;
        goto L52
    L18:
        if (r32.c != (-9223372036854775807L)) goto L20;
        r3 = r30.a(r1.first, r37).c;
        r15 = r15;
        boolean r9 = false;
    L21:
        r29 = r9;
        if (r31.e != 4) goto L24;
        r27 = true;
    L25:
        r28 = false;
        goto L49
    L24:
        r27 = false;
        goto L25
    L20:
        r13 = r1.first;
        r15 = ((Long) r1.second).longValue();
        r9 = true;
        r3 = -1;
        goto L21
    L26:
        r21 = r12;
        r16 = -1;
        if (r31.a.c() == false) goto L32;
        int r10 = r30.a(r35);
    L29:
        r3 = r10;
        r21 = r21;
        r27 = false;
        r28 = false;
        goto L30
    L32:
        if (r30.a(r13) != (-1)) goto L38;
        Object r11 = a(r36, r37, r34, r35, r13, r31.a, r30);
        if (r11 != null) goto L36;
        int r17 = r30.a(r35);
        r21 = r21;
        boolean r18 = true;
    L48:
        r3 = r17;
        r28 = r18;
        r27 = false;
        goto L30
    L36:
        r17 = r30.a(r11, r37).c;
    L47:
        r18 = false;
        goto L48
    L38:
        if (r15 != (-9223372036854775807L)) goto L40;
        r10 = r30.a(r13, r37).c;
        goto L29
    L40:
        if (r14 == false) goto L46;
        r21 = r21;
        r31.a.a(r21.a, r37);
        if (r31.a.a(r37.c, r36).p != r31.a.a(r21.a)) goto L44;
        Pair r20 = r30.a(r36, r37, r30.a(r13, r37).c, r15 + r37.e());
        r13 = r20.first;
        r15 = ((Long) r20.second).longValue();
    L45:
        r3 = -1;
        r27 = false;
        r28 = false;
        r29 = true;
        goto L49
    L44:
        r15 = r15;
        goto L45
    L46:
        r17 = -1;
    L11:
        r0 = r31.c;
        goto L12
    L5:
        return new g(lh.a(), 0, -9223372036854775807L, false, true, false);
    }

    static /* synthetic */ ha a(c8 r0) {
        return r0.i;
    }

    private lh a(wd.a r15, long r16, long r18, long r20, boolean r22, int r23) {
        if (this.O == false) goto L5;
    L10:
        boolean r1 = true;
    L11:
        this.O = r1;
        B();
        lh r2 = this.y;
        qo r3 = r2.h;
        xo r4 = r2.i;
        List r5 = r2.j;
        if (this.u.d() == false) goto L27;
        sd r6 = this.t.e();
        if (r6 != null) goto L16;
        qo r7 = qo.d;
    L17:
        if (r6 != null) goto L19;
        xo r8 = this.f;
    L20:
        ab r9 = a(r8.c);
        if (r6 == null) goto L25;
        ud r10 = r6.f;
        if (r10.c == r18) goto L25;
        r6.f = r10.a(r18);
    L25:
        qo r11 = r7;
        xo r12 = r8;
        List r13 = r9;
    L30:
        if (r22 == false) goto L33;
        this.z.c(r23);
    L33:
        return this.y.a(r15, r16, r18, r20, h(), r11, r12, r13);
    L19:
        r8 = r6.i();
        goto L20
    L16:
        r7 = r6.h();
        goto L17
    L27:
        if (r15.equals(this.y.b) == true) goto L29;
        qo r14 = qo.d;
        xo r17 = this.f;
        r11 = r14;
        r12 = r17;
        r13 = ab.h();
        goto L30
    L29:
        r13 = r5;
        r11 = r3;
        r12 = r4;
        goto L30
    L5:
        if (r16 != this.y.s) goto L10;
        if (r15.equals(this.y.b) == false) goto L10;
        r1 = false;
        goto L11
    }

    static Object a(go.d r9, go.b r10, int r11, boolean r12, Object r13, go r14, go r15) {
        int r16 = r14.a(r13);
        int r0 = r14.a();
        int r2 = 0;
        int r4 = r16;
        int r17 = -1;
    L3:
        if (r2 >= r0) goto L9;
        if (r17 != (-1)) goto L9;
        r4 = r14.a(r4, r10, r9, r11, r12);
        if (r4 == (-1)) goto L9;
        r17 = r15.a(r14.b(r4));
        r2 = r2 + 1;
    L9:
        if (r17 != (-1)) goto L12;
        return null;
    L12:
        return r15.b(r17);
    }

    private void a(float r6) {
        sd r0 = this.t.e();
    L3:
        if (r0 == null) goto L11;
        f8[] r1 = r0.i().c;
        int r2 = r1.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L10;
        f8 r4 = r1[r3];
        if (r4 == null) goto L9;
        r4.a(r6);
    L9:
        r3 = r3 + 1;
        goto L5
    L10:
        r0 = r0.d();
        goto L3
    }

    private void a(int r3, int r4, tj r5) {
        this.z.a(1);
        a(this.u.a(r3, r4, r5), false);
    }

    private void a(int r18, boolean r19) {
        li r1 = this.a[r18];
        if (c(r1) == false) goto L5;
        return;
    L5:
        sd r2 = this.t.f();
        if (r2 != this.t.e()) goto L8;
        boolean r9 = true;
    L9:
        xo r3 = r2.i();
        ni r6 = r3.b[r18];
        d9[] r7 = a(r3.c[r18]);
        if (E() == true) goto L12;
    L14:
        boolean r14 = false;
    L15:
        if (r19 == true) goto L18;
        if (r14 == false) goto L18;
        boolean r8 = true;
    L19:
        this.K++;
        this.b.add(r1);
        r1.a(r6, r7, r2.c[r18], this.M, r8, r9, r2.g(), r2.f());
        r1.a(11, new a(this));
        this.p.b(r1);
        if (r14 == false) goto L23;
        r1.start();
        return;
    L23:
        return;
    L18:
        r8 = false;
        goto L19
    L12:
        if (this.y.e != 3) goto L14;
        r14 = true;
        goto L15
    L8:
        r9 = false;
        goto L9
    }

    private synchronized void a(Supplier r7, long r8) {
        monitor-enter(this);
        long r0 = this.r.c() + r8;     // Catch: Throwable -> L16
        boolean r2 = false;
    L5:
        if (((Boolean) r7.get()).booleanValue() == true) goto L12;
        if (r8 <= 0) goto L12;
        this.r.b();     // Catch: InterruptedException -> L10 Throwable -> L16
        wait(r8);     // Catch: InterruptedException -> L10 Throwable -> L16
    L11:
        r8 = r0 - this.r.c();     // Catch: Throwable -> L16
    L10:
        r2 = true;
    L12:
        if (r2 == false) goto L14;
        Thread.currentThread().interrupt();     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    private void a(b r6) {
        this.z.a(1);
        if (b.a(r6) == (-1)) goto L5;
        this.L = new h(new ph(b.b(r6), b.c(r6)), b.a(r6), b.d(r6));
    L5:
        a(this.u.a(b.b(r6), b.c(r6)), false);
    }

    private void a(b r3, int r4) {
        this.z.a(1);
        ae r0 = this.u;
        if (r4 != (-1)) goto L5;
        r4 = r0.c();
    L5:
        a(r0.a(r4, b.b(r3), b.c(r3)), false);
    }

    private void a(c r2) {
        this.z.a(1);
        throw null;
    }

    private void a(h r20) {
        boolean r8 = true;
        this.z.a(1);
        Pair r1 = a(this.y.a, r20, true, this.F, this.G, this.l, this.m);
        if (r1 != null) goto L5;
        Pair r7 = a(this.y.a);
        wd.a r9 = (wd.a) r7.first;
        long r12 = ((Long) r7.second).longValue();
        boolean r10 = !this.y.a.c();
        long r4 = r12;
        long r11 = -9223372036854775807L;
    L70:
    L64:
        th = th;
        long r13 = r4;
    L66:
        this.y = a(r9, r13, r11, r13, r10, 2);
        throw th;
    L21:
        if (this.y.a.c() == false) goto L24;
        this.L = r20;     // Catch: Throwable -> L64
    L29:
        long r14 = r4;
    L47:
        this.y = a(r9, r14, r11, r14, r10, 2);
        return;
    L24:
        if (r1 != null) goto L31;
        if (this.y.e == 1) goto L28;
        c(4);     // Catch: Throwable -> L64
    L28:
        a(false, true, false, true);     // Catch: Throwable -> L64
        goto L29
    L31:
        if (r9.equals(this.y.b) == false) goto L49;
        sd r2 = this.t.e();     // Catch: Throwable -> L64
        if (r2 != null) goto L35;
    L39:
        long r3 = r4;
    L41:
        if (r2.b(r3) != r2.b(this.y.s)) goto L51;
        lh r5 = this.y;     // Catch: Throwable -> L64
        int r6 = r5.e;     // Catch: Throwable -> L64
        if (r6 != 2) goto L45;
    L46:
        r14 = r5.s;     // Catch: Throwable -> L64
        goto L47
    L45:
        if (r6 == 3) goto L46;
    L51:
        if (this.y.e != 4) goto L53;
        boolean r0 = true;
    L54:
        long r15 = a(r9, r3, r0);     // Catch: Throwable -> L64
        if (r4 != r15) goto L59;
        r8 = false;
    L59:
        boolean r16 = r8 | r10;
        lh r17 = this.y;     // Catch: Throwable -> L62
        go r18 = r17.a;     // Catch: Throwable -> L62
        a(r18, r9, r18, r17.b, r11);     // Catch: Throwable -> L62
        r10 = r16;
        r14 = r15;
    L62:
        th = th;
        r10 = r16;
        r13 = r15;
        goto L66
    L53:
        r0 = false;
        goto L54
    L35:
        if (r2.d == false) goto L39;
        if (r4 == 0) goto L39;
        r3 = r2.a.a(r4, this.x);     // Catch: Throwable -> L64
        goto L41
    L49:
        r3 = r4;
        goto L51
    L5:
        Object r19 = r1.first;
        long r110 = ((Long) r1.second).longValue();
        if (r20.c != (-9223372036854775807L)) goto L8;
        r11 = -9223372036854775807L;
    L9:
        wd.a r21 = this.t.a(this.y.a, r19, r110);
        if (r21.a() == false) goto L16;
        this.y.a.a(r21.a, this.m);
        if (this.m.d(r21.b) != r21.c) goto L14;
        r110 = this.m.b();
    L17:
        r4 = r110;
        r10 = true;
    L19:
        r9 = r21;
        goto L70
    L14:
        r110 = 0;
        goto L17
    L16:
        if (r20.c == (-9223372036854775807L)) goto L17;
        r4 = r110;
        r10 = false;
        goto L19
    L8:
        r11 = r110;
        goto L9
    }

    public static /* synthetic */ void a(c8 r0, oh r1) {
        r0.c(r1);
    }

    private void a(fj r1) {
        this.x = r1;
    }

    private static void a(go r4, d r5, go.d r6, go.b r7) {
        int r8 = r4.a(r4.a(r5.d, r7).c, r6).q;
        Object r9 = r4.a(r8, r7, true).b;
        long r0 = r7.d;
        if (r0 == (-9223372036854775807L)) goto L5;
        long r1 = r0 - 1;
    L6:
        r5.a(r8, r1, r9);
        return;
    L5:
        r1 = Long.MAX_VALUE;
        goto L6
    }

    private void a(go r10, go r11) {
        if (r10.c() == true) goto L5;
    L7:
        int r0 = this.q.size() - 1;
    L8:
        if (r0 < 0) goto L13;
        if (a((d) this.q.get(r0), r10, r11, this.F, this.G, this.l, this.m) == true) goto L12;
        ((d) this.q.get(r0)).a.a(false);
        this.q.remove(r0);
    L12:
        r0 = r0 - 1;
        goto L8
    L13:
        Collections.sort(this.q);
        return;
    L5:
        if (r11.c() == false) goto L7;
    }

    private void a(go r4, wd.a r5, go r6, wd.a r7, long r8) {
        if (r4.c() == false) goto L5;
    L17:
        float r9 = this.p.a().a;
        mh r10 = this.y.n;
        if (r9 == r10.a) goto L23;
        this.p.a(r10);
        return;
    L23:
        return;
    L5:
        if (a(r4, r5) == false) goto L17;
        r4.a(r4.a(r5.a, this.m).c, this.l);
        this.v.a((od.f) yp.a(this.l.l));
        if (r8 == (-9223372036854775807L)) goto L10;
        this.v.a(a(r4, r5.a, r8));
        return;
    L10:
        Object r11 = this.l.a;
        Object r12 = null;
        if (r6.c() == true) goto L14;
        r12 = r6.a(r6.a(r7.a, this.m).c, this.l).a;
    L14:
        if (yp.a(r12, r11) == true) goto L22;
        this.v.a(-9223372036854775807L);
        return;
    }

    private void a(go r25, boolean r26) {
        g r7 = a(r25, this.y, this.L, this.t, this.F, this.G, this.l, this.m);
        wd.a r8 = r7.a;
        long r9 = r7.c;
        boolean r0 = r7.d;
        long r13 = r7.b;
        if (this.y.b.equals(r8) == true) goto L5;
    L8:
        boolean r16 = true;
    L9:
        int r17 = 3;
        h r6 = null;
        long r18 = -9223372036854775807L;
    L60:
        th = th;
    L62:
        lh r1 = this.y;
        go r4 = r1.a;
        wd.a r5 = r1.b;
        if (r7.f == false) goto L65;
        r18 = r13;
    L65:
        h r15 = r6;
        a(r25, r8, r4, r5, r18);
        if (r16 == false) goto L68;
    L69:
        lh r2 = this.y;
        Object r3 = r2.b.a;
        go r10 = r2.a;
        if (r16 == false) goto L77;
        if (r26 == false) goto L77;
        if (r10.c() == true) goto L77;
        if (r10.a(r3, this.m).g == true) goto L77;
        boolean r23 = true;
    L78:
        long r11 = this.y.d;
        if (r25.a(r3) != (-1)) goto L81;
        r17 = 4;
    L81:
        this.y = a(r8, r13, r9, r11, r23, r17);
    L82:
        B();
        a(r25, this.y.a);
        this.y = this.y.a(r25);
        if (r25.c() == true) goto L85;
        this.L = r15;
    L85:
        a(false);
        throw th;
    L77:
        r23 = false;
        goto L78
    L68:
        if (r9 == this.y.c) goto L82;
    L11:
        if (r7.e == true) goto L13;
    L89:
        if (r16 == true) goto L22;
        boolean r19 = false;
        if (this.t.a(r25, this.M, f()) == true) goto L32;
        c(false);     // Catch: Throwable -> L58
    L32:
        lh r12 = this.y;
        go r14 = r12.a;
        wd.a r20 = r12.b;
        if (r7.f == false) goto L35;
        long r21 = r13;
    L36:
        a(r25, r8, r14, r20, r21);
        if (r16 == false) goto L39;
    L40:
        lh r22 = this.y;
        Object r24 = r22.b.a;
        go r27 = r22.a;
        if (r16 == false) goto L48;
        if (r26 == false) goto L48;
        if (r27.c() == true) goto L48;
        if (r27.a(r24, this.m).g == true) goto L48;
        boolean r28 = true;
    L49:
        long r29 = this.y.d;
        if (r25.a(r24) != (-1)) goto L52;
        r17 = 4;
    L52:
        this.y = a(r8, r13, r9, r29, r28, r17);
    L53:
        B();
        a(r25, this.y.a);
        this.y = this.y.a(r25);
        if (r25.c() == true) goto L56;
        this.L = null;
    L56:
        a(r19);
        return;
    L48:
        r28 = false;
        goto L49
    L39:
        if (r9 == this.y.c) goto L53;
    L35:
        r21 = -9223372036854775807L;
        goto L36
    L22:
        r19 = false;
        if (r25.c() == true) goto L32;
        sd r30 = this.t.e();     // Catch: Throwable -> L58
    L25:
        if (r30 == null) goto L31;
        if (r30.f.a.equals(r8) == false) goto L29;
        r30.f = this.t.a(r25, r30.f);     // Catch: Throwable -> L58
        r30.m();     // Catch: Throwable -> L58
    L29:
        r30 = r30.d();     // Catch: Throwable -> L58
        goto L25
    L31:
        r13 = a(r8, r13, r0);     // Catch: Throwable -> L58
    L58:
        th = th;
        r6 = null;
        goto L62
    L13:
        if (this.y.e == 1) goto L15;
        c(4);     // Catch: Throwable -> L60
    L15:
        a(false, false, false, true);     // Catch: Throwable -> L60
        goto L89
    L5:
        if (r13 != this.y.s) goto L8;
        r16 = false;
        goto L9
    }

    private void a(li r2) {
        if (c(r2) == true) goto L5;
        return;
    L5:
        this.p.a(r2);
        b(r2);
        r2.f();
        this.K--;
    }

    private void a(li r2, long r3) {
        r2.g();
        if ((r2 instanceof co) == false) goto L6;
        ((co) r2).c(r3);
        return;
    }

    private void a(mh r4, float r5, boolean r6, boolean r7) {
        if (r6 == false) goto L6;
        if (r7 == false) goto L5;
        this.z.a(1);
    L5:
        this.y = this.y.a(r4);
    L6:
        a(r4.a);
        li[] r8 = this.a;
        int r9 = r8.length;
        int r0 = 0;
    L7:
        if (r0 >= r9) goto L12;
        li r1 = r8[r0];
        if (r1 == null) goto L11;
        r1.a(r5, r4.a);
    L11:
        r0 = r0 + 1;
        goto L7
    }

    private void a(mh r3, boolean r4) {
        a(r3, r3.a, true, r4);
    }

    private void a(qo r3, xo r4) {
        this.g.a(this.a, r3, r4.c);
    }

    private void a(tj r3) {
        this.z.a(1);
        a(this.u.a(r3), false);
    }

    private void a(IOException r2, int r3) {
        y7 r4 = y7.a(r2, r3);
        sd r5 = this.t.e();
        if (r5 == null) goto L5;
        r4 = r4.a(r5.f.a);
    L5:
        kc.a("ExoPlayerImplInternal", "Playback error", r4);
        a(false, false);
        this.y = this.y.a(r4);
    }

    private void a(boolean r6) {
        sd r0 = this.t.d();
        if (r0 != null) goto L5;
        wd.a r1 = this.y.b;
    L6:
        boolean r2 = !this.y.k.equals(r1);
        if (r2 == false) goto L9;
        this.y = this.y.a(r1);
    L9:
        lh r3 = this.y;
        if (r0 != null) goto L12;
        long r4 = r3.s;
    L13:
        r3.q = r4;
        this.y.r = h();
        if (r2 == true) goto L16;
        if (r6 == true) goto L16;
        return;
    L16:
        if (r0 != null) goto L18;
        return;
    L18:
        if (r0.d == false) goto L23;
        a(r0.h(), r0.i());
        return;
    L23:
        return;
    L12:
        r4 = r0.c();
        goto L13
    L5:
        r1 = r0.f.a;
        goto L6
    }

    private void a(boolean r2, int r3, boolean r4, int r5) {
        this.z.a(r4 ? 1 : 0);
        this.z.b(r5);
        this.y = this.y.a(r2, r3);
        this.D = false;
        b(r2);
        if (E() == true) goto L5;
        H();
        K();
        return;
    L5:
        int r6 = this.y.e;
        if (r6 != 3) goto L9;
        F();
    L8:
        this.i.c(2);
        return;
    L9:
        if (r6 == 2) goto L8;
    }

    private void a(boolean r5, AtomicBoolean r6) {
        if (this.H == r5) goto L14;
        this.H = r5;
        if (r5 == true) goto L14;
        li[] r7 = this.a;
        int r0 = r7.length;
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L14;
        li r2 = r7[r1];
        if (c(r2) == true) goto L13;
        if (this.b.remove(r2) == false) goto L13;
        r2.reset();
    L13:
        r1 = r1 + 1;
    L14:
        if (r6 == null) goto L23;
        monitor-enter(this);
        r6.set(true);     // Catch: Throwable -> L20
        notifyAll();     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }

    private void a(boolean r3, boolean r4) {
        if (r3 == false) goto L5;
    L8:
        boolean r5 = true;
    L9:
        a(r5, false, true, false);
        this.z.a(r4 ? 1 : 0);
        this.g.c();
        c(1);
        return;
    L5:
        if (this.H == false) goto L8;
        r5 = false;
        goto L9
    }

    private void a(boolean r30, boolean r31, boolean r32, boolean r33) {
        this.i.b(2);
        y7 r2 = null;
        this.P = null;
        this.D = false;
        this.p.c();
        this.M = 0;
        li[] r4 = this.a;
        int r5 = r4.length;
        int r6 = 0;
    L4:
        if (r6 >= r5) goto L13;
        a(r4[r6]);     // Catch: RuntimeException -> L8 Throwable -> L10
    L12:
        r6 = r6 + 1;
    L10:
        e = move-exception;
        kc.a("ExoPlayerImplInternal", "Disable failed.", e);
        goto L12
    L13:
        if (r30 == false) goto L23;
        li[] r7 = this.a;
        int r8 = r7.length;
        int r9 = 0;
    L15:
        if (r9 >= r8) goto L23;
        li r0 = r7[r9];
        if (this.b.remove(r0) == false) goto L22;
        r0.reset();     // Catch: RuntimeException -> L20
    L20:
        e = move-exception;
        kc.a("ExoPlayerImplInternal", "Reset failed.", e);
    L22:
        r9 = r9 + 1;
    L23:
        this.K = 0;
        lh r1 = this.y;
        wd.a r10 = r1.b;
        long r11 = r1.s;
        if (this.y.b.a() == false) goto L26;
    L29:
        long r12 = this.y.c;
    L30:
        if (r31 == false) goto L34;
        this.L = null;
        Pair r3 = a(this.y.a);
        r10 = (wd.a) r3.first;
        r11 = ((Long) r3.second).longValue();
        r12 = -9223372036854775807L;
        if (r10.equals(this.y.b) == true) goto L34;
        boolean r13 = true;
        wd.a r17 = r10;
        long r25 = r11;
    L35:
        this.t.c();
        this.E = false;
        lh r14 = this.y;
        go r15 = r14.a;
        int r16 = r14.e;
        if (r33 == true) goto L39;
        r2 = r14.f;
    L39:
        y7 r18 = r2;
        if (r13 == false) goto L42;
        qo r19 = qo.d;
    L43:
        qo r110 = r19;
        if (r13 == false) goto L46;
        xo r20 = this.f;
    L47:
        xo r111 = r20;
        if (r13 == false) goto L50;
        List r21 = ab.h();
    L51:
        List r112 = r21;
        lh r22 = this.y;
        wd.a r23 = r17;
        long r24 = r25;
        long r26 = r25;
        this.y = new lh(r15, r23, r12, r24, r16, r18, false, r110, r111, r112, r17, r22.l, r22.m, r22.n, r26, 0, r25, this.f820J, false);
        if (r32 == false) goto L66;
        this.u.e();
        return;
    L66:
        return;
    L50:
        r21 = r14.j;
        goto L51
    L46:
        r20 = r14.i;
        goto L47
    L42:
        r19 = r14.h;
    L34:
        r17 = r10;
        r25 = r11;
        r13 = false;
        goto L35
    L26:
        if (a(this.y, this.m) == true) goto L29;
        r12 = this.y.s;
        goto L30
    }

    private void a(boolean[] r7) {
        sd r0 = this.t.f();
        xo r1 = r0.i();
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= this.a.length) goto L12;
        if (r1.a(r3) == true) goto L10;
        if (this.b.remove(this.a[r3]) == false) goto L10;
        this.a[r3].reset();
    L10:
        r3 = r3 + 1;
    L12:
        if (r2 >= this.a.length) goto L17;
        if (r1.a(r2) == false) goto L16;
        a(r2, r7[r2]);
    L16:
        r2 = r2 + 1;
        goto L12
    L17:
        r0.g = true;
    }

    private boolean a(long r2, long r4) {
        if (this.f820J == true) goto L5;
    L8:
        c(r2, r4);
        return true;
    L5:
        if (this.I == false) goto L8;
        return false;
    }

    private static boolean a(d r15, go r16, go r17, int r18, boolean r19, go.d r20, go.b r21) {
        Object r2 = r15.d;
        if (r2 == null) goto L5;
        int r3 = r16.a(r2);
        if (r3 != (-1)) goto L19;
        return false;
    L19:
        if (r15.a.d() != Long.MIN_VALUE) goto L22;
        a(r16, r15, r20, r21);
        return true;
    L22:
        r15.b = r3;
        r17.a(r15.d, r21);
        if (r21.g == true) goto L25;
    L27:
        return true;
    L25:
        if (r17.a(r21.c, r20).p != r17.a(r15.d)) goto L27;
        long r5 = r15.c + r21.e();
        Pair r1 = r16.a(r20, r21, r16.a(r15.d, r21).c, r5);
        r15.a(r16.a(r1.first), ((Long) r1.second).longValue(), r1.first);
        goto L27
    L5:
        if (r15.a.d() != Long.MIN_VALUE) goto L7;
        long r4 = -9223372036854775807L;
    L8:
        Pair r6 = a(r16, new h(r15.a.f(), r15.a.h(), r4), false, r18, r19, r20, r21);
        if (r6 != null) goto L11;
        return false;
    L11:
        r15.a(r16.a(r6.first), ((Long) r6.second).longValue(), r6.first);
        if (r15.a.d() != Long.MIN_VALUE) goto L14;
        a(r16, r15, r20, r21);
    L14:
        return true;
    L7:
        r4 = r2.a(r15.a.d());
        goto L8
    }

    static /* synthetic */ boolean a(c8 r0, boolean r1) {
        r0.I = r1;
        return r1;
    }

    private boolean a(go r5, wd.a r6) {
        if (r6.a() == false) goto L5;
        return false;
    L5:
        if (r5.c() == true) goto L19;
        r5.a(r5.a(r6.a, this.m).c, this.l);
        if (this.l.e() == false) goto L16;
        go.d r7 = this.l;
        if (r7.j == true) goto L12;
        return false;
    L12:
        if (r7.g == (-9223372036854775807L)) goto L18;
        return true;
    L18:
        return false;
    L16:
        return false;
    L19:
        return false;
    }

    private static boolean a(lh r2, go.b r3) {
        wd.a r0 = r2.b;
        go r4 = r2.a;
        if (r4.c() == false) goto L5;
    L8:
        return true;
    L5:
        if (r4.a(r0.a, r3).g == true) goto L8;
        return false;
    }

    private boolean a(li r4, sd r5) {
        sd r0 = r5.d();
        if (r5.f.f == true) goto L5;
    L11:
        return false;
    L5:
        if (r0.d == false) goto L11;
        if ((r4 instanceof co) == false) goto L9;
    L10:
        return true;
    L9:
        if (r4.i() < r0.g()) goto L11;
        goto L10
    }

    private static d9[] a(f8 r4) {
        int r0 = 0;
        if (r4 == null) goto L5;
        int r1 = r4.b();
    L6:
        d9[] r2 = new d9[r1];
    L7:
        if (r0 >= r1) goto L9;
        r2[r0] = r4.a(r0);
        r0 = r0 + 1;
        goto L7
    L9:
        return r2;
    L5:
        r1 = 0;
        goto L6
    }

    private long b(long r6) {
        sd r0 = this.t.d();
        if (r0 != null) goto L6;
        return 0;
    L6:
        return Math.max(0, r6 - r0.d(this.M));
    }

    public static /* synthetic */ Boolean b(c8 r0) {
        return r0.l();
    }

    private void b() {
        c(true);
    }

    private void b(int r3) {
        this.F = r3;
        if (this.t.a(this.y.a, r3) == true) goto L5;
        c(true);
    L5:
        a(false);
    }

    private void b(long r10, long r12) {
        if (this.q.isEmpty() == false) goto L5;
        return;
    L5:
        if (this.y.b.a() == false) goto L8;
        return;
    L8:
        if (this.O == false) goto L10;
        r10 = r10 - 1;
        this.O = false;
    L10:
        lh r0 = this.y;
        int r1 = r0.a.a(r0.b.a);
        int r2 = Math.min(this.N, this.q.size());
        if (r2 <= 0) goto L13;
        d r3 = (d) this.q.get(r2 - 1);
    L14:
        if (r3 == null) goto L26;
        int r4 = r3.b;
        if (r4 > r1) goto L20;
        if (r4 != r1) goto L26;
        if (r3.c <= r10) goto L26;
    L20:
        int r5 = r2 - 1;
        if (r5 <= 0) goto L23;
        d r6 = (d) this.q.get(r2 - 2);
    L24:
        r3 = r6;
        r2 = r5;
        goto L14
    L23:
        r6 = null;
    L26:
        if (r2 >= this.q.size()) goto L74;
        d r7 = (d) this.q.get(r2);
        c8 r8 = this;
    L30:
        if (r7 == null) goto L42;
        if (r7.d == null) goto L42;
        int r9 = r7.b;
        if (r9 < r1) goto L38;
        if (r9 != r1) goto L42;
        if (r7.c > r10) goto L42;
    L38:
        r2 = r2 + 1;
        if (r2 < r8.q.size()) goto L40;
        r8 = r8;
        r7 = null;
        goto L30
    L40:
        r7 = (d) r8.q.get(r2);
    L42:
        if (r7 == null) goto L70;
        if (r7.d == null) goto L70;
        if (r7.b != r1) goto L70;
        long r11 = r7.c;
        if (r11 <= r10) goto L70;
        if (r11 > r12) goto L70;
        r8.e(r7.a);     // Catch: Throwable -> L63
        if (r7.a.a() == false) goto L55;
    L58:
        r8.q.remove(r2);
    L60:
        if (r2 < r8.q.size()) goto L61;
        r7 = null;
        goto L42
    L61:
        r7 = (d) r8.q.get(r2);
        goto L42
    L55:
        if (r7.a.i() == true) goto L58;
        r2 = r2 + 1;
    L63:
        th = move-exception;
        if (r7.a.a() == false) goto L67;
    L68:
        r8.q.remove(r2);
    L69:
        throw th;
    L67:
        if (r7.a.i() == false) goto L69;
    L70:
        r8.N = r2;
        return;
    L74:
        r8 = this;
        r7 = null;
        goto L30
    L13:
        r3 = null;
        goto L14
    }

    private void b(li r3) {
        if (r3.b() != 2) goto L6;
        r3.stop();
        return;
    }

    private void b(mh r2) {
        this.p.a(r2);
        a(this.p.a(), true);
    }

    private void b(oh r5) {
        if (r5.i() == false) goto L12;
        return;
    L12:
        r5.e().a(r5.g(), r5.c());     // Catch: Throwable -> L9
        r5.a(true);
        return;
    L9:
        th = move-exception;
        r5.a(true);
        throw th;
    }

    private void b(rd r3) {
        if (this.t.a(r3) == true) goto L5;
        return;
    L5:
        this.t.a(this.M);
        m();
    }

    private void b(boolean r6) {
        sd r0 = this.t.e();
    L3:
        if (r0 == null) goto L11;
        f8[] r1 = r0.i().c;
        int r2 = r1.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L10;
        f8 r4 = r1[r3];
        if (r4 == null) goto L9;
        r4.a(r6);
    L9:
        r3 = r3 + 1;
        goto L5
    L10:
        r0 = r0.d();
        goto L3
    }

    private void c() {
        long r1 = this.r.a();
        J();
        int r3 = this.y.e;
        if (r3 != 1) goto L5;
    L130:
        this.i.b(2);
        return;
    L5:
        if (r3 == 4) goto L130;
        sd r4 = this.t.e();
        if (r4 != null) goto L11;
        c(r1, 10);
        return;
    L11:
        lo.a("doSomeWork");
        K();
        if (r4.d == false) goto L50;
        long r13 = SystemClock.elapsedRealtime() * 1000;
        r4.a.a(this.y.s - this.n, this.o);
        int r7 = 0;
        boolean r8 = true;
        boolean r9 = true;
    L14:
        li[] r10 = this.a;
        if (r7 >= r10.length) goto L51;
        li r11 = r10[r7];
        if (c(r11) == false) goto L49;
        r11.a(this.M, r13);
        if (r8 == true) goto L22;
    L24:
        r8 = false;
    L26:
        if (r4.c[r7] == r11.o()) goto L28;
        boolean r5 = true;
    L29:
        if (r5 == false) goto L31;
    L33:
        boolean r6 = false;
    L34:
        if (r5 == true) goto L42;
        if (r6 == true) goto L42;
        if (r11.d() == true) goto L42;
        if (r11.c() == true) goto L42;
        boolean r12 = false;
    L43:
        if (r9 == false) goto L46;
        if (r12 == false) goto L46;
        r9 = true;
    L47:
        if (r12 == true) goto L49;
        r11.h();
    L46:
        r9 = false;
    L42:
        r12 = true;
        goto L43
    L31:
        if (r11.j() == false) goto L33;
        r6 = true;
        goto L34
    L28:
        r5 = false;
        goto L29
    L22:
        if (r11.c() == false) goto L24;
        r8 = true;
    L49:
        r7 = r7 + 1;
    L51:
        long r14 = r4.f.e;
        if (r8 == true) goto L54;
    L60:
        boolean r15 = false;
    L61:
        if (r15 == false) goto L66;
        if (this.C == false) goto L66;
        this.C = false;
        a(false, this.y.m, false, 5);
    L66:
        if (r15 == false) goto L72;
        if (r4.f.i == false) goto L72;
        c(4);
    L70:
        H();
    L90:
        if (this.y.e != 2) goto L109;
        int r16 = 0;
    L92:
        li[] r17 = this.a;
        if (r16 >= r17.length) goto L100;
        if (c(r17[r16]) == false) goto L99;
        if (this.a[r16].o() != r4.c[r16]) goto L99;
        this.a[r16].h();
    L99:
        r16 = r16 + 1;
        goto L92
    L100:
        lh r18 = this.y;
        if (r18.g == true) goto L109;
        if (r18.r >= 500000) goto L109;
        if (j() == false) goto L109;
        throw new IllegalStateException("Playback stuck buffering and not loading");
    L109:
        boolean r19 = this.f820J;
        lh r20 = this.y;
        if (r19 == r20.o) goto L113;
        this.y = r20.b(r19);
    L113:
        if (E() == true) goto L115;
    L116:
        int r21 = this.y.e;
        if (r21 != 2) goto L120;
    L118:
        boolean r2 = !a(r1, 10);
    L125:
        lh r22 = this.y;
        if (r22.p == r2) goto L128;
        this.y = r22.c(r2);
    L128:
        this.I = false;
        lo.a();
        return;
    L120:
        if (this.K == 0) goto L123;
        if (r21 == 4) goto L123;
        c(r1, 1000);
    L124:
        r2 = false;
    L123:
        this.i.b(2);
        goto L124
    L115:
        if (this.y.e == 3) goto L118;
    L72:
        if (this.y.e != 2) goto L79;
        if (h(r9) == false) goto L79;
        c(3);
        this.P = null;
        if (E() == false) goto L90;
        F();
    L79:
        if (this.y.e != 3) goto L90;
        if (this.K == 0) goto L83;
        if (r9 == true) goto L90;
    L86:
        this.D = E();
        c(2);
        if (this.D == false) goto L70;
        u();
        this.v.a();
        goto L70
    L83:
        if (k() == false) goto L86;
    L54:
        if (r4.d == false) goto L60;
        if (r14 != (-9223372036854775807L)) goto L58;
    L59:
        r15 = true;
        goto L61
    L58:
        if (r14 > this.y.s) goto L60;
    L50:
        r4.a.f();
        r8 = true;
        r9 = true;
        goto L51
    }

    private void c(int r3) {
        lh r0 = this.y;
        if (r0.e == r3) goto L6;
        this.y = r0.a(r3);
        return;
    }

    private void c(long r5) {
        sd r0 = this.t.e();
        if (r0 == null) goto L6;
        r5 = r0.e(r5);
    L6:
        this.M = r5;
        this.p.a(r5);
        li[] r6 = this.a;
        int r7 = r6.length;
        int r1 = 0;
    L7:
        if (r1 >= r7) goto L12;
        li r2 = r6[r1];
        if (c(r2) == false) goto L11;
        r2.a(this.M);
    L11:
        r1 = r1 + 1;
        goto L7
    L12:
        t();
    }

    private void c(long r3, long r5) {
        this.i.b(2);
        this.i.a(2, r3 + r5);
    }

    private /* synthetic */ void c(oh r3) {
        b(r3);     // Catch: y7 -> L4
        return;
    L4:
        e = move-exception;
        kc.a("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
        throw new RuntimeException(e);
    }

    private void c(rd r12) {
        if (this.t.a(r12) == true) goto L5;
        return;
    L5:
        sd r13 = this.t.d();
        r13.a(this.p.a().a, this.y.a);
        a(r13.h(), r13.i());
        if (r13 != this.t.e()) goto L8;
        c(r13.f.b);
        d();
        lh r0 = this.y;
        wd.a r2 = r0.b;
        long r7 = r13.f.b;
        this.y = a(r2, r7, r0.c, r7, false, 5);
    L8:
        m();
    }

    private void c(boolean r12) {
        wd.a r0 = this.t.e().f.a;
        long r3 = a(r0, this.y.s, true, false);
        if (r3 == this.y.s) goto L6;
        lh r1 = this.y;
        this.y = a(r0, r3, r1.c, r1.d, r12, 5);
        return;
    }

    private static boolean c(li r0) {
        if (r0.b() == 0) goto L5;
        return true;
    L5:
        return false;
    }

    private void d() {
        a(new boolean[this.a.length]);
    }

    private void d(long r6) {
        li[] r0 = this.a;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        li r3 = r0[r2];
        if (r3.o() == null) goto L7;
        a(r3, r6);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    private void d(oh r10) {
        if (r10.d() != (-9223372036854775807L)) goto L6;
        e(r10);
        return;
    L6:
        if (this.y.a.c() == false) goto L8;
        this.q.add(new d(r10));
        return;
    L8:
        d r0 = new d(r10);
        go r4 = this.y.a;
        if (a(r0, r4, r4, this.F, this.G, this.l, this.m) == false) goto L11;
        this.q.add(r0);
        Collections.sort(this.q);
        return;
    L11:
        r10.a(false);
    }

    private void d(boolean r4) {
        if (r4 != this.f820J) goto L5;
        return;
    L5:
        this.f820J = r4;
        lh r0 = this.y;
        int r1 = r0.e;
        if (r4 == false) goto L8;
    L13:
        this.y = r0.b(r4);
        return;
    L8:
        if (r1 == 4) goto L13;
        if (r1 == 1) goto L13;
        this.i.c(2);
    }

    private long e() {
        lh r0 = this.y;
        return a(r0.a, r0.b.a, r0.s);
    }

    private void e(oh r3) {
        if (r3.b() != this.k) goto L8;
        b(r3);
        int r4 = this.y.e;
        if (r4 == 3) goto L7;
        if (r4 == 2) goto L7;
        return;
    L7:
        this.i.c(2);
        return;
    L8:
        this.i.a(15, r3).a();
    }

    private void e(boolean r2) {
        this.B = r2;
        B();
        if (this.C == true) goto L5;
        return;
    L5:
        if (this.t.f() == this.t.e()) goto L9;
        c(true);
        a(false);
        return;
    }

    private long f() {
        sd r0 = this.t.f();
        if (r0 != null) goto L6;
        return 0;
    L6:
        long r1 = r0.f();
        if (r0.d == true) goto L9;
        return r1;
    L9:
        int r3 = 0;
    L10:
        li[] r4 = this.a;
        if (r3 >= r4.length) goto L22;
        if (c(r4[r3]) == false) goto L21;
        if (this.a[r3].o() != r0.c[r3]) goto L21;
        long r5 = this.a[r3].i();
        if (r5 == Long.MIN_VALUE) goto L19;
        r1 = Math.max(r5, r1);
        goto L21
    L19:
        return Long.MIN_VALUE;
    L21:
        r3 = r3 + 1;
        goto L10
    L22:
        return r1;
    }

    private void f(final oh r4) {
        Looper r0 = r4.b();
        if (r0.getThread().isAlive() == true) goto L6;
        kc.d("TAG", "Trying to send message on a dead thread.");
        r4.a(false);
        return;
    L6:
        this.r.a(r0, null).a(new uv(this, r4));
    }

    private void g(boolean r3) {
        this.G = r3;
        if (this.t.a(this.y.a, r3) == true) goto L5;
        c(true);
    L5:
        a(false);
    }

    private long h() {
        return b(this.y.q);
    }

    private boolean h(boolean r13) {
        if (this.K != 0) goto L7;
        return k();
    L7:
        if (r13 == true) goto L9;
        return false;
    L9:
        lh r14 = this.y;
        if (r14.g == true) goto L13;
        return true;
    L13:
        if (a(r14.a, this.t.e().f.a) == false) goto L15;
        long r3 = this.v.b();
    L16:
        long r10 = r3;
        sd r15 = this.t.d();
        if (r15.j() == true) goto L19;
    L21:
        boolean r1 = false;
    L23:
        if (r15.f.a.a() == true) goto L25;
    L27:
        boolean r16 = false;
    L28:
        if (r1 == true) goto L32;
        if (r16 == true) goto L32;
        if (this.g.a(h(), this.p.a().a, this.D, r10) == true) goto L32;
        return false;
    L32:
        return true;
    L25:
        if (r15.d == true) goto L27;
        r16 = true;
        goto L28
    L19:
        if (r15.f.i == false) goto L21;
        r1 = true;
        goto L23
    L15:
        r3 = -9223372036854775807L;
        goto L16
    }

    private boolean i() {
        sd r0 = this.t.f();
        if (r0.d == true) goto L5;
        return false;
    L5:
        int r1 = 0;
    L6:
        li[] r3 = this.a;
        if (r1 >= r3.length) goto L18;
        li r4 = r3[r1];
        yi r5 = r0.c[r1];
        if (r4.o() != r5) goto L17;
        if (r5 == null) goto L16;
        if (r4.j() == true) goto L16;
        if (a(r4, r0) == false) goto L17;
    L16:
        r1 = r1 + 1;
    L17:
        return false;
    L18:
        return true;
    }

    private boolean j() {
        sd r0 = this.t.d();
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.e() != Long.MIN_VALUE) goto L8;
        return false;
    L8:
        return true;
    }

    private boolean k() {
        sd r0 = this.t.e();
        long r1 = r0.f.e;
        if (r0.d == true) goto L5;
    L11:
        return false;
    L5:
        if (r1 != (-9223372036854775807L)) goto L7;
    L10:
        return true;
    L7:
        if (this.y.s < r1) goto L10;
        if (E() == true) goto L11;
        goto L10
    }

    private /* synthetic */ Boolean l() {
        return Boolean.valueOf(this.A);
    }

    private void m() {
        boolean r0 = D();
        this.E = r0;
        if (r0 == false) goto L5;
        this.t.d().a(this.M);
    L5:
        I();
    }

    private void n() {
        this.z.a(this.y);
        if (e.a(this.z) == false) goto L6;
        this.s.a(this.z);
        this.z = new e(this.y);
        return;
    }

    private void o() {
        this.t.a(this.M);
        if (this.t.h() == false) goto L11;
        ud r0 = this.t.a(this.M, this.y);
        if (r0 == null) goto L11;
        sd r1 = this.t.a(this.c, this.d, this.g.b(), this.u, r0, this.f);
        r1.a.a(this, r0.b);
        if (this.t.e() != r1) goto L9;
        c(r1.g());
    L9:
        a(false);
    L11:
        if (this.E == false) goto L13;
        this.E = j();
        I();
        return;
    L13:
        m();
    }

    private void p() {
        boolean r0 = false;
    L4:
        if (C() == false) goto L8;
        if (r0 == false) goto L7;
        n();
    L7:
        sd r1 = this.t.e();
        sd r2 = this.t.a();
        ud r3 = r2.f;
        wd.a r4 = r3.a;
        long r9 = r3.b;
        lh r5 = a(r4, r9, r3.c, r9, true, 0);
        this.y = r5;
        go r6 = r5.a;
        a(r6, r2.f.a, r6, r1.f.a, -9223372036854775807L);
        B();
        K();
        r0 = true;
        goto L4
    }

    private void q() {
        sd r0 = this.t.f();
        if (r0 != null) goto L5;
        return;
    L5:
        int r4 = 0;
        if (r0.d() == null) goto L44;
        if (this.C == true) goto L44;
        if (i() == true) goto L14;
        return;
    L14:
        if (r0.d().d == false) goto L16;
    L18:
        xo r1 = r0.i();
        sd r2 = this.t.b();
        xo r5 = r2.i();
        if (r2.d == true) goto L21;
    L24:
        int r3 = 0;
    L26:
        if (r3 >= this.a.length) goto L42;
        boolean r6 = r1.a(r3);
        boolean r7 = r5.a(r3);
        if (r6 == false) goto L41;
        if (this.a[r3].k() == true) goto L41;
        if (this.c[r3].e() != (-2)) goto L34;
        boolean r8 = true;
    L35:
        ni r9 = r1.b[r3];
        ni r10 = r5.b[r3];
        if (r7 == true) goto L38;
    L40:
        a(this.a[r3], r2.g());
        goto L41
    L38:
        if (r10.equals(r9) == false) goto L40;
        if (r8 == false) goto L41;
    L34:
        r8 = false;
    L41:
        r3 = r3 + 1;
        goto L26
    L42:
        return;
    L21:
        if (r2.a.h() == (-9223372036854775807L)) goto L24;
        d(r2.g());
        return;
    L16:
        if (this.M >= r0.d().g()) goto L18;
        return;
    L44:
        if (r0.f.i == true) goto L47;
        if (this.C == true) goto L47;
        return;
    L47:
        li[] r11 = this.a;
        if (r4 >= r11.length) goto L75;
        li r12 = r11[r4];
        yi r13 = r0.c[r4];
        if (r13 == null) goto L62;
        if (r12.o() != r13) goto L62;
        if (r12.j() == false) goto L62;
        long r14 = r0.f.e;
        if (r14 != (-9223372036854775807L)) goto L58;
    L60:
        long r15 = -9223372036854775807L;
    L61:
        a(r12, r15);
        goto L62
    L58:
        if (r14 == Long.MIN_VALUE) goto L60;
        r15 = r0.f() + r0.f.e;
    L62:
        r4 = r4 + 1;
        goto L47
    }

    private void r() {
        sd r0 = this.t.f();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.t.e() != r0) goto L7;
        return;
    L7:
        if (r0.g == false) goto L10;
        return;
    L10:
        if (z() == false) goto L15;
        d();
        return;
    }

    private void s() {
        a(this.u.a(), true);
    }

    private void t() {
        sd r0 = this.t.e();
    L3:
        if (r0 == null) goto L11;
        f8[] r1 = r0.i().c;
        int r2 = r1.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L10;
        f8 r4 = r1[r3];
        if (r4 == null) goto L9;
        r4.j();
    L9:
        r3 = r3 + 1;
        goto L5
    L10:
        r0 = r0.d();
        goto L3
    }

    private void u() {
        sd r0 = this.t.e();
    L3:
        if (r0 == null) goto L11;
        f8[] r1 = r0.i().c;
        int r2 = r1.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L10;
        f8 r4 = r1[r3];
        if (r4 == null) goto L9;
        r4.k();
    L9:
        r3 = r3 + 1;
        goto L5
    L10:
        r0 = r0.d();
        goto L3
    }

    private void w() {
        this.z.a(1);
        a(false, false, false, true);
        this.g.f();
        if (this.y.a.c() == false) goto L5;
        int r0 = 4;
    L6:
        c(r0);
        this.u.a(this.h.a());
        this.i.c(2);
        return;
    L5:
        r0 = 2;
        goto L6
    }

    private void y() {
        a(true, false, true, false);
        this.g.e();
        c(1);
        this.j.quit();
        monitor-enter(this);
        this.A = true;     // Catch: Throwable -> L7
        notifyAll();     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private boolean z() {
        sd r0 = this.t.f();
        xo r1 = r0.i();
        int r3 = 0;
        boolean r4 = false;
    L3:
        li[] r5 = this.a;
        if (r3 >= r5.length) goto L25;
        li r8 = r5[r3];
        if (c(r8) == false) goto L23;
        if (r8.o() == r0.c[r3]) goto L11;
        boolean r6 = true;
    L13:
        if (r1.a(r3) == false) goto L17;
        if (r6 == false) goto L23;
    L17:
        if (r8.k() == true) goto L20;
        r8.a(a(r1.c[r3]), r0.c[r3], r0.g(), r0.f());
        goto L23
    L20:
        if (r8.c() == false) goto L22;
        a(r8);
        goto L23
    L22:
        r4 = true;
        goto L23
    L11:
        r6 = false;
    L23:
        r3 = r3 + 1;
        goto L3
    L25:
        return !r4;
    }

    public void G() {
        this.i.d(6).a();
    }

    @Override // com.applovin.impl.ae.d
    public void a() {
        this.i.c(22);
    }

    public void a(int r4) {
        this.i.a(11, r4, 0).a();
    }

    public void a(long r1) {
        this.Q = r1;
    }

    public void a(go r3, int r4, long r5) {
        this.i.a(3, new h(r3, r4, r5)).a();
    }

    @Override // com.applovin.impl.lj.a
    public /* bridge */ /* synthetic */ void a(lj r1) {
        d((rd) r1);
    }

    @Override // com.applovin.impl.f6.a
    public void a(mh r3) {
        this.i.a(16, r3).a();
    }

    @Override // com.applovin.impl.oh.a
    public synchronized void a(oh r3) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A == false) goto L6;
    L11:
        kc.d("ExoPlayerImplInternal", "Ignoring messages sent after release.");     // Catch: Throwable -> L14
        r3.a(false);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L6:
        if (this.j.isAlive() == false) goto L11;
        this.i.a(14, r3).a();     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.applovin.impl.rd.a
    public void a(rd r3) {
        this.i.a(8, r3).a();
    }

    public void a(List r10, int r11, long r12, tj r14) {
        this.i.a(17, new b(r10, r14, r11, r12, null)).a();
    }

    public void a(boolean r3, int r4) {
        this.i.a(1, r3 ? 1 : 0, r4).a();
    }

    public void b(int r3, int r4, tj r5) {
        this.i.a(20, r3, r4, r5).a();
    }

    public void d(rd r3) {
        this.i.a(9, r3).a();
    }

    public void f(boolean r4) {
        this.i.a(12, r4 ? 1 : 0, 0).a();
    }

    public Looper g() {
        return this.k;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message r8) {
        int r2 = 1000;
    L66:
        e = move-exception;
        int r0 = e.b;
        if (r0 != 1) goto L74;
        if (e.a == false) goto L72;
        r2 = AdError.MEDIATION_ERROR_CODE;
    L79:
        a(e, r2);
    L97:
        n();
        return true;
    L72:
        r2 = 3003;
        goto L79
    L74:
        if (r0 != 4) goto L79;
        if (e.a == false) goto L78;
        r2 = 3002;
        goto L79
    L78:
        r2 = 3004;
    L64:
        e = move-exception;
        int r1 = e.a;
        IOException r9 = e;
    L82:
        a(r9, r1);
    L80:
        e = move-exception;
        r1 = e.a;
        r9 = e;
    L83:
        y7 e2 = e;
        if (e2.d != 1) goto L90;
        sd r3 = this.t.f();
        if (r3 == null) goto L90;
        e2 = e2.a(r3.f.a);
    L90:
        if (e2.k == true) goto L92;
    L94:
        y7 r4 = this.P;
        if (r4 != null) goto L96;
    L61:
        kc.a("ExoPlayerImplInternal", "Playback error", e2);
        a(true, false);
        this.y = this.y.a(e2);
        goto L97
    L96:
        r4.addSuppressed(e2);
        e2 = this.P;
        goto L61
    L92:
        if (this.P != null) goto L94;
        kc.c("ExoPlayerImplInternal", "Recoverable renderer error", e2);
        this.P = e2;
        ha r5 = this.i;
        r5.a(r5.a(25, e2));
    L62:
        e = move-exception;
        r1 = AdError.SERVER_ERROR_CODE;
        r9 = e;
    L54:
        e = move-exception;
        if ((e instanceof IllegalStateException) == false) goto L58;
    L59:
        r2 = 1004;
    L60:
        e2 = y7.a(e, r2);
        goto L61
    L58:
        if ((e instanceof IllegalArgumentException) == false) goto L60;
    L4:
        switch(r8.what) {
            case 0: goto L52;
            case 1: goto L48;
            case 2: goto L46;
            case 3: goto L45;
            case 4: goto L44;
            case 5: goto L43;
            case 6: goto L42;
            case 7: goto L40;
            case 8: goto L39;
            case 9: goto L38;
            case 10: goto L37;
            case 11: goto L36;
            case 12: goto L32;
            case 13: goto L27;
            case 14: goto L25;
            case 15: goto L24;
            case 16: goto L23;
            case 17: goto L22;
            case 18: goto L21;
            case 19: goto L20;
            case 20: goto L19;
            case 21: goto L18;
            case 22: goto L17;
            case 23: goto L13;
            case 24: goto L8;
            case 25: goto L6;
            default: goto L5;
        };     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
    L5:
        return false;
    L6:
        b();     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L17:
        s();     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L18:
        a((tj) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L19:
        a(r8.arg1, r8.arg2, (tj) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L20:
        b8.a(r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        a(null);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L21:
        a((b) r8.obj, r8.arg1);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L22:
        a((b) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L23:
        a((mh) r8.obj, false);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L24:
        f((oh) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L25:
        d((oh) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L36:
        b(r8.arg1);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L37:
        A();     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L38:
        b((rd) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L39:
        c((rd) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L40:
        y();     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        return true;
    L42:
        a(false, true);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L43:
        a((fj) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L44:
        b((mh) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L45:
        a((h) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L46:
        c();     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L52:
        w();     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L8:
        if (r8.arg1 != 1) goto L10;
        boolean r10 = true;
    L11:
        d(r10);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L10:
        r10 = false;
        goto L11
    L13:
        if (r8.arg1 == 0) goto L15;
        boolean r11 = true;
    L16:
        e(r11);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L15:
        r11 = false;
        goto L16
    L27:
        if (r8.arg1 == 0) goto L29;
        boolean r6 = true;
    L30:
        a(r6, (AtomicBoolean) r8.obj);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L29:
        r6 = false;
        goto L30
    L32:
        if (r8.arg1 == 0) goto L34;
        boolean r12 = true;
    L35:
        g(r12);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L34:
        r12 = false;
        goto L35
    L48:
        if (r8.arg1 == 0) goto L50;
        boolean r7 = true;
    L51:
        a(r7, r8.arg2, true, 1);     // Catch: RuntimeException -> L54 IOException -> L62 h5 -> L64 ah -> L66 x6.a -> L80 y7 -> L83
        goto L97
    L50:
        r7 = false;
        goto L51
    }

    public void v() {
        this.i.d(0).a();
    }

    public synchronized boolean x() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.A == true) goto L12;
        if (this.j.isAlive() == false) goto L12;
        this.i.c(7);     // Catch: Throwable -> L14
        a(new vv(this), this.w);     // Catch: Throwable -> L14
        boolean r0 = this.A;     // Catch: Throwable -> L14
        monitor-exit(this);
        return r0;
    L12:
        monitor-exit(this);
        return true;
    }
}
