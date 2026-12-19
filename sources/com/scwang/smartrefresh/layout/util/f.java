package com.scwang.smartrefresh.layout.util;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes4.dex */
public class f implements Interpolator {
    private static final float a = 0.0f;
    private static final float b = 0.0f;

    static {
        float r1 = 1.0f / a(1.0f);
        a = r1;
        b = 1.0f - (r1 * a(1.0f));
    }

    public f() {
    }

    private static float a(float r4) {
        float r5 = r4 * 8.0f;
        if (r5 >= 1.0f) goto L6;
        return r5 - (1.0f - ((float) Math.exp(-r5)));
    L6:
        return ((1.0f - ((float) Math.exp(1.0f - r5))) * 0.63212055f) + 0.36787945f;
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float r2) {
        float r0 = a * a(r2);
        if (r0 > 0.0f) goto L5;
        return r0;
    L5:
        return r0 + b;
    }
}
