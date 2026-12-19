package com.bytedance.adsdk.lottie;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
class bNS implements Interpolator {
    private final float[] icD;
    private final float[] pvs;

    bNS(float r1, float r2, float r3, float r4) {
        this(pvs(r1, r2, r3, r4));
    }

    bNS(Path r9) {
        PathMeasure r0 = new PathMeasure(r9, false);
        float r10 = r0.getLength();
        int r2 = ((int) (r10 / 0.002f)) + 1;
        this.pvs = new float[r2];
        this.icD = new float[r2];
        float[] r4 = new float[2];
        int r5 = 0;
    L3:
        if (r5 >= r2) goto L5;
        r0.getPosTan((r5 * r10) / (r2 - 1), r4, null);
        this.pvs[r5] = r4[0];
        this.icD[r5] = r4[1];
        r5 = r5 + 1;
        goto L3
    }

    private static Path pvs(float r8, float r9, float r10, float r11) {
        Path r7 = new Path();
        r7.moveTo(0.0f, 0.0f);
        r7.cubicTo(r8, r9, r10, r11, 1.0f, 1.0f);
        return r7;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float r7) {
        if (r7 > 0.0f) goto L6;
        return 0.0f;
    L6:
        if (r7 < 1.0f) goto L8;
        return 1.0f;
    L8:
        int r1 = 0;
        int r2 = this.pvs.length - 1;
    L10:
        if ((r2 - r1) <= 1) goto L15;
        int r4 = (r1 + r2) / 2;
        if (r7 < this.pvs[r4]) goto L13;
        r1 = r4;
        goto L10
    L13:
        r2 = r4;
        goto L10
    L15:
        float[] r3 = this.pvs;
        float r5 = r3[r2];
        float r6 = r3[r1];
        float r8 = r5 - r6;
        if (r8 == 0.0f) goto L18;
        float[] r0 = this.icD;
        float r9 = r0[r1];
        return r9 + (((r7 - r6) / r8) * (r0[r2] - r9));
    L18:
        return this.icD[r1];
    }
}
