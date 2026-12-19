package androidx.transition;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
class f implements TypeEvaluator<float[]> {
    private float[] a;

    f(float[] r1) {
        this.a = r1;
    }

    public float[] a(float r5, float[] r6, float[] r7) {
        float[] r0 = this.a;
        if (r0 != null) goto L5;
        r0 = new float[r6.length];
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r0.length) goto L9;
        float r2 = r6[r1];
        r0[r1] = r2 + ((r7[r1] - r2) * r5);
        r1 = r1 + 1;
        goto L7
    L9:
        return r0;
    }

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ float[] evaluate(float r1, float[] r2, float[] r3) {
        return a(r1, r2, r3);
    }
}
