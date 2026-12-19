package androidx.transition;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public class ArcMotion extends PathMotion {
    private static final float g = 0.0f;
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private float f;

    static {
        g = (float) Math.tan(Math.toRadians(35.0d));
    }

    public ArcMotion() {
        this.c = 70.0f;
        this.f = g;
    }

    @SuppressLint({"RestrictedApi"})
    public ArcMotion(Context r5, AttributeSet r6) {
        super(r5, r6);
        this.c = 70.0f;
        this.f = g;
        TypedArray r7 = r5.obtainStyledAttributes(r6, v.j);
        XmlPullParser r8 = (XmlPullParser) r6;
        c(androidx.core.content.res.m.f(r7, r8, "minimumVerticalAngle", 1, 0.0f));
        b(androidx.core.content.res.m.f(r7, r8, "minimumHorizontalAngle", 0, 0.0f));
        a(androidx.core.content.res.m.f(r7, r8, "maximumAngle", 2, 70.0f));
        r7.recycle();
    }

    private static float d(float r2) {
        if (r2 < 0.0f) goto L9;
        if (r2 > 90.0f) goto L9;
        return (float) Math.tan(Math.toRadians(r2 / 2.0f));
    L9:
        throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
    }

    public void a(float r1) {
        this.c = r1;
        this.f = d(r1);
    }

    public void b(float r1) {
        this.a = r1;
        this.d = d(r1);
    }

    public void c(float r1) {
        this.b = r1;
        this.e = d(r1);
    }

    @Override // androidx.transition.PathMotion
    public Path getPath(float r12, float r13, float r14, float r15) {
        Path r7 = new Path();
        r7.moveTo(r12, r13);
        float r0 = r14 - r12;
        float r1 = r15 - r13;
        float r2 = (r0 * r0) + (r1 * r1);
        float r3 = (r12 + r14) / 2.0f;
        float r5 = (r13 + r15) / 2.0f;
        float r6 = 0.25f * r2;
        if (r13 <= r15) goto L5;
        boolean r8 = true;
    L7:
        if (Math.abs(r0) >= Math.abs(r1)) goto L13;
        float r4 = Math.abs(r2 / (r1 * 2.0f));
        if (r8 == false) goto L11;
        float r9 = r4 + r15;
        float r10 = r14;
    L12:
        float r11 = this.e;
    L18:
        float r16 = (r6 * r11) * r11;
        float r17 = r3 - r10;
        float r18 = r5 - r9;
        float r19 = (r17 * r17) + (r18 * r18);
        float r20 = this.f;
        float r21 = (r6 * r20) * r20;
        if (r19 < r16) goto L26;
        if (r19 <= r21) goto L24;
        r16 = r21;
        goto L26
    L24:
        r16 = 0.0f;
    L26:
        if (r16 == 0.0f) goto L28;
        float r22 = (float) Math.sqrt(r16 / r19);
        r10 = ((r10 - r3) * r22) + r3;
        r9 = r5 + (r22 * (r9 - r5));
    L28:
        r7.cubicTo((r12 + r10) / 2.0f, (r13 + r9) / 2.0f, (r10 + r14) / 2.0f, (r9 + r15) / 2.0f, r14, r15);
        return r7;
    L11:
        r9 = r4 + r13;
        r10 = r12;
        goto L12
    L13:
        float r23 = r2 / (r0 * 2.0f);
        if (r8 == false) goto L16;
        r9 = r13;
        r10 = r23 + r12;
    L17:
        r11 = this.d;
        goto L18
    L16:
        r10 = r14 - r23;
        r9 = r15;
        goto L17
    L5:
        r8 = false;
        goto L7
    }
}
