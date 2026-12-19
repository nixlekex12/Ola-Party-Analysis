package com.applovin.impl;

import com.huawei.hms.android.HwBuildEx;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends e2 {
    private final x1 h;
    private final long i;
    private final long j;
    private final long k;
    private final float l;
    private final float m;
    private final ab n;
    private final j3 o;
    private float p;
    private int q;
    private int r;
    private long s;

    public static final class a {
        public final long a;
        public final long b;

        public a(long r1, long r3) {
            this.a = r1;
            this.b = r3;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof a) == true) goto L8;
            return false;
        L8:
            a r9 = (a) r8;
            if (this.a == r9.a) goto L11;
        L13:
            return false;
        L11:
            if (this.b != r9.b) goto L13;
            return true;
        }

        public int hashCode() {
            return (((int) this.a) * 31) + ((int) this.b);
        }
    }

    public static class b implements f8.b {
        private final int a;
        private final int b;
        private final int c;
        private final float d;
        private final float e;
        private final j3 f;

        public b() {
            this(HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 25000, 25000, 0.7f, 0.75f, j3.a);
        }

        public b(int r1, int r2, int r3, float r4, float r5, j3 r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        protected i0 a(po r18, int[] r19, int r20, x1 r21, ab r22) {
            return new i0(r18, r19, r20, r21, this.a, this.b, this.c, this.d, this.e, r22, this.f);
        }

        @Override // com.applovin.impl.f8.b
        public final f8[] a(f8.a[] r10, x1 r11, wd.a r12, go r13) {
            ab r14 = i0.a(r10);
            f8[] r15 = new f8[r10.length];
            int r1 = 0;
        L4:
            if (r1 >= r10.length) goto L16;
            f8.a r2 = r10[r1];
            if (r2 == null) goto L15;
            int[] r5 = r2.b;
            if (r5.length == 0) goto L15;
            if (r5.length != 1) goto L13;
            f8 r3 = new r8(r2.a, r5[0], r2.c);
        L14:
            r15[r1] = r3;
            goto L15
        L13:
            r3 = a(r2.a, r5, r2.c, r11, (ab) r14.get(r1));
        L15:
            r1 = r1 + 1;
            goto L4
        L16:
            return r15;
        }
    }

    protected i0(po r1, int[] r2, int r3, x1 r4, long r5, long r7, long r9, float r11, float r12, List r13, j3 r14) {
        super(r1, r2, r3);
        if (r9 >= r5) goto L5;
        kc.d("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
        r9 = r5;
    L5:
        this.h = r4;
        this.i = r5 * 1000;
        this.j = r7 * 1000;
        this.k = r9 * 1000;
        this.l = r11;
        this.m = r12;
        this.n = ab.a(r13);
        this.o = r14;
        this.p = 1.0f;
        this.r = 0;
        this.s = -9223372036854775807L;
    }

    static /* synthetic */ ab a(f8.a[] r0) {
        return b(r0);
    }

    private static ab a(long[][] r14) {
        ac r0 = rf.a().a().b();
        int r2 = 0;
    L4:
        if (r2 >= r14.length) goto L25;
        long[] r3 = r14[r2];
        if (r3.length <= 1) goto L23;
        int r4 = r3.length;
        double[] r5 = new double[r4];
        int r6 = 0;
    L9:
        long[] r7 = r14[r2];
        double r8 = 0.0d;
        if (r6 >= r7.length) goto L16;
        long r10 = r7[r6];
        if (r10 == (-1)) goto L15;
        r8 = Math.log(r10);
    L15:
        r5[r6] = r8;
        r6 = r6 + 1;
        goto L9
    L16:
        int r9 = r4 - 1;
        double r11 = r5[r9] - r5[0];
        int r12 = 0;
    L17:
        if (r12 >= r9) goto L23;
        double r13 = r5[r12];
        r12 = r12 + 1;
        double r15 = (r13 + r5[r12]) * 0.5d;
        if (r11 != 0.0d) goto L21;
        double r16 = 1.0d;
    L22:
        r0.put(Double.valueOf(r16), Integer.valueOf(r2));
        goto L17
    L21:
        r16 = (r15 - r5[0]) / r11;
    L23:
        r2 = r2 + 1;
        goto L4
    L25:
        return ab.a(r0.values());
    }

    private static void a(List r7, long[] r8) {
        int r0 = 0;
        long r1 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r8.length) goto L7;
        r1 = r1 + r8[r3];
        r3 = r3 + 1;
    L7:
        if (r0 >= r7.size()) goto L13;
        ab.a r4 = (ab.a) r7.get(r0);
        if (r4 == null) goto L12;
        r4.b(new a(r1, r8[r0]));
    L12:
        r0 = r0 + 1;
        goto L7
    }

    private static ab b(f8.a[] r12) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r12.length) goto L12;
        f8.a r3 = r12[r2];
        if (r3 != null) goto L8;
    L10:
        ab.a r4 = null;
    L11:
        r0.add(r4);
        r2 = r2 + 1;
        goto L4
    L8:
        if (r3.b.length <= 1) goto L10;
        r4 = ab.f();
        r4.b(new a(0, 0));
        goto L11
    L12:
        long[][] r5 = c(r12);
        int[] r6 = new int[r5.length];
        long[] r7 = new long[r5.length];
        int r8 = 0;
    L14:
        if (r8 >= r5.length) goto L20;
        long[] r9 = r5[r8];
        if (r9.length != 0) goto L18;
        long r10 = 0;
    L19:
        r7[r8] = r10;
        r8 = r8 + 1;
        goto L14
    L18:
        r10 = r9[0];
        goto L19
    L20:
        a(r0, r7);
        ab r11 = a(r5);
        int r13 = 0;
    L22:
        if (r13 >= r11.size()) goto L24;
        int r14 = ((Integer) r11.get(r13)).intValue();
        int r15 = r6[r14] + 1;
        r6[r14] = r15;
        r7[r14] = r5[r14][r15];
        a(r0, r7);
        r13 = r13 + 1;
        goto L22
    L24:
        int r16 = 0;
    L26:
        if (r16 >= r12.length) goto L31;
        if (r0.get(r16) == null) goto L30;
        r7[r16] = r7[r16] * 2;
    L30:
        r16 = r16 + 1;
        goto L26
    L31:
        a(r0, r7);
        ab.a r17 = ab.f();
    L33:
        if (r1 >= r0.size()) goto L40;
        ab.a r18 = (ab.a) r0.get(r1);
        if (r18 != null) goto L37;
        ab r19 = ab.h();
    L38:
        r17.b(r19);
        r1 = r1 + 1;
        goto L33
    L37:
        r19 = r18.a();
        goto L38
    L40:
        return r17.a();
    }

    private static long[][] c(f8.a[] r9) {
        long[][] r0 = new long[r9.length][];
        int r2 = 0;
    L4:
        if (r2 >= r9.length) goto L14;
        f8.a r3 = r9[r2];
        if (r3 != null) goto L8;
        r0[r2] = new long[0];
    L13:
        r2 = r2 + 1;
        goto L4
    L8:
        r0[r2] = new long[r3.b.length];
        int r4 = 0;
    L9:
        int[] r5 = r3.b;
        if (r4 >= r5.length) goto L12;
        r0[r2][r4] = r3.a.a(r5[r4]).i;
        r4 = r4 + 1;
        goto L9
    L12:
        Arrays.sort(r0[r2]);
        goto L13
    L14:
        return r0;
    }

    @Override // com.applovin.impl.e2, com.applovin.impl.f8
    public void a(float r1) {
        this.p = r1;
    }

    @Override // com.applovin.impl.e2, com.applovin.impl.f8
    public void f() {
    }

    @Override // com.applovin.impl.f8
    public int h() {
        return this.q;
    }

    @Override // com.applovin.impl.e2, com.applovin.impl.f8
    public void i() {
        this.s = -9223372036854775807L;
    }
}
