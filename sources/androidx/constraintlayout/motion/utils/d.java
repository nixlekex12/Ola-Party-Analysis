package androidx.constraintlayout.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class d extends b {
    private double[] a;
    private double[][] b;
    private double c;

    public d(double[] r12, double[][] r13) {
        this.c = Double.NaN;
        int r0 = r12.length;
        int r1 = r13[0].length;
        this.a = r12;
        this.b = r13;
        if (r1 <= 2) goto L16;
        double r4 = 0.0d;
        double r6 = 0.0d;
        int r3 = 0;
    L6:
        if (r3 >= r12.length) goto L11;
        double r9 = r13[r3][0];
        if (r3 <= 0) goto L10;
        Math.hypot(r9 - r4, r9 - r6);
    L10:
        r3 = r3 + 1;
        r4 = r9;
        r6 = r4;
        goto L6
    L11:
        this.c = 0.0d;
        return;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double c(double r9, int r11) {
        double[] r0 = this.a;
        int r1 = r0.length;
        int r2 = 0;
        if (r9 <= r0[0]) goto L5;
        int r3 = r1 - 1;
        if (r9 >= r0[r3]) goto L9;
    L10:
        if (r2 >= r3) goto L20;
        double[] r4 = this.a;
        double r5 = r4[r2];
        if (r9 == r5) goto L14;
        int r6 = r2 + 1;
        double r7 = r4[r6];
        if (r9 < r7) goto L17;
        r2 = r6;
        goto L10
    L17:
        double r10 = (r9 - r5) / (r7 - r5);
        double[][] r8 = this.b;
        return (r8[r2][r11] * (1.0d - r10)) + (r8[r6][r11] * r10);
    L14:
        return this.b[r2][r11];
    L20:
        return 0.0d;
    L9:
        return this.b[r3][r11];
    L5:
        return this.b[0][r11];
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void d(double r13, double[] r15) {
        double[] r0 = this.a;
        int r1 = r0.length;
        int r3 = 0;
        int r2 = this.b[0].length;
        if (r13 > r0[0]) goto L8;
        int r14 = 0;
    L5:
        if (r14 >= r2) goto L7;
        r15[r14] = this.b[0][r14];
        r14 = r14 + 1;
        goto L5
    L7:
        return;
    L8:
        int r4 = r1 - 1;
        if (r13 < r0[r4]) goto L13;
    L10:
        if (r3 >= r2) goto L12;
        r15[r3] = this.b[r4][r3];
        r3 = r3 + 1;
        goto L10
    L12:
        return;
    L13:
        int r5 = 0;
    L14:
        if (r5 >= r4) goto L27;
        if (r13 != this.a[r5]) goto L20;
        int r6 = 0;
    L18:
        if (r6 >= r2) goto L20;
        r15[r6] = this.b[r5][r6];
        r6 = r6 + 1;
    L20:
        double[] r7 = this.a;
        int r8 = r5 + 1;
        double r9 = r7[r8];
        if (r13 < r9) goto L22;
        r5 = r8;
        goto L14
    L22:
        double r10 = r7[r5];
        double r16 = (r13 - r10) / (r9 - r10);
    L23:
        if (r3 >= r2) goto L25;
        double[][] r11 = this.b;
        r15[r3] = (r11[r5][r3] * (1.0d - r16)) + (r11[r8][r3] * r16);
        r3 = r3 + 1;
        goto L23
    L25:
        return;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void e(double r13, float[] r15) {
        double[] r0 = this.a;
        int r1 = r0.length;
        int r3 = 0;
        int r2 = this.b[0].length;
        if (r13 > r0[0]) goto L8;
        int r14 = 0;
    L5:
        if (r14 >= r2) goto L7;
        r15[r14] = (float) this.b[0][r14];
        r14 = r14 + 1;
        goto L5
    L7:
        return;
    L8:
        int r4 = r1 - 1;
        if (r13 < r0[r4]) goto L13;
    L10:
        if (r3 >= r2) goto L12;
        r15[r3] = (float) this.b[r4][r3];
        r3 = r3 + 1;
        goto L10
    L12:
        return;
    L13:
        int r5 = 0;
    L14:
        if (r5 >= r4) goto L27;
        if (r13 != this.a[r5]) goto L20;
        int r6 = 0;
    L18:
        if (r6 >= r2) goto L20;
        r15[r6] = (float) this.b[r5][r6];
        r6 = r6 + 1;
    L20:
        double[] r7 = this.a;
        int r8 = r5 + 1;
        double r9 = r7[r8];
        if (r13 < r9) goto L22;
        r5 = r8;
        goto L14
    L22:
        double r10 = r7[r5];
        double r16 = (r13 - r10) / (r9 - r10);
    L23:
        if (r3 >= r2) goto L25;
        double[][] r11 = this.b;
        r15[r3] = (float) ((r11[r5][r3] * (1.0d - r16)) + (r11[r8][r3] * r16));
        r3 = r3 + 1;
        goto L23
    L25:
        return;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double f(double r8, int r10) {
        double[] r0 = this.a;
        int r1 = r0.length;
        int r2 = 0;
        double r3 = r0[0];
        if (r8 >= r3) goto L5;
    L4:
        r8 = r3;
    L9:
        if (r2 >= (r1 - 1)) goto L15;
        double[] r4 = this.a;
        int r5 = r2 + 1;
        double r6 = r4[r5];
        if (r8 <= r6) goto L12;
        r2 = r5;
        goto L9
    L12:
        double r7 = r6 - r4[r2];
        double[][] r9 = this.b;
        return (r9[r5][r10] - r9[r2][r10]) / r7;
    L15:
        return 0.0d;
    L5:
        r3 = r0[r1 - 1];
        if (r8 < r3) goto L9;
        goto L4
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void g(double r13, double[] r15) {
        double[] r0 = this.a;
        int r1 = r0.length;
        int r3 = 0;
        int r2 = this.b[0].length;
        double r4 = r0[0];
        if (r13 > r4) goto L5;
    L4:
        r13 = r4;
    L8:
        int r5 = 0;
    L10:
        if (r5 >= (r1 - 1)) goto L17;
        double[] r6 = this.a;
        int r7 = r5 + 1;
        double r8 = r6[r7];
        if (r13 <= r8) goto L13;
        r5 = r7;
        goto L10
    L13:
        double r9 = r8 - r6[r5];
    L14:
        if (r3 >= r2) goto L21;
        double[][] r14 = this.b;
        r15[r3] = (r14[r7][r3] - r14[r5][r3]) / r9;
        r3 = r3 + 1;
        goto L14
    L21:
        return;
    L17:
        return;
    L5:
        r4 = r0[r1 - 1];
        if (r13 < r4) goto L8;
        goto L8
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double[] h() {
        return this.a;
    }
}
