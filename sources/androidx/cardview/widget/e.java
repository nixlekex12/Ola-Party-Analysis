package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class e extends Drawable {
    private static final double a = 0.0d;

    static {
        a = Math.cos(Math.toRadians(45.0d));
    }

    static float a(float r6, float r7, boolean r8) {
        if (r8 == true) goto L4;
        return r6;
    L4:
        return (float) (((double) r6) + ((1.0d - a) * ((double) r7)));
    }

    static float b(float r6, float r7, boolean r8) {
        float r9 = r6 * 1.5f;
        if (r8 == true) goto L5;
        return r9;
    L5:
        return (float) (((double) r9) + ((1.0d - a) * ((double) r7)));
    }
}
