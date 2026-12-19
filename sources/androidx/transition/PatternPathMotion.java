package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class PatternPathMotion extends PathMotion {
    private Path a;
    private final Path b;
    private final Matrix c;

    public PatternPathMotion() {
        Path r0 = new Path();
        this.b = r0;
        this.c = new Matrix();
        r0.lineTo(1.0f, 0.0f);
        this.a = r0;
    }

    @SuppressLint({"RestrictedApi"})
    public PatternPathMotion(Context r3, AttributeSet r4) {
        this.b = new Path();
        this.c = new Matrix();
        TypedArray r5 = r3.obtainStyledAttributes(r4, v.k);
        String r6 = androidx.core.content.res.m.i(r5, (XmlPullParser) r4, "patternPathData", 0);     // Catch: Throwable -> L10
        if (r6 == null) goto L9;
        b(androidx.core.graphics.h.e(r6));     // Catch: Throwable -> L10
        r5.recycle();
        return;
    L9:
        throw new RuntimeException("pathData must be supplied for patternPathMotion");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    private static float a(float r0, float r1) {
        return (float) Math.sqrt((r0 * r0) + (r1 * r1));
    }

    public void b(Path r9) {
        PathMeasure r0 = new PathMeasure(r9, false);
        float[] r3 = new float[2];
        r0.getPosTan(r0.getLength(), r3, null);
        float r2 = r3[0];
        float r6 = r3[1];
        r0.getPosTan(0.0f, r3, null);
        float r1 = r3[0];
        float r4 = r3[1];
        if (r1 == r2) goto L5;
    L9:
        this.c.setTranslate(-r1, -r4);
        float r5 = r2 - r1;
        float r7 = r6 - r4;
        float r8 = 1.0f / a(r5, r7);
        this.c.postScale(r8, r8);
        this.c.postRotate((float) Math.toDegrees(-Math.atan2(r7, r5)));
        r9.transform(this.c, this.b);
        this.a = r9;
        return;
    L5:
        if (r4 != r6) goto L9;
        throw new IllegalArgumentException("pattern must not end at the starting point");
    }

    @Override // androidx.transition.PathMotion
    public Path getPath(float r4, float r5, float r6, float r7) {
        float r8 = r6 - r4;
        float r9 = r7 - r5;
        float r0 = a(r8, r9);
        double r10 = Math.atan2(r9, r8);
        this.c.setScale(r0, r0);
        this.c.postRotate((float) Math.toDegrees(r10));
        this.c.postTranslate(r4, r5);
        Path r11 = new Path();
        this.b.transform(this.c, r11);
        return r11;
    }
}
