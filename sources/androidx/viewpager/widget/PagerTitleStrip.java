package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.text.method.SingleLineTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.DecorView
public class PagerTitleStrip extends ViewGroup {
    private static final int[] p = null;
    private static final int[] q = null;
    ViewPager a;
    TextView b;
    TextView c;
    TextView d;
    private int f;
    float g;
    private int h;
    private int i;
    private boolean j;
    private boolean k;
    private final a l;
    private WeakReference<PagerAdapter> m;
    private int n;
    int o;

    private class a extends DataSetObserver implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {
        private int a;
        final /* synthetic */ PagerTitleStrip b;

        a(PagerTitleStrip r1) {
            this.b = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        public void onAdapterChanged(ViewPager r1, PagerAdapter r2, PagerAdapter r3) {
            this.b.b(r2, r3);
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip r0 = this.b;
            r0.c(r0.a.getCurrentItem(), this.b.a.getAdapter());
            PagerTitleStrip r1 = this.b;
            float r2 = r1.g;
            if (r2 >= 0.0f) goto L6;
            r2 = 0.0f;
        L6:
            r1.d(r1.a.getCurrentItem(), r2, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r2, float r3, int r4) {
            if (r3 <= 0.5f) goto L5;
            r2 = r2 + 1;
        L5:
            this.b.d(r2, r3, false);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r4) {
            if (this.a != 0) goto L10;
            PagerTitleStrip r5 = this.b;
            r5.c(r5.a.getCurrentItem(), this.b.a.getAdapter());
            PagerTitleStrip r6 = this.b;
            float r0 = r6.g;
            if (r0 >= 0.0f) goto L8;
            r0 = 0.0f;
        L8:
            r6.d(r6.a.getCurrentItem(), r0, true);
            return;
        }
    }

    private static class b extends SingleLineTransformationMethod {
        private Locale a;

        b(Context r1) {
            this.a = r1.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence r1, View r2) {
            CharSequence r3 = super.getTransformation(r1, r2);
            if (r3 != null) goto L7;
            return null;
        L7:
            return r3.toString().toUpperCase(this.a);
        }
    }

    static {
        p = new int[]{R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};
        q = new int[]{R.attr.textAllCaps};
    }

    public PagerTitleStrip(@NonNull Context r5, @Nullable AttributeSet r6) {
        super(r5, r6);
        this.f = -1;
        this.g = -1.0f;
        this.l = new a(this);
        TextView r0 = new TextView(r5);
        this.b = r0;
        addView(r0);
        TextView r1 = new TextView(r5);
        this.c = r1;
        addView(r1);
        TextView r2 = new TextView(r5);
        this.d = r2;
        addView(r2);
        TypedArray r7 = r5.obtainStyledAttributes(r6, p);
        boolean r3 = false;
        int r4 = r7.getResourceId(0, 0);
        if (r4 == 0) goto L5;
        TextViewCompat.q(this.b, r4);
        TextViewCompat.q(this.c, r4);
        TextViewCompat.q(this.d, r4);
    L5:
        int r8 = r7.getDimensionPixelSize(1, 0);
        if (r8 == 0) goto L9;
        a(0, r8);
    L9:
        if (r7.hasValue(2) == false) goto L11;
        int r9 = r7.getColor(2, 0);
        this.b.setTextColor(r9);
        this.c.setTextColor(r9);
        this.d.setTextColor(r9);
    L11:
        this.i = r7.getInteger(3, 80);
        r7.recycle();
        this.o = this.c.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.c.setEllipsize(TextUtils.TruncateAt.END);
        this.d.setEllipsize(TextUtils.TruncateAt.END);
        if (r4 == 0) goto L14;
        TypedArray r10 = r5.obtainStyledAttributes(r4, q);
        r3 = r10.getBoolean(0, false);
        r10.recycle();
    L14:
        TextView r11 = this.b;
        if (r3 == false) goto L17;
        setSingleLineAllCaps(r11);
        setSingleLineAllCaps(this.c);
        setSingleLineAllCaps(this.d);
    L18:
        this.h = (int) (r5.getResources().getDisplayMetrics().density * 16.0f);
        return;
    L17:
        r11.setSingleLine();
        this.c.setSingleLine();
        this.d.setSingleLine();
        goto L18
    }

    private static void setSingleLineAllCaps(TextView r2) {
        r2.setTransformationMethod(new b(r2.getContext()));
    }

    public void a(int r2, float r3) {
        this.b.setTextSize(r2, r3);
        this.c.setTextSize(r2, r3);
        this.d.setTextSize(r2, r3);
    }

    void b(PagerAdapter r2, PagerAdapter r3) {
        if (r2 == null) goto L4;
        r2.unregisterDataSetObserver(this.l);
        this.m = null;
    L4:
        if (r3 == null) goto L6;
        r3.registerDataSetObserver(this.l);
        this.m = new WeakReference(r3);
    L6:
        ViewPager r4 = this.a;
        if (r4 == null) goto L10;
        this.f = -1;
        this.g = -1.0f;
        c(r4.getCurrentItem(), r3);
        requestLayout();
        return;
    }

    void c(int r6, PagerAdapter r7) {
        if (r7 == null) goto L5;
        int r1 = r7.getCount();
    L6:
        this.j = true;
        CharSequence r3 = null;
        if (r6 < 1) goto L10;
        if (r7 == null) goto L10;
        CharSequence r2 = r7.getPageTitle(r6 - 1);
    L11:
        this.b.setText(r2);
        TextView r4 = this.c;
        if (r7 == null) goto L15;
        if (r6 >= r1) goto L15;
        CharSequence r5 = r7.getPageTitle(r6);
    L16:
        r4.setText(r5);
        int r8 = r6 + 1;
        if (r8 >= r1) goto L20;
        if (r7 == null) goto L20;
        r3 = r7.getPageTitle(r8);
    L20:
        this.d.setText(r3);
        int r9 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int r10 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        this.b.measure(r9, r10);
        this.c.measure(r9, r10);
        this.d.measure(r9, r10);
        this.f = r6;
        if (this.k == true) goto L23;
        d(r6, this.g, false);
    L23:
        this.j = false;
        return;
    L15:
        r5 = null;
    L10:
        r2 = null;
        goto L11
    L5:
        r1 = 0;
        goto L6
    }

    void d(int r18, float r19, boolean r20) {
        if (r18 == this.f) goto L5;
        c(r18, this.a.getAdapter());
    L9:
        this.k = true;
        int r1 = this.b.getMeasuredWidth();
        int r3 = this.c.getMeasuredWidth();
        int r4 = this.d.getMeasuredWidth();
        int r5 = r3 / 2;
        int r6 = getWidth();
        int r7 = getHeight();
        int r8 = getPaddingLeft();
        int r9 = getPaddingRight();
        int r10 = getPaddingTop();
        int r11 = getPaddingBottom();
        int r13 = r9 + r5;
        int r12 = (r6 - (r8 + r5)) - r13;
        float r14 = 0.5f + r19;
        if (r14 <= 1.0f) goto L12;
        r14 = r14 - 1.0f;
    L12:
        int r15 = ((r6 - r13) - ((int) (r12 * r14))) - r5;
        int r16 = r3 + r15;
        int r17 = this.b.getBaseline();
        int r110 = this.c.getBaseline();
        int r111 = this.d.getBaseline();
        int r112 = Math.max(Math.max(r17, r110), r111);
        int r21 = r112 - r17;
        int r113 = r112 - r110;
        int r114 = r112 - r111;
        int r115 = this.b.getMeasuredHeight() + r21;
        int r2 = this.c.getMeasuredHeight() + r113;
        int r22 = Math.max(Math.max(r115, r2), this.d.getMeasuredHeight() + r114);
        int r23 = this.i & 112;
        if (r23 != 16) goto L15;
        int r24 = (((r7 - r10) - r11) - r22) / 2;
    L19:
        int r25 = r21 + r24;
        int r116 = r113 + r24;
        int r117 = r24 + r114;
    L20:
        TextView r26 = this.c;
        r26.layout(r15, r116, r16, r26.getMeasuredHeight() + r116);
        int r27 = Math.min(r8, (r15 - this.h) - r1);
        TextView r28 = this.b;
        r28.layout(r27, r25, r1 + r27, r28.getMeasuredHeight() + r25);
        int r29 = Math.max((r6 - r9) - r4, r16 + this.h);
        TextView r30 = this.d;
        r30.layout(r29, r117, r29 + r4, r30.getMeasuredHeight() + r117);
        this.g = r19;
        this.k = false;
        return;
    L15:
        if (r23 == 80) goto L17;
        r25 = r21 + r10;
        r116 = r113 + r10;
        r117 = r10 + r114;
        goto L20
    L17:
        r24 = (r7 - r11) - r22;
        goto L19
    L5:
        if (r20 == true) goto L9;
        if (r19 != this.g) goto L9;
    }

    int getMinHeight() {
        Drawable r0 = getBackground();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getIntrinsicHeight();
    }

    public int getTextSpacing() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent r0 = getParent();
        if ((r0 instanceof ViewPager) == false) goto L11;
        ViewPager r1 = (ViewPager) r0;
        PagerAdapter r2 = r1.getAdapter();
        r1.setInternalPageChangeListener(this.l);
        r1.addOnAdapterChangeListener(this.l);
        this.a = r1;
        WeakReference<PagerAdapter> r3 = this.m;
        if (r3 == null) goto L7;
        PagerAdapter r4 = r3.get();
    L8:
        b(r4, r2);
        return;
    L7:
        r4 = null;
        goto L8
    L11:
        throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager r0 = this.a;
        if (r0 == null) goto L6;
        b(r0.getAdapter(), null);
        this.a.setInternalPageChangeListener(null);
        this.a.removeOnAdapterChangeListener(this.l);
        this.a = null;
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        if (this.a == null) goto L10;
        float r6 = this.g;
        if (r6 >= 0.0f) goto L8;
        r6 = 0.0f;
    L8:
        d(this.f, r6, true);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r8, int r9) {
        if (View.MeasureSpec.getMode(r8) != 1073741824) goto L11;
        int r0 = getPaddingTop() + getPaddingBottom();
        int r3 = ViewGroup.getChildMeasureSpec(r9, r0, -2);
        int r4 = View.MeasureSpec.getSize(r8);
        int r10 = ViewGroup.getChildMeasureSpec(r8, (int) (r4 * 0.2f), -2);
        this.b.measure(r10, r3);
        this.c.measure(r10, r3);
        this.d.measure(r10, r3);
        if (View.MeasureSpec.getMode(r9) != 1073741824) goto L7;
        int r11 = View.MeasureSpec.getSize(r9);
    L8:
        setMeasuredDimension(r4, View.resolveSizeAndState(r11, r9, this.c.getMeasuredState() << 16));
        return;
    L7:
        r11 = Math.max(getMinHeight(), this.c.getMeasuredHeight() + r0);
        goto L8
    L11:
        throw new IllegalStateException("Must measure with an exact width");
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.j == true) goto L6;
        super.requestLayout();
        return;
    }

    public void setGravity(int r1) {
        this.i = r1;
        requestLayout();
    }

    public void setNonPrimaryAlpha(@FloatRange float r3) {
        int r4 = ((int) (r3 * 255.0f)) & 255;
        this.n = r4;
        int r5 = (r4 << 24) | (this.o & 16777215);
        this.b.setTextColor(r5);
        this.d.setTextColor(r5);
    }

    public void setTextColor(@ColorInt int r3) {
        this.o = r3;
        this.c.setTextColor(r3);
        int r4 = (this.n << 24) | (this.o & 16777215);
        this.b.setTextColor(r4);
        this.d.setTextColor(r4);
    }

    public void setTextSpacing(int r1) {
        this.h = r1;
        requestLayout();
    }
}
