package com.applovin.impl;

import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Objects;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface s0 {

    public static final class a {
        public final long a;
        public final go b;
        public final int c;
        public final wd.a d;
        public final long e;
        public final go f;
        public final int g;
        public final wd.a h;
        public final long i;
        public final long j;

        public a(long r1, go r3, int r4, wd.a r5, long r6, go r8, int r9, wd.a r10, long r11, long r13) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r8;
            this.g = r9;
            this.h = r10;
            this.i = r11;
            this.j = r13;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 != null) goto L8;
        L33:
            return false;
        L8:
            if (a.class != r8.getClass()) goto L33;
            a r9 = (a) r8;
            if (this.a == r9.a) goto L13;
        L31:
            return false;
        L13:
            if (this.c != r9.c) goto L31;
            if (this.e != r9.e) goto L31;
            if (this.g != r9.g) goto L31;
            if (this.i != r9.i) goto L31;
            if (this.j != r9.j) goto L31;
            if (Objects.equal(this.b, r9.b) == false) goto L31;
            if (Objects.equal(this.d, r9.d) == false) goto L31;
            if (Objects.equal(this.f, r9.f) == false) goto L31;
            if (Objects.equal(this.h, r9.h) == false) goto L31;
            return true;
        }

        public int hashCode() {
            return Objects.hashCode(new Object[]{Long.valueOf(this.a), this.b, Integer.valueOf(this.c), this.d, Long.valueOf(this.e), this.f, Integer.valueOf(this.g), this.h, Long.valueOf(this.i), Long.valueOf(this.j)});
        }
    }

    public static final class b {
        private final z8 a;
        private final SparseArray b;

        public b(z8 r5, SparseArray r6) {
            this.a = r5;
            SparseArray r0 = new SparseArray(r5.a());
            int r1 = 0;
        L4:
            if (r1 >= r5.a()) goto L6;
            int r2 = r5.b(r1);
            r0.append(r2, (a) a1.a((a) r6.get(r2)));
            r1 = r1 + 1;
            goto L4
        L6:
            this.b = r0;
        }
    }

    void a(nh r1, b r2);

    void a(a r1);

    void a(a r1, float r2);

    void a(a r1, int r2);

    void a(a r1, int r2, int r3);

    void a(a r1, int r2, int r3, int r4, float r5);

    void a(a r1, int r2, long r3);

    void a(a r1, int r2, long r3, long r5);

    void a(a r1, int r2, d9 r3);

    void a(a r1, int r2, l5 r3);

    void a(a r1, int r2, String r3, long r4);

    void a(a r1, long r2);

    void a(a r1, long r2, int r4);

    void a(a r1, d9 r2);

    void a(a r1, d9 r2, o5 r3);

    void a(a r1, ic r2, pd r3);

    void a(a r1, ic r2, pd r3, IOException r4, boolean r5);

    void a(a r1, kh r2);

    void a(a r1, l5 r2);

    void a(a r1, mh r2);

    void a(a r1, nh.b r2);

    void a(a r1, nh.f r2, nh.f r3, int r4);

    void a(a r1, od r2, int r3);

    void a(a r1, pd r2);

    void a(a r1, qd r2);

    void a(a r1, qo r2, uo r3);

    void a(a r1, we r2);

    void a(a r1, yq r2);

    void a(a r1, Exception r2);

    void a(a r1, Object r2, long r3);

    void a(a r1, String r2);

    void a(a r1, String r2, long r3);

    void a(a r1, String r2, long r3, long r5);

    void a(a r1, boolean r2);

    void a(a r1, boolean r2, int r3);

    void b(a r1);

    void b(a r1, int r2);

    void b(a r1, int r2, long r3, long r5);

    void b(a r1, int r2, l5 r3);

    void b(a r1, d9 r2);

    void b(a r1, d9 r2, o5 r3);

    void b(a r1, ic r2, pd r3);

    void b(a r1, l5 r2);

    void b(a r1, Exception r2);

    void b(a r1, String r2);

    void b(a r1, String r2, long r3);

    void b(a r1, String r2, long r3, long r5);

    void b(a r1, boolean r2);

    void b(a r1, boolean r2, int r3);

    void c(a r1);

    void c(a r1, int r2);

    void c(a r1, ic r2, pd r3);

    void c(a r1, l5 r2);

    void c(a r1, Exception r2);

    void c(a r1, boolean r2);

    void d(a r1);

    void d(a r1, int r2);

    void d(a r1, l5 r2);

    void d(a r1, Exception r2);

    void d(a r1, boolean r2);

    void e(a r1);

    void e(a r1, int r2);

    void e(a r1, boolean r2);

    void f(a r1);

    void f(a r1, int r2);

    void g(a r1);

    void h(a r1);
}
