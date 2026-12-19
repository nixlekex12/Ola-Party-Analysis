package com.yy.hiyo.bbs.widget.ticker;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class RollingTextView extends YYView {
    private int f;
    private int g;

    @NotNull
    private final Paint h;

    @NotNull
    private final com.yy.hiyo.bbs.widget.ticker.a i;

    @NotNull
    private final g j;
    private ValueAnimator k;

    @NotNull
    private final Rect l;
    private int m;
    private int n;

    @NotNull
    private CharSequence o;
    private long p;

    @NotNull
    private Interpolator q;
    private int r;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ RollingTextView a;

        a(RollingTextView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            RollingTextView.d(this.a).h();
        }
    }

    public RollingTextView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Paint r0 = new Paint();
        this.h = r0;
        com.yy.hiyo.bbs.widget.ticker.a r1 = new com.yy.hiyo.bbs.widget.ticker.a();
        this.i = r1;
        this.j = new g(r0, r1);
        this.k = h.ofFloat(new float[]{1.0f});
        this.l = new Rect();
        this.m = 8388613;
        this.o = "";
        this.p = 750;
        this.q = new LinearInterpolator();
        this.r = -16777216;
        i(r4, r5, 0, 0);
    }

    public RollingTextView(@NotNull Context r4, @Nullable AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5, r6);
        Paint r0 = new Paint();
        this.h = r0;
        com.yy.hiyo.bbs.widget.ticker.a r1 = new com.yy.hiyo.bbs.widget.ticker.a();
        this.i = r1;
        this.j = new g(r0, r1);
        this.k = h.ofFloat(new float[]{1.0f});
        this.l = new Rect();
        this.m = 8388613;
        this.o = "";
        this.p = 750;
        this.q = new LinearInterpolator();
        this.r = -16777216;
        i(r4, r5, r6, 0);
    }

    public static /* synthetic */ void b(ValueAnimator r0) {
        setText$lambda$2$lambda$1(r0);
    }

    public static /* synthetic */ void c(RollingTextView r0, ValueAnimator r1) {
        k(r0, r1);
    }

    public static final /* synthetic */ g d(RollingTextView r0) {
        return r0.j;
    }

    private final boolean f() {
        requestLayout();
        return true;
    }

    private final int g() {
        return (((int) this.j.g()) + getPaddingTop()) + getPaddingBottom();
    }

    private final int h() {
        return (((int) this.j.d()) + getPaddingLeft()) + getPaddingRight();
    }

    private final void i(Context r18, AttributeSet r19, int r20, int r21) {
        Ref$IntRef r9 = new Ref$IntRef();
        Ref$FloatRef r10 = new Ref$FloatRef();
        Ref$FloatRef r11 = new Ref$FloatRef();
        Ref$FloatRef r12 = new Ref$FloatRef();
        Ref$ObjectRef r13 = new Ref$ObjectRef();
        r13.element = "";
        Ref$FloatRef r14 = new Ref$FloatRef();
        r14.element = TypedValue.applyDimension(2, 12.0f, r18.getResources().getDisplayMetrics());
        TypedArray r15 = r18.obtainStyledAttributes(r19, new int[]{R.attr.textAppearance, R.attr.textSize, R.attr.textStyle, R.attr.textColor, R.attr.gravity, R.attr.text, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, com.live.party.R.attr.duration}, r20, r21);
        Intrinsics.checkNotNullExpressionValue(r15, "context.obtainStyledAttr…tr, defStyleRes\n        )");
        int r3 = r15.getResourceId(0, -1);
        if (r3 == (-1)) goto L5;
        TypedArray r6 = r18.obtainStyledAttributes(r3, new int[]{R.attr.textAppearance, R.attr.textSize, R.attr.textStyle, R.attr.textColor, R.attr.gravity, R.attr.text, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, com.live.party.R.attr.duration});
        Intrinsics.checkNotNullExpressionValue(r6, "context.obtainStyledAttr…ingTextView\n            )");
        j(this, r9, r10, r11, r12, r13, r14, r6);
        r6.recycle();
    L5:
        j(this, r9, r10, r11, r12, r13, r14, r15);
        this.p = r15.getInt(10, (int) this.p);
        this.h.setAntiAlias(true);
        int r0 = r9.element;
        if (r0 == 0) goto L9;
        this.h.setShadowLayer(r12.element, r10.element, r11.element, r0);
    L9:
        if (this.n == 0) goto L11;
        setTypeface(this.h.getTypeface());
    L11:
        o(0, r14.element);
        n((CharSequence) r13.element, false);
        r15.recycle();
        this.k.addUpdateListener(new d(this));
        this.k.addListener(new a(this));
        com.yy.base.ani.a.c(this.k, this, "RollingTextView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void j(RollingTextView r2, Ref$IntRef r3, Ref$FloatRef r4, Ref$FloatRef r5, Ref$FloatRef r6, Ref$ObjectRef<String> r7, Ref$FloatRef r8, TypedArray r9) {
        r2.m = r9.getInt(4, r2.m);
        r3.element = r9.getColor(6, r3.element);
        r4.element = r9.getFloat(7, r4.element);
        r5.element = r9.getFloat(8, r5.element);
        r6.element = r9.getFloat(9, r6.element);
        String r10 = r9.getString(5);
        T r11 = r10;
        if (r10 != null) goto L5;
        r11 = "";
    L5:
        r7.element = r11;
        r2.setTextColor(r9.getColor(3, r2.r));
        r8.element = r9.getDimension(1, r8.element);
        r2.n = r9.getInt(2, r2.n);
    }

    private static final void k(RollingTextView r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        r1.j.l(r2.getAnimatedFraction());
        r1.f();
        r1.invalidate();
    }

    private final void l() {
        this.j.m();
        f();
        invalidate();
    }

    private final void m(Canvas r11) {
        float r0 = this.j.d();
        float r1 = this.j.g();
        int r2 = this.l.width();
        int r3 = this.l.height();
        int r4 = this.m;
        if ((r4 & 16) != 16) goto L5;
        float r5 = this.l.top + ((r3 - r1) / 2.0f);
    L7:
        if ((r4 & 1) != 1) goto L9;
        float r7 = this.l.left + ((r2 - r0) / 2.0f);
    L11:
        if ((r4 & 48) != 48) goto L14;
        r5 = 0.0f;
    L14:
        if ((r4 & 80) != 80) goto L17;
        r5 = this.l.top + (r3 - r1);
    L17:
        if ((r4 & 8388611) != 8388611) goto L20;
        r7 = 0.0f;
    L20:
        if ((r4 & 8388613) != 8388613) goto L22;
        r7 = this.l.left + (r2 - r0);
    L22:
        r11.translate(r7, r5);
        r11.clipRect(0.0f, 0.0f, r0, r1);
        return;
    L9:
        r7 = 0.0f;
        goto L11
    L5:
        r5 = 0.0f;
        goto L7
    }

    private static final void setText$lambda$2$lambda$1(ValueAnimator r0) {
        r0.start();
    }

    public final void e(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "orderList");
        this.i.a(kotlin.text.h.k1(r2));
    }

    public final long getAnimationDuration() {
        return this.p;
    }

    @NotNull
    public final Interpolator getAnimationInterpolator() {
        return this.q;
    }

    @Override // android.view.View
    public int getBaseline() {
        Paint.FontMetrics r0 = this.h.getFontMetrics();
        float r2 = 2;
        float r1 = this.j.g() / r2;
        float r3 = r0.descent;
        return (int) (r1 + (((r3 - r0.ascent) / r2) - r3));
    }

    @NotNull
    public final com.yy.hiyo.bbs.widget.ticker.strategy.a getCharStrategy() {
        return this.i.e();
    }

    public final int getLetterSpacingExtra() {
        return this.j.e();
    }

    public final int getTextColor() {
        return this.r;
    }

    @Nullable
    public final Typeface getTypeface() {
        return this.h.getTypeface();
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void n(@NotNull CharSequence r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "text");
        this.o = r3;
        if (r4 == false) goto L8;
        this.j.j(r3);
        final ValueAnimator r5 = this.k;
        if (r5.isRunning() == false) goto L7;
        r5.cancel();
    L7:
        r5.setDuration(this.p);
        r5.setInterpolator(this.q);
        post(new e(r5));
        return;
    L8:
        com.yy.hiyo.bbs.widget.ticker.strategy.a r6 = getCharStrategy();
        setCharStrategy(com.yy.hiyo.bbs.widget.ticker.strategy.e.a());
        this.j.j(r3);
        setCharStrategy(r6);
        this.j.h();
        f();
        invalidate();
    }

    public final void o(int r3, float r4) {
        Context r0 = getContext();
        if (r0 == null) goto L5;
        Resources r1 = r0.getResources();
    L6:
        if (r1 != null) goto L8;
        r1 = Resources.getSystem();
        Intrinsics.checkNotNullExpressionValue(r1, "getSystem()");
    L8:
        this.h.setTextSize(TypedValue.applyDimension(r3, r4, r1.getDisplayMetrics()));
        l();
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // android.view.View
    protected void onDraw(@NotNull Canvas r3) {
        Intrinsics.checkNotNullParameter(r3, "canvas");
        super.onDraw(r3);
        r3.save();
        m(r3);
        r3.translate(0.0f, this.j.f());
        this.j.b(r3);
        r3.restore();
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        this.f = h();
        this.g = g();
        setMeasuredDimension(View.resolveSize(this.f, r2), View.resolveSize(this.g, r3));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.l.set(getPaddingLeft(), getPaddingTop(), r3 - getPaddingRight(), r4 - getPaddingBottom());
    }

    public final void setAnimationDuration(long r1) {
        this.p = r1;
    }

    public final void setAnimationInterpolator(@NotNull Interpolator r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    public final void setCharStrategy(@NotNull com.yy.hiyo.bbs.widget.ticker.strategy.a r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        this.i.g(r2);
    }

    public final void setLetterSpacingExtra(int r2) {
        this.j.i(r2);
    }

    public final void setText(@NotNull CharSequence r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        n(r2, !TextUtils.isEmpty(this.o));
    }

    public final void setTextColor(int r2) {
        if (this.r == r2) goto L6;
        this.r = r2;
        this.h.setColor(r2);
        invalidate();
        return;
    }

    public final void setTypeface(@Nullable Typeface r4) {
        Paint r0 = this.h;
        int r1 = this.n;
        int r2 = 1;
        if (r1 == 1) goto L9;
        r2 = 2;
        if (r1 == 2) goto L9;
        r2 = 3;
        if (r1 == 3) goto L9;
    L10:
        r0.setTypeface(r4);
        l();
        return;
    L9:
        r4 = Typeface.create(r4, r2);
        goto L10
    }
}
