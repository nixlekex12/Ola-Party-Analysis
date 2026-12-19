package androidx.constraintlayout.motion.utils;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public class e extends b {
    private double[] a;
    private double[][] b;
    private double[][] c;

    public e(double[] r22, double[][] r23) {
        int r3 = r22.length;
        int r5 = r23[0].length;
        int r6 = r3 - 1;
        double[][] r8 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r6, r5});
        double[][] r9 = (double[][]) Array.newInstance(Double.TYPE, new int[]{r3, r5});
        int r10 = 0;
    L3:
        if (r10 >= r5) goto L12;
        int r11 = 0;
    L5:
        if (r11 >= r6) goto L11;
        int r12 = r11 + 1;
        double r13 = r22[r12] - r22[r11];
        double[] r15 = r8[r11];
        double r17 = (r23[r12][r10] - r23[r11][r10]) / r13;
        r15[r10] = r17;
        if (r11 != 0) goto L9;
        r9[r11][r10] = r17;
    L10:
        r11 = r12;
        goto L5
    L9:
        r9[r11][r10] = (r8[r11 - 1][r10] + r17) * 0.5d;
        goto L10
    L11:
        r9[r6][r10] = r8[r3 - 2][r10];
        r10 = r10 + 1;
        goto L3
    L12:
        int r4 = 0;
    L13:
        if (r4 >= r6) goto L24;
        int r7 = 0;
    L15:
        if (r7 >= r5) goto L23;
        double r14 = r8[r4][r7];
        if (r14 != 0.0d) goto L19;
        r9[r4][r7] = 0.0d;
        r9[r4 + 1][r7] = 0.0d;
    L22:
        r7 = r7 + 1;
        goto L15
    L19:
        double r16 = r9[r4][r7] / r14;
        int r18 = r4 + 1;
        double r19 = r9[r18][r7] / r14;
        double r110 = Math.hypot(r16, r19);
        if (r110 <= 9.0d) goto L22;
        double r111 = 3.0d / r110;
        double[] r112 = r9[r4];
        double[] r113 = r8[r4];
        r112[r7] = (r16 * r111) * r113[r7];
        r9[r18][r7] = (r111 * r19) * r113[r7];
        goto L22
    L23:
        r4 = r4 + 1;
        goto L13
    L24:
        this.a = r22;
        this.b = r23;
        this.c = r9;
    }

    private static double i(double r10, double r12, double r14, double r16, double r18, double r20) {
        double r0 = r12 * r12;
        double r6 = r12 * 6.0d;
        double r2 = (((((-6.0d) * r0) * r16) + (r6 * r16)) + ((6.0d * r0) * r14)) - (r6 * r14);
        double r4 = 3.0d * r10;
        return ((((r2 + ((r4 * r20) * r0)) + ((r4 * r18) * r0)) - (((2.0d * r10) * r20) * r12)) - (((4.0d * r10) * r18) * r12)) + (r10 * r18);
    }

    private static double j(double r12, double r14, double r16, double r18, double r20, double r22) {
        double r0 = r14 * r14;
        double r2 = r0 * r14;
        double r6 = 3.0d * r0;
        double r4 = ((((((-2.0d) * r2) * r18) + (r6 * r18)) + ((r2 * 2.0d) * r16)) - (r6 * r16)) + r16;
        double r7 = r12 * r22;
        double r5 = r4 + (r7 * r2);
        double r10 = r12 * r20;
        return (((r5 + (r2 * r10)) - (r7 * r0)) - (((r12 * 2.0d) * r20) * r0)) + (r10 * r14);
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double c(double r22, int r24) {
        double[] r1 = this.a;
        int r2 = r1.length;
        int r3 = 0;
        if (r22 <= r1[0]) goto L5;
        int r4 = r2 - 1;
        if (r22 >= r1[r4]) goto L9;
    L10:
        if (r3 >= r4) goto L20;
        double[] r5 = this.a;
        double r6 = r5[r3];
        if (r22 == r6) goto L14;
        int r7 = r3 + 1;
        double r8 = r5[r7];
        if (r22 < r8) goto L17;
        r3 = r7;
        goto L10
    L17:
        double r9 = r8 - r6;
        double r11 = (r22 - r6) / r9;
        double[][] r10 = this.b;
        double r13 = r10[r3][r24];
        double r15 = r10[r7][r24];
        double[][] r12 = this.c;
        return j(r9, r11, r13, r15, r12[r3][r24], r12[r7][r24]);
    L14:
        return this.b[r3][r24];
    L20:
        return 0.0d;
    L9:
        return this.b[r4][r24];
    L5:
        return this.b[0][r24];
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void d(double r24, double[] r26) {
        double[] r1 = this.a;
        int r2 = r1.length;
        int r4 = 0;
        int r3 = this.b[0].length;
        if (r24 > r1[0]) goto L8;
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L7;
        r26[r5] = this.b[0][r5];
        r5 = r5 + 1;
        goto L5
    L7:
        return;
    L8:
        int r6 = r2 - 1;
        if (r24 < r1[r6]) goto L13;
    L10:
        if (r4 >= r3) goto L12;
        r26[r4] = this.b[r6][r4];
        r4 = r4 + 1;
        goto L10
    L12:
        return;
    L13:
        int r7 = 0;
    L14:
        if (r7 >= r6) goto L27;
        if (r24 != this.a[r7]) goto L20;
        int r8 = 0;
    L18:
        if (r8 >= r3) goto L20;
        r26[r8] = this.b[r7][r8];
        r8 = r8 + 1;
    L20:
        double[] r9 = this.a;
        int r10 = r7 + 1;
        double r11 = r9[r10];
        if (r24 < r11) goto L22;
        r7 = r10;
        goto L14
    L22:
        double r12 = r9[r7];
        double r13 = r11 - r12;
        double r14 = (r24 - r12) / r13;
    L23:
        if (r4 >= r3) goto L25;
        double[][] r15 = this.b;
        double r16 = r15[r7][r4];
        double r17 = r15[r10][r4];
        double[][] r18 = this.c;
        r26[r4] = j(r13, r14, r16, r17, r18[r7][r4], r18[r10][r4]);
        r4 = r4 + 1;
        goto L23
    L25:
        return;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void e(double r24, float[] r26) {
        double[] r1 = this.a;
        int r2 = r1.length;
        int r4 = 0;
        int r3 = this.b[0].length;
        if (r24 > r1[0]) goto L8;
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L7;
        r26[r5] = (float) this.b[0][r5];
        r5 = r5 + 1;
        goto L5
    L7:
        return;
    L8:
        int r6 = r2 - 1;
        if (r24 < r1[r6]) goto L13;
    L10:
        if (r4 >= r3) goto L12;
        r26[r4] = (float) this.b[r6][r4];
        r4 = r4 + 1;
        goto L10
    L12:
        return;
    L13:
        int r7 = 0;
    L14:
        if (r7 >= r6) goto L27;
        if (r24 != this.a[r7]) goto L20;
        int r8 = 0;
    L18:
        if (r8 >= r3) goto L20;
        r26[r8] = (float) this.b[r7][r8];
        r8 = r8 + 1;
    L20:
        double[] r9 = this.a;
        int r10 = r7 + 1;
        double r11 = r9[r10];
        if (r24 < r11) goto L22;
        r7 = r10;
        goto L14
    L22:
        double r12 = r9[r7];
        double r13 = r11 - r12;
        double r14 = (r24 - r12) / r13;
    L23:
        if (r4 >= r3) goto L25;
        double[][] r15 = this.b;
        double r16 = r15[r7][r4];
        double r17 = r15[r10][r4];
        double[][] r18 = this.c;
        r26[r4] = (float) j(r13, r14, r16, r17, r18[r7][r4], r18[r10][r4]);
        r4 = r4 + 1;
        goto L23
    L25:
        return;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double f(double r24, int r26) {
        double[] r1 = this.a;
        int r2 = r1.length;
        int r3 = 0;
        double r4 = r1[0];
        if (r24 < r4) goto L10;
        r4 = r1[r2 - 1];
        if (r24 >= r4) goto L10;
        r4 = r24;
    L10:
        if (r3 >= (r2 - 1)) goto L16;
        double[] r5 = this.a;
        int r6 = r3 + 1;
        double r7 = r5[r6];
        if (r4 <= r7) goto L13;
        r3 = r6;
        goto L10
    L13:
        double r9 = r5[r3];
        double r8 = r7 - r9;
        double[][] r10 = this.b;
        double r15 = r10[r3][r26];
        double r17 = r10[r6][r26];
        double[][] r11 = this.c;
        return i(r8, (r4 - r9) / r8, r15, r17, r11[r3][r26], r11[r6][r26]) / r8;
    L16:
        return 0.0d;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public void g(double r26, double[] r28) {
        double[] r1 = this.a;
        int r2 = r1.length;
        int r4 = 0;
        int r3 = this.b[0].length;
        double r5 = r1[0];
        if (r26 <= r5) goto L9;
        r5 = r1[r2 - 1];
        if (r26 >= r5) goto L9;
        r5 = r26;
    L9:
        int r6 = 0;
    L11:
        if (r6 >= (r2 - 1)) goto L18;
        double[] r7 = this.a;
        int r8 = r6 + 1;
        double r9 = r7[r8];
        if (r5 <= r9) goto L14;
        r6 = r8;
        goto L11
    L14:
        double r11 = r7[r6];
        double r10 = r9 - r11;
        double r12 = (r5 - r11) / r10;
    L15:
        if (r4 >= r3) goto L22;
        double[][] r13 = this.b;
        double r17 = r13[r6][r4];
        double r19 = r13[r8][r4];
        double[][] r14 = this.c;
        r28[r4] = i(r10, r12, r17, r19, r14[r6][r4], r14[r8][r4]) / r10;
        r4 = r4 + 1;
        goto L15
    L22:
        return;
    }

    @Override // androidx.constraintlayout.motion.utils.b
    public double[] h() {
        return this.a;
    }
}
