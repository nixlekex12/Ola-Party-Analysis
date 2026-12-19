package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class m {
    public static boolean a(@NonNull TypedArray r0, @NonNull XmlPullParser r1, @NonNull String r2, @StyleableRes int r3, boolean r4) {
        if (j(r1, r2) == true) goto L6;
        return r4;
    L6:
        return r0.getBoolean(r3, r4);
    }

    @ColorInt
    public static int b(@NonNull TypedArray r0, @NonNull XmlPullParser r1, @NonNull String r2, @StyleableRes int r3, @ColorInt int r4) {
        if (j(r1, r2) == true) goto L6;
        return r4;
    L6:
        return r0.getColor(r3, r4);
    }

    @Nullable
    public static ColorStateList c(@NonNull TypedArray r1, @NonNull XmlPullParser r2, @Nullable Resources.Theme r3, @NonNull String r4, @StyleableRes int r5) {
        if (j(r2, r4) == false) goto L16;
        TypedValue r6 = new TypedValue();
        r1.getValue(r5, r6);
        int r7 = r6.type;
        if (r7 == 2) goto L15;
        if (r7 < 28) goto L13;
        if (r7 > 31) goto L13;
        return d(r6);
    L13:
        return c.d(r1.getResources(), r1.getResourceId(r5, 0), r3);
    L15:
        throw new UnsupportedOperationException("Failed to resolve attribute at index " + r5 + ": " + r6);
    L16:
        return null;
    }

    @NonNull
    private static ColorStateList d(@NonNull TypedValue r0) {
        return ColorStateList.valueOf(r0.data);
    }

    public static d e(@NonNull TypedArray r1, @NonNull XmlPullParser r2, @Nullable Resources.Theme r3, @NonNull String r4, @StyleableRes int r5, @ColorInt int r6) {
        if (j(r2, r4) == false) goto L14;
        TypedValue r7 = new TypedValue();
        r1.getValue(r5, r7);
        int r8 = r7.type;
        if (r8 >= 28) goto L7;
    L10:
        d r9 = d.g(r1.getResources(), r1.getResourceId(r5, 0), r3);
        if (r9 == null) goto L14;
        return r9;
    L7:
        if (r8 > 31) goto L10;
        return d.b(r7.data);
    L14:
        return d.b(r6);
    }

    public static float f(@NonNull TypedArray r0, @NonNull XmlPullParser r1, @NonNull String r2, @StyleableRes int r3, float r4) {
        if (j(r1, r2) == true) goto L6;
        return r4;
    L6:
        return r0.getFloat(r3, r4);
    }

    public static int g(@NonNull TypedArray r0, @NonNull XmlPullParser r1, @NonNull String r2, @StyleableRes int r3, int r4) {
        if (j(r1, r2) == true) goto L6;
        return r4;
    L6:
        return r0.getInt(r3, r4);
    }

    @AnyRes
    public static int h(@NonNull TypedArray r0, @NonNull XmlPullParser r1, @NonNull String r2, @StyleableRes int r3, @AnyRes int r4) {
        if (j(r1, r2) == true) goto L6;
        return r4;
    L6:
        return r0.getResourceId(r3, r4);
    }

    @Nullable
    public static String i(@NonNull TypedArray r0, @NonNull XmlPullParser r1, @NonNull String r2, @StyleableRes int r3) {
        if (j(r1, r2) == true) goto L7;
        return null;
    L7:
        return r0.getString(r3);
    }

    public static boolean j(@NonNull XmlPullParser r1, @NonNull String r2) {
        if (r1.getAttributeValue("http://schemas.android.com/apk/res/android", r2) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @NonNull
    public static TypedArray k(@NonNull Resources r0, @Nullable Resources.Theme r1, @NonNull AttributeSet r2, @NonNull int[] r3) {
        if (r1 != null) goto L6;
        return r0.obtainAttributes(r2, r3);
    L6:
        return r1.obtainStyledAttributes(r2, r3, 0, 0);
    }

    @Nullable
    public static TypedValue l(@NonNull TypedArray r0, @NonNull XmlPullParser r1, @NonNull String r2, int r3) {
        if (j(r1, r2) == true) goto L7;
        return null;
    L7:
        return r0.peekValue(r3);
    }
}
