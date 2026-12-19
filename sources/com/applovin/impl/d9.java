package com.applovin.impl;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d9 implements m2 {
    private static final d9 H = null;
    public static final m2.a I = null;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    private int G;
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final we k;
    public final String l;
    public final String m;
    public final int n;
    public final List o;
    public final w6 p;
    public final long q;
    public final int r;
    public final int s;
    public final float t;
    public final int u;
    public final float v;
    public final byte[] w;
    public final int x;
    public final p3 y;
    public final int z;

    static /* synthetic */ class a {
    }

    public static final class b {
        private int A;
        private int B;
        private int C;
        private int D;
        private String a;
        private String b;
        private String c;
        private int d;
        private int e;
        private int f;
        private int g;
        private String h;
        private we i;
        private String j;
        private String k;
        private int l;
        private List m;
        private w6 n;
        private long o;
        private int p;
        private int q;
        private float r;
        private int s;
        private float t;
        private byte[] u;
        private int v;
        private p3 w;
        private int x;
        private int y;
        private int z;

        public b() {
            this.f = -1;
            this.g = -1;
            this.l = -1;
            this.o = Long.MAX_VALUE;
            this.p = -1;
            this.q = -1;
            this.r = -1.0f;
            this.t = 1.0f;
            this.v = -1;
            this.x = -1;
            this.y = -1;
            this.z = -1;
            this.C = -1;
            this.D = 0;
        }

        private b(d9 r3) {
            this.a = r3.a;
            this.b = r3.b;
            this.c = r3.c;
            this.d = r3.d;
            this.e = r3.f;
            this.f = r3.g;
            this.g = r3.h;
            this.h = r3.j;
            this.i = r3.k;
            this.j = r3.l;
            this.k = r3.m;
            this.l = r3.n;
            this.m = r3.o;
            this.n = r3.p;
            this.o = r3.q;
            this.p = r3.r;
            this.q = r3.s;
            this.r = r3.t;
            this.s = r3.u;
            this.t = r3.v;
            this.u = r3.w;
            this.v = r3.x;
            this.w = r3.y;
            this.x = r3.z;
            this.y = r3.A;
            this.z = r3.B;
            this.A = r3.C;
            this.B = r3.D;
            this.C = r3.E;
            this.D = r3.F;
        }

        /* synthetic */ b(d9 r1, a r2) {
            this(r1);
        }

        static /* synthetic */ int A(b r0) {
            return r0.f;
        }

        static /* synthetic */ int B(b r0) {
            return r0.g;
        }

        static /* synthetic */ String C(b r0) {
            return r0.h;
        }

        static /* synthetic */ we D(b r0) {
            return r0.i;
        }

        static /* synthetic */ String a(b r0) {
            return r0.a;
        }

        static /* synthetic */ String b(b r0) {
            return r0.j;
        }

        static /* synthetic */ String c(b r0) {
            return r0.k;
        }

        static /* synthetic */ int d(b r0) {
            return r0.l;
        }

        static /* synthetic */ List e(b r0) {
            return r0.m;
        }

        static /* synthetic */ w6 f(b r0) {
            return r0.n;
        }

        static /* synthetic */ long g(b r2) {
            return r2.o;
        }

        static /* synthetic */ int h(b r0) {
            return r0.p;
        }

        static /* synthetic */ int i(b r0) {
            return r0.q;
        }

        static /* synthetic */ float j(b r0) {
            return r0.r;
        }

        static /* synthetic */ int k(b r0) {
            return r0.s;
        }

        static /* synthetic */ String l(b r0) {
            return r0.b;
        }

        static /* synthetic */ float m(b r0) {
            return r0.t;
        }

        static /* synthetic */ byte[] n(b r0) {
            return r0.u;
        }

        static /* synthetic */ int o(b r0) {
            return r0.v;
        }

        static /* synthetic */ p3 p(b r0) {
            return r0.w;
        }

        static /* synthetic */ int q(b r0) {
            return r0.x;
        }

        static /* synthetic */ int r(b r0) {
            return r0.y;
        }

        static /* synthetic */ int s(b r0) {
            return r0.z;
        }

        static /* synthetic */ int t(b r0) {
            return r0.A;
        }

        static /* synthetic */ int u(b r0) {
            return r0.B;
        }

        static /* synthetic */ int v(b r0) {
            return r0.C;
        }

        static /* synthetic */ String w(b r0) {
            return r0.c;
        }

        static /* synthetic */ int x(b r0) {
            return r0.D;
        }

        static /* synthetic */ int y(b r0) {
            return r0.d;
        }

        static /* synthetic */ int z(b r0) {
            return r0.e;
        }

        public b a(float r1) {
            this.r = r1;
            return this;
        }

        public b a(int r1) {
            this.C = r1;
            return this;
        }

        public b a(long r1) {
            this.o = r1;
            return this;
        }

        public b a(p3 r1) {
            this.w = r1;
            return this;
        }

        public b a(w6 r1) {
            this.n = r1;
            return this;
        }

        public b a(we r1) {
            this.i = r1;
            return this;
        }

        public b a(String r1) {
            this.h = r1;
            return this;
        }

        public b a(List r1) {
            this.m = r1;
            return this;
        }

        public b a(byte[] r1) {
            this.u = r1;
            return this;
        }

        public d9 a() {
            return new d9(this, null);
        }

        public b b(float r1) {
            this.t = r1;
            return this;
        }

        public b b(int r1) {
            this.f = r1;
            return this;
        }

        public b b(String r1) {
            this.j = r1;
            return this;
        }

        public b c(int r1) {
            this.x = r1;
            return this;
        }

        public b c(String r1) {
            this.a = r1;
            return this;
        }

        public b d(int r1) {
            this.D = r1;
            return this;
        }

        public b d(String r1) {
            this.b = r1;
            return this;
        }

        public b e(int r1) {
            this.A = r1;
            return this;
        }

        public b e(String r1) {
            this.c = r1;
            return this;
        }

        public b f(int r1) {
            this.B = r1;
            return this;
        }

        public b f(String r1) {
            this.k = r1;
            return this;
        }

        public b g(int r1) {
            this.q = r1;
            return this;
        }

        public b h(int r1) {
            this.a = Integer.toString(r1);
            return this;
        }

        public b i(int r1) {
            this.l = r1;
            return this;
        }

        public b j(int r1) {
            this.z = r1;
            return this;
        }

        public b k(int r1) {
            this.g = r1;
            return this;
        }

        public b l(int r1) {
            this.e = r1;
            return this;
        }

        public b m(int r1) {
            this.s = r1;
            return this;
        }

        public b n(int r1) {
            this.y = r1;
            return this;
        }

        public b o(int r1) {
            this.d = r1;
            return this;
        }

        public b p(int r1) {
            this.v = r1;
            return this;
        }

        public b q(int r1) {
            this.p = r1;
            return this;
        }
    }

    static {
        H = new b().a();
        I = new ew();
    }

    private d9(b r6) {
        this.a = b.a(r6);
        this.b = b.l(r6);
        this.c = yp.f(b.w(r6));
        this.d = b.y(r6);
        this.f = b.z(r6);
        int r0 = b.A(r6);
        this.g = r0;
        int r1 = b.B(r6);
        this.h = r1;
        if (r1 == (-1)) goto L5;
        r0 = r1;
    L5:
        this.i = r0;
        this.j = b.C(r6);
        this.k = b.D(r6);
        this.l = b.b(r6);
        this.m = b.c(r6);
        this.n = b.d(r6);
        if (b.e(r6) != null) goto L8;
        List r2 = Collections.emptyList();
    L9:
        this.o = r2;
        w6 r3 = b.f(r6);
        this.p = r3;
        this.q = b.g(r6);
        this.r = b.h(r6);
        this.s = b.i(r6);
        this.t = b.j(r6);
        int r4 = 0;
        if (b.k(r6) != (-1)) goto L12;
        int r5 = 0;
    L13:
        this.u = r5;
        if (b.m(r6) != (-1.0f)) goto L16;
        float r7 = 1.0f;
    L17:
        this.v = r7;
        this.w = b.n(r6);
        this.x = b.o(r6);
        this.y = b.p(r6);
        this.z = b.q(r6);
        this.A = b.r(r6);
        this.B = b.s(r6);
        if (b.t(r6) != (-1)) goto L20;
        int r8 = 0;
    L21:
        this.C = r8;
        if (b.u(r6) == (-1)) goto L25;
        r4 = b.u(r6);
    L25:
        this.D = r4;
        this.E = b.v(r6);
        if (b.x(r6) != 0) goto L29;
        if (r3 == null) goto L29;
        int r9 = 1;
    L30:
        this.F = r9;
        return;
    L29:
        r9 = b.x(r6);
        goto L30
    L20:
        r8 = b.t(r6);
        goto L21
    L16:
        r7 = b.m(r6);
        goto L17
    L12:
        r5 = b.k(r6);
        goto L13
    L8:
        r2 = b.e(r6);
        goto L9
    }

    /* synthetic */ d9(b r1, a r2) {
        this(r1);
    }

    private static d9 a(Bundle r6) {
        b r0 = new b();
        n2.a(r6);
        int r1 = 0;
        String r2 = r6.getString(b(0));
        d9 r3 = H;
        r0.c((String) a(r2, r3.a)).d((String) a(r6.getString(b(1)), r3.b)).e((String) a(r6.getString(b(2)), r3.c)).o(r6.getInt(b(3), r3.d)).l(r6.getInt(b(4), r3.f)).b(r6.getInt(b(5), r3.g)).k(r6.getInt(b(6), r3.h)).a((String) a(r6.getString(b(7)), r3.j)).a((we) a((we) r6.getParcelable(b(8)), r3.k)).b((String) a(r6.getString(b(9)), r3.l)).f((String) a(r6.getString(b(10)), r3.m)).i(r6.getInt(b(11), r3.n));
        ArrayList r4 = new ArrayList();
    L3:
        byte[] r5 = r6.getByteArray(c(r1));
        if (r5 == null) goto L5;
        r4.add(r5);
        r1 = r1 + 1;
        goto L3
    L5:
        b r7 = r0.a(r4).a((w6) r6.getParcelable(b(13)));
        String r8 = b(14);
        d9 r9 = H;
        r7.a(r6.getLong(r8, r9.q)).q(r6.getInt(b(15), r9.r)).g(r6.getInt(b(16), r9.s)).a(r6.getFloat(b(17), r9.t)).m(r6.getInt(b(18), r9.u)).b(r6.getFloat(b(19), r9.v)).a(r6.getByteArray(b(20))).p(r6.getInt(b(21), r9.x)).a((p3) n2.a(p3.g, r6.getBundle(b(22)))).c(r6.getInt(b(23), r9.z)).n(r6.getInt(b(24), r9.A)).j(r6.getInt(b(25), r9.B)).e(r6.getInt(b(26), r9.C)).f(r6.getInt(b(27), r9.D)).a(r6.getInt(b(28), r9.E)).d(r6.getInt(b(29), r9.F));
        return r0.a();
    }

    private static Object a(Object r0, Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1;
    }

    public static /* synthetic */ d9 b(Bundle r0) {
        return a(r0);
    }

    private static String b(int r1) {
        return Integer.toString(r1, 36);
    }

    private static String c(int r2) {
        return b(12) + "_" + Integer.toString(r2, 36);
    }

    public b a() {
        return new b(this, null);
    }

    public d9 a(int r2) {
        return a().d(r2).a();
    }

    public boolean a(d9 r5) {
        if (this.o.size() == r5.o.size()) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.o.size()) goto L12;
        if (Arrays.equals((byte[]) this.o.get(r0), (byte[]) r5.o.get(r0)) == false) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    public int b() {
        int r0 = this.r;
        if (r0 == (-1)) goto L9;
        int r2 = this.s;
        if (r2 != (-1)) goto L8;
        return -1;
    L8:
        return r0 * r2;
    L9:
        return -1;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L79:
        return false;
    L8:
        if (d9.class != r8.getClass()) goto L79;
        d9 r9 = (d9) r8;
        int r2 = this.G;
        if (r2 == 0) goto L17;
        int r3 = r9.G;
        if (r3 == 0) goto L17;
        if (r2 == r3) goto L17;
        return false;
    L17:
        if (this.d == r9.d) goto L19;
    L77:
        return false;
    L19:
        if (this.f != r9.f) goto L77;
        if (this.g != r9.g) goto L77;
        if (this.h != r9.h) goto L77;
        if (this.n != r9.n) goto L77;
        if (this.q != r9.q) goto L77;
        if (this.r != r9.r) goto L77;
        if (this.s != r9.s) goto L77;
        if (this.u != r9.u) goto L77;
        if (this.x != r9.x) goto L77;
        if (this.z != r9.z) goto L77;
        if (this.A != r9.A) goto L77;
        if (this.B != r9.B) goto L77;
        if (this.C != r9.C) goto L77;
        if (this.D != r9.D) goto L77;
        if (this.E != r9.E) goto L77;
        if (this.F != r9.F) goto L77;
        if (Float.compare(this.t, r9.t) != 0) goto L77;
        if (Float.compare(this.v, r9.v) != 0) goto L77;
        if (yp.a(this.a, r9.a) == false) goto L77;
        if (yp.a(this.b, r9.b) == false) goto L77;
        if (yp.a(this.j, r9.j) == false) goto L77;
        if (yp.a(this.l, r9.l) == false) goto L77;
        if (yp.a(this.m, r9.m) == false) goto L77;
        if (yp.a(this.c, r9.c) == false) goto L77;
        if (Arrays.equals(this.w, r9.w) == false) goto L77;
        if (yp.a(this.k, r9.k) == false) goto L77;
        if (yp.a(this.y, r9.y) == false) goto L77;
        if (yp.a(this.p, r9.p) == false) goto L77;
        if (a(r9) == false) goto L77;
        return true;
    }

    public int hashCode() {
        if (this.G != 0) goto L34;
        String r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L7;
        int r2 = 0;
    L8:
        int r3 = (r2 + 527) * 31;
        String r4 = this.b;
        if (r4 == null) goto L11;
        int r5 = r4.hashCode();
    L12:
        int r6 = (r3 + r5) * 31;
        String r7 = this.c;
        if (r7 != null) goto L15;
        int r8 = 0;
    L16:
        int r9 = (((((((((r6 + r8) * 31) + this.d) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31;
        String r10 = this.j;
        if (r10 != null) goto L19;
        int r11 = 0;
    L20:
        int r12 = (r9 + r11) * 31;
        we r13 = this.k;
        if (r13 != null) goto L23;
        int r14 = 0;
    L24:
        int r15 = (r12 + r14) * 31;
        String r16 = this.l;
        if (r16 != null) goto L27;
        int r17 = 0;
    L28:
        int r18 = (r15 + r17) * 31;
        String r19 = this.m;
        if (r19 == null) goto L32;
        r1 = r19.hashCode();
    L32:
        this.G = ((((((((((((((((((((((((((((((r18 + r1) * 31) + this.n) * 31) + ((int) this.q)) * 31) + this.r) * 31) + this.s) * 31) + Float.floatToIntBits(this.t)) * 31) + this.u) * 31) + Float.floatToIntBits(this.v)) * 31) + this.x) * 31) + this.z) * 31) + this.A) * 31) + this.B) * 31) + this.C) * 31) + this.D) * 31) + this.E) * 31) + this.F;
        goto L34
    L27:
        r17 = r16.hashCode();
        goto L28
    L23:
        r14 = r13.hashCode();
        goto L24
    L19:
        r11 = r10.hashCode();
        goto L20
    L15:
        r8 = r7.hashCode();
        goto L16
    L11:
        r5 = 0;
        goto L12
    L7:
        r2 = r0.hashCode();
    L34:
        return this.G;
    }

    public String toString() {
        return "Format(" + this.a + ", " + this.b + ", " + this.l + ", " + this.m + ", " + this.j + ", " + this.i + ", " + this.c + ", [" + this.r + ", " + this.s + ", " + this.t + "], [" + this.z + ", " + this.A + "])";
    }
}
