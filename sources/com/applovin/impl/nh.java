package com.applovin.impl;

import android.os.Bundle;
import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.applovin.exoplayer2.common.base.Objects;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface nh {

    static /* synthetic */ class a {
    }

    public static final class b implements m2 {
        public static final b b = null;
        public static final m2.a c = null;
        private final z8 a;

        public static final class a {
            private static final int[] b = null;
            private final z8.b a;

            static {
                b = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28};
            }

            public a() {
                this.a = new z8.b();
            }

            public a a(int r2) {
                this.a.a(r2);
                return this;
            }

            public a a(int r2, boolean r3) {
                this.a.a(r2, r3);
                return this;
            }

            public a a(b r2) {
                this.a.a(b.a(r2));
                return this;
            }

            public a a(int... r2) {
                this.a.a(r2);
                return this;
            }

            public b a() {
                return new b(this.a.a(), null);
            }
        }

        static {
            b = new a().a();
            c = new s00();
        }

        private b(z8 r1) {
            this.a = r1;
        }

        /* synthetic */ b(z8 r1, a r2) {
            this(r1);
        }

        private static b a(Bundle r3) {
            int r0 = 0;
            ArrayList<Integer> r4 = r3.getIntegerArrayList(b(0));
            if (r4 == null) goto L5;
            a r1 = new a();
        L8:
            if (r0 >= r4.size()) goto L11;
            r1.a(r4.get(r0).intValue());
            r0 = r0 + 1;
            goto L8
        L11:
            return r1.a();
        L5:
            return b;
        }

        static /* synthetic */ z8 a(b r0) {
            return r0.a;
        }

        public static /* synthetic */ b b(Bundle r0) {
            return a(r0);
        }

        private static String b(int r1) {
            return Integer.toString(r1, 36);
        }

        public boolean a(int r2) {
            return this.a.a(r2);
        }

        public boolean equals(Object r2) {
            if (this != r2) goto L6;
            return true;
        L6:
            if ((r2 instanceof b) == true) goto L10;
            return false;
        L10:
            return this.a.equals(((b) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public interface c {
        void a(int r1);

        void a(go r1, int r2);

        void a(kh r1);

        void a(mh r1);

        void a(b r1);

        void a(f r1, f r2, int r3);

        void a(nh r1, d r2);

        void a(od r1, int r2);

        void a(qd r1);

        void a(qo r1, uo r2);

        void a(boolean r1, int r2);

        void b();

        void b(int r1);

        void b(kh r1);

        void b(boolean r1);

        void b(boolean r1, int r2);

        void c(int r1);

        void c(boolean r1);

        void d(boolean r1);

        void e(int r1);

        void e(boolean r1);
    }

    public static final class d {
        private final z8 a;

        public d(z8 r1) {
            this.a = r1;
        }

        public boolean a(int r2) {
            return this.a.a(r2);
        }

        public boolean a(int... r2) {
            return this.a.a(r2);
        }

        public boolean equals(Object r2) {
            if (this != r2) goto L6;
            return true;
        L6:
            if ((r2 instanceof d) == true) goto L10;
            return false;
        L10:
            return this.a.equals(((d) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public interface e extends c {
        void a();

        void a(float r1);

        @Override // com.applovin.impl.nh.c
        void a(int r1);

        void a(int r1, int r2);

        @Override // com.applovin.impl.nh.c
        void a(go r1, int r2);

        @Override // com.applovin.impl.nh.c
        void a(kh r1);

        @Override // com.applovin.impl.nh.c
        void a(mh r1);

        @Override // com.applovin.impl.nh.c
        void a(b r1);

        @Override // com.applovin.impl.nh.c
        void a(f r1, f r2, int r3);

        @Override // com.applovin.impl.nh.c
        void a(nh r1, d r2);

        @Override // com.applovin.impl.nh.c
        void a(od r1, int r2);

        void a(p6 r1);

        @Override // com.applovin.impl.nh.c
        void a(qd r1);

        @Override // com.applovin.impl.nh.c
        void a(qo r1, uo r2);

        void a(we r1);

        void a(yq r1);

        void a(List r1);

        void a(boolean r1);

        @Override // com.applovin.impl.nh.c
        void a(boolean r1, int r2);

        @Override // com.applovin.impl.nh.c
        void b(int r1);

        void b(int r1, boolean r2);

        @Override // com.applovin.impl.nh.c
        void b(kh r1);

        @Override // com.applovin.impl.nh.c
        void b(boolean r1);

        @Override // com.applovin.impl.nh.c
        void c(int r1);

        @Override // com.applovin.impl.nh.c
        void c(boolean r1);

        @Override // com.applovin.impl.nh.c
        void d(boolean r1);
    }

    public static final class f implements m2 {
        public static final m2.a k = null;
        public final Object a;
        public final int b;
        public final od c;
        public final Object d;
        public final int f;
        public final long g;
        public final long h;
        public final int i;
        public final int j;

        static {
            k = new v00();
        }

        public f(Object r1, int r2, od r3, Object r4, int r5, long r6, long r8, int r10, int r11) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
            this.g = r6;
            this.h = r8;
            this.i = r10;
            this.j = r11;
        }

        private static f a(Bundle r14) {
            return new f(null, r14.getInt(a(0), -1), (od) n2.a(od.h, r14.getBundle(a(1))), null, r14.getInt(a(2), -1), r14.getLong(a(3), -9223372036854775807L), r14.getLong(a(4), -9223372036854775807L), r14.getInt(a(5), -1), r14.getInt(a(6), -1));
        }

        private static String a(int r1) {
            return Integer.toString(r1, 36);
        }

        public static /* synthetic */ f b(Bundle r0) {
            return a(r0);
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 != null) goto L8;
        L31:
            return false;
        L8:
            if (f.class != r8.getClass()) goto L31;
            f r9 = (f) r8;
            if (this.b == r9.b) goto L13;
        L29:
            return false;
        L13:
            if (this.f != r9.f) goto L29;
            if (this.g != r9.g) goto L29;
            if (this.h != r9.h) goto L29;
            if (this.i != r9.i) goto L29;
            if (this.j != r9.j) goto L29;
            if (Objects.equal(this.a, r9.a) == false) goto L29;
            if (Objects.equal(this.d, r9.d) == false) goto L29;
            if (Objects.equal(this.c, r9.c) == false) goto L29;
            return true;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{this.a, Integer.valueOf(this.b), this.c, this.d, Integer.valueOf(this.f), Integer.valueOf(this.b), Long.valueOf(this.g), Long.valueOf(this.h), Integer.valueOf(this.i), Integer.valueOf(this.j)});
        }
    }

    uo A();

    void B();

    qd C();

    void D();

    int E();

    long F();

    mh a();

    void a(int r1);

    void a(int r1, long r2);

    void a(long r1);

    void a(SurfaceView r1);

    void a(TextureView r1);

    void a(e r1);

    void a(boolean r1);

    void b();

    void b(SurfaceView r1);

    void b(TextureView r1);

    void b(e r1);

    void b(boolean r1);

    boolean b(int r1);

    kh c();

    boolean d();

    long e();

    int f();

    long g();

    long getCurrentPosition();

    long getDuration();

    long h();

    b i();

    boolean isPlaying();

    int j();

    qo k();

    boolean l();

    int m();

    go n();

    int o();

    Looper p();

    long q();

    boolean r();

    long s();

    int t();

    void u();

    int v();

    void w();

    List x();

    boolean y();

    yq z();
}
