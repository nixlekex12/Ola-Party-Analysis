package androidx.core.graphics;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final ThreadLocal<double[]> a = null;

    static {
        a = new ThreadLocal();
    }

    @ColorInt
    public static int a(@FloatRange double r17, @FloatRange double r19, @FloatRange double r21) {
        double r0 = (((3.2406d * r17) + ((-1.5372d) * r19)) + ((-0.4986d) * r21)) / 100.0d;
        double r4 = ((((-0.9689d) * r17) + (1.8758d * r19)) + (0.0415d * r21)) / 100.0d;
        double r6 = (((0.0557d * r17) + ((-0.204d) * r19)) + (1.057d * r21)) / 100.0d;
        if (r0 <= 0.0031308d) goto L5;
        double r1 = (Math.pow(r0, 0.4166666666666667d) * 1.055d) - 0.055d;
    L7:
        if (r4 <= 0.0031308d) goto L9;
        double r5 = (Math.pow(r4, 0.4166666666666667d) * 1.055d) - 0.055d;
    L11:
        if (r6 <= 0.0031308d) goto L13;
        double r7 = (Math.pow(r6, 0.4166666666666667d) * 1.055d) - 0.055d;
    L15:
        return Color.rgb(e((int) Math.round(r1 * 255.0d), 0, 255), e((int) Math.round(r5 * 255.0d), 0, 255), e((int) Math.round(r7 * 255.0d), 0, 255));
    L13:
        r7 = r6 * 12.92d;
        goto L15
    L9:
        r5 = r4 * 12.92d;
        goto L11
    L5:
        r1 = r0 * 12.92d;
        goto L7
    }

    private static int b(int r0, int r1) {
        return 255 - (((255 - r1) * (255 - r0)) / 255);
    }

    public static int c(@ColorInt int r6, @ColorInt int r7) {
        int r0 = Color.alpha(r7);
        int r1 = Color.alpha(r6);
        int r2 = b(r1, r0);
        return Color.argb(r2, d(Color.red(r6), r1, Color.red(r7), r0, r2), d(Color.green(r6), r1, Color.green(r7), r0, r2), d(Color.blue(r6), r1, Color.blue(r7), r0, r2));
    }

    private static int d(int r0, int r1, int r2, int r3, int r4) {
        if (r4 != 0) goto L6;
        return 0;
    L6:
        return (((r0 * 255) * r1) + ((r2 * r3) * (255 - r1))) / (r4 * 255);
    }

    private static int e(int r0, int r1, int r2) {
        if (r0 >= r1) goto L5;
        return r1;
    L5:
        return Math.min(r0, r2);
    }

    @ColorInt
    public static int f(@ColorInt int r1, @IntRange int r2) {
        if (r2 < 0) goto L8;
        if (r2 > 255) goto L8;
        return (r1 & 16777215) | (r2 << 24);
    L8:
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }
}
