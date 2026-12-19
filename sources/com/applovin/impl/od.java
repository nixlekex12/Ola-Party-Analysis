package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class od implements m2 {
    public static final od g = null;
    public static final m2.a h = null;
    public final String a;
    public final g b;
    public final f c;
    public final qd d;
    public final d f;

    static /* synthetic */ class a {
    }

    public static final class b {
    }

    public static final class c {
        private String a;
        private Uri b;
        private String c;
        private long d;
        private long e;
        private boolean f;
        private boolean g;
        private boolean h;
        private e.a i;
        private List j;
        private String k;
        private List l;
        private Object m;
        private qd n;
        private f.a o;

        public c() {
            this.e = Long.MIN_VALUE;
            this.i = new e.a(null);
            this.j = Collections.emptyList();
            this.l = Collections.emptyList();
            this.o = new f.a();
        }

        private c(od r4) {
            this();
            d r0 = r4.f;
            this.e = r0.b;
            this.f = r0.c;
            this.g = r0.d;
            this.d = r0.a;
            this.h = r0.f;
            this.a = r4.a;
            this.n = r4.d;
            this.o = r4.c.a();
            g r5 = r4.b;
            if (r5 == null) goto L10;
            this.k = r5.e;
            this.c = r5.b;
            this.b = r5.a;
            this.j = r5.d;
            this.l = r5.f;
            this.m = r5.g;
            e r6 = r5.c;
            if (r6 == null) goto L7;
            e.a r7 = r6.a();
        L8:
            this.i = r7;
            return;
        L7:
            r7 = new e.a(null);
            goto L8
        }

        /* synthetic */ c(od r1, a r2) {
            this(r1);
        }

        public c a(Uri r1) {
            this.b = r1;
            return this;
        }

        public c a(Object r1) {
            this.m = r1;
            return this;
        }

        public c a(String r1) {
            this.k = r1;
            return this;
        }

        public od a() {
            if (e.a.f(this.i) != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            a1.b(r1);
            Uri r3 = this.b;
            e r2 = null;
            if (r3 == null) goto L15;
            String r4 = this.c;
            if (e.a.g(this.i) == null) goto L14;
            r2 = this.i.a();
        L14:
            g r16 = new g(r3, r4, r2, null, this.j, this.k, this.l, this.m, null);
        L16:
            String r5 = this.a;
            if (r5 != null) goto L20;
            r5 = "";
        L20:
            String r14 = r5;
            d r15 = new d(this.d, this.e, this.f, this.g, this.h, null);
            f r17 = this.o.a();
            qd r6 = this.n;
            if (r6 != null) goto L25;
            r6 = qd.H;
        L25:
            return new od(r14, r15, r16, r17, r6, null);
        L15:
            r16 = null;
            goto L16
        L5:
            if (e.a.g(this.i) != null) goto L8;
            r1 = false;
            goto L9
        }

        public c b(String r1) {
            this.a = (String) a1.a(r1);
            return this;
        }
    }

    public static final class d implements m2 {
        public static final m2.a g = null;
        public final long a;
        public final long b;
        public final boolean c;
        public final boolean d;
        public final boolean f;

        static {
            g = new i10();
        }

        private d(long r1, long r3, boolean r5, boolean r6, boolean r7) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
            this.d = r6;
            this.f = r7;
        }

        /* synthetic */ d(long r1, long r3, boolean r5, boolean r6, boolean r7, a r8) {
            this(r1, r3, r5, r6, r7);
        }

        private static /* synthetic */ d a(Bundle r9) {
            return new d(r9.getLong(a(0), 0), r9.getLong(a(1), Long.MIN_VALUE), r9.getBoolean(a(2), false), r9.getBoolean(a(3), false), r9.getBoolean(a(4), false));
        }

        private static String a(int r1) {
            return Integer.toString(r1, 36);
        }

        public static /* synthetic */ d b(Bundle r0) {
            return a(r0);
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof d) == true) goto L8;
            return false;
        L8:
            d r9 = (d) r8;
            if (this.a == r9.a) goto L11;
        L19:
            return false;
        L11:
            if (this.b != r9.b) goto L19;
            if (this.c != r9.c) goto L19;
            if (this.d != r9.d) goto L19;
            if (this.f != r9.f) goto L19;
            return true;
        }

        public int hashCode() {
            long r0 = this.a;
            int r1 = ((int) (r0 ^ (r0 >>> 32))) * 31;
            long r3 = this.b;
            return ((((((r1 + ((int) (r3 ^ (r3 >>> 32)))) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0);
        }
    }

    public static final class e {
        public final UUID a;
        public final Uri b;
        public final cb c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final ab g;
        private final byte[] h;

        public static final class a {
            private UUID a;
            private Uri b;
            private cb c;
            private boolean d;
            private boolean e;
            private boolean f;
            private ab g;
            private byte[] h;

            private a() {
                this.c = cb.h();
                this.g = ab.h();
            }

            /* synthetic */ a(a r1) {
                this();
            }

            private a(e r2) {
                this.a = r2.a;
                this.b = r2.b;
                this.c = r2.c;
                this.d = r2.d;
                this.e = r2.e;
                this.f = r2.f;
                this.g = r2.g;
                this.h = e.a(r2);
            }

            /* synthetic */ a(e r1, a r2) {
                this(r1);
            }

            static /* synthetic */ cb a(a r0) {
                return r0.c;
            }

            static /* synthetic */ boolean b(a r0) {
                return r0.d;
            }

            static /* synthetic */ boolean c(a r0) {
                return r0.e;
            }

            static /* synthetic */ ab d(a r0) {
                return r0.g;
            }

            static /* synthetic */ byte[] e(a r0) {
                return r0.h;
            }

            static /* synthetic */ Uri f(a r0) {
                return r0.b;
            }

            static /* synthetic */ UUID g(a r0) {
                return r0.a;
            }

            static /* synthetic */ boolean h(a r0) {
                return r0.f;
            }

            public e a() {
                return new e(this, null);
            }
        }

        private e(a r2) {
            if (a.h(r2) == true) goto L5;
        L8:
            boolean r0 = true;
        L9:
            a1.b(r0);
            this.a = (UUID) a1.a(a.g(r2));
            this.b = a.f(r2);
            this.c = a.a(r2);
            this.d = a.b(r2);
            this.f = a.h(r2);
            this.e = a.c(r2);
            this.g = a.d(r2);
            if (a.e(r2) == null) goto L12;
            byte[] r3 = Arrays.copyOf(a.e(r2), a.e(r2).length);
        L13:
            this.h = r3;
            return;
        L12:
            r3 = null;
            goto L13
        L5:
            if (a.f(r2) != null) goto L8;
            r0 = false;
            goto L9
        }

        /* synthetic */ e(a r1, a r2) {
            this(r1);
        }

        static /* synthetic */ byte[] a(e r0) {
            return r0.h;
        }

        public a a() {
            return new a(this, null);
        }

        public byte[] b() {
            byte[] r0 = this.h;
            if (r0 != null) goto L7;
            return null;
        L7:
            return Arrays.copyOf(r0, r0.length);
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof e) == true) goto L8;
            return false;
        L8:
            e r6 = (e) r5;
            if (this.a.equals(r6.a) == true) goto L11;
        L25:
            return false;
        L11:
            if (yp.a(this.b, r6.b) == false) goto L25;
            if (yp.a(this.c, r6.c) == false) goto L25;
            if (this.d != r6.d) goto L25;
            if (this.f != r6.f) goto L25;
            if (this.e != r6.e) goto L25;
            if (this.g.equals(r6.g) == false) goto L25;
            if (Arrays.equals(this.h, r6.h) == false) goto L25;
            return true;
        }

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            Uri r1 = this.b;
            if (r1 == null) goto L5;
            int r2 = r1.hashCode();
        L7:
            return ((((((((((((r0 + r2) * 31) + this.c.hashCode()) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31) + this.g.hashCode()) * 31) + Arrays.hashCode(this.h);
        L5:
            r2 = 0;
            goto L7
        }
    }

    public static final class f implements m2 {
        public static final f g = null;
        public static final m2.a h = null;
        public final long a;
        public final long b;
        public final long c;
        public final float d;
        public final float f;

        public static final class a {
            private long a;
            private long b;
            private long c;
            private float d;
            private float e;

            public a() {
                this.a = -9223372036854775807L;
                this.b = -9223372036854775807L;
                this.c = -9223372036854775807L;
                this.d = -3.4028235E38f;
                this.e = -3.4028235E38f;
            }

            private a(f r3) {
                this.a = r3.a;
                this.b = r3.b;
                this.c = r3.c;
                this.d = r3.d;
                this.e = r3.f;
            }

            /* synthetic */ a(f r1, a r2) {
                this(r1);
            }

            static /* synthetic */ long a(a r2) {
                return r2.a;
            }

            static /* synthetic */ long b(a r2) {
                return r2.b;
            }

            static /* synthetic */ long c(a r2) {
                return r2.c;
            }

            static /* synthetic */ float d(a r0) {
                return r0.d;
            }

            static /* synthetic */ float e(a r0) {
                return r0.e;
            }

            public f a() {
                return new f(this, null);
            }
        }

        static {
            g = new a().a();
            h = new j10();
        }

        public f(long r1, long r3, long r5, float r7, float r8) {
            this.a = r1;
            this.b = r3;
            this.c = r5;
            this.d = r7;
            this.f = r8;
        }

        private f(a r10) {
            this(a.a(r10), a.b(r10), a.c(r10), a.d(r10), a.e(r10));
        }

        /* synthetic */ f(a r1, a r2) {
            this(r1);
        }

        private static /* synthetic */ f a(Bundle r11) {
            return new f(r11.getLong(a(0), -9223372036854775807L), r11.getLong(a(1), -9223372036854775807L), r11.getLong(a(2), -9223372036854775807L), r11.getFloat(a(3), -3.4028235E38f), r11.getFloat(a(4), -3.4028235E38f));
        }

        private static String a(int r1) {
            return Integer.toString(r1, 36);
        }

        public static /* synthetic */ f b(Bundle r0) {
            return a(r0);
        }

        public a a() {
            return new a(this, null);
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof f) == true) goto L8;
            return false;
        L8:
            f r9 = (f) r8;
            if (this.a == r9.a) goto L11;
        L19:
            return false;
        L11:
            if (this.b != r9.b) goto L19;
            if (this.c != r9.c) goto L19;
            if (this.d != r9.d) goto L19;
            if (this.f != r9.f) goto L19;
            return true;
        }

        public int hashCode() {
            long r0 = this.a;
            int r1 = ((int) (r0 ^ (r0 >>> 32))) * 31;
            long r3 = this.b;
            int r2 = (r1 + ((int) (r3 ^ (r3 >>> 32)))) * 31;
            long r4 = this.c;
            int r5 = (r2 + ((int) (r4 ^ (r4 >>> 32)))) * 31;
            float r6 = this.d;
            int r7 = 0;
            if (r6 == 0.0f) goto L5;
            int r8 = Float.floatToIntBits(r6);
        L6:
            int r9 = (r5 + r8) * 31;
            float r10 = this.f;
            if (r10 == 0.0f) goto L10;
            r7 = Float.floatToIntBits(r10);
        L10:
            return r9 + r7;
        L5:
            r8 = 0;
            goto L6
        }
    }

    public static final class g {
        public final Uri a;
        public final String b;
        public final e c;
        public final List d;
        public final String e;
        public final List f;
        public final Object g;

        private g(Uri r1, String r2, e r3, b r4, List r5, String r6, List r7, Object r8) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.g = r8;
        }

        /* synthetic */ g(Uri r1, String r2, e r3, b r4, List r5, String r6, List r7, Object r8, a r9) {
            this(r1, r2, r3, r4, r5, r6, r7, r8);
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof g) == true) goto L8;
            return false;
        L8:
            g r6 = (g) r5;
            if (this.a.equals(r6.a) == true) goto L11;
        L25:
            return false;
        L11:
            if (yp.a(this.b, r6.b) == false) goto L25;
            if (yp.a(this.c, r6.c) == false) goto L25;
            if (yp.a(null, null) == false) goto L25;
            if (this.d.equals(r6.d) == false) goto L25;
            if (yp.a(this.e, r6.e) == false) goto L25;
            if (this.f.equals(r6.f) == false) goto L25;
            if (yp.a(this.g, r6.g) == false) goto L25;
            return true;
        }

        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            String r1 = this.b;
            int r2 = 0;
            if (r1 != null) goto L5;
            int r3 = 0;
        L6:
            int r4 = (r0 + r3) * 31;
            e r5 = this.c;
            if (r5 != null) goto L9;
            int r6 = 0;
        L10:
            int r7 = (((r4 + r6) * 961) + this.d.hashCode()) * 31;
            String r8 = this.e;
            if (r8 != null) goto L13;
            int r9 = 0;
        L14:
            int r10 = (((r7 + r9) * 31) + this.f.hashCode()) * 31;
            Object r11 = this.g;
            if (r11 == null) goto L19;
            r2 = r11.hashCode();
        L19:
            return r10 + r2;
        L13:
            r9 = r8.hashCode();
            goto L14
        L9:
            r6 = r5.hashCode();
            goto L10
        L5:
            r3 = r1.hashCode();
            goto L6
        }
    }

    static {
        g = new c().a();
        h = new h10();
    }

    private od(String r1, d r2, g r3, f r4, qd r5) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r2;
    }

    /* synthetic */ od(String r1, d r2, g r3, f r4, qd r5, a r6) {
        this(r1, r2, r3, r4, r5);
    }

    public static od a(Uri r1) {
        return new c().a(r1).a();
    }

    private static od a(Bundle r17) {
        String r3 = (String) a1.a(r17.getString(a(0), ""));
        Bundle r1 = r17.getBundle(a(1));
        if (r1 != null) goto L5;
        f r2 = f.g;
    L6:
        f r6 = r2;
        Bundle r4 = r17.getBundle(a(2));
        if (r4 != null) goto L9;
        qd r5 = qd.H;
    L10:
        qd r7 = r5;
        Bundle r0 = r17.getBundle(a(3));
        if (r0 != null) goto L13;
        d r8 = new d(0, Long.MIN_VALUE, false, false, false, null);
    L15:
        return new od(r3, r8, null, r6, r7);
    L13:
        r8 = (d) d.g.a(r0);
        goto L15
    L9:
        r5 = (qd) qd.I.a(r4);
        goto L10
    L5:
        r2 = (f) f.h.a(r1);
        goto L6
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ od b(Bundle r0) {
        return a(r0);
    }

    public c a() {
        return new c(this, null);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof od) == true) goto L8;
        return false;
    L8:
        od r6 = (od) r5;
        if (yp.a(this.a, r6.a) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.f.equals(r6.f) == false) goto L19;
        if (yp.a(this.b, r6.b) == false) goto L19;
        if (yp.a(this.c, r6.c) == false) goto L19;
        if (yp.a(this.d, r6.d) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        g r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return ((((((r0 + r2) * 31) + this.c.hashCode()) * 31) + this.f.hashCode()) * 31) + this.d.hashCode();
    L5:
        r2 = 0;
        goto L7
    }
}
