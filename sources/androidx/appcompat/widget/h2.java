package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class h2 {
    private final Context a;
    private final TypedArray b;
    private TypedValue c;

    private h2(Context r1, TypedArray r2) {
        this.a = r1;
        this.b = r2;
    }

    public static h2 t(Context r1, int r2, int[] r3) {
        return new h2(r1, r1.obtainStyledAttributes(r2, r3));
    }

    public static h2 u(Context r1, AttributeSet r2, int[] r3) {
        return new h2(r1, r1.obtainStyledAttributes(r2, r3));
    }

    public static h2 v(Context r1, AttributeSet r2, int[] r3, int r4, int r5) {
        return new h2(r1, r1.obtainStyledAttributes(r2, r3, r4, r5));
    }

    public boolean a(int r2, boolean r3) {
        return this.b.getBoolean(r2, r3);
    }

    public int b(int r2, int r3) {
        return this.b.getColor(r2, r3);
    }

    public ColorStateList c(int r3) {
        if (this.b.hasValue(r3) == false) goto L10;
        int r0 = this.b.getResourceId(r3, 0);
        if (r0 == 0) goto L10;
        ColorStateList r1 = androidx.appcompat.content.res.a.a(this.a, r0);
        if (r1 == null) goto L10;
        return r1;
    L10:
        return this.b.getColorStateList(r3);
    }

    public float d(int r2, float r3) {
        return this.b.getDimension(r2, r3);
    }

    public int e(int r2, int r3) {
        return this.b.getDimensionPixelOffset(r2, r3);
    }

    public int f(int r2, int r3) {
        return this.b.getDimensionPixelSize(r2, r3);
    }

    public Drawable g(int r3) {
        if (this.b.hasValue(r3) == false) goto L9;
        int r0 = this.b.getResourceId(r3, 0);
        if (r0 == 0) goto L9;
        return androidx.appcompat.content.res.a.b(this.a, r0);
    L9:
        return this.b.getDrawable(r3);
    }

    public Drawable h(int r4) {
        if (this.b.hasValue(r4) == false) goto L8;
        int r5 = this.b.getResourceId(r4, 0);
        if (r5 != 0) goto L7;
        return null;
    L7:
        return g.b().d(this.a, r5, true);
    L8:
        return null;
    }

    public float i(int r2, float r3) {
        return this.b.getFloat(r2, r3);
    }

    @Nullable
    public Typeface j(@StyleableRes int r3, int r4, @Nullable androidx.core.content.res.g.e r5) {
        int r6 = this.b.getResourceId(r3, 0);
        if (r6 != 0) goto L7;
        return null;
    L7:
        if (this.c != null) goto L10;
        this.c = new TypedValue();
    L10:
        return androidx.core.content.res.g.h(this.a, r6, this.c, r4, r5);
    }

    public int k(int r2, int r3) {
        return this.b.getInt(r2, r3);
    }

    public int l(int r2, int r3) {
        return this.b.getInteger(r2, r3);
    }

    public int m(int r2, int r3) {
        return this.b.getLayoutDimension(r2, r3);
    }

    public int n(int r2, int r3) {
        return this.b.getResourceId(r2, r3);
    }

    public String o(int r2) {
        return this.b.getString(r2);
    }

    public CharSequence p(int r2) {
        return this.b.getText(r2);
    }

    public CharSequence[] q(int r2) {
        return this.b.getTextArray(r2);
    }

    public TypedArray r() {
        return this.b;
    }

    public boolean s(int r2) {
        return this.b.hasValue(r2);
    }

    public void w() {
        this.b.recycle();
    }
}
