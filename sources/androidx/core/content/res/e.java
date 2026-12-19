package androidx.core.content.res;

import android.R;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
final class e {

    static final class a {
        final int[] a;
        final float[] b;

        a(@ColorInt int r4, @ColorInt int r5) {
            this.a = new int[]{r4, r5};
            this.b = new float[]{0.0f, 1.0f};
        }

        a(@ColorInt int r4, @ColorInt int r5, @ColorInt int r6) {
            this.a = new int[]{r4, r5, r6};
            this.b = new float[]{0.0f, 0.5f, 1.0f};
        }

        a(@NonNull List<Integer> r5, @NonNull List<Float> r6) {
            int r0 = r5.size();
            this.a = new int[r0];
            this.b = new float[r0];
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            this.a[r1] = r5.get(r1).intValue();
            this.b[r1] = r6.get(r1).floatValue();
            r1 = r1 + 1;
            goto L3
        }
    }

    private static a a(@Nullable a r0, @ColorInt int r1, @ColorInt int r2, boolean r3, @ColorInt int r4) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        if (r3 == false) goto L9;
        return new a(r1, r4, r2);
    L9:
        return new a(r1, r2);
    }

    static Shader b(@NonNull Resources r20, @NonNull XmlPullParser r21, @NonNull AttributeSet r22, @Nullable Resources.Theme r23) throws IOException, XmlPullParserException {
        String r1 = r21.getName();
        if (r1.equals("gradient") == false) goto L19;
        TypedArray r2 = m.k(r20, r23, r22, new int[]{R.attr.startColor, R.attr.endColor, R.attr.type, R.attr.centerX, R.attr.centerY, R.attr.gradientRadius, R.attr.tileMode, R.attr.centerColor, R.attr.startX, R.attr.startY, R.attr.endX, R.attr.endY});
        float r9 = m.f(r2, r21, "startX", 8, 0.0f);
        float r10 = m.f(r2, r21, "startY", 9, 0.0f);
        float r11 = m.f(r2, r21, "endX", 10, 0.0f);
        float r12 = m.f(r2, r21, "endY", 11, 0.0f);
        float r14 = m.f(r2, r21, "centerX", 3, 0.0f);
        float r15 = m.f(r2, r21, "centerY", 4, 0.0f);
        int r5 = m.g(r2, r21, "type", 2, 0);
        int r13 = m.b(r2, r21, "startColor", 0, 0);
        boolean r7 = m.j(r21, "centerColor");
        int r3 = m.b(r2, r21, "centerColor", 7, 0);
        int r6 = m.b(r2, r21, "endColor", 1, 0);
        int r4 = m.g(r2, r21, "tileMode", 6, 0);
        float r8 = m.f(r2, r21, "gradientRadius", 5, 0.0f);
        r2.recycle();
        a r0 = a(c(r20, r21, r22, r23), r13, r6, r7, r3);
        if (r5 == 1) goto L13;
        if (r5 == 2) goto L11;
        return new LinearGradient(r9, r10, r11, r12, r0.a, r0.b, d(r4));
    L11:
        return new SweepGradient(r14, r15, r0.a, r0.b);
    L13:
        if (r8 <= 0.0f) goto L17;
        return new RadialGradient(r14, r15, r8, r0.a, r0.b, d(r4));
    L17:
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    L19:
        throw new XmlPullParserException(r21.getPositionDescription() + ": invalid gradient color tag " + r1);
    }

    private static a c(@NonNull Resources r8, @NonNull XmlPullParser r9, @NonNull AttributeSet r10, @Nullable Resources.Theme r11) throws XmlPullParserException, IOException {
        int r0 = r9.getDepth() + 1;
        ArrayList r2 = new ArrayList(20);
        ArrayList r4 = new ArrayList(20);
    L3:
        int r3 = r9.next();
        if (r3 == 1) goto L23;
        int r5 = r9.getDepth();
        if (r5 >= r0) goto L10;
        if (r3 == 3) goto L23;
    L10:
        if (r3 != 2) goto L3;
        if (r5 > r0) goto L3;
        if (r9.getName().equals("item") == false) goto L3;
        TypedArray r6 = m.k(r8, r11, r10, new int[]{R.attr.color, R.attr.offset});
        boolean r7 = r6.hasValue(0);
        boolean r12 = r6.hasValue(1);
        if (r7 == false) goto L21;
        if (r12 == false) goto L21;
        int r13 = r6.getColor(0, 0);
        float r14 = r6.getFloat(1, 0.0f);
        r6.recycle();
        r4.add(Integer.valueOf(r13));
        r2.add(Float.valueOf(r14));
    L21:
        throw new XmlPullParserException(r9.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    L23:
        if (r4.size() > 0) goto L25;
        return null;
    L25:
        return new a(r4, r2);
    }

    private static Shader.TileMode d(int r1) {
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L9;
        return Shader.TileMode.CLAMP;
    L9:
        return Shader.TileMode.MIRROR;
    L11:
        return Shader.TileMode.REPEAT;
    }
}
