package com.scwang.smartrefresh.layout.header;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.scwang.smartrefresh.layout.api.f;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;

/* JADX INFO: loaded from: classes4.dex */
public class BezierRadarHeader extends com.scwang.smartrefresh.layout.internal.b implements f {
    protected int c;
    protected int d;
    protected boolean f;
    protected boolean g;
    protected boolean h;
    protected boolean i;
    protected Path j;
    protected Paint k;
    protected int l;
    protected int m;
    protected int n;
    protected float o;
    protected float p;
    protected float q;
    protected float r;
    protected int s;
    protected float t;
    protected float u;
    protected float v;
    protected Animator w;
    protected RectF x;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RefreshState.values().length];
            a = r0;
            r0[RefreshState.None.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[RefreshState.PullDownToRefresh.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    protected class b implements ValueAnimator.AnimatorUpdateListener {
        byte a;
        final /* synthetic */ BezierRadarHeader b;

        b(BezierRadarHeader r1, byte r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            byte r0 = this.a;
            if (r0 != 0) goto L6;
            BezierRadarHeader r1 = this.b;
            r1.v = ((Float) r4.getAnimatedValue()).floatValue();
        L20:
            this.b.invalidate();
            return;
        L6:
            if (1 != r0) goto L12;
            BezierRadarHeader r2 = this.b;
            if (r2.h == false) goto L11;
            r4.cancel();
            return;
        L11:
            r2.m = ((Integer) r4.getAnimatedValue()).intValue() / 2;
            goto L20
        L12:
            if (2 != r0) goto L15;
            BezierRadarHeader r3 = this.b;
            r3.o = ((Float) r4.getAnimatedValue()).floatValue();
            goto L20
        L15:
            if (3 != r0) goto L18;
            BezierRadarHeader r5 = this.b;
            r5.r = ((Float) r4.getAnimatedValue()).floatValue();
            goto L20
        L18:
            if (4 != r0) goto L20;
            BezierRadarHeader r6 = this.b;
            r6.s = ((Integer) r4.getAnimatedValue()).intValue();
            goto L20
        }
    }

    public BezierRadarHeader(Context r2) {
        this(r2, null);
    }

    public BezierRadarHeader(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public BezierRadarHeader(Context r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.n = -1;
        this.x = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.b = SpinnerStyle.Scale;
        com.scwang.smartrefresh.layout.util.b r0 = new com.scwang.smartrefresh.layout.util.b();
        this.j = new Path();
        Paint r2 = new Paint();
        this.k = r2;
        r2.setAntiAlias(true);
        this.q = r0.a(7.0f);
        this.t = r0.a(20.0f);
        this.u = r0.a(7.0f);
        this.k.setStrokeWidth(r0.a(3.0f));
        setMinimumHeight(r0.a(100.0f));
        if (isInEditMode() == false) goto L5;
        this.l = 1000;
        this.v = 1.0f;
        this.s = 270;
    L6:
        TypedArray r9 = r6.obtainStyledAttributes(r7, new int[]{R.attr.srlAccentColor, R.attr.srlEnableHorizontalDrag, R.attr.srlPrimaryColor});
        this.i = r9.getBoolean(1, this.i);
        o(r9.getColor(0, -1));
        p(r9.getColor(2, -14540254));
        this.g = r9.hasValue(0);
        this.f = r9.hasValue(2);
        r9.recycle();
        return;
    L5:
        this.v = 0.0f;
        goto L6
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void c(float r1, int r2, int r3) {
        this.n = r2;
        postInvalidateOnAnimation();
    }

    protected void d(Canvas r16, int r17, int r18) {
        float r2 = 0.0f;
        if (this.o <= 0.0f) goto L18;
        this.k.setColor(this.c);
        float r1 = com.scwang.smartrefresh.layout.util.b.c(r18);
        float r3 = r17 / 7;
        float r4 = this.p;
        float r5 = r3 * r4;
        float r6 = 1.0f;
        if (r4 <= 1.0f) goto L7;
        float r7 = ((r4 - 1.0f) * r3) / r4;
    L8:
        float r8 = r5 - r7;
        float r9 = r18;
        float r10 = 2.0f;
        if (r4 <= 1.0f) goto L11;
        r2 = (((r4 - 1.0f) * r9) / 2.0f) / r4;
    L11:
        float r11 = r9 - r2;
        int r12 = 0;
    L13:
        if (r12 >= 7) goto L15;
        float r13 = (r12 + r6) - 4.0f;
        this.k.setAlpha((int) (((double) (this.o * ((r6 - ((Math.abs(r13) / 7.0f) * r10)) * 255.0f))) * (1.0d - (1.0d / Math.pow((((double) r1) / 800.0d) + 1.0d, 15.0d)))));
        float r14 = this.q * (1.0f - (1.0f / ((r1 / 10.0f) + 1.0f)));
        r16.drawCircle(((r17 / 2) - (r14 / 2.0f)) + (r13 * r8), r11 / 2.0f, r14, this.k);
        r12 = r12 + 1;
        r6 = 1.0f;
        r10 = 2.0f;
        goto L13
    L15:
        this.k.setAlpha(255);
        return;
    L7:
        r7 = 0.0f;
        goto L8
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r3) {
        int r0 = getWidth();
        int r1 = getHeight();
        n(r3, r0);
        d(r3, r0, r1);
        l(r3, r0, r1);
        m(r3, r0, r1);
        super.dispatchDraw(r3);
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public boolean e() {
        return this.i;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NonNull i r3, boolean r4) {
        Animator r5 = this.w;
        if (r5 == null) goto L5;
        r5.removeAllListeners();
        this.w.end();
        this.w = null;
    L5:
        int r6 = getWidth();
        int r7 = getHeight();
        ValueAnimator r8 = ValueAnimator.ofFloat(new float[]{0.0f, (float) Math.sqrt((r6 * r6) + (r7 * r7))});
        r8.setDuration(400);
        r8.addUpdateListener(new b(this, (byte) 3));
        r8.start();
        return 400;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.listener.f
    public void i(@NonNull i r1, @NonNull RefreshState r2, @NonNull RefreshState r3) {
        int r4 = a.a[r3.ordinal()];
        if (r4 != 1) goto L5;
    L7:
        this.o = 1.0f;
        this.v = 0.0f;
        this.r = 0.0f;
        return;
    L5:
        if (r4 == 2) goto L7;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void j(@NonNull i r9, int r10, int r11) {
        this.l = r10;
        this.h = false;
        ValueAnimator r12 = ValueAnimator.ofInt(new int[]{0, 360});
        r12.setDuration(720);
        r12.setRepeatCount(-1);
        r12.setInterpolator(new AccelerateDecelerateInterpolator());
        r12.addUpdateListener(new b(this, (byte) 4));
        DecelerateInterpolator r0 = new DecelerateInterpolator();
        ValueAnimator r2 = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        r2.setInterpolator(r0);
        r2.addUpdateListener(new b(this, (byte) 2));
        ValueAnimator r3 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r2.setInterpolator(r0);
        r3.addUpdateListener(new b(this, (byte) 0));
        AnimatorSet r4 = new AnimatorSet();
        r4.playSequentially(new Animator[]{r2, r3, r12});
        r4.start();
        int r5 = this.m;
        ValueAnimator r13 = ValueAnimator.ofInt(new int[]{r5, 0, -((int) (r5 * 0.8f)), 0, -((int) (r5 * 0.4f)), 0});
        r13.addUpdateListener(new b(this, (byte) 1));
        r13.setInterpolator(r0);
        r13.setDuration(800);
        r13.start();
        this.w = r4;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void k(boolean r1, float r2, int r3, int r4, int r5) {
        if (r1 == false) goto L4;
    L5:
        this.h = true;
        this.l = Math.min(r4, r3);
        this.m = (int) (Math.max(0, r3 - r4) * 1.9f);
        this.p = r2;
        return;
    L4:
        if (this.h == true) goto L5;
    }

    protected void l(Canvas r13, int r14, int r15) {
        if (this.w == null) goto L5;
    L6:
        float r0 = this.t;
        float r1 = this.v;
        float r2 = r0 * r1;
        float r3 = this.u * r1;
        this.k.setColor(this.c);
        this.k.setStyle(Paint.Style.FILL);
        float r16 = r14 / 2;
        float r17 = r15 / 2;
        r13.drawCircle(r16, r17, r2, this.k);
        this.k.setStyle(Paint.Style.STROKE);
        float r4 = r3 + r2;
        r13.drawCircle(r16, r17, r4, this.k);
        this.k.setColor((this.d & 16777215) | 1426063360);
        this.k.setStyle(Paint.Style.FILL);
        this.x.set(r16 - r2, r17 - r2, r16 + r2, r2 + r17);
        r13.drawArc(this.x, 270.0f, this.s, true, this.k);
        this.k.setStyle(Paint.Style.STROKE);
        this.x.set(r16 - r4, r17 - r4, r16 + r4, r17 + r4);
        r13.drawArc(this.x, 270.0f, this.s, false, this.k);
        this.k.setStyle(Paint.Style.FILL);
        return;
    L5:
        if (isInEditMode() == true) goto L6;
    }

    protected void m(Canvas r3, int r4, int r5) {
        if (this.r <= 0.0f) goto L6;
        this.k.setColor(this.c);
        r3.drawCircle(r4 / 2, r5 / 2, this.r, this.k);
        return;
    }

    protected void n(Canvas r6, int r7) {
        this.j.reset();
        this.j.lineTo(0.0f, this.l);
        Path r0 = this.j;
        int r1 = this.n;
        if (r1 >= 0) goto L6;
        r1 = r7 / 2;
    L6:
        int r3 = this.l;
        float r8 = r7;
        r0.quadTo(r1, this.m + r3, r8, r3);
        this.j.lineTo(r8, 0.0f);
        this.k.setColor(this.d);
        r6.drawPath(this.j, this.k);
    }

    public BezierRadarHeader o(@ColorInt int r1) {
        this.c = r1;
        this.g = true;
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator r0 = this.w;
        if (r0 == null) goto L6;
        r0.removeAllListeners();
        this.w.end();
        this.w = null;
        return;
    }

    public BezierRadarHeader p(@ColorInt int r1) {
        this.d = r1;
        this.f = true;
        return this;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @Deprecated
    public void setPrimaryColors(@ColorInt int... r4) {
        if (r4.length <= 0) goto L8;
        if (this.f == true) goto L8;
        p(r4[0]);
        this.f = false;
    L8:
        if (r4.length > 1) goto L10;
        return;
    L10:
        if (this.g == true) goto L14;
        o(r4[1]);
        this.g = false;
        return;
    }
}
