package com.applovin.impl;

import android.os.Looper;
import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Objects;
import java.io.IOException;
import java.util.List;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class r0 implements nh.e, p1, xq, xd, x1.a, y6 {
    private final j3 a;
    private final go.b b;
    private final go.d c;
    private final a d;
    private final SparseArray f;
    private cc g;
    private nh h;
    private ha i;
    private boolean j;

    private static final class a {
        private final go.b a;
        private ab b;
        private cb c;
        private wd.a d;
        private wd.a e;
        private wd.a f;

        public a(go.b r1) {
            this.a = r1;
            this.b = ab.h();
            this.c = cb.h();
        }

        static /* synthetic */ ab a(a r0) {
            return r0.b;
        }

        private static wd.a a(nh r10, ab r11, wd.a r12, go.b r13) {
            go r0 = r10.n();
            int r1 = r10.v();
            if (r0.c() == false) goto L5;
            Object r2 = null;
        L7:
            if (r10.d() == false) goto L9;
        L12:
            int r14 = -1;
        L13:
            int r3 = 0;
        L15:
            if (r3 >= r11.size()) goto L21;
            wd.a r4 = (wd.a) r11.get(r3);
            if (a(r4, r2, r10.d(), r10.E(), r10.f(), r14) == true) goto L18;
            r3 = r3 + 1;
            goto L15
        L18:
            return r4;
        L21:
            if (r11.isEmpty() == false) goto L26;
            if (r12 == null) goto L26;
            if (a(r12, r2, r10.d(), r10.E(), r10.f(), r14) == false) goto L26;
            return r12;
        L26:
            return null;
        L9:
            if (r0.c() == true) goto L12;
            r14 = r0.a(r1, r13).a(r2.a(r10.getCurrentPosition()) - r13.e());
            goto L13
        L5:
            r2 = r0.b(r1);
            goto L7
        }

        private void a(cb.a r3, wd.a r4, go r5) {
            if (r4 != null) goto L5;
            return;
        L5:
            if (r5.a(r4.a) == (-1)) goto L7;
        L6:
            r3.a(r4, r5);
            return;
        L7:
            r5 = (go) this.c.get(r4);
            if (r5 != null) goto L6;
        }

        private void a(go r4) {
            cb.a r0 = cb.a();
            if (this.b.isEmpty() == false) goto L12;
            a(r0, this.e, r4);
            if (Objects.equal(this.f, this.e) == true) goto L8;
            a(r0, this.f, r4);
        L8:
            if (Objects.equal(this.d, this.e) == false) goto L10;
        L19:
            this.c = r0.a();
            return;
        L10:
            if (Objects.equal(this.d, this.f) == true) goto L19;
        L18:
            a(r0, this.d, r4);
            goto L19
        L12:
            int r1 = 0;
        L14:
            if (r1 >= this.b.size()) goto L17;
            a(r0, (wd.a) this.b.get(r1), r4);
            r1 = r1 + 1;
            goto L14
        L17:
            if (this.b.contains(this.d) == true) goto L19;
            goto L18
        }

        private static boolean a(wd.a r1, Object r2, boolean r3, int r4, int r5, int r6) {
            if (r1.a.equals(r2) == true) goto L5;
            return false;
        L5:
            if (r3 == true) goto L7;
        L10:
            if (r3 == false) goto L12;
            return false;
        L12:
            if (r1.b == (-1)) goto L14;
            return false;
        L14:
            if (r1.e != r6) goto L19;
        L15:
            return true;
        L19:
            return false;
        L7:
            if (r1.b != r4) goto L10;
            if (r1.c == r5) goto L15;
            goto L10
        }

        public go a(wd.a r2) {
            return (go) this.c.get(r2);
        }

        public wd.a a() {
            return this.d;
        }

        public void a(nh r4) {
            this.d = a(r4, this.b, this.e, this.a);
        }

        public void a(List r2, wd.a r3, nh r4) {
            this.b = ab.a(r2);
            if (r2.isEmpty() == true) goto L6;
            this.e = (wd.a) r2.get(0);
            this.f = (wd.a) a1.a(r3);
        L6:
            if (this.d != null) goto L8;
            this.d = a(r4, this.b, this.e, this.a);
        L8:
            a(r4.n());
        }

        public wd.a b() {
            if (this.b.isEmpty() == false) goto L6;
            return null;
        L6:
            return (wd.a) rb.b(this.b);
        }

        public void b(nh r4) {
            this.d = a(r4, this.b, this.e, this.a);
            a(r4.n());
        }

        public wd.a c() {
            return this.e;
        }

        public wd.a d() {
            return this.f;
        }
    }

    public r0(j3 r4) {
        this.a = (j3) a1.a(r4);
        this.g = new cc(yp.d(), r4, new u40());
        go.b r5 = new go.b();
        this.b = r5;
        this.c = new go.d();
        this.d = new a(r5);
        this.f = new SparseArray();
    }

    public static /* synthetic */ void A(s0.a r0, d9 r1, o5 r2, s0 r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void B(s0.a r0, yq r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void C(s0.a r0, s0 r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void D(s0.a r0, int r1, s0 r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void E(s0.a r0, Exception r1, s0 r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void F(s0.a r0, mh r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void G(s0.a r0, long r1, s0 r3) {
        a(r0, r1, r3);
    }

    public static /* synthetic */ void H(s0.a r0, int r1, nh.f r2, nh.f r3, s0 r4) {
        a(r0, r1, r2, r3, r4);
    }

    public static /* synthetic */ void I(s0.a r0, ic r1, pd r2, s0 r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void J(s0.a r0, int r1, int r2, s0 r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void K(s0.a r0, Exception r1, s0 r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void L(s0.a r0, String r1, long r2, long r4, s0 r6) {
        b(r0, r1, r2, r4, r6);
    }

    public static /* synthetic */ void M(s0.a r0, Exception r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void N(s0.a r0, int r1, s0 r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void O(s0.a r0, int r1, s0 r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void P(s0.a r0, we r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void Q(s0.a r0, boolean r1, int r2, s0 r3) {
        b(r0, r1, r2, r3);
    }

    public static /* synthetic */ void R(s0.a r0, s0 r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void S(s0.a r0, qo r1, uo r2, s0 r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void T(s0.a r0, String r1, s0 r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void U(s0.a r0, boolean r1, s0 r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void V(s0.a r0, ic r1, pd r2, IOException r3, boolean r4, s0 r5) {
        a(r0, r1, r2, r3, r4, r5);
    }

    public static /* synthetic */ void W(s0.a r0, s0 r1) {
        b(r0, r1);
    }

    public static /* synthetic */ void X(s0.a r0, s0 r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void Y(s0.a r0, l5 r1, s0 r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void Z(s0.a r0, s0 r1) {
        e(r0, r1);
    }

    private s0.a a(wd.a r4) {
        a1.a(this.h);
        if (r4 != null) goto L5;
        go r1 = null;
    L6:
        if (r4 == null) goto L11;
        if (r1 == null) goto L11;
        return a(r1, r1.a(r4.a, this.b).c, r4);
    L11:
        int r5 = this.h.t();
        go r2 = this.h.n();
        if (r5 < r2.b()) goto L16;
        r2 = go.a;
    L16:
        return a(r2, r5, null);
    L5:
        r1 = this.d.a(r4);
        goto L6
    }

    private /* synthetic */ void a(nh r3, s0 r4, z8 r5) {
        r4.a(r3, new s0.b(r5, this.f));
    }

    private static /* synthetic */ void a(s0.a r0, float r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, int r1, int r2, s0 r3) {
        r3.a(r0, r1, r2);
    }

    private static /* synthetic */ void a(s0.a r7, int r8, long r9, long r11, s0 r13) {
        r13.a(r7, r8, r9, r11);
    }

    private static /* synthetic */ void a(s0.a r0, int r1, long r2, s0 r4) {
        r4.a(r0, r1, r2);
    }

    private static /* synthetic */ void a(s0.a r0, int r1, nh.f r2, nh.f r3, s0 r4) {
        r4.a(r0, r1);
        r4.a(r0, r2, r3, r1);
    }

    private static /* synthetic */ void a(s0.a r0, int r1, s0 r2) {
        r2.f(r0);
        r2.b(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, long r1, int r3, s0 r4) {
        r4.a(r0, r1, r3);
    }

    private static /* synthetic */ void a(s0.a r0, long r1, s0 r3) {
        r3.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, d9 r1, o5 r2, s0 r3) {
        r3.b(r0, r1);
        r3.b(r0, r1, r2);
        r3.a(r0, 1, r1);
    }

    private static /* synthetic */ void a(s0.a r0, ic r1, pd r2, s0 r3) {
        r3.b(r0, r1, r2);
    }

    private static /* synthetic */ void a(s0.a r6, ic r7, pd r8, IOException r9, boolean r10, s0 r11) {
        r11.a(r6, r7, r8, r9, r10);
    }

    private static /* synthetic */ void a(s0.a r0, kh r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r1, l5 r2, s0 r3) {
        r3.c(r1, r2);
        r3.b(r1, 1, r2);
    }

    private static /* synthetic */ void a(s0.a r0, mh r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, nh.b r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, od r1, int r2, s0 r3) {
        r3.a(r0, r1, r2);
    }

    private static /* synthetic */ void a(s0.a r0, pd r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, qd r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, qo r1, uo r2, s0 r3) {
        r3.a(r0, r1, r2);
    }

    private static /* synthetic */ void a(s0.a r0, s0 r1) {
        r1.a(r0);
    }

    private static /* synthetic */ void a(s0.a r0, we r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r6, yq r7, s0 r8) {
        r8.a(r6, r7);
        r8.a(r6, r7.a, r7.b, r7.c, r7.d);
    }

    private static /* synthetic */ void a(s0.a r0, Exception r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, Object r1, long r2, s0 r4) {
        r4.a(r0, r1, r2);
    }

    private static /* synthetic */ void a(s0.a r7, String r8, long r9, long r11, s0 r13) {
        r13.a(r7, r8, r9);
        r13.b(r7, r8, r11, r9);
        r13.a(r7, 1, r8, r9);
    }

    private static /* synthetic */ void a(s0.a r0, String r1, s0 r2) {
        r2.b(r0, r1);
    }

    private static /* synthetic */ void a(s0.a r0, boolean r1, int r2, s0 r3) {
        r3.b(r0, r1, r2);
    }

    private static /* synthetic */ void a(s0.a r0, boolean r1, s0 r2) {
        r2.c(r0, r1);
        r2.e(r0, r1);
    }

    private static /* synthetic */ void a(s0 r0, z8 r1) {
    }

    public static /* synthetic */ void a0(s0.a r0, String r1, long r2, long r4, s0 r6) {
        a(r0, r1, r2, r4, r6);
    }

    private static /* synthetic */ void b(s0.a r7, int r8, long r9, long r11, s0 r13) {
        r13.b(r7, r8, r9, r11);
    }

    private static /* synthetic */ void b(s0.a r0, int r1, s0 r2) {
        r2.c(r0, r1);
    }

    private static /* synthetic */ void b(s0.a r0, d9 r1, o5 r2, s0 r3) {
        r3.a(r0, r1);
        r3.a(r0, r1, r2);
        r3.a(r0, 2, r1);
    }

    private static /* synthetic */ void b(s0.a r0, ic r1, pd r2, s0 r3) {
        r3.c(r0, r1, r2);
    }

    private static /* synthetic */ void b(s0.a r1, l5 r2, s0 r3) {
        r3.b(r1, r2);
        r3.a(r1, 1, r2);
    }

    private static /* synthetic */ void b(s0.a r0, s0 r1) {
        r1.b(r0);
    }

    private static /* synthetic */ void b(s0.a r0, Exception r1, s0 r2) {
        r2.d(r0, r1);
    }

    private static /* synthetic */ void b(s0.a r7, String r8, long r9, long r11, s0 r13) {
        r13.b(r7, r8, r9);
        r13.a(r7, r8, r11, r9);
        r13.a(r7, 2, r8, r9);
    }

    private static /* synthetic */ void b(s0.a r0, String r1, s0 r2) {
        r2.a(r0, r1);
    }

    private static /* synthetic */ void b(s0.a r0, boolean r1, int r2, s0 r3) {
        r3.a(r0, r1, r2);
    }

    private static /* synthetic */ void b(s0.a r0, boolean r1, s0 r2) {
        r2.b(r0, r1);
    }

    public static /* synthetic */ void b0(s0.a r0, String r1, s0 r2) {
        a(r0, r1, r2);
    }

    private static /* synthetic */ void c(s0.a r0, int r1, s0 r2) {
        r2.e(r0, r1);
    }

    private static /* synthetic */ void c(s0.a r0, ic r1, pd r2, s0 r3) {
        r3.a(r0, r1, r2);
    }

    private static /* synthetic */ void c(s0.a r1, l5 r2, s0 r3) {
        r3.d(r1, r2);
        r3.b(r1, 2, r2);
    }

    private static /* synthetic */ void c(s0.a r0, s0 r1) {
        r1.h(r0);
    }

    private static /* synthetic */ void c(s0.a r0, Exception r1, s0 r2) {
        r2.c(r0, r1);
    }

    private static /* synthetic */ void c(s0.a r0, boolean r1, s0 r2) {
        r2.a(r0, r1);
    }

    public static /* synthetic */ void c0(s0.a r0, ic r1, pd r2, s0 r3) {
        c(r0, r1, r2, r3);
    }

    private s0.a d() {
        return a(this.d.b());
    }

    private static /* synthetic */ void d(s0.a r0, int r1, s0 r2) {
        r2.f(r0, r1);
    }

    public static /* synthetic */ void d(s0.a r0, ic r1, pd r2, s0 r3) {
        b(r0, r1, r2, r3);
    }

    private static /* synthetic */ void d(s0.a r1, l5 r2, s0 r3) {
        r3.a(r1, r2);
        r3.a(r1, 2, r2);
    }

    private static /* synthetic */ void d(s0.a r0, s0 r1) {
        r1.c(r0);
    }

    private static /* synthetic */ void d(s0.a r0, Exception r1, s0 r2) {
        r2.b(r0, r1);
    }

    private static /* synthetic */ void d(s0.a r0, boolean r1, s0 r2) {
        r2.d(r0, r1);
    }

    public static /* synthetic */ void d0(s0.a r0, int r1, long r2, long r4, s0 r6) {
        a(r0, r1, r2, r4, r6);
    }

    private s0.a e() {
        return a(this.d.c());
    }

    private static /* synthetic */ void e(s0.a r0, int r1, s0 r2) {
        r2.d(r0, r1);
    }

    public static /* synthetic */ void e(s0.a r0, od r1, int r2, s0 r3) {
        a(r0, r1, r2, r3);
    }

    private static /* synthetic */ void e(s0.a r0, s0 r1) {
        r1.g(r0);
    }

    public static /* synthetic */ void e0(s0.a r0, float r1, s0 r2) {
        a(r0, r1, r2);
    }

    private s0.a f() {
        return a(this.d.d());
    }

    private s0.a f(int r2, wd.a r3) {
        a1.a(this.h);
        if (r3 != null) goto L5;
        go r4 = this.h.n();
        if (r2 < r4.b()) goto L14;
        r4 = go.a;
    L14:
        return a(r4, r2, null);
    L5:
        if (this.d.a(r3) == null) goto L8;
        return a(r3);
    L8:
        return a(go.a, r2, r3);
    }

    private static /* synthetic */ void f(s0.a r0, s0 r1) {
        r1.e(r0);
    }

    public static /* synthetic */ void f(s0 r0, z8 r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void f0(s0.a r0, kh r1, s0 r2) {
        a(r0, r1, r2);
    }

    private /* synthetic */ void g() {
        this.g.b();
    }

    public static /* synthetic */ void g(s0.a r0, d9 r1, o5 r2, s0 r3) {
        b(r0, r1, r2, r3);
    }

    private static /* synthetic */ void g(s0.a r0, s0 r1) {
        r1.d(r0);
    }

    public static /* synthetic */ void g0(s0.a r0, boolean r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void h(s0.a r0, boolean r1, int r2, s0 r3) {
        a(r0, r1, r2, r3);
    }

    public static /* synthetic */ void h0(s0.a r0, int r1, s0 r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void i(s0.a r0, int r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void j(s0.a r0, Object r1, long r2, s0 r4) {
        a(r0, r1, r2, r4);
    }

    public static /* synthetic */ void k(s0.a r0, pd r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void l(s0.a r0, s0 r1) {
        a(r0, r1);
    }

    public static /* synthetic */ void m(s0.a r0, nh.b r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void n(r0 r0, nh r1, s0 r2, z8 r3) {
        r0.a(r1, r2, r3);
    }

    public static /* synthetic */ void o(s0.a r0, l5 r1, s0 r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void p(r0 r0) {
        r0.g();
    }

    public static /* synthetic */ void q(s0.a r0, boolean r1, s0 r2) {
        c(r0, r1, r2);
    }

    public static /* synthetic */ void r(s0.a r0, qd r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void s(s0.a r0, int r1, long r2, long r4, s0 r6) {
        b(r0, r1, r2, r4, r6);
    }

    public static /* synthetic */ void t(s0.a r0, int r1, long r2, s0 r4) {
        a(r0, r1, r2, r4);
    }

    public static /* synthetic */ void u(s0.a r0, Exception r1, s0 r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void v(s0.a r0, l5 r1, s0 r2) {
        b(r0, r1, r2);
    }

    public static /* synthetic */ void w(s0.a r0, s0 r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void x(s0.a r0, boolean r1, s0 r2) {
        d(r0, r1, r2);
    }

    public static /* synthetic */ void y(s0.a r0, l5 r1, s0 r2) {
        a(r0, r1, r2);
    }

    public static /* synthetic */ void z(s0.a r0, long r1, int r3, s0 r4) {
        a(r0, r1, r3, r4);
    }

    protected final s0.a a(go r18, int r19, wd.a r20) {
        if (r18.c() == false) goto L5;
        wd.a r6 = null;
    L6:
        long r2 = this.a.c();
        if (r18.equals(this.h.n()) == true) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r6 != null) goto L14;
    L21:
        if (r1 == false) goto L24;
        long r7 = this.h.g();
    L28:
        return new s0.a(r2, r18, r19, r6, r7, this.h.n(), this.h.t(), this.d.a(), this.h.getCurrentPosition(), this.h.h());
    L24:
        if (r18.c() == false) goto L26;
    L25:
        r7 = 0;
        goto L28
    L26:
        r7 = r18.a(r19, this.c).b();
        goto L28
    L14:
        if (r6.a() == false) goto L21;
        if (r1 == false) goto L25;
        if (this.h.E() != r6.b) goto L25;
        if (this.h.f() != r6.c) goto L25;
        r7 = this.h.getCurrentPosition();
        goto L28
    L9:
        if (r19 != this.h.t()) goto L11;
        r1 = true;
        goto L12
    L5:
        r6 = r20;
        goto L6
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a() {
        u00.a(this);
    }

    @Override // com.applovin.impl.nh.e
    public final void a(final float r3) {
        final s0.a r0 = f();
        a(r0, 1019, new a60(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(final int r3) {
        final s0.a r0 = c();
        a(r0, 6, new a50(r0, r3));
    }

    @Override // com.applovin.impl.nh.e
    public void a(final int r3, final int r4) {
        final s0.a r0 = f();
        a(r0, 1029, new c50(r0, r3, r4));
    }

    @Override // com.applovin.impl.xq
    public final void a(final int r3, final long r4) {
        final s0.a r0 = e();
        a(r0, 1023, new g40(r0, r3, r4));
    }

    @Override // com.applovin.impl.x1.a
    public final void a(final int r10, final long r11, final long r13) {
        final s0.a r7 = d();
        a(r7, 1006, new k50(r7, r10, r11, r13));
    }

    @Override // com.applovin.impl.y6
    public final void a(int r2, wd.a r3) {
        final s0.a r4 = f(r2, r3);
        a(r4, 1034, new g50(r4));
    }

    @Override // com.applovin.impl.y6
    public final void a(int r1, wd.a r2, final int r3) {
        final s0.a r4 = f(r1, r2);
        a(r4, 1030, new s50(r4, r3));
    }

    @Override // com.applovin.impl.xd
    public final void a(int r1, wd.a r2, final ic r3, final pd r4) {
        final s0.a r5 = f(r1, r2);
        a(r5, 1002, new o50(r5, r3, r4));
    }

    @Override // com.applovin.impl.xd
    public final void a(int r7, wd.a r8, final ic r9, final pd r10, final IOException r11, final boolean r12) {
        final s0.a r13 = f(r7, r8);
        a(r13, 1003, new p40(r13, r9, r10, r11, r12));
    }

    @Override // com.applovin.impl.xd
    public final void a(int r1, wd.a r2, final pd r3) {
        final s0.a r4 = f(r1, r2);
        a(r4, 1004, new e50(r4, r3));
    }

    @Override // com.applovin.impl.y6
    public final void a(int r1, wd.a r2, final Exception r3) {
        final s0.a r4 = f(r1, r2);
        a(r4, 1032, new b60(r4, r3));
    }

    @Override // com.applovin.impl.p1
    public final void a(final long r3) {
        final s0.a r0 = f();
        a(r0, 1011, new z40(r0, r3));
    }

    @Override // com.applovin.impl.xq
    public final void a(final long r3, final int r5) {
        final s0.a r0 = e();
        a(r0, 1026, new l50(r0, r3, r5));
    }

    @Override // com.applovin.impl.xq
    public /* synthetic */ void a(d9 r1) {
        ea0.a(this, r1);
    }

    @Override // com.applovin.impl.xq
    public final void a(final d9 r3, final o5 r4) {
        final s0.a r0 = f();
        a(r0, 1022, new m50(r0, r3, r4));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(go r2, final int r3) {
        this.d.b((nh) a1.a(this.h));
        final s0.a r4 = c();
        a(r4, 0, new u50(r4, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(final kh r3) {
        if ((r3 instanceof y7) == false) goto L7;
        td r0 = ((y7) r3).j;
        if (r0 == null) goto L7;
        final s0.a r1 = a(new wd.a(r0));
    L8:
        if (r1 != null) goto L10;
        r1 = c();
    L10:
        a(r1, 10, new v40(r1, r3));
        return;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.applovin.impl.p1
    public final void a(final l5 r3) {
        final s0.a r0 = f();
        a(r0, 1008, new t40(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(final mh r3) {
        final s0.a r0 = c();
        a(r0, 12, new d50(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public void a(final nh.b r3) {
        final s0.a r0 = c();
        a(r0, 13, new q50(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(final nh.f r3, final nh.f r4, final int r5) {
        if (r5 != 1) goto L5;
        this.j = false;
    L5:
        this.d.a((nh) a1.a(this.h));
        final s0.a r0 = c();
        a(r0, 11, new i40(r0, r5, r3, r4));
    }

    public void a(final nh r3, Looper r4) {
        if (this.h != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        a1.b(r0);
        this.h = (nh) a1.a(r3);
        this.i = this.a.a(r4, null);
        this.g = this.g.a(r4, new a40(this, r3));
        return;
    L5:
        if (a.a(this.d).isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void a(nh r1, nh.d r2) {
        u00.j(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(final od r3, final int r4) {
        final s0.a r0 = c();
        a(r0, 1, new h40(r0, r3, r4));
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(p6 r1) {
        u00.l(this, r1);
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public void a(final qd r3) {
        final s0.a r0 = c();
        a(r0, 14, new h50(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(final qo r3, final uo r4) {
        final s0.a r0 = c();
        a(r0, 2, new w40(r0, r3, r4));
    }

    protected final void a(s0.a r2, int r3, cc.a r4) {
        this.f.put(r3, r2);
        this.g.b(r3, r4);
    }

    @Override // com.applovin.impl.nh.e
    public final void a(final we r3) {
        final s0.a r0 = c();
        a(r0, 1007, new k40(r0, r3));
    }

    @Override // com.applovin.impl.nh.e
    public final void a(final yq r3) {
        final s0.a r0 = f();
        a(r0, 1028, new j50(r0, r3));
    }

    @Override // com.applovin.impl.p1
    public final void a(final Exception r3) {
        final s0.a r0 = f();
        a(r0, 1018, new c60(r0, r3));
    }

    @Override // com.applovin.impl.xq
    public final void a(final Object r3, final long r4) {
        final s0.a r0 = f();
        a(r0, 1027, new f50(r0, r3, r4));
    }

    @Override // com.applovin.impl.xq
    public final void a(final String r3) {
        final s0.a r0 = f();
        a(r0, Segment.SHARE_MINIMUM, new f40(r0, r3));
    }

    @Override // com.applovin.impl.p1
    public final void a(final String r10, final long r11, final long r13) {
        final s0.a r7 = f();
        a(r7, 1009, new b50(r7, r10, r13, r11));
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void a(List r1) {
        u00.q(this, r1);
    }

    public final void a(List r3, wd.a r4) {
        this.d.a(r3, r4, (nh) a1.a(this.h));
    }

    @Override // com.applovin.impl.nh.e
    public final void a(final boolean r3) {
        final s0.a r0 = f();
        a(r0, 1017, new o40(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void a(final boolean r3, final int r4) {
        final s0.a r0 = c();
        a(r0, 5, new b40(r0, r3, r4));
    }

    @Override // com.applovin.impl.nh.c
    public final void b() {
        final s0.a r0 = c();
        a(r0, -1, new q40(r0));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void b(final int r3) {
        final s0.a r0 = c();
        a(r0, 4, new v50(r0, r3));
    }

    @Override // com.applovin.impl.p1
    public final void b(final int r10, final long r11, final long r13) {
        final s0.a r7 = f();
        a(r7, 1012, new n40(r7, r10, r11, r13));
    }

    @Override // com.applovin.impl.y6
    public final void b(int r2, wd.a r3) {
        final s0.a r4 = f(r2, r3);
        a(r4, 1035, new p50(r4));
    }

    @Override // com.applovin.impl.xd
    public final void b(int r1, wd.a r2, final ic r3, final pd r4) {
        final s0.a r5 = f(r1, r2);
        a(r5, 1000, new y50(r5, r3, r4));
    }

    @Override // com.applovin.impl.nh.e
    public /* synthetic */ void b(int r1, boolean r2) {
        u00.u(this, r1, r2);
    }

    @Override // com.applovin.impl.p1
    public /* synthetic */ void b(d9 r1) {
        b20.a(this, r1);
    }

    @Override // com.applovin.impl.p1
    public final void b(final d9 r3, final o5 r4) {
        final s0.a r0 = f();
        a(r0, 1010, new z50(r0, r3, r4));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public /* synthetic */ void b(kh r1) {
        u00.v(this, r1);
    }

    @Override // com.applovin.impl.xq
    public final void b(final l5 r3) {
        final s0.a r0 = e();
        a(r0, 1025, new x40(r0, r3));
    }

    @Override // com.applovin.impl.xq
    public final void b(final Exception r3) {
        final s0.a r0 = f();
        a(r0, 1038, new j40(r0, r3));
    }

    @Override // com.applovin.impl.p1
    public final void b(final String r3) {
        final s0.a r0 = f();
        a(r0, 1013, new i50(r0, r3));
    }

    @Override // com.applovin.impl.xq
    public final void b(final String r10, final long r11, final long r13) {
        final s0.a r7 = f();
        a(r7, 1021, new l40(r7, r10, r13, r11));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void b(final boolean r3) {
        final s0.a r0 = c();
        a(r0, 9, new t50(r0, r3));
    }

    @Override // com.applovin.impl.nh.c
    public final void b(final boolean r3, final int r4) {
        final s0.a r0 = c();
        a(r0, -1, new m40(r0, r3, r4));
    }

    protected final s0.a c() {
        return a(this.d.a());
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void c(final int r3) {
        final s0.a r0 = c();
        a(r0, 8, new y40(r0, r3));
    }

    @Override // com.applovin.impl.y6
    public final void c(int r2, wd.a r3) {
        final s0.a r4 = f(r2, r3);
        a(r4, 1033, new d60(r4));
    }

    @Override // com.applovin.impl.xd
    public final void c(int r1, wd.a r2, final ic r3, final pd r4) {
        final s0.a r5 = f(r1, r2);
        a(r5, 1001, new w50(r5, r3, r4));
    }

    @Override // com.applovin.impl.p1
    public final void c(final l5 r3) {
        final s0.a r0 = e();
        a(r0, 1014, new x50(r0, r3));
    }

    @Override // com.applovin.impl.p1
    public final void c(final Exception r3) {
        final s0.a r0 = f();
        a(r0, 1037, new z30(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public final void c(final boolean r3) {
        final s0.a r0 = c();
        a(r0, 3, new s40(r0, r3));
    }

    @Override // com.applovin.impl.y6
    public final void d(int r2, wd.a r3) {
        final s0.a r4 = f(r2, r3);
        a(r4, 1031, new r50(r4));
    }

    @Override // com.applovin.impl.xq
    public final void d(final l5 r3) {
        final s0.a r0 = f();
        a(r0, 1020, new r40(r0, r3));
    }

    @Override // com.applovin.impl.nh.e, com.applovin.impl.nh.c
    public void d(final boolean r3) {
        final s0.a r0 = c();
        a(r0, 7, new c40(r0, r3));
    }

    @Override // com.applovin.impl.nh.c
    public /* synthetic */ void e(int r1) {
        t00.s(this, r1);
    }

    @Override // com.applovin.impl.y6
    public /* synthetic */ void e(int r1, wd.a r2) {
        ra0.a(this, r1, r2);
    }

    @Override // com.applovin.impl.nh.c
    public /* synthetic */ void e(boolean r1) {
        t00.t(this, r1);
    }

    public final void h() {
        if (this.j == true) goto L6;
        final s0.a r0 = c();
        this.j = true;
        a(r0, -1, new n50(r0));
        return;
    }

    public void i() {
        final s0.a r0 = c();
        this.f.put(1036, r0);
        a(r0, 1036, new d40(r0));
        ((ha) a1.b(this.i)).a(new e40(this));
    }
}
