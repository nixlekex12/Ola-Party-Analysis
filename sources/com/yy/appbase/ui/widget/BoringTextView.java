package com.yy.appbase.ui.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.c1;
import androidx.appcompat.widget.d1;
import androidx.appcompat.widget.u0;
import androidx.appcompat.widget.v0;
import com.yy.base.utils.w0;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"LogUsage"})
@SourceDebugExtension
public final class BoringTextView extends View {

    @NotNull
    public static final a q = null;
    static final /* synthetic */ kotlin.reflect.l<Object>[] r = null;
    private boolean a;

    @NotNull
    private final kotlin.properties.c b;

    @NotNull
    private final kotlin.properties.c c;

    @NotNull
    private final kotlin.j d;
    public Layout f;
    private int g;
    private int h;

    @Nullable
    private CharSequence i;

    @Nullable
    private TextUtils.TruncateAt j;
    private float k;

    @NotNull
    private ColorStateList l;
    private int m;

    @NotNull
    private String n;
    private boolean o;
    private boolean p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends kotlin.properties.b<Typeface> {
        final /* synthetic */ BoringTextView c;

        public b(Object r1, BoringTextView r2) {
            this.c = r2;
            super(r1);
        }

        @Override // kotlin.properties.b
        protected void afterChange(@NotNull kotlin.reflect.l<?> r2, Typeface r3, Typeface r4) {
            Intrinsics.checkNotNullParameter(r2, "property");
            TextPaint r5 = BoringTextView.a(this.c);
            r5.setTypeface(r4);
        }
    }

    @SourceDebugExtension
    public static final class c extends kotlin.properties.b<Integer> {
        final /* synthetic */ BoringTextView c;

        public c(Object r1, BoringTextView r2) {
            this.c = r2;
            super(r1);
        }

        @Override // kotlin.properties.b
        protected void afterChange(@NotNull kotlin.reflect.l<?> r2, Integer r3, Integer r4) {
            Intrinsics.checkNotNullParameter(r2, "property");
            int r5 = r4.intValue();
            if (r3.intValue() == r5) goto L6;
            this.c.invalidate();
            return;
        }
    }

    static {
        r = new kotlin.reflect.l[]{z.e(new MutablePropertyReference1Impl(BoringTextView.class, "typeface", "getTypeface()Landroid/graphics/Typeface;", 0)), z.e(new MutablePropertyReference1Impl(BoringTextView.class, "gravity", "getGravity()I", 0))};
        q = new a(null);
    }

