package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class a extends b {
    private final double[] a;
    C0029a[] b;

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.utils.a$a, reason: collision with other inner class name */
    private static class C0029a {
        private static double[] s;
        double[] a;
        double b;
        double c;
        double d;
        double e;
        double f;
        double g;
        double h;
        double i;
        double j;
        double k;
        double l;
        double m;
        double n;
        double o;
        double p;
        boolean q;
        boolean r;

        static {
            s = new double[91];
        }

        C0029a(int r20, double r21, double r23, double r25, double r27, double r29, double r31) {
            if (r20 != 1) goto L5;
            boolean r15 = true;
        L6:
            this.q = r15;
            this.c = r21;
            this.d = r23;
            this.i = 1.0d / (r23 - r21);
            if (3 != r20) goto L9;
            this.r = true;
        L9:
            double r0 = r29 - r25;
            double r2 = r31 - r27;
            if (this.r == false) goto L12;
        L34:
            this.r = true;
            this.e = r25;
            this.f = r29;
            this.g = r27;
            this.h = r31;
            double r4 = Math.hypot(r2, r0);
            this.b = r4;
            this.n = r4 * this.i;
            double r5 = this.d;
            double r6 = this.c;
            this.l = r0 / (r5 - r6);
            this.m = r2 / (r5 - r6);
            return;
        L12:
            if (Math.abs(r0) < 0.001d) goto L34;
            if (Math.abs(r2) < 0.001d) goto L34;
            this.a = new double[101];
            boolean r7 = this.q;
            if (r7 == false) goto L19;
            int r16 = -1;
        L20:
            this.j = r0 * ((double) r16);
            if (r7 == false) goto L23;
            int r14 = 1;
        L24:
            this.k = r2 * ((double) r14);
            if (r7 == false) goto L27;
            double r1 = r29;
        L28:
            this.l = r1;
            if (r7 == false) goto L31;
            double r3 = r27;
        L32:
            this.m = r3;
            a(r25, r27, r29, r31);
            this.n = this.b * this.i;
            return;
        L31:
            r3 = r31;
            goto L32
        L27:
            r1 = r25;
            goto L28
        L23:
            r14 = -1;
            goto L24
        L19:
            r16 = 1;
            goto L20
        L5:
            r15 = false;
            goto L6
        }

        private void a(double r21, double r23, double r25, double r27) {
            double r1 = r25 - r21;
            double r3 = r23 - r27;
            int r8 = 0;
            double r9 = 0.0d;
            double r11 = 0.0d;
            double r13 = 0.0d;
        L3:
            double[] r15 = s;
            if (r8 >= r15.length) goto L10;
            double r24 = r9;
            double r5 = Math.toRadians((((double) r8) * 90.0d) / ((double) (r15.length - 1)));
            double r10 = Math.sin(r5) * r1;
            double r6 = Math.cos(r5) * r3;
            if (r8 <= 0) goto L8;
            double r12 = Math.hypot(r10 - r11, r6 - r13) + r24;
            s[r8] = r12;
        L9:
            r8 = r8 + 1;
            r13 = r6;
            r9 = r12;
            r11 = r10;
            goto L3
        L8:
            r12 = r24;
            goto L9
        L10:
            double r14 = r9;
            this.b = r14;
            int r2 = 0;
        L11:
            double[] r4 = s;
            if (r2 >= r4.length) goto L14;
            r4[r2] = r4[r2] / r14;
            r2 = r2 + 1;
            goto L11
        L14:
            int r7 = 0;
        L15:
            double[] r16 = this.a;
            if (r7 >= r16.length) goto L25;
            double r17 = ((double) r7) / ((double) (r16.length - 1));
            int r18 = Arrays.binarySearch(s, r17);
            if (r18 < 0) goto L21;
            this.a[r7] = r18 / (s.length - 1);
        L24:
            r7 = r7 + 1;
            goto L15
        L21:
            if (r18 != (-1)) goto L23;
            this.a[r7] = 0.0d;
            goto L24
        L23:
            int r19 = -r18;
            int r20 = r19 - 2;
            double[] r110 = s;
            double r111 = r110[r20];
            this.a[r7] = (((double) r20) + ((r17 - r111) / (r110[r19 - 1] - r111))) / ((double) (r110.length - 1));
            goto L24
        }

        double b() {
            double r0 = this.j * this.p;
            double r2 = (-this.k) * this.o;
            double r4 = this.n / Math.hypot(r0, r2);
            if (this.q == false) goto L6;
            r0 = -r0;
        L6:
            return r0 * r4;
        }

        double c() {
            double r0 = this.j * this.p;
            double r2 = (-this.k) * this.o;
            double r4 = this.n / Math.hypot(r0, r2);
            if (this.q == false) goto L6;
            return (-r2) * r4;
        L6:
            return r2 * r4;
        }

        public double d(double r1) {
            return this.l;
        }

        public double e(double r1) {
            return this.m;
        }

        public double f(double r5) {
            double r6 = (r5 - this.c) * this.i;
            double r0 = this.e;
            return r0 + (r6 * (this.f - r0));
        }

        public double g(double r5) {
            double r6 = (r5 - this.c) * this.i;
            double r0 = this.g;
            return r0 + (r6 * (this.h - r0));
        }

        double h() {
            return this.l + (this.j * this.o);
        }

        double i() {
            return this.m + (this.k * this.p);
        }

        double j(double r7) {
            if (r7 > 0.0d) goto L6;
            return 0.0d;
        L6:
            if (r7 < 1.0d) goto L8;
            return 1.0d;
        L8:
            double[] r0 = this.a;
            double r8 = r7 * ((double) (r0.length - 1));
            int r1 = (int) r8;
            double r9 = r8 - ((double) r1);
            double r2 = r0[r1];
            return r2 + (r9 * (r0[r1 + 1] - r2));
        }

        void k(double r3) {
            if (this.q == false) goto L5;
            double r0 = this.d - r3;
        L6:
            double r1 = j(r0 * this.i) * 1.5707963267948966d;
            this.o = Math.sin(r1);
            this.p = Math.cos(r1);
            return;
        L5:
            r0 = r3 - this.c;
            goto L6
        }
    }

    public a(int[] r25, double[] r26, double[][] r27) {
        this.a = r26;
        this.b = new C0029a[r26.length - 1];
        int r4 = 0;
        int r5 = 1;
        int r6 = 1;
    L3:
        C0029a[] r7 = this.b;
        if (r4 >= r7.length) goto L19;
        int r8 = r25[r4];
        if (r8 == 0) goto L17;
        if (r8 == 1) goto L16;
        if (r8 == 2) goto L15;
        if (r8 != 3) goto L18;
        if (r5 != 1) goto L13;
        r5 = 2;
    L14:
        r6 = r5;
        goto L18
    L13:
        r5 = 1;
    L18:
        double r10 = r26[r4];
        int r23 = r4 + 1;
        double r12 = r26[r23];
        double[] r9 = r27[r4];
        double r14 = r9[0];
        double r16 = r9[1];
        double[] r11 = r27[r23];
        int r13 = r6;
        r7[r4] = new C0029a(r13, r10, r12, r14, r16, r11[0], r11[1]);
        r4 = r23;
        goto L3
    L15:
        r5 = 2;
        r6 = 2;
        goto L18
    L16:
        r5 = 1;
        r6 = 1;
        goto L18
    L17:
        r6 = 3;
        goto L18
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double c(double r6, int r8) {
        C0029a[] r0 = this.b;
        int r1 = 0;
        double r2 = r0[0].c;
        if (r6 >= r2) goto L6;
        r6 = r2;
    L8:
        C0029a[] r3 = this.b;
        if (r1 >= r3.length) goto L26;
        C0029a r4 = r3[r1];
        if (r6 <= r4.d) goto L13;
        r1 = r1 + 1;
        goto L8
    L13:
        if (r4.r == false) goto L19;
        if (r8 != 0) goto L18;
        return r4.f(r6);
    L18:
        return r4.g(r6);
    L19:
        r4.k(r6);
        C0029a[] r7 = this.b;
        if (r8 != 0) goto L24;
        return r7[r1].h();
    L24:
        return r7[r1].i();
    L26:
        return Double.NaN;
    L6:
        if (r6 <= r0[r0.length - 1].d) goto L8;
        r6 = r0[r0.length - 1].d;
        goto L8
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void d(double r8, double[] r10) {
        C0029a[] r0 = this.b;
        double r2 = r0[0].c;
        if (r8 >= r2) goto L6;
        r8 = r2;
    L6:
        if (r8 <= r0[r0.length - 1].d) goto L8;
        r8 = r0[r0.length - 1].d;
    L8:
        int r1 = 0;
    L9:
        C0029a[] r3 = this.b;
        if (r1 >= r3.length) goto L20;
        C0029a r4 = r3[r1];
        if (r8 <= r4.d) goto L14;
        r1 = r1 + 1;
        goto L9
    L14:
        if (r4.r == false) goto L17;
        r10[0] = r4.f(r8);
        r10[1] = this.b[r1].g(r8);
        return;
    L17:
        r4.k(r8);
        r10[0] = this.b[r1].h();
        r10[1] = this.b[r1].i();
        return;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void e(double r8, float[] r10) {
        C0029a[] r0 = this.b;
        double r2 = r0[0].c;
        if (r8 >= r2) goto L6;
        r8 = r2;
    L8:
        int r1 = 0;
    L9:
        C0029a[] r3 = this.b;
        if (r1 >= r3.length) goto L20;
        C0029a r4 = r3[r1];
        if (r8 <= r4.d) goto L14;
        r1 = r1 + 1;
        goto L9
    L14:
        if (r4.r == false) goto L17;
        r10[0] = (float) r4.f(r8);
        r10[1] = (float) this.b[r1].g(r8);
        return;
    L17:
        r4.k(r8);
        r10[0] = (float) this.b[r1].h();
        r10[1] = (float) this.b[r1].i();
        return;
    L20:
        return;
    L6:
        if (r8 <= r0[r0.length - 1].d) goto L8;
        r8 = r0[r0.length - 1].d;
        goto L8
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double f(double r6, int r8) {
        C0029a[] r0 = this.b;
        int r1 = 0;
        double r2 = r0[0].c;
        if (r6 >= r2) goto L6;
        r6 = r2;
    L6:
        if (r6 <= r0[r0.length - 1].d) goto L8;
        r6 = r0[r0.length - 1].d;
    L8:
        C0029a[] r3 = this.b;
        if (r1 >= r3.length) goto L26;
        C0029a r4 = r3[r1];
        if (r6 <= r4.d) goto L13;
        r1 = r1 + 1;
        goto L8
    L13:
        if (r4.r == false) goto L19;
        if (r8 != 0) goto L18;
        return r4.d(r6);
    L18:
        return r4.e(r6);
    L19:
        r4.k(r6);
        C0029a[] r7 = this.b;
        if (r8 != 0) goto L24;
        return r7[r1].b();
    L24:
        return r7[r1].c();
    L26:
        return Double.NaN;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void g(double r8, double[] r10) {
        C0029a[] r0 = this.b;
        double r2 = r0[0].c;
        if (r8 >= r2) goto L6;
        r8 = r2;
    L8:
        int r1 = 0;
    L9:
        C0029a[] r3 = this.b;
        if (r1 >= r3.length) goto L20;
        C0029a r4 = r3[r1];
        if (r8 <= r4.d) goto L14;
        r1 = r1 + 1;
        goto L9
    L14:
        if (r4.r == false) goto L17;
        r10[0] = r4.d(r8);
        r10[1] = this.b[r1].e(r8);
        return;
    L17:
        r4.k(r8);
        r10[0] = this.b[r1].b();
        r10[1] = this.b[r1].c();
        return;
    L20:
        return;
    L6:
        if (r8 <= r0[r0.length - 1].d) goto L8;
        r8 = r0[r0.length - 1].d;
        goto L8
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double[] h() {
        return this.a;
    }
}
