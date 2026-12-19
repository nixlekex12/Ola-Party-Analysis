package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class n0<K> {
    transient Object[] a;
    transient int[] b;
    transient int c;
    transient int d;
    private transient int[] e;

    @VisibleForTesting
    transient long[] f;
    private transient float g;
    private transient int h;

    class a extends Multisets.b<K> {

        @ParametricNullness
        final K a;
        int b;
        final /* synthetic */ n0 c;

        a(n0 r1, int r2) {
            this.c = r1;
            this.a = (K) r1.a[r2];
            this.b = r2;
        }

        void a() {
            int r0 = this.b;
            if (r0 != (-1)) goto L5;
        L8:
            this.b = this.c.m(this.a);
            return;
        L5:
            if (r0 >= this.c.C()) goto L8;
            if (com.google.common.base.l.a(this.a, this.c.a[this.b]) == false) goto L8;
        }

        @Override // com.google.common.collect.k0.a
        public int getCount() {
            a();
            int r0 = this.b;
            if (r0 != (-1)) goto L6;
            return 0;
        L6:
            return this.c.b[r0];
        }

        @Override // com.google.common.collect.k0.a
        @ParametricNullness
        public K getElement() {
            return this.a;
        }
    }

    n0() {
        n(3, 1.0f);
    }

    n0(int r2) {
        this(r2, 1.0f);
    }

    n0(int r1, float r2) {
        n(r1, r2);
    }

    n0(n0<? extends K> r4) {
        n(r4.C(), 1.0f);
        int r0 = r4.e();
    L4:
        if (r0 == (-1)) goto L6;
        u(r4.i(r0), r4.k(r0));
        r0 = r4.s(r0);
        goto L4
    }

    private void A(int r12) {
        if (this.e.length < 1073741824) goto L6;
        this.h = Integer.MAX_VALUE;
        return;
    L6:
        int r0 = ((int) (r12 * this.g)) + 1;
        int[] r13 = r(r12);
        long[] r1 = this.f;
        int r2 = r13.length - 1;
        int r3 = 0;
    L8:
        if (r3 >= this.c) goto L10;
        int r4 = h(r1[r3]);
        int r5 = r4 & r2;
        int r6 = r13[r5];
        r13[r5] = r3;
        r1[r3] = (((long) r4) << 32) | (((long) r6) & 4294967295L);
        r3 = r3 + 1;
        goto L8
    L10:
        this.h = r0;
        this.e = r13;
    }

    private static long D(long r4, int r6) {
        return (r4 & (-4294967296L)) | (((long) r6) & 4294967295L);
    }

    static <K> n0<K> b() {
        return new n0();
    }

    static <K> n0<K> c(int r1) {
        return new n0(r1);
    }

    private static int h(long r1) {
        return (int) (r1 >>> 32);
    }

    private static int j(long r0) {
        return (int) r0;
    }

    private int l() {
        return this.e.length - 1;
    }

    private static long[] q(int r2) {
        long[] r3 = new long[r2];
        Arrays.fill(r3, -1);
        return r3;
    }

    private static int[] r(int r1) {
        int[] r2 = new int[r1];
        Arrays.fill(r2, -1);
        return r2;
    }

    private int w(@CheckForNull Object r10, int r11) {
        int r0 = l() & r11;
        int r1 = this.e[r0];
        if (r1 != (-1)) goto L5;
        return 0;
    L5:
        int r4 = -1;
    L7:
        if (h(this.f[r1]) == r11) goto L9;
    L16:
        int r5 = j(this.f[r1]);
        if (r5 == (-1)) goto L18;
        r4 = r1;
        r1 = r5;
        goto L7
    L18:
        return 0;
    L9:
        if (com.google.common.base.l.a(r10, this.a[r1]) == false) goto L16;
        int r12 = this.b[r1];
        if (r4 != (-1)) goto L13;
        this.e[r0] = j(this.f[r1]);
    L14:
        p(r1);
        this.c--;
        this.d++;
        return r12;
    L13:
        long[] r13 = this.f;
        r13[r4] = D(r13[r4], j(r13[r1]));
        goto L14
    }

    private void z(int r3) {
        int r0 = this.f.length;
        if (r3 <= r0) goto L10;
        int r4 = Math.max(1, r0 >>> 1) + r0;
        if (r4 >= 0) goto L7;
        r4 = Integer.MAX_VALUE;
    L7:
        if (r4 == r0) goto L11;
        y(r4);
        return;
    L11:
        return;
    }

    void B(int r2, int r3) {
        com.google.common.base.o.n(r2, this.c);
        this.b[r2] = r3;
    }

    int C() {
        return this.c;
    }

    public void a() {
        this.d++;
        Arrays.fill(this.a, 0, this.c, null);
        Arrays.fill(this.b, 0, this.c, 0);
        Arrays.fill(this.e, -1);
        Arrays.fill(this.f, -1);
        this.c = 0;
    }

    void d(int r2) {
        if (r2 <= this.f.length) goto L6;
        y(r2);
    L6:
        if (r2 < this.h) goto L9;
        A(Math.max(2, Integer.highestOneBit(r2 - 1) << 1));
        return;
    }

    int e() {
        if (this.c != 0) goto L5;
        return -1;
    L5:
        return 0;
    }

    public int f(@CheckForNull Object r2) {
        int r3 = m(r2);
        if (r3 != (-1)) goto L6;
        return 0;
    L6:
        return this.b[r3];
    }

    k0.a<K> g(int r2) {
        com.google.common.base.o.n(r2, this.c);
        return new a(this, r2);
    }

    @ParametricNullness
    K i(int r2) {
        com.google.common.base.o.n(r2, this.c);
        return (K) this.a[r2];
    }

    int k(int r2) {
        com.google.common.base.o.n(r2, this.c);
        return this.b[r2];
    }

    int m(@CheckForNull Object r6) {
        int r0 = f0.d(r6);
        int r1 = this.e[l() & r0];
    L4:
        if (r1 == (-1)) goto L11;
        long r3 = this.f[r1];
        if (h(r3) != r0) goto L10;
        if (com.google.common.base.l.a(r6, this.a[r1]) == false) goto L10;
        return r1;
    L10:
        r1 = j(r3);
        goto L4
    L11:
        return -1;
    }

    void n(int r5, float r6) {
        boolean r0 = false;
        if (r5 < 0) goto L5;
        boolean r2 = true;
    L6:
        com.google.common.base.o.e(r2, "Initial capacity must be non-negative");
        if (r6 <= 0.0f) goto L9;
        r0 = true;
    L9:
        com.google.common.base.o.e(r0, "Illegal load factor");
        int r1 = f0.a(r5, r6);
        this.e = r(r1);
        this.g = r6;
        this.a = new Object[r5];
        this.b = new int[r5];
        this.f = q(r5);
        this.h = Math.max(1, (int) (r1 * r6));
        return;
    L5:
        r2 = false;
        goto L6
    }

    void o(int r6, @ParametricNullness K r7, int r8, int r9) {
        this.f[r6] = (((long) r9) << 32) | 4294967295L;
        this.a[r6] = r7;
        this.b[r6] = r8;
    }

    void p(int r9) {
        int r0 = C() - 1;
        if (r9 >= r0) goto L11;
        Object[] r5 = this.a;
        r5[r9] = r5[r0];
        int[] r6 = this.b;
        r6[r9] = r6[r0];
        r5[r0] = null;
        r6[r0] = 0;
        long[] r3 = this.f;
        long r4 = r3[r0];
        r3[r9] = r4;
        r3[r0] = -1;
        int r1 = h(r4) & l();
        int[] r2 = this.e;
        int r7 = r2[r1];
        if (r7 != r0) goto L7;
        r2[r1] = r9;
        return;
    L7:
        long r8 = this.f[r7];
        int r10 = j(r8);
        if (r10 == r0) goto L9;
        r7 = r10;
        goto L7
    L9:
        this.f[r7] = D(r8, r9);
        return;
    L11:
        this.a[r9] = null;
        this.b[r9] = 0;
        this.f[r9] = -1;
    }

    int s(int r2) {
        int r3 = r2 + 1;
        if (r3 < this.c) goto L7;
        return -1;
    L7:
        return r3;
    }

    int t(int r1, int r2) {
        return r1 - 1;
    }

    @CanIgnoreReturnValue
    public int u(@ParametricNullness K r12, int r13) {
        m.d(r13, "count");
        long[] r0 = this.f;
        Object[] r1 = this.a;
        int[] r2 = this.b;
        int r3 = f0.d(r12);
        int r4 = l() & r3;
        int r5 = this.c;
        int[] r6 = this.e;
        int r7 = r6[r4];
        if (r7 != (-1)) goto L5;
        r6[r4] = r5;
    L15:
        if (r5 == Integer.MAX_VALUE) goto L22;
        int r8 = r5 + 1;
        z(r8);
        o(r5, r12, r13, r3);
        this.c = r8;
        if (r5 < this.h) goto L19;
        A(this.e.length * 2);
    L19:
        this.d++;
        return 0;
    L22:
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    L5:
        long r9 = r0[r7];
        if (h(r9) == r3) goto L8;
    L11:
        int r10 = j(r9);
        if (r10 == (-1)) goto L13;
        r7 = r10;
        goto L5
    L13:
        r0[r7] = D(r9, r5);
        goto L15
    L8:
        if (com.google.common.base.l.a(r12, r1[r7]) == false) goto L11;
        int r14 = r2[r7];
        r2[r7] = r13;
        return r14;
    }

    @CanIgnoreReturnValue
    public int v(@CheckForNull Object r2) {
        return w(r2, f0.d(r2));
    }

    @CanIgnoreReturnValue
    int x(int r5) {
        return w(this.a[r5], h(this.f[r5]));
    }

    void y(int r5) {
        this.a = Arrays.copyOf(this.a, r5);
        this.b = Arrays.copyOf(this.b, r5);
        long[] r0 = this.f;
        int r1 = r0.length;
        long[] r2 = Arrays.copyOf(r0, r5);
        if (r5 <= r1) goto L5;
        Arrays.fill(r2, r1, r5, -1);
    L5:
        this.f = r2;
    }
}
