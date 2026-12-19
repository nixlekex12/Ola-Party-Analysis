package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public abstract class go implements m2 {
    public static final go a = null;
    public static final m2.a b = null;

    class a extends go {
        a() {
        }

        @Override // com.applovin.impl.go
        public int a() {
            return 0;
        }

        @Override // com.applovin.impl.go
        public int a(Object r1) {
            return -1;
        }

        @Override // com.applovin.impl.go
        public b a(int r1, b r2, boolean r3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.impl.go
        public d a(int r1, d r2, long r3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.applovin.impl.go
        public int b() {
            return 0;
        }

        @Override // com.applovin.impl.go
        public Object b(int r1) {
            throw new IndexOutOfBoundsException();
        }
    }

    public static final class b implements m2 {
        public static final m2.a i = null;
        public Object a;
        public Object b;
        public int c;
        public long d;
        public long f;
        public boolean g;
        private u h;

        static {
            i = new wx();
        }

        public b() {
            this.h = u.h;
        }

        private static b a(Bundle r12) {
            int r5 = r12.getInt(g(0), 0);
            long r6 = r12.getLong(g(1), -9223372036854775807L);
            long r8 = r12.getLong(g(2), 0);
            boolean r11 = r12.getBoolean(g(3));
            Bundle r13 = r12.getBundle(g(4));
            if (r13 == null) goto L5;
            u r14 = (u) u.j.a(r13);
        L6:
            u r10 = r14;
            b r15 = new b();
            r15.a(null, null, r5, r6, r8, r10, r11);
            return r15;
        L5:
            r14 = u.h;
            goto L6
        }

        static /* synthetic */ u a(b r0) {
            return r0.h;
        }

        public static /* synthetic */ b b(Bundle r0) {
            return a(r0);
        }

        private static String g(int r1) {
            return Integer.toString(r1, 36);
        }

        public int a() {
            return this.h.b;
        }

        public int a(int r2) {
            return this.h.a(r2).b;
        }

        public int a(long r4) {
            return this.h.a(r4, this.d);
        }

        public long a(int r3, int r4) {
            u.a r5 = this.h.a(r3);
            if (r5.b != (-1)) goto L7;
            return -9223372036854775807L;
        L7:
            return r5.f[r4];
        }

        public b a(Object r11, Object r12, int r13, long r14, long r16) {
            return a(r11, r12, r13, r14, r16, u.h, false);
        }

        public b a(Object r1, Object r2, int r3, long r4, long r6, u r8, boolean r9) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r6;
            this.h = r8;
            this.g = r9;
            return this;
        }

        public int b(int r2, int r3) {
            return this.h.a(r2).a(r3);
        }

        public int b(long r4) {
            return this.h.b(r4, this.d);
        }

        public long b() {
            return this.h.c;
        }

        public long b(int r3) {
            return this.h.a(r3).a;
        }

        public long c() {
            return this.d;
        }

        public long c(int r3) {
            return this.h.a(r3).g;
        }

        public int d(int r2) {
            return this.h.a(r2).a();
        }

        public long d() {
            return r2.b(this.f);
        }

        public long e() {
            return this.f;
        }

        public boolean e(int r2) {
            return !this.h.a(r2).b();
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 != null) goto L8;
        L27:
            return false;
        L8:
            if (b.class.equals(r8.getClass()) == false) goto L27;
            b r9 = (b) r8;
            if (yp.a(this.a, r9.a) == true) goto L13;
        L25:
            return false;
        L13:
            if (yp.a(this.b, r9.b) == false) goto L25;
            if (this.c != r9.c) goto L25;
            if (this.d != r9.d) goto L25;
            if (this.f != r9.f) goto L25;
            if (this.g != r9.g) goto L25;
            if (yp.a(this.h, r9.h) == false) goto L25;
            return true;
        }

        public int f() {
            return this.h.f;
        }

        public boolean f(int r2) {
            return this.h.a(r2).h;
        }

        public int hashCode() {
            Object r0 = this.a;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = (r2 + 217) * 31;
            Object r4 = this.b;
            if (r4 == null) goto L10;
            r1 = r4.hashCode();
        L10:
            int r5 = (((r3 + r1) * 31) + this.c) * 31;
            long r6 = this.d;
            int r7 = (r5 + ((int) (r6 ^ (r6 >>> 32)))) * 31;
            long r8 = this.f;
            return ((((r7 + ((int) (r8 ^ (r8 >>> 32)))) * 31) + (this.g ? 1 : 0)) * 31) + this.h.hashCode();
        L5:
            r2 = r0.hashCode();
            goto L6
        }
    }

    public static final class c extends go {
        private final ab c;
        private final ab d;
        private final int[] f;
        private final int[] g;

        public c(ab r4, ab r5, int[] r6) {
            int r2 = 0;
            if (r4.size() != r6.length) goto L5;
            boolean r0 = true;
        L6:
            a1.a(r0);
            this.c = r4;
            this.d = r5;
            this.f = r6;
            this.g = new int[r6.length];
        L8:
            if (r2 >= r6.length) goto L10;
            this.g[r6[r2]] = r2;
            r2 = r2 + 1;
            goto L8
        L10:
            return;
        L5:
            r0 = false;
            goto L6
        }

        @Override // com.applovin.impl.go
        public int a() {
            return this.d.size();
        }

        @Override // com.applovin.impl.go
        public int a(int r3, int r4, boolean r5) {
            if (r4 != 1) goto L6;
            return r3;
        L6:
            if (r3 == b(r5)) goto L8;
            if (r5 == false) goto L15;
            return this.f[this.g[r3] + 1];
        L15:
            return r3 + 1;
        L8:
            if (r4 == 2) goto L16;
            return -1;
        L16:
            return a(r5);
        }

        @Override // com.applovin.impl.go
        public int a(Object r1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.applovin.impl.go
        public int a(boolean r2) {
            if (c() == false) goto L7;
            return -1;
        L7:
            if (r2 == true) goto L9;
            return 0;
        L9:
            return this.f[0];
        }

        @Override // com.applovin.impl.go
        public b a(int r11, b r12, boolean r13) {
            b r14 = (b) this.d.get(r11);
            r12.a(r14.a, r14.b, r14.c, r14.d, r14.f, b.a(r14), r14.g);
            return r12;
        }

        @Override // com.applovin.impl.go
        public d a(int r23, d r24, long r25) {
            d r14 = (d) this.c.get(r23);
            r24.a(r14.a, r14.c, r14.d, r14.f, r14.g, r14.h, r14.i, r14.j, r14.l, r14.n, r14.o, r14.p, r14.q, r14.r);
            r24.m = r14.m;
            return r24;
        }

        @Override // com.applovin.impl.go
        public int b() {
            return this.c.size();
        }

        @Override // com.applovin.impl.go
        public int b(int r3, int r4, boolean r5) {
            if (r4 != 1) goto L6;
            return r3;
        L6:
            if (r3 == a(r5)) goto L8;
            if (r5 == false) goto L15;
            return this.f[this.g[r3] - 1];
        L15:
            return r3 - 1;
        L8:
            if (r4 == 2) goto L16;
            return -1;
        L16:
            return b(r5);
        }

        @Override // com.applovin.impl.go
        public int b(boolean r2) {
            if (c() == false) goto L6;
            return -1;
        L6:
            if (r2 == false) goto L9;
            return this.f[b() - 1];
        L9:
            return b() - 1;
        }

        @Override // com.applovin.impl.go
        public Object b(int r1) {
            throw new UnsupportedOperationException();
        }
    }

    public static final class d implements m2 {
        public static final Object s = null;
        private static final Object t = null;
        private static final od u = null;
        public static final m2.a v = null;
        public Object a;
        public Object b;
        public od c;
        public Object d;
        public long f;
        public long g;
        public long h;
        public boolean i;
        public boolean j;
        public boolean k;
        public od.f l;
        public boolean m;
        public long n;
        public long o;
        public int p;
        public int q;
        public long r;

        static {
            s = new Object();
            t = new Object();
            u = new od.c().b("com.applovin.exoplayer2.Timeline").a(Uri.EMPTY).a();
            v = new xx();
        }

        public d() {
            this.a = s;
            this.c = u;
        }

        private static d a(Bundle r26) {
            Bundle r1 = r26.getBundle(a(1));
            od.f r2 = null;
            if (r1 == null) goto L5;
            od r5 = (od) od.h.a(r1);
        L6:
            long r7 = r26.getLong(a(2), -9223372036854775807L);
            long r9 = r26.getLong(a(3), -9223372036854775807L);
            long r11 = r26.getLong(a(4), -9223372036854775807L);
            boolean r13 = r26.getBoolean(a(5), false);
            boolean r14 = r26.getBoolean(a(6), false);
            Bundle r3 = r26.getBundle(a(7));
            if (r3 == null) goto L9;
            r2 = (od.f) od.f.h.a(r3);
        L9:
            boolean r4 = r26.getBoolean(a(8), false);
            long r16 = r26.getLong(a(9), 0);
            long r18 = r26.getLong(a(10), -9223372036854775807L);
            int r20 = r26.getInt(a(11), 0);
            int r21 = r26.getInt(a(12), 0);
            long r22 = r26.getLong(a(13), 0);
            d r0 = new d();
            r0.a(t, r5, null, r7, r9, r11, r13, r14, r2, r16, r18, r20, r21, r22);
            r0.m = r4;
            return r0;
        L5:
            r5 = null;
            goto L6
        }

        private static String a(int r1) {
            return Integer.toString(r1, 36);
        }

        public static /* synthetic */ d b(Bundle r0) {
            return a(r0);
        }

        public long a() {
            return yp.a(this.h);
        }

        public d a(Object r6, od r7, Object r8, long r9, long r11, long r13, boolean r15, boolean r16, od.f r17, long r18, long r20, int r22, int r23, long r24) {
            this.a = r6;
            if (r7 == null) goto L5;
            od r3 = r7;
        L6:
            this.c = r3;
            if (r7 == null) goto L11;
            od.g r1 = r7.b;
            if (r1 == null) goto L11;
            Object r2 = r1.g;
        L12:
            this.b = r2;
            this.d = r8;
            this.f = r9;
            this.g = r11;
            this.h = r13;
            this.i = r15;
            this.j = r16;
            if (r17 == null) goto L15;
            boolean r4 = true;
        L16:
            this.k = r4;
            this.l = r17;
            this.n = r18;
            this.o = r20;
            this.p = r22;
            this.q = r23;
            this.r = r24;
            this.m = false;
            return this;
        L15:
            r4 = false;
        L11:
            r2 = null;
            goto L12
        L5:
            r3 = u;
            goto L6
        }

        public long b() {
            return r2.b(this.n);
        }

        public long c() {
            return this.n;
        }

        public long d() {
            return r2.b(this.o);
        }

        public boolean e() {
            boolean r0 = this.k;
            if (this.l == null) goto L5;
            boolean r1 = true;
        L6:
            if (r0 != r1) goto L8;
            boolean r2 = true;
        L9:
            a1.b(r2);
            if (this.l != null) goto L14;
            return false;
        L14:
            return true;
        L8:
            r2 = false;
            goto L9
        L5:
            r1 = false;
            goto L6
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 != null) goto L8;
        L43:
            return false;
        L8:
            if (d.class.equals(r8.getClass()) == false) goto L43;
            d r9 = (d) r8;
            if (yp.a(this.a, r9.a) == true) goto L13;
        L41:
            return false;
        L13:
            if (yp.a(this.c, r9.c) == false) goto L41;
            if (yp.a(this.d, r9.d) == false) goto L41;
            if (yp.a(this.l, r9.l) == false) goto L41;
            if (this.f != r9.f) goto L41;
            if (this.g != r9.g) goto L41;
            if (this.h != r9.h) goto L41;
            if (this.i != r9.i) goto L41;
            if (this.j != r9.j) goto L41;
            if (this.m != r9.m) goto L41;
            if (this.n != r9.n) goto L41;
            if (this.o != r9.o) goto L41;
            if (this.p != r9.p) goto L41;
            if (this.q != r9.q) goto L41;
            if (this.r != r9.r) goto L41;
            return true;
        }

        public int hashCode() {
            int r0 = (((this.a.hashCode() + 217) * 31) + this.c.hashCode()) * 31;
            Object r1 = this.d;
            int r2 = 0;
            if (r1 != null) goto L5;
            int r3 = 0;
        L6:
            int r4 = (r0 + r3) * 31;
            od.f r5 = this.l;
            if (r5 == null) goto L10;
            r2 = r5.hashCode();
        L10:
            long r6 = this.f;
            int r7 = (((r4 + r2) * 31) + ((int) (r6 ^ (r6 >>> 32)))) * 31;
            long r8 = this.g;
            int r9 = (r7 + ((int) (r8 ^ (r8 >>> 32)))) * 31;
            long r10 = this.h;
            int r11 = (((((((r9 + ((int) (r10 ^ (r10 >>> 32)))) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0)) * 31) + (this.m ? 1 : 0)) * 31;
            long r12 = this.n;
            int r13 = (r11 + ((int) (r12 ^ (r12 >>> 32)))) * 31;
            long r14 = this.o;
            int r15 = (((((r13 + ((int) (r14 ^ (r14 >>> 32)))) * 31) + this.p) * 31) + this.q) * 31;
            long r16 = this.r;
            return r15 + ((int) (r16 ^ (r16 >>> 32)));
        L5:
            r3 = r1.hashCode();
            goto L6
        }
    }

    static {
        a = new a();
        b = new vx();
    }

    protected go() {
    }

    private static ab a(m2.a r3, IBinder r4) {
        if (r4 == null) goto L4;
        ab.a r0 = new ab.a();
        ab r5 = k2.a(r4);
        int r1 = 0;
    L7:
        if (r1 >= r5.size()) goto L10;
        r0.b(r3.a((Bundle) r5.get(r1)));
        r1 = r1 + 1;
        goto L7
    L10:
        return r0.a();
    L4:
        return ab.h();
    }

    private static go a(Bundle r3) {
        ab r0 = a(d.v, l2.a(r3, c(0)));
        ab r1 = a(b.i, l2.a(r3, c(1)));
        int[] r4 = r3.getIntArray(c(2));
        if (r4 != null) goto L6;
        r4 = a(r0.size());
    L6:
        return new c(r0, r1, r4);
    }

    private static int[] a(int r2) {
        int[] r0 = new int[r2];
        int r1 = 0;
    L3:
        if (r1 >= r2) goto L5;
        r0[r1] = r1;
        r1 = r1 + 1;
        goto L3
    L5:
        return r0;
    }

    public static /* synthetic */ go b(Bundle r0) {
        return a(r0);
    }

    private static String c(int r1) {
        return Integer.toString(r1, 36);
    }

    public abstract int a();

    public int a(int r3, int r4, boolean r5) {
        if (r4 == 0) goto L16;
        if (r4 != 1) goto L6;
        return r3;
    L6:
        if (r4 != 2) goto L13;
        if (r3 != b(r5)) goto L11;
        return a(r5);
    L11:
        return r3 + 1;
    L13:
        throw new IllegalStateException();
    L16:
        if (r3 != b(r5)) goto L19;
        return -1;
    L19:
        return r3 + 1;
    }

    public final int a(int r2, b r3, d r4, int r5, boolean r6) {
        int r7 = a(r2, r3).c;
        if (a(r7, r4).q != r2) goto L10;
        int r8 = a(r7, r5, r6);
        if (r8 != (-1)) goto L8;
        return -1;
    L8:
        return a(r8, r4).p;
    L10:
        return r2 + 1;
    }

    public abstract int a(Object r1);

    public int a(boolean r1) {
        if (c() == false) goto L5;
        return -1;
    L5:
        return 0;
    }

    public final Pair a(d r9, b r10, int r11, long r12) {
        return (Pair) a1.a(a(r9, r10, r11, r12, 0));
    }

    public final Pair a(d r5, b r6, int r7, long r8, long r10) {
        a1.a(r7, 0, b());
        a(r7, r5, r10);
        if (r8 != (-9223372036854775807L)) goto L8;
        r8 = r5.c();
        if (r8 != (-9223372036854775807L)) goto L8;
        return null;
    L8:
        int r9 = r5.p;
        a(r9, r6);
    L10:
        if (r9 >= r5.q) goto L16;
        if (r6.f == r8) goto L16;
        int r0 = r9 + 1;
        if (a(r0, r6).f > r8) goto L16;
        r9 = r0;
    L16:
        a(r9, r6, true);
        long r11 = r8 - r6.f;
        long r1 = r6.d;
        if (r1 == (-9223372036854775807L)) goto L19;
        r11 = Math.min(r11, r1 - 1);
    L19:
        long r12 = Math.max(0, r11);
        return Pair.create(a1.a(r6.b), Long.valueOf(r12));
    }

    public final b a(int r2, b r3) {
        return a(r2, r3, false);
    }

    public abstract b a(int r1, b r2, boolean r3);

    public b a(Object r2, b r3) {
        return a(a(r2), r3, true);
    }

    public final d a(int r3, d r4) {
        return a(r3, r4, 0);
    }

    public abstract d a(int r1, d r2, long r3);

    public abstract int b();

    public int b(int r3, int r4, boolean r5) {
        if (r4 == 0) goto L16;
        if (r4 != 1) goto L6;
        return r3;
    L6:
        if (r4 != 2) goto L13;
        if (r3 != a(r5)) goto L11;
        return b(r5);
    L11:
        return r3 - 1;
    L13:
        throw new IllegalStateException();
    L16:
        if (r3 != a(r5)) goto L19;
        return -1;
    L19:
        return r3 - 1;
    }

    public int b(boolean r1) {
        if (c() == false) goto L6;
        return -1;
    L6:
        return b() - 1;
    }

    public abstract Object b(int r1);

    public final boolean b(int r1, b r2, d r3, int r4, boolean r5) {
        if (a(r1, r2, r3, r4, r5) != (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean c() {
        if (b() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r10) {
        if (this != r10) goto L6;
        return true;
    L6:
        if ((r10 instanceof go) == true) goto L8;
        return false;
    L8:
        go r11 = (go) r10;
        if (r11.b() == b()) goto L11;
    L28:
        return false;
    L11:
        if (r11.a() != a()) goto L28;
        d r1 = new d();
        b r3 = new b();
        d r4 = new d();
        b r5 = new b();
        int r6 = 0;
    L15:
        if (r6 >= b()) goto L20;
        if (a(r6, r1).equals(r11.a(r6, r4)) == false) goto L18;
        r6 = r6 + 1;
        goto L15
    L18:
        return false;
    L20:
        int r2 = 0;
    L22:
        if (r2 >= a()) goto L27;
        if (a(r2, r3, true).equals(r11.a(r2, r5, true)) == false) goto L25;
        r2 = r2 + 1;
        goto L22
    L25:
        return false;
    L27:
        return true;
    }

    public int hashCode() {
        d r0 = new d();
        b r1 = new b();
        int r2 = b() + 217;
        int r3 = 0;
        int r4 = 0;
    L3:
        int r5 = r2 * 31;
        if (r4 >= b()) goto L6;
        r2 = r5 + a(r4, r0).hashCode();
        r4 = r4 + 1;
        goto L3
    L6:
        int r6 = r5 + a();
    L8:
        if (r3 >= a()) goto L10;
        r6 = (r6 * 31) + a(r3, r1, true).hashCode();
        r3 = r3 + 1;
        goto L8
    L10:
        return r6;
    }
}
