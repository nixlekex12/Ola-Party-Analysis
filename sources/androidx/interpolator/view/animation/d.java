package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
abstract class d implements Interpolator {
    private final float[] a;
    private final float b;

    protected d(float[] r2) {
        this.a = r2;
        this.b = 1.0f / (r2.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float r4) {
        if (r4 < 1.0f) goto L6;
        return 1.0f;
    L6:
        if (r4 > 0.0f) goto L8;
        return 0.0f;
    L8:
        float[] r0 = this.a;
        int r1 = Math.min((int) ((r0.length - 1) * r4), r0.length - 2);
        float r2 = this.b;
        float r5 = (r4 - (r1 * r2)) / r2;
        float[] r3 = this.a;
        float r6 = r3[r1];
        return r6 + (r5 * (r3[r1 + 1] - r6));
    }
}
