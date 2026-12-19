package androidx.core.content.res;

import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
class a {
    private final float a;
    private final float b;
    private final float c;
    private final float d;
    private final float e;
    private final float f;
    private final float g;
    private final float h;
    private final float i;

    a(float r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8, float r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
    }

    @Nullable
    private static a b(@FloatRange float r12, @FloatRange float r13, @FloatRange float r14) {
        float r0 = 1000.0f;
        a r4 = null;
        float r2 = 1000.0f;
        float r3 = 100.0f;
        float r5 = 0.0f;
    L4:
        if (Math.abs(r5 - r3) <= 0.01f) goto L19;
        float r6 = ((r3 - r5) / 2.0f) + r5;
        int r7 = e(r6, r13, r12).p();
        float r8 = b.b(r7);
        float r9 = Math.abs(r14 - r8);
        if (r9 >= 0.2f) goto L11;
        a r10 = c(r7);
        float r11 = r10.a(e(r10.k(), r10.i(), r12));
        if (r11 > 1.0f) goto L11;
        r4 = r10;
        r0 = r9;
        r2 = r11;
    L11:
        if (r0 != 0.0f) goto L16;
        if (r2 == 0.0f) goto L19;
    L16:
        if (r8 < r14) goto L17;
        r3 = r6;
        goto L4
    L17:
        r5 = r6;
    L19:
        return r4;
    }

    @NonNull
    static a c(@ColorInt int r1) {
        return d(r1, n.k);
    }

