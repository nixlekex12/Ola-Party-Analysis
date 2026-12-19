package androidx.core.content.res;

import android.graphics.Color;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
final class b {
    static final float[][] a = null;
    static final float[][] b = null;
    static final float[] c = null;
    static final float[][] d = null;

    static {
        a = new float[][]{new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
        b = new float[][]{new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
        c = new float[]{95.047f, 100.0f, 108.883f};
        d = new float[][]{new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    }

    static int a(float r15) {
        if (r15 >= 1.0f) goto L7;
        return -16777216;
    L7:
        if (r15 <= 99.0f) goto L10;
        return -1;
    L10:
        float r1 = (r15 + 16.0f) / 116.0f;
        if (r15 <= 8.0f) goto L13;
        boolean r5 = true;
    L14:
        if (r5 == false) goto L16;
        float r16 = (r1 * r1) * r1;
    L17:
        float r6 = (r1 * r1) * r1;
        if (r6 <= 0.008856452f) goto L20;
        boolean r4 = true;
    L21:
        if (r4 == false) goto L23;
        float r8 = r6;
    L24:
        if (r4 == true) goto L27;
        r6 = ((r1 * 116.0f) - 16.0f) / 903.2963f;
    L27:
        float[] r0 = c;
        return androidx.core.graphics.c.a(r8 * r0[0], r16 * r0[1], r6 * r0[2]);
    L23:
        r8 = ((r1 * 116.0f) - 16.0f) / 903.2963f;
        goto L24
    L20:
        r4 = false;
        goto L21
    L16:
        r16 = r15 / 903.2963f;
        goto L17
    L13:
        r5 = false;
        goto L14
    }

    static float b(int r0) {
        return c(g(r0));
    }

    static float c(float r2) {
        float r3 = r2 / 100.0f;
        if (r3 > 0.008856452f) goto L7;
        return r3 * 903.2963f;
    L7:
        return (((float) Math.cbrt(r3)) * 116.0f) - 16.0f;
    }

    static float d(float r0, float r1, float r2) {
        return r0 + ((r1 - r0) * r2);
    }

    static float e(int r5) {
        float r6 = r5 / 255.0f;
        if (r6 > 0.04045f) goto L7;
        float r7 = r6 / 12.92f;
    L6:
        return r7 * 100.0f;
    L7:
        r7 = (float) Math.pow((r6 + 0.055f) / 1.055f, 2.4000000953674316d);
        goto L6
    }

    @NonNull
    static float[] f(int r10) {
        float r0 = e(Color.red(r10));
        float r1 = e(Color.green(r10));
        float r11 = e(Color.blue(r10));
        float[][] r2 = d;
        float[] r4 = r2[0];
        float r5 = ((r4[0] * r0) + (r4[1] * r1)) + (r4[2] * r11);
        float[] r6 = r2[1];
        float r8 = ((r6[0] * r0) + (r6[1] * r1)) + (r6[2] * r11);
        float[] r3 = r2[2];
        return new float[]{r5, r8, ((r0 * r3[0]) + (r1 * r3[1])) + (r11 * r3[2])};
    }

    static float g(int r5) {
        float r0 = e(Color.red(r5));
        float r1 = e(Color.green(r5));
        float r6 = e(Color.blue(r5));
        float[] r2 = d[1];
        return ((r0 * r2[0]) + (r1 * r2[1])) + (r6 * r2[2]);
    }

    static float h(float r5) {
        if (r5 <= 8.0f) goto L7;
        float r6 = (float) Math.pow((((double) r5) + 16.0d) / 116.0d, 3.0d);
    L6:
        return r6 * 100.0f;
    L7:
        r6 = r5 / 903.2963f;
        goto L6
    }
}
