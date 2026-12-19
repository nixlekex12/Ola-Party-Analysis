package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class f {
    float[] a;
    double[] b;
    double[] c;
    int d;
    double e;
    private boolean f;

    static {
    }

    public f() {
        this.a = new float[0];
        this.b = new double[0];
        this.e = 6.283185307179586d;
    }

    public void a(double r5, float r7) {
        int r0 = this.a.length + 1;
        int r1 = Arrays.binarySearch(this.b, r5);
        if (r1 >= 0) goto L5;
        r1 = (-r1) - 1;
    L5:
        this.b = Arrays.copyOf(this.b, r0);
        this.a = Arrays.copyOf(this.a, r0);
        this.c = new double[r0];
        double[] r2 = this.b;
        System.arraycopy(r2, r1, r2, r1 + 1, (r0 - r1) - 1);
        this.b[r1] = r5;
        this.a[r1] = r7;
        this.f = false;
    }

    double b(double r11) {
        if (r11 > 0.0d) goto L6;
        r11 = 1.0E-5d;
    L8:
        int r2 = Arrays.binarySearch(this.b, r11);
        if (r2 <= 0) goto L11;
        return 0.0d;
    L11:
        if (r2 == 0) goto L14;
        int r0 = (-r2) - 1;
        float[] r1 = this.a;
        float r3 = r1[r0];
        int r4 = r0 - 1;
        float r5 = r1[r4];
        double r6 = r3 - r5;
        double[] r7 = this.b;
        double r8 = r7[r0];
        double r9 = r7[r4];
        double r10 = r6 / (r8 - r9);
        return (((double) r5) - (r10 * r9)) + (r11 * r10);
    L14:
        return 0.0d;
    L6:
        if (r11 < 1.0d) goto L8;
        r11 = 0.999999d;
        goto L8
    }

    double c(double r11) {
        if (r11 >= 0.0d) goto L6;
        r11 = 0.0d;
    L8:
        int r4 = Arrays.binarySearch(this.b, r11);
        if (r4 > 0) goto L16;
        if (r4 == 0) goto L14;
        int r0 = (-r4) - 1;
        float[] r1 = this.a;
        float r2 = r1[r0];
        int r3 = r0 - 1;
        float r5 = r1[r3];
        double r6 = r2 - r5;
        double[] r7 = this.b;
        double r8 = r7[r0];
        double r9 = r7[r3];
        double r10 = r6 / (r8 - r9);
        return (this.c[r3] + ((((double) r5) - (r10 * r9)) * (r11 - r9))) + ((r10 * ((r11 * r11) - (r9 * r9))) / 2.0d);
    L14:
        return 0.0d;
    L16:
        return 1.0d;
    L6:
        if (r11 <= 1.0d) goto L8;
        r11 = 1.0d;
        goto L8
    }

    public double d(double r10) {
        switch(this.d) {
            case 1: goto L16;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L7;
            default: goto L4;
        };
    L4:
        double r0 = this.e * b(r10);
        double r11 = Math.cos(this.e * c(r10));
    L6:
        return r0 * r11;
    L7:
        double r5 = b(r10) * 4.0d;
        double r12 = (((c(r10) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
    L9:
        return r5 * r12;
    L10:
        r0 = (-this.e) * b(r10);
        r11 = Math.sin(this.e * c(r10));
        goto L6
    L11:
        double r13 = -b(r10);
    L13:
        return r13 * 2.0d;
    L14:
        r13 = b(r10);
        goto L13
    L15:
        r5 = b(r10) * 4.0d;
        r12 = Math.signum((((c(r10) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
        goto L9
    L16:
        return 0.0d;
    }

    public double e(double r8) {
        switch(this.d) {
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L10;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        double r9 = 1.0d - Math.abs(((c(r8) * 4.0d) % 4.0d) - 2.0d);
        double r10 = r9 * r9;
    L8:
        return 1.0d - r10;
    L11:
        r10 = ((c(r8) * 2.0d) + 1.0d) % 2.0d;
        goto L8
    L14:
        r10 = Math.abs((((c(r8) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
        goto L8
    L5:
        return Math.sin(this.e * c(r8));
    L10:
        return Math.cos(this.e * c(r8));
    L13:
        return (((c(r8) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
    L16:
        return Math.signum(0.5d - (c(r8) % 1.0d));
    }

    public void f() {
        double r5 = 0.0d;
        int r4 = 0;
    L3:
        float[] r7 = this.a;
        if (r4 >= r7.length) goto L6;
        r5 = r5 + ((double) r7[r4]);
        r4 = r4 + 1;
        goto L3
    L6:
        double r8 = 0.0d;
        int r9 = 1;
    L7:
        float[] r10 = this.a;
        if (r9 >= r10.length) goto L10;
        int r11 = r9 - 1;
        float r13 = (r10[r11] + r10[r9]) / 2.0f;
        double[] r12 = this.b;
        r8 = r8 + ((r12[r9] - r12[r11]) * ((double) r13));
        r9 = r9 + 1;
        goto L7
    L10:
        int r14 = 0;
    L11:
        float[] r15 = this.a;
        if (r14 >= r15.length) goto L14;
        r15[r14] = (float) (((double) r15[r14]) * (r5 / r8));
        r14 = r14 + 1;
        goto L11
    L14:
        this.c[0] = 0.0d;
        int r1 = 1;
    L15:
        float[] r2 = this.a;
        if (r1 >= r2.length) goto L18;
        int r3 = r1 - 1;
        float r6 = (r2[r3] + r2[r1]) / 2.0f;
        double[] r16 = this.b;
        double r17 = r16[r1] - r16[r3];
        double[] r18 = this.c;
        r18[r1] = r18[r3] + (r17 * ((double) r6));
        r1 = r1 + 1;
        goto L15
    L18:
        this.f = true;
    }

    public void g(int r1) {
        this.d = r1;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.b) + " period=" + Arrays.toString(this.a);
    }
}