    @JvmOverloads
    public BoringTextView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public BoringTextView(@NotNull Context r7, @Nullable AttributeSet r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8, r9);
        kotlin.properties.a r10 = kotlin.properties.a.a;
        Typeface r11 = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(r11, "DEFAULT");
        this.b = new b(r11, this);
        this.c = new c(8388611, this);
        this.d = kotlin.k.b(BoringTextView$textPaint$2.INSTANCE);
        this.g = Integer.MAX_VALUE;
        this.i = "";
        this.k = w0.n(16);
        this.l = com.yy.appbase.ui.widget.a.a();
        this.m = com.yy.appbase.ui.widget.a.a().getDefaultColor();
        this.n = "";
        boolean r12 = true;
        this.p = true;
        if (r8 == null) goto L6;
        b(r7, r8);
    L6:
        if (isInEditMode() == false) goto L19;
        CharSequence r13 = this.i;
        if (r13 != null) goto L10;
    L13:
        if (r12 == false) goto L15;
        setText(BoringTextView.class.getSimpleName());
    L15:
        CharSequence r1 = this.i;
        if (r1 == null) goto L20;
        setTextLayout(d(r1, (int) getTextPaint().measureText(r1.toString()), -1, this.j, this.g));
        return;
    L20:
        return;
    L10:
        if (r13.length() == 0) goto L13;
        r12 = false;
        goto L13
    }

    public /* synthetic */ BoringTextView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ TextPaint a(BoringTextView r0) {
        return r0.getTextPaint();
    }

    private final void b(Context r6, AttributeSet r7) {
        TypedArray r8 = getResources().obtainAttributes(r7, new int[]{R.attr.textSize, R.attr.textStyle, R.attr.textColor, R.attr.ellipsize, R.attr.gravity, R.attr.text, R.attr.maxLines});
        setText(r8.getString(5));
        ColorStateList r0 = r8.getColorStateList(2);
        if (r0 != null) goto L5;
        r0 = com.yy.appbase.ui.widget.a.a();
    L6:
        setTextColor(r0);
        setTextSize(r8.getDimension(0, w0.n(16)));
        setGravity(r8.getInt(4, 8388611));
        if (r8.getInt(1, 0) != 1) goto L9;
        boolean r3 = true;
    L10:
        setBold(r3);
        this.g = r8.getInt(6, Integer.MAX_VALUE);
        int r1 = r8.getInt(3, 0);
        if (r1 == 1) goto L19;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L17;
        if (r1 == 4) goto L16;
        TextUtils.TruncateAt r9 = null;
    L20:
        setEllipsize(r9);
        r8.recycle();
        return;
    L16:
        r9 = TextUtils.TruncateAt.MARQUEE;
        goto L20
    L17:
        r9 = TextUtils.TruncateAt.END;
        goto L20
    L18:
        r9 = TextUtils.TruncateAt.MIDDLE;
        goto L20
    L19:
        r9 = TextUtils.TruncateAt.START;
        goto L20
    L9:
        r3 = false;
        goto L10
    L5:
        Intrinsics.checkNotNullExpressionValue(r0, "getColorStateList(R.styl…xtColor) ?: DEFAULT_COLOR");
        goto L6
    }

    @SuppressLint({"LogUsage"})
    private final BoringLayout c(CharSequence r11, int r12, TextPaint r13, TextUtils.TruncateAt r14) {
        BoringLayout.Metrics r6 = BoringLayout.isBoring(r11, r13);
        if (r6 != null) goto L7;
        return null;
    L7:
        return BoringLayout.make(r11, r13, r12, getLayoutAlignment(), 0.0f, 0.0f, r6, this.p, r14, r12);
    }

    private final Layout d(CharSequence r1, int r2, int r3, TextUtils.TruncateAt r4, int r5) {
        if (r2 < r3) goto L4;
    L5:
        BoringLayout r6 = c(r1, r2, getTextPaint(), r4);
        if (r6 != null) goto L10;
    L9:
        return e(r1, r2, getTextPaint(), r4);
    L10:
        return r6;
    L4:
        if (r5 != 1) goto L9;
        goto L5
    }

    @SuppressLint({"LogUsage"})
    private final StaticLayout e(CharSequence r16, int r17, TextPaint r18, TextUtils.TruncateAt r19) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StaticLayout r1 = d1.a(c1.a(v0.a(com.google.android.material.internal.a.a(u0.a(r16, 0, r16.length(), r18, r17), r19), getLayoutAlignment()), this.g));
        Intrinsics.checkNotNullExpressionValue(r1, "{\n            StaticLayo…       .build()\n        }");
        return r1;
    L6:
        return new StaticLayout(r16, 0, r16.length(), r18, r17, getLayoutAlignment(), 0.0f, 0.0f, this.p, r19, r17);
    }

    private final void f() {
        invalidate();
    }

    private final boolean g(ColorStateList r3) {
        int r4 = r3.getColorForState(getDrawableState(), com.yy.appbase.ui.widget.a.a().getDefaultColor());
        if (r4 == this.m) goto L6;
        this.m = r4;
        getTextPaint().setColor(r4);
        return true;
    L6:
        return false;
    }

    private final Layout.Alignment getLayoutAlignment() {
        switch(getTextAlignment()) {
            case 0: goto L24;
            case 1: goto L13;
            case 2: goto L24;
            case 3: goto L26;
            case 4: goto L25;
            case 5: goto L9;
            case 6: goto L6;
            default: goto L24;
        };
    L13:
        int r0 = getGravity() & 8388615;
        if (r0 == 1) goto L25;
        if (r0 == 3) goto L24;
        if (r0 == 5) goto L26;
        if (r0 == 8388611) goto L24;
        if (r0 == 8388613) goto L26;
    L6:
        if (getLayoutDirection() != 1) goto L26;
    L9:
        if (getLayoutDirection() != 1) goto L24;
    L25:
        return Layout.Alignment.ALIGN_CENTER;
    L26:
        return Layout.Alignment.ALIGN_OPPOSITE;
    L24:
        return Layout.Alignment.ALIGN_NORMAL;
    }

    private final TextPaint getTextPaint() {
        return (TextPaint) this.d.getValue();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (g(this.l) == false) goto L6;
        invalidate();
        return;
    }

    public final boolean getAllCaps() {
        return this.a;
    }

    public final boolean getBold() {
        return this.o;
    }

    @Nullable
    public final TextUtils.TruncateAt getEllipsize() {
        return this.j;
    }

    public final int getGravity() {
        return ((Number) this.c.getValue(this, r[1])).intValue();
    }

    public final boolean getIncludeFontPadding() {
        return this.p;
    }

    public final int getMaxLines() {
        return this.g;
    }

    @Nullable
    public final CharSequence getText() {
        return this.i;
    }

    @NotNull
    public final ColorStateList getTextColor() {
        return this.l;
    }

    @NotNull
    public final Layout getTextLayout() {
        Layout r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("textLayout");
        return null;
    }

    public final float getTextSize() {
        return this.k;
    }

    @NotNull
    public final Typeface getTypeface() {
        return (Typeface) this.b.getValue(this, r[0]);
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        super.onDraw(r3);
        if (getPaddingStart() <= 0) goto L5;
    L8:
        r3.save();
        r3.translate(getPaddingStart(), getPaddingTop());
        getTextLayout().draw(r3);
        r3.restore();
        return;
    L5:
        if (getPaddingTop() > 0) goto L8;
        getTextLayout().draw(r3);
    }

    @Override // android.view.View
    protected void onMeasure(int r8, int r9) {
        CharSequence r1 = this.i;
        if (r1 == null) goto L8;
        int r6 = View.resolveSize(Math.max(getSuggestedMinimumWidth(), (this.h + getPaddingStart()) + getPaddingEnd()), r8);
        StringBuilder r0 = new StringBuilder();
        r0.append(r1);
        r0.append('.');
        r0.append(r6);
        r0.append('.');
        r0.append(this.h);
        r0.append('.');
        r0.append(this.j);
        r0.append('.');
        r0.append(this.g);
        String r2 = r0.toString();
        if (Intrinsics.c(r2, this.n) == true) goto L7;
        this.n = r2;
        setTextLayout(d(r1, r6, this.h, this.j, this.g));
    L7:
        setMeasuredDimension(r6, Math.max(View.resolveSize((getTextLayout().getHeight() + getPaddingTop()) + getPaddingBottom(), r9), getSuggestedMinimumHeight()));
        Unit r3 = Unit.a;
    L9:
        if (r3 != null) goto L12;
        super.onMeasure(r8, r9);
        return;
    L12:
        return;
    L8:
        r3 = null;
        goto L9
    }

    public final void setAllCaps(boolean r1) {
        this.a = r1;
    }

    public final void setBold(boolean r2) {
        this.o = r2;
        getTextPaint().setFakeBoldText(this.o);
        f();
    }

    public final void setEllipsize(@Nullable TextUtils.TruncateAt r1) {
        this.j = r1;
        f();
    }

    public final void setGravity(int r4) {
        this.c.setValue(this, r[1], Integer.valueOf(r4));
    }

    public final void setIncludeFontPadding(boolean r1) {
        this.p = r1;
        f();
    }

    public final void setMaxLines(int r1) {
        this.g = r1;
    }

    public final void setRadius(float r5) {
        Drawable r0 = getBackground();
        if ((r0 instanceof ColorDrawable) == false) goto L5;
        ColorDrawable r1 = (ColorDrawable) r0;
    L6:
        if (r1 == null) goto L13;
        GradientDrawable r2 = new GradientDrawable();
        r2.setColor(r1.getColor());
        int r3 = 0;
        float[] r4 = new float[8];
    L8:
        if (r3 >= 8) goto L10;
        r4[r3] = r5;
        r3 = r3 + 1;
        goto L8
    L10:
        r2.setCornerRadii(r4);
        setBackground(r2);
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void setSingleLine(boolean r1) {
        if (r1 == false) goto L4;
        int r2 = 1;
    L5:
        this.g = r2;
        return;
    L4:
        r2 = Integer.MAX_VALUE;
        goto L5
    }

    public final void setText(int r2) {
        setText(getResources().getString(r2));
    }

    public final void setText(@Nullable CharSequence r4) {
        if (r4 != null) goto L5;
        r4 = "";
    L5:
        if (Intrinsics.c(r4, this.i) == true) goto L8;
        this.i = r4;
        this.h = (int) getTextPaint().measureText(r4, 0, r4.length());
        requestLayout();
        f();
        return;
    }

    public final void setTextColor(@NotNull ColorStateList r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.l = r2;
        if (g(r2) == false) goto L6;
        f();
        return;
    }

    public final void setTextLayout(@NotNull Layout r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void setTextSize(float r2) {
        this.k = r2;
        getTextPaint().setTextSize(r2);
        requestLayout();
        invalidate();
    }

    public final void setTypeface(@NotNull Typeface r4) {
        Intrinsics.checkNotNullParameter(r4, "<set-?>");
        this.b.setValue(this, r[0], r4);
    }
}