    @NonNull
    static a d(@ColorInt int r23, @NonNull n r24) {
        float[] r0 = b.f(r23);
        float[][] r1 = b.a;
        float r3 = r0[0];
        float[] r4 = r1[0];
        float r5 = r4[0] * r3;
        float r7 = r0[1];
        float r6 = r5 + (r4[1] * r7);
        float r2 = r0[2];
        float r8 = r6 + (r4[2] * r2);
        float[] r9 = r1[1];
        float r10 = ((r9[0] * r3) + (r9[1] * r7)) + (r9[2] * r2);
        float[] r11 = r1[2];
        float r12 = ((r3 * r11[0]) + (r7 * r11[1])) + (r2 * r11[2]);
        float r13 = r24.i()[0] * r8;
        float r14 = r24.i()[1] * r10;
        float r15 = r24.i()[2] * r12;
        float r16 = (float) Math.pow(((double) (r24.c() * Math.abs(r13))) / 100.0d, 0.42d);
        float r17 = (float) Math.pow(((double) (r24.c() * Math.abs(r14))) / 100.0d, 0.42d);
        float r18 = (float) Math.pow(((double) (r24.c() * Math.abs(r15))) / 100.0d, 0.42d);
        float r19 = ((Math.signum(r13) * 400.0f) * r16) / (r16 + 27.13f);
        float r20 = ((Math.signum(r14) * 400.0f) * r17) / (r17 + 27.13f);
        float r21 = ((Math.signum(r15) * 400.0f) * r18) / (r18 + 27.13f);
        double r22 = r21;
        float r25 = ((float) (((((double) r19) * 11.0d) + (((double) r20) * (-12.0d))) + r22)) / 11.0f;
        float r26 = ((float) (((double) (r19 + r20)) - (r22 * 2.0d))) / 9.0f;
        float r27 = r20 * 20.0f;
        float r28 = (((r19 * 20.0f) + r27) + (21.0f * r21)) / 20.0f;
        float r29 = (((r19 * 40.0f) + r27) + r21) / 20.0f;
        float r30 = (((float) Math.atan2(r26, r25)) * 180.0f) / 3.1415927f;
        if (r30 >= 0.0f) goto L7;
        r30 = r30 + 360.0f;
    L5:
        float r110 = r30;
        float r31 = (3.1415927f * r110) / 180.0f;
        float r32 = ((float) Math.pow((r29 * r24.f()) / r24.a(), r24.b() * r24.j())) * 100.0f;
        float r33 = r24.d() * (((4.0f / r24.b()) * ((float) Math.sqrt(r32 / 100.0f))) * (r24.a() + 4.0f));
        if (r110 >= 20.14d) goto L12;
        float r34 = 360.0f + r110;
    L13:
        float r35 = ((float) Math.pow(1.64d - Math.pow(0.29d, r24.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) r34) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * r24.g()) * r24.h()) * ((float) Math.sqrt((r25 * r25) + (r26 * r26)))) / (r28 + 0.305f), 0.9d));
        float r111 = r35 * ((float) Math.sqrt(((double) r32) / 100.0d));
        float r112 = r111 * r24.d();
        float r113 = ((float) Math.sqrt((r35 * r24.b()) / (r24.a() + 4.0f))) * 50.0f;
        float r210 = (1.7f * r32) / ((0.007f * r32) + 1.0f);
        float r36 = ((float) Math.log((0.0228f * r112) + 1.0f)) * 43.85965f;
        double r37 = r31;
        return new a(r110, r111, r32, r33, r112, r113, r210, r36 * ((float) Math.cos(r37)), r36 * ((float) Math.sin(r37)));
    L12:
        r34 = r110;
        goto L13
    L7:
        if (r30 < 360.0f) goto L5;
        r30 = r30 - 360.0f;
        goto L5
    }

    @NonNull
    private static a e(@FloatRange float r1, @FloatRange float r2, @FloatRange float r3) {
        return f(r1, r2, r3, n.k);
    }

    @NonNull
    private static a f(@FloatRange float r13, @FloatRange float r14, @FloatRange float r15, n r16) {
        double r4 = ((double) r13) / 100.0d;
        float r6 = (((4.0f / r16.b()) * ((float) Math.sqrt(r4))) * (r16.a() + 4.0f)) * r16.d();
        float r7 = r14 * r16.d();
        float r8 = ((float) Math.sqrt(((r14 / ((float) Math.sqrt(r4))) * r16.b()) / (r16.a() + 4.0f))) * 50.0f;
        float r9 = (1.7f * r13) / ((0.007f * r13) + 1.0f);
        float r1 = ((float) Math.log((((double) r7) * 0.0228d) + 1.0d)) * 43.85965f;
        double r5 = (3.1415927f * r15) / 180.0f;
        return new a(r15, r14, r13, r6, r7, r8, r9, r1 * ((float) Math.cos(r5)), r1 * ((float) Math.sin(r5)));
    }

    static int m(@FloatRange float r1, @FloatRange float r2, @FloatRange float r3) {
        return n(r1, r2, r3, n.k);
    }

    @ColorInt
    static int n(@FloatRange float r6, @FloatRange float r7, @FloatRange float r8, @NonNull n r9) {
        if (r7 < 1.0d) goto L32;
        if (Math.round(r8) <= 0.0d) goto L32;
        if (Math.round(r8) >= 100.0d) goto L32;
        if (r6 >= 0.0f) goto L12;
        float r10 = 0.0f;
    L13:
        float r0 = r7;
        a r3 = null;
        float r1 = 0.0f;
        boolean r2 = true;
    L15:
        if (Math.abs(r1 - r7) < 0.4f) goto L26;
        a r4 = b(r10, r0, r8);
        if (r2 == false) goto L23;
        if (r4 != null) goto L20;
        r2 = false;
    L22:
        r0 = ((r7 - r1) / 2.0f) + r1;
        goto L15
    L20:
        return r4.o(r9);
    L23:
        if (r4 != null) goto L25;
        r7 = r0;
        goto L22
    L25:
        r1 = r0;
        r3 = r4;
        goto L22
    L26:
        if (r3 != null) goto L30;
        return b.a(r8);
    L30:
        return r3.o(r9);
    L12:
        r10 = Math.min(360.0f, r6);
    L32:
        return b.a(r8);
    }

    float a(@NonNull a r5) {
        float r0 = l() - r5.l();
        float r1 = g() - r5.g();
        float r2 = h() - r5.h();
        return (float) (Math.pow(Math.sqrt(((r0 * r0) + (r1 * r1)) + (r2 * r2)), 0.63d) * 1.41d);
    }

    @FloatRange
    float g() {
        return this.h;
    }

    @FloatRange
    float h() {
        return this.i;
    }

    @FloatRange
    float i() {
        return this.b;
    }

    @FloatRange
    float j() {
        return this.a;
    }

    @FloatRange
    float k() {
        return this.c;
    }

    @FloatRange
    float l() {
        return this.g;
    }

    @ColorInt
    int o(@NonNull n r16) {
        if (i() != 0.0d) goto L5;
    L8:
        float r0 = 0.0f;
    L9:
        float r1 = (float) Math.pow(((double) r0) / Math.pow(1.64d - Math.pow(0.29d, r16.e()), 0.73d), 1.1111111111111112d);
        double r7 = (j() * 3.1415927f) / 180.0f;
        float r2 = ((float) (Math.cos(2.0d + r7) + 3.8d)) * 0.25f;
        float r6 = r16.a() * ((float) Math.pow(((double) k()) / 100.0d, (1.0d / ((double) r16.b())) / ((double) r16.j())));
        float r3 = ((r2 * 3846.1538f) * r16.g()) * r16.h();
        float r8 = r6 / r16.f();
        float r4 = (float) Math.sin(r7);
        float r5 = (float) Math.cos(r7);
        float r9 = (((0.305f + r8) * 23.0f) * r1) / (((r3 * 23.0f) + ((11.0f * r1) * r5)) + ((r1 * 108.0f) * r4));
        float r10 = r5 * r9;
        float r11 = r9 * r4;
        float r12 = r8 * 460.0f;
        float r13 = (((451.0f * r10) + r12) + (288.0f * r11)) / 1403.0f;
        float r14 = ((r12 - (891.0f * r10)) - (261.0f * r11)) / 1403.0f;
        float r15 = ((r12 - (r10 * 220.0f)) - (r11 * 6300.0f)) / 1403.0f;
        float r17 = (Math.signum(r13) * (100.0f / r16.c())) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(r13)) * 27.13d) / (400.0d - ((double) Math.abs(r13)))), 2.380952380952381d));
        float r18 = (Math.signum(r14) * (100.0f / r16.c())) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(r14)) * 27.13d) / (400.0d - ((double) Math.abs(r14)))), 2.380952380952381d));
        float r19 = (Math.signum(r15) * (100.0f / r16.c())) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(r15)) * 27.13d) / (400.0d - ((double) Math.abs(r15)))), 2.380952380952381d));
        float r20 = r17 / r16.i()[0];
        float r21 = r18 / r16.i()[1];
        float r22 = r19 / r16.i()[2];
        float[][] r23 = b.b;
        float[] r24 = r23[0];
        float r25 = ((r24[0] * r20) + (r24[1] * r21)) + (r24[2] * r22);
        float[] r26 = r23[1];
        float r27 = ((r26[0] * r20) + (r26[1] * r21)) + (r26[2] * r22);
        float[] r28 = r23[2];
        return androidx.core.graphics.c.a(r25, r27, ((r20 * r28[0]) + (r21 * r28[1])) + (r22 * r28[2]));
    L5:
        if (k() == 0.0d) goto L8;
        r0 = i() / ((float) Math.sqrt(((double) k()) / 100.0d));
        goto L9
    }

    @ColorInt
    int p() {
        return o(n.k);
    }
}
