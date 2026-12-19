package androidx.constraintlayout.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    static class a extends b {
        double a;
        double[] b;

        a(double r1, double[] r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // androidx.constraintlayout.motion.utils.b
        public double c(double r1, int r3) {
            return this.b[r3];
        }

        @Override // androidx.constraintlayout.motion.utils.b
        public void d(double r2, double[] r4) {
            double[] r3 = this.b;
            System.arraycopy(r3, 0, r4, 0, r3.length);
        }

        @Override // androidx.constraintlayout.motion.utils.b
        public void e(double r3, float[] r5) {
            int r4 = 0;
        L3:
            double[] r6 = this.b;
            if (r4 >= r6.length) goto L6;
            r5[r4] = (float) r6[r4];
            r4 = r4 + 1;
            goto L3
        }

        @Override // androidx.constraintlayout.motion.utils.b
        public double f(double r1, int r3) {
            return 0.0d;
        }

        @Override // androidx.constraintlayout.motion.utils.b
        public void g(double r3, double[] r5) {
            int r4 = 0;
        L4:
            if (r4 >= this.b.length) goto L6;
            r5[r4] = 0.0d;
            r4 = r4 + 1;
            goto L4
        }

        @Override // androidx.constraintlayout.motion.utils.b
        public double[] h() {
            return new double[]{this.a};
        }
    }

    public b() {
    }

    public static b a(int r3, double[] r4, double[][] r5) {
        if (r4.length != 1) goto L5;
        r3 = 2;
    L5:
        if (r3 == 0) goto L12;
        if (r3 == 2) goto L10;
        return new d(r4, r5);
    L10:
        return new a(r4[0], r5[0]);
    L12:
        return new e(r4, r5);
    }

    public static b b(int[] r1, double[] r2, double[][] r3) {
        return new androidx.constraintlayout.motion.utils.a(r1, r2, r3);
    }

    public abstract double c(double r1, int r3);

    public abstract void d(double r1, double[] r3);

    public abstract void e(double r1, float[] r3);

    public abstract double f(double r1, int r3);

    public abstract void g(double r1, double[] r3);

    public abstract double[] h();
}
