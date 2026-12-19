package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class f1 {
    private static final RectF l = null;

    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Method> m;

    @SuppressLint({"BanConcurrentHashMap"})
    private static ConcurrentHashMap<String, Field> n;
    private int a;
    private boolean b;
    private float c;
    private float d;
    private float e;
    private int[] f;
    private boolean g;
    private TextPaint h;

    @NonNull
    private final TextView i;
    private final Context j;
    private final c k;

    @RequiresApi
    private static class a extends c {
        a() {
        }

        @Override // androidx.appcompat.widget.f1.c
        void a(StaticLayout.Builder r3, TextView r4) {
            e1.a(r3, (TextDirectionHeuristic) f1.o(r4, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    @RequiresApi
    private static class b extends a {
        b() {
        }

        @Override // androidx.appcompat.widget.f1.a, androidx.appcompat.widget.f1.c
        void a(StaticLayout.Builder r1, TextView r2) {
            e1.a(r1, h1.a(r2));
        }

        @Override // androidx.appcompat.widget.f1.c
        boolean b(TextView r1) {
            return g1.a(r1);
        }
    }

    private static class c {
        c() {
        }

        void a(StaticLayout.Builder r1, TextView r2) {
        }

        boolean b(TextView r3) {
            return ((Boolean) f1.o(r3, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    static {
        l = new RectF();
        m = new ConcurrentHashMap();
        n = new ConcurrentHashMap();
    }

    f1(@NonNull TextView r2) {
        this.c = -1.0f;
        this.d = -1.0f;
        this.e = -1.0f;
        this.f = new int[0];
        this.i = r2;
        this.j = r2.getContext();
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 29) goto L7;
        c r4 = new b();
    L5:
        this.k = r4;
        return;
    L7:
        if (r3 < 23) goto L9;
        r4 = new a();
        goto L5
    L9:
        r4 = new c();
        goto L5
    }

    private boolean A() {
        return !(this.i instanceof AppCompatEditText);
    }

    private void B(float r4, float r5, float r6) throws IllegalArgumentException {
        if (r4 <= 0.0f) goto L15;
        if (r5 <= r4) goto L13;
        if (r6 <= 0.0f) goto L11;
        this.a = 1;
        this.d = r4;
        this.e = r5;
        this.c = r6;
        this.g = false;
        return;
    L11:
        throw new IllegalArgumentException("The auto-size step granularity (" + r6 + "px) is less or equal to (0px)");
    L13:
        throw new IllegalArgumentException("Maximum auto-size text size (" + r5 + "px) is less or equal to minimum auto-size text size (" + r4 + "px)");
    L15:
        throw new IllegalArgumentException("Minimum auto-size text size (" + r4 + "px) is less or equal to (0px)");
    }

    private int[] b(int[] r7) {
        int r0 = r7.length;
        if (r0 != 0) goto L5;
        return r7;
    L5:
        Arrays.sort(r7);
        ArrayList r1 = new ArrayList();
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L14;
        int r4 = r7[r3];
        if (r4 <= 0) goto L12;
        if (Collections.binarySearch(r1, Integer.valueOf(r4)) >= 0) goto L12;
        r1.add(Integer.valueOf(r4));
    L12:
        r3 = r3 + 1;
        goto L6
    L14:
        if (r0 != r1.size()) goto L16;
        return r7;
    L16:
        int r8 = r1.size();
        int[] r5 = new int[r8];
    L17:
        if (r2 >= r8) goto L19;
        r5[r2] = ((Integer) r1.get(r2)).intValue();
        r2 = r2 + 1;
        goto L17
    L19:
        return r5;
    }

    private void c() {
        this.a = 0;
        this.d = -1.0f;
        this.e = -1.0f;
        this.c = -1.0f;
        this.f = new int[0];
        this.b = false;
    }

    @RequiresApi
    private StaticLayout e(CharSequence r4, Layout.Alignment r5, int r6, int r7) {
        StaticLayout.Builder r8 = u0.a(r4, 0, r4.length(), this.h, r6);
        StaticLayout.Builder r9 = b1.a(z0.a(x0.a(w0.a(v0.a(r8, r5), this.i.getLineSpacingExtra(), this.i.getLineSpacingMultiplier()), this.i.getIncludeFontPadding()), y0.a(this.i)), a1.a(this.i));
        if (r7 != (-1)) goto L5;
        r7 = Integer.MAX_VALUE;
    L5:
        c1.a(r9, r7);
        this.k.a(r8, this.i);     // Catch: ClassCastException -> L8
    L10:
        return d1.a(r8);
    L8:
        Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        goto L10
    }

    @RequiresApi
    private StaticLayout f(CharSequence r10, Layout.Alignment r11, int r12) {
        float r6 = this.i.getLineSpacingMultiplier();
        float r7 = this.i.getLineSpacingExtra();
        boolean r8 = this.i.getIncludeFontPadding();
        return new StaticLayout(r10, this.h, r12, r11, r6, r7, r8);
    }

    private int g(RectF r6) {
        int r0 = this.f.length;
        if (r0 == 0) goto L13;
        int r1 = r0 - 1;
        int r2 = 1;
        int r3 = 0;
    L5:
        if (r2 > r1) goto L11;
        int r4 = (r2 + r1) / 2;
        if (z(this.f[r4], r6) == true) goto L8;
        r3 = r4 - 1;
        r1 = r3;
        goto L5
    L8:
        int r5 = r4 + 1;
        r3 = r2;
        r2 = r5;
        goto L5
    L11:
        return this.f[r3];
    L13:
        throw new IllegalStateException("No available text sizes to choose from.");
    }

    @Nullable
    private static Method m(@NonNull String r3) {
        Method r0 = m.get(r3);     // Catch: Exception -> L8
        if (r0 != null) goto L7;
        r0 = TextView.class.getDeclaredMethod(r3, new Class[0]);     // Catch: Exception -> L8
        if (r0 == null) goto L7;
        r0.setAccessible(true);     // Catch: Exception -> L8
        m.put(r3, r0);     // Catch: Exception -> L8
    L7:
        return r0;
    L8:
        e = move-exception;
        Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + r3 + "() method", e);
        return null;
    }

    static <T> T o(@NonNull Object r3, @NonNull String r4, @NonNull T r5) {
    L13:
        return (T) m(r4).invoke(r3, new Object[0]);
    L6:
        e = move-exception;
        Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + r4 + "() method", e);     // Catch: Throwable -> L4
        return r5;
    L4:
        th = move-exception;
        throw th;
    }

    private void u(float r4) {
        if (r4 == this.i.getPaint().getTextSize()) goto L20;
        this.i.getPaint().setTextSize(r4);
        boolean r5 = this.i.isInLayout();
        if (this.i.getLayout() == null) goto L21;
        this.b = false;
        Method r1 = m("nullLayouts");     // Catch: Exception -> L11
        if (r1 == null) goto L13;
        r1.invoke(this.i, new Object[0]);     // Catch: Exception -> L11
    L13:
        if (r5 == true) goto L15;
        this.i.requestLayout();
    L16:
        this.i.invalidate();
        return;
    L15:
        this.i.forceLayout();
    L11:
        e = move-exception;
        Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e);
        goto L13
    L21:
        return;
    }

    private boolean w() {
        int r1 = 0;
        if (A() == true) goto L5;
    L15:
        this.b = false;
    L17:
        return this.b;
    L5:
        if (this.a != 1) goto L15;
        if (this.g == true) goto L9;
    L10:
        int r0 = ((int) Math.floor((this.e - this.d) / this.c)) + 1;
        int[] r3 = new int[r0];
    L11:
        if (r1 >= r0) goto L13;
        r3[r1] = Math.round(this.d + (r1 * this.c));
        r1 = r1 + 1;
        goto L11
    L13:
        this.f = b(r3);
    L14:
        this.b = true;
        goto L17
    L9:
        if (this.f.length != 0) goto L14;
        goto L10
    }

    private void x(TypedArray r5) {
        int r0 = r5.length();
        int[] r1 = new int[r0];
        if (r0 <= 0) goto L10;
        int r2 = 0;
    L5:
        if (r2 >= r0) goto L7;
        r1[r2] = r5.getDimensionPixelSize(r2, -1);
        r2 = r2 + 1;
        goto L5
    L7:
        this.f = b(r1);
        y();
        return;
    }

    private boolean y() {
        int[] r0 = this.f;
        int r1 = r0.length;
        if (r1 <= 0) goto L5;
        boolean r4 = true;
    L6:
        this.g = r4;
        if (r4 == false) goto L9;
        this.a = 1;
        this.d = r0[0];
        this.e = r0[r1 - 1];
        this.c = -1.0f;
    L9:
        return r4;
    L5:
        r4 = false;
        goto L6
    }

    private boolean z(int r6, RectF r7) {
        CharSequence r0 = this.i.getText();
        TransformationMethod r1 = this.i.getTransformationMethod();
        if (r1 == null) goto L7;
        CharSequence r2 = r1.getTransformation(r0, this.i);
        if (r2 == null) goto L7;
        r0 = r2;
    L7:
        int r3 = this.i.getMaxLines();
        n(r6);
        StaticLayout r8 = d(r0, (Layout.Alignment) o(this.i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(r7.right), r3);
        if (r3 == (-1)) goto L15;
        if (r8.getLineCount() <= r3) goto L12;
    L13:
        return false;
    L12:
        if (r8.getLineEnd(r8.getLineCount() - 1) != r0.length()) goto L13;
    L15:
        if (r8.getHeight() <= r7.bottom) goto L17;
        return false;
    L17:
        return true;
    }

    @RestrictTo
    void a() {
        if (p() == true) goto L6;
        return;
    L6:
        if (this.b == true) goto L8;
    L31:
        this.b = true;
        return;
    L8:
        if (this.i.getMeasuredHeight() > 0) goto L10;
        return;
    L10:
        if (this.i.getMeasuredWidth() > 0) goto L13;
        return;
    L13:
        if (this.k.b(this.i) == false) goto L15;
        int r0 = 1048576;
    L16:
        int r1 = (this.i.getHeight() - this.i.getCompoundPaddingBottom()) - this.i.getCompoundPaddingTop();
        if (r0 <= 0) goto L35;
        if (r1 <= 0) goto L37;
        RectF r2 = l;
        monitor-enter(r2);
        r2.setEmpty();     // Catch: Throwable -> L27
        r2.right = r0;     // Catch: Throwable -> L27
        r2.bottom = r1;     // Catch: Throwable -> L27
        float r3 = g(r2);     // Catch: Throwable -> L27
        if (r3 == this.i.getTextSize()) goto L25;
        v(0, r3);     // Catch: Throwable -> L27
    L25:
        monitor-exit(r2);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L37:
        return;
    L35:
        return;
    L15:
        r0 = (this.i.getMeasuredWidth() - this.i.getTotalPaddingLeft()) - this.i.getTotalPaddingRight();
        goto L16
    }

    @VisibleForTesting
    StaticLayout d(CharSequence r3, Layout.Alignment r4, int r5, int r6) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return e(r3, r4, r5, r6);
    L7:
        return f(r3, r4, r5);
    }

    @RestrictTo
    int h() {
        return Math.round(this.e);
    }

    @RestrictTo
    int i() {
        return Math.round(this.d);
    }

    @RestrictTo
    int j() {
        return Math.round(this.c);
    }

    @RestrictTo
    int[] k() {
        return this.f;
    }

    @RestrictTo
    int l() {
        return this.a;
    }

    @VisibleForTesting
    void n(int r3) {
        TextPaint r0 = this.h;
        if (r0 != null) goto L5;
        this.h = new TextPaint();
    L6:
        this.h.set(this.i.getPaint());
        this.h.setTextSize(r3);
        return;
    L5:
        r0.reset();
        goto L6
    }

    @RestrictTo
    boolean p() {
        if (A() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.a == 0) goto L7;
        return true;
    }

    void q(@Nullable AttributeSet r12, int r13) {
        TypedArray r0 = this.j.obtainStyledAttributes(r12, new int[]{R.attr.textAppearance, com.live.party.R.attr.autoSizeMaxTextSize, com.live.party.R.attr.autoSizeMinTextSize, com.live.party.R.attr.autoSizePresetSizes, com.live.party.R.attr.autoSizeStepGranularity, com.live.party.R.attr.autoSizeTextType, com.live.party.R.attr.drawableBottomCompat, com.live.party.R.attr.drawableEndCompat, com.live.party.R.attr.drawableLeftCompat, com.live.party.R.attr.drawableRightCompat, com.live.party.R.attr.drawableStartCompat, com.live.party.R.attr.drawableTint, com.live.party.R.attr.drawableTintMode, com.live.party.R.attr.drawableTopCompat, com.live.party.R.attr.emojiCompatEnabled, com.live.party.R.attr.firstBaselineToTopHeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.lastBaselineToBottomHeight, com.live.party.R.attr.lineHeight, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale}, r13, 0);
        TextView r4 = this.i;
        ViewCompat.v0(r4, r4.getContext(), new int[]{R.attr.textAppearance, com.live.party.R.attr.autoSizeMaxTextSize, com.live.party.R.attr.autoSizeMinTextSize, com.live.party.R.attr.autoSizePresetSizes, com.live.party.R.attr.autoSizeStepGranularity, com.live.party.R.attr.autoSizeTextType, com.live.party.R.attr.drawableBottomCompat, com.live.party.R.attr.drawableEndCompat, com.live.party.R.attr.drawableLeftCompat, com.live.party.R.attr.drawableRightCompat, com.live.party.R.attr.drawableStartCompat, com.live.party.R.attr.drawableTint, com.live.party.R.attr.drawableTintMode, com.live.party.R.attr.drawableTopCompat, com.live.party.R.attr.emojiCompatEnabled, com.live.party.R.attr.firstBaselineToTopHeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.lastBaselineToBottomHeight, com.live.party.R.attr.lineHeight, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale}, r12, r0, r13, 0);
        if (r0.hasValue(5) == false) goto L6;
        this.a = r0.getInt(5, 0);
    L6:
        if (r0.hasValue(4) == false) goto L8;
        float r14 = r0.getDimension(4, -1.0f);
    L10:
        if (r0.hasValue(2) == false) goto L12;
        float r2 = r0.getDimension(2, -1.0f);
    L14:
        if (r0.hasValue(1) == false) goto L16;
        float r5 = r0.getDimension(1, -1.0f);
    L18:
        if (r0.hasValue(3) == false) goto L22;
        int r6 = r0.getResourceId(3, 0);
        if (r6 <= 0) goto L22;
        TypedArray r7 = r0.getResources().obtainTypedArray(r6);
        x(r7);
        r7.recycle();
    L22:
        r0.recycle();
        if (A() == true) goto L25;
        this.a = 0;
        return;
    L25:
        if (this.a == 1) goto L27;
        return;
    L27:
        if (this.g == true) goto L38;
        DisplayMetrics r1 = this.j.getResources().getDisplayMetrics();
        if (r2 != (-1.0f)) goto L32;
        r2 = TypedValue.applyDimension(2, 12.0f, r1);
    L32:
        if (r5 != (-1.0f)) goto L35;
        r5 = TypedValue.applyDimension(2, 112.0f, r1);
    L35:
        if (r14 != (-1.0f)) goto L37;
        r14 = 1.0f;
    L37:
        B(r2, r5, r14);
    L38:
        w();
        return;
    L16:
        r5 = -1.0f;
        goto L18
    L12:
        r2 = -1.0f;
        goto L14
    L8:
        r14 = -1.0f;
        goto L10
    }

    @RestrictTo
    void r(int r2, int r3, int r4, int r5) throws IllegalArgumentException {
        if (A() == false) goto L8;
        DisplayMetrics r0 = this.j.getResources().getDisplayMetrics();
        B(TypedValue.applyDimension(r5, r2, r0), TypedValue.applyDimension(r5, r3, r0), TypedValue.applyDimension(r5, r4, r0));
        if (w() == false) goto L9;
        a();
        return;
    L9:
        return;
    }

    @RestrictTo
    void s(@NonNull int[] r6, int r7) throws IllegalArgumentException {
        if (A() == false) goto L23;
        int r0 = r6.length;
        int r1 = 0;
        if (r0 <= 0) goto L17;
        int[] r2 = new int[r0];
        if (r7 != 0) goto L9;
        r2 = Arrays.copyOf(r6, r0);
    L12:
        this.f = b(r2);
        if (y() == true) goto L19;
        throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(r6));
    L19:
        if (w() == false) goto L24;
        a();
        return;
    L24:
        return;
    L9:
        DisplayMetrics r3 = this.j.getResources().getDisplayMetrics();
    L10:
        if (r1 >= r0) goto L12;
        r2[r1] = Math.round(TypedValue.applyDimension(r7, r6[r1], r3));
        r1 = r1 + 1;
        goto L10
    L17:
        this.g = false;
        goto L19
    }

    @RestrictTo
    void t(int r4) {
        if (A() == false) goto L14;
        if (r4 != 0) goto L6;
        c();
        return;
    L6:
        if (r4 != 1) goto L11;
        DisplayMetrics r5 = this.j.getResources().getDisplayMetrics();
        B(TypedValue.applyDimension(2, 12.0f, r5), TypedValue.applyDimension(2, 112.0f, r5), 1.0f);
        if (w() == false) goto L15;
        a();
        return;
    L15:
        return;
    L11:
        throw new IllegalArgumentException("Unknown auto-size text type: " + r4);
    }

    @RestrictTo
    void v(int r2, float r3) {
        Context r0 = this.j;
        if (r0 != null) goto L5;
        Resources r1 = Resources.getSystem();
    L6:
        u(TypedValue.applyDimension(r2, r3, r1.getDisplayMetrics()));
        return;
    L5:
        r1 = r0.getResources();
        goto L6
    }
}
