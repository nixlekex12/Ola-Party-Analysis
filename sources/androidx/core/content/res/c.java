package androidx.core.content.res;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.XmlRes;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class c {
    private static final ThreadLocal<TypedValue> a = null;

    static {
        a = new ThreadLocal();
    }

    @NonNull
    public static ColorStateList a(@NonNull Resources r4, @NonNull XmlPullParser r5, @Nullable Resources.Theme r6) throws XmlPullParserException, IOException {
        AttributeSet r0 = Xml.asAttributeSet(r5);
    L3:
        int r1 = r5.next();
        if (r1 == 2) goto L8;
        if (r1 != 1) goto L3;
    L8:
        if (r1 != 2) goto L12;
        return b(r4, r5, r0, r6);
    L12:
        throw new XmlPullParserException("No start tag found");
    }

    @NonNull
    public static ColorStateList b(@NonNull Resources r2, @NonNull XmlPullParser r3, @NonNull AttributeSet r4, @Nullable Resources.Theme r5) throws XmlPullParserException, IOException {
        String r0 = r3.getName();
        if (r0.equals("selector") == false) goto L7;
        return e(r2, r3, r4, r5);
    L7:
        throw new XmlPullParserException(r3.getPositionDescription() + ": invalid color state list tag " + r0);
    }

    @NonNull
    private static TypedValue c() {
        ThreadLocal<TypedValue> r0 = a;
        TypedValue r1 = r0.get();
        if (r1 != null) goto L6;
        TypedValue r2 = new TypedValue();
        r0.set(r2);
        return r2;
    L6:
        return r1;
    }

    @Nullable
    public static ColorStateList d(@NonNull Resources r0, @XmlRes int r1, @Nullable Resources.Theme r2) {
        return a(r0, r0.getXml(r1), r2);
    L4:
        e = move-exception;
        Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
        return null;
    }

    private static ColorStateList e(@NonNull Resources r17, @NonNull XmlPullParser r18, @NonNull AttributeSet r19, @Nullable Resources.Theme r20) throws XmlPullParserException, IOException {
        int r4 = 1;
        int r3 = r18.getDepth() + 1;
        int[][] r6 = new int[20][];
        int[] r5 = new int[20];
        int r7 = 0;
        int r8 = 0;
    L3:
        int r9 = r18.next();
        if (r9 == r4) goto L51;
        int r10 = r18.getDepth();
        if (r10 >= r3) goto L9;
        if (r9 == 3) goto L51;
    L9:
        if (r9 != 2) goto L50;
        if (r10 > r3) goto L50;
        if (r18.getName().equals("item") == false) goto L50;
        TypedArray r11 = h(r17, r20, r19, new int[]{R.attr.color, R.attr.alpha, R.attr.lStar, com.live.party.R.attr.alpha, com.live.party.R.attr.lStar});
        int r13 = r11.getResourceId(r7, -1);
        if (r13 != (-1)) goto L17;
    L20:
        int r12 = r11.getColor(r7, -65281);
    L21:
        float r14 = 1.0f;
        if (r11.hasValue(r4) == false) goto L25;
        r14 = r11.getFloat(r4, 1.0f);
    L28:
        if (Build.VERSION.SDK_INT >= 31) goto L30;
    L32:
        float r15 = r11.getFloat(4, -1.0f);
    L33:
        r11.recycle();
        int r16 = r19.getAttributeCount();
        int[] r110 = new int[r16];
        int r111 = 0;
        int r112 = 0;
    L34:
        if (r111 >= r16) goto L49;
        int r21 = r19.getAttributeNameResource(r111);
        if (r21 == 16843173) goto L48;
        if (r21 == 16843551) goto L48;
        if (r21 == com.live.party.R.attr.alpha) goto L48;
        if (r21 == com.live.party.R.attr.lStar) goto L48;
        int r22 = r112 + 1;
        if (r19.getAttributeBooleanValue(r111, false) == true) goto L47;
        r21 = -r21;
    L47:
        r110[r112] = r21;
        r112 = r22;
    L48:
        r111 = r111 + 1;
        goto L34
    L49:
        int[] r0 = StateSet.trimStateSet(r110, r112);
        r5 = f.a(r5, r8, g(r12, r14, r15));
        r6 = (int[][]) f.b(r6, r8, r0);
        r8 = r8 + 1;
        goto L50
    L30:
        if (r11.hasValue(2) == false) goto L32;
        r15 = r11.getFloat(2, -1.0f);
        goto L33
    L25:
        if (r11.hasValue(3) == false) goto L28;
        r14 = r11.getFloat(3, 1.0f);
        goto L28
    L17:
        if (f(r17, r13) == true) goto L20;
        r12 = a(r17, r17.getXml(r13), r20).getDefaultColor();     // Catch: Exception -> L53
    L50:
        r4 = 1;
        r7 = 0;
    L51:
        int[] r1 = new int[r8];
        int[][] r2 = new int[r8][];
        System.arraycopy(r5, 0, r1, 0, r8);
        System.arraycopy(r6, 0, r2, 0, r8);
        return new ColorStateList(r2, r1);
    }

    private static boolean f(@NonNull Resources r2, @ColorRes int r3) {
        TypedValue r0 = c();
        r2.getValue(r3, r0, true);
        int r4 = r0.type;
        if (r4 >= 28) goto L5;
    L7:
        return false;
    L5:
        if (r4 > 31) goto L7;
        return true;
    }

    @ColorInt
    private static int g(@ColorInt int r3, @FloatRange float r4, @FloatRange float r5) {
        if (r5 >= 0.0f) goto L5;
    L7:
        boolean r1 = false;
    L9:
        if (r4 != 1.0f) goto L12;
        if (r1 == true) goto L12;
        return r3;
    L12:
        int r6 = androidx.core.math.a.b((int) ((Color.alpha(r3) * r4) + 0.5f), 0, 255);
        if (r1 == false) goto L16;
        a r7 = a.c(r3);
        r3 = a.m(r7.j(), r7.i(), r5);
    L16:
        return (r3 & 16777215) | (r6 << 24);
    L5:
        if (r5 > 100.0f) goto L7;
        r1 = true;
        goto L9
    }

    private static TypedArray h(Resources r0, Resources.Theme r1, AttributeSet r2, int[] r3) {
        if (r1 != null) goto L5;
        return r0.obtainAttributes(r2, r3);
    L5:
        return r1.obtainStyledAttributes(r2, r3, 0, 0);
    }
}
