package com.yy.weight.rangebar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.logger.m;

/* JADX INFO: loaded from: classes10.dex */
public class RangeSeekBar extends RangeProgressBar {
    private int P;
    private int Q;
    private final Rect R;
    private final Rect S;
    private a T;
    private int U;
    private int V;
    private int W;
    private int a0;
    private int b0;
    private Drawable c0;
    private Drawable d0;
    private Drawable e0;
    private ColorStateList f0;
    private ColorStateList g0;
    private PorterDuff.Mode h0;
    private PorterDuff.Mode i0;
    private boolean j0;
    private boolean k0;
    private boolean l0;
    private boolean m0;
    private boolean n0;
    float o0;
    boolean p0;
    private int q0;
    private float r0;
    private int s0;
    private float t0;
    private boolean u0;
    private WhichThumb v0;

    public static final enum WhichThumb extends Enum<WhichThumb> {
        private static final /* synthetic */ WhichThumb[] $VALUES = null;
        public static final WhichThumb End = null;
        public static final WhichThumb None = null;
        public static final WhichThumb Start = null;

        static {
            WhichThumb r0 = new WhichThumb("Start", 0);
            Start = r0;
            WhichThumb r1 = new WhichThumb("End", 1);
            End = r1;
            WhichThumb r3 = new WhichThumb("None", 2);
            None = r3;
            $VALUES = new WhichThumb[]{r0, r1, r3};
        }

        private WhichThumb(String r1, int r2) {
            super(r1, r2);
        }

        public static WhichThumb valueOf(String r1) {
            return (WhichThumb) Enum.valueOf(WhichThumb.class, r1);
        }

        public static WhichThumb[] values() {
            return (WhichThumb[]) $VALUES.clone();
        }
    }

    public interface a {
        void a(RangeSeekBar r1);

        void b(RangeSeekBar r1);

        void c(RangeSeekBar r1, int r2, int r3, boolean r4);
    }

    public RangeSeekBar(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.sephiroth_rangeSeekBarStyle);
    }

    public RangeSeekBar(Context r2, AttributeSet r3, int r4) {
        this(r2, r3, r4, 0);
    }

    public RangeSeekBar(Context r4, AttributeSet r5, int r6, int r7) {
        super(r4, r5, r6);
        this.R = new Rect();
        this.S = new Rect();
        this.a0 = 1;
        this.b0 = 0;
        this.f0 = null;
        this.g0 = null;
        this.h0 = null;
        this.i0 = null;
        this.j0 = false;
        this.k0 = false;
        this.l0 = false;
        this.m0 = false;
        this.p0 = true;
        this.q0 = 1;
        this.v0 = WhichThumb.None;
        this.q = false;
        TypedArray r8 = r4.obtainStyledAttributes(r5, new int[]{android.R.attr.thumb, android.R.attr.thumbOffset, android.R.attr.splitTrack, android.R.attr.thumbTint, android.R.attr.thumbTintMode, android.R.attr.tickMark, android.R.attr.tickMarkTint, android.R.attr.tickMarkTintMode, R.attr.range_seekbar_leftThumb, R.attr.range_seekbar_rightThumb, R.attr.range_seekbar_stepSize, R.attr.range_seekbar_thumbInset, R.attr.range_seekbar_useDisabledAlpha}, r6, r7);
        if (r8.hasValue(8) == false) goto L5;
        Drawable r9 = r8.getDrawable(8);
    L7:
        if (r8.hasValue(9) == false) goto L9;
        Drawable r10 = r8.getDrawable(9);
    L10:
        P(r9, WhichThumb.Start);
        P(r10, WhichThumb.End);
        if (r8.hasValue(4) == false) goto L14;
        this.h0 = com.yy.weight.rangebar.a.a(r8.getInt(4, -1), this.h0);
        this.k0 = true;
    L14:
        if (r8.hasValue(3) == false) goto L17;
        this.f0 = r8.getColorStateList(3);
        this.j0 = true;
    L17:
        if (Build.VERSION.SDK_INT < 24) goto L24;
        setTickMark(r8.getDrawable(5));
        if (r8.hasValue(7) == false) goto L22;
        this.i0 = com.yy.weight.rangebar.a.a(r8.getInt(7, -1), this.i0);
        this.m0 = true;
    L22:
        if (r8.hasValue(6) == false) goto L24;
        this.g0 = r8.getColorStateList(6);
        this.l0 = true;
    L24:
        this.n0 = r8.getBoolean(2, false);
        if (r8.hasValue(10) == false) goto L27;
        this.a0 = r8.getInt(10, 1);
    L27:
        setMinMaxStepSize(getMinMapStepSize());
        this.b0 = r8.getDimensionPixelSize(11, this.b0);
        setThumbOffset(r8.getDimensionPixelOffset(1, getThumbOffset()));
        boolean r11 = r8.getBoolean(12, true);
        r8.recycle();
        if (r11 == false) goto L30;
        float r12 = 0.5f;
    L31:
        this.r0 = r12;
        F();
        this.s0 = ViewConfiguration.get(r4).getScaledTouchSlop();
        s(this.P, this.Q);
        u(this.P, this.Q);
        this.q = true;
        return;
    L30:
        r12 = 1.0f;
        goto L31
    L9:
        r10 = r8.getDrawable(0);
        goto L10
    L5:
        r9 = r8.getDrawable(0);
        goto L7
    }

    private void C() {
        m.l("RangeSeekBar", "adjustInitialProgressValues", new Object[0]);
        int r1 = this.g;
        if (r1 == (-1)) goto L5;
    L12:
        if (r1 == (-1)) goto L14;
        this.P = Math.min(this.P, r1);
    L14:
        int r0 = this.h;
        if (r0 == (-1)) goto L21;
        int r2 = Math.max(this.Q, r0);
    L17:
        this.Q = r2;
        return;
    L21:
        return;
    L5:
        if (this.h != (-1)) goto L12;
        int r3 = this.f;
        if (r3 == 0) goto L19;
        int r4 = this.Q;
        if ((r4 - this.P) >= r3) goto L20;
        this.P = Math.max(0, r4 - r3);
        r2 = Math.min(getMax(), this.P + this.f);
        goto L17
    L20:
        return;
    }

    private void D() {
        E(WhichThumb.Start);
        E(WhichThumb.End);
    }

    private void E(WhichThumb r4) {
        WhichThumb r0 = WhichThumb.Start;
        if (r4 != r0) goto L5;
        Drawable r1 = this.c0;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.j0 == false) goto L10;
    L11:
        if (r4 != r0) goto L13;
        Drawable r5 = r1.mutate();
        this.c0 = r5;
    L15:
        if (this.j0 == false) goto L18;
        androidx.core.graphics.drawable.a.o(r5, this.f0);
    L18:
        if (this.k0 == false) goto L21;
        androidx.core.graphics.drawable.a.p(r5, this.h0);
    L21:
        if (r5.isStateful() == false) goto L26;
        r5.setState(getDrawableState());
        return;
    L26:
        return;
    L13:
        r5 = r1.mutate();
        this.d0 = r5;
        goto L15
    L10:
        if (this.k0 == true) goto L11;
        return;
    L5:
        r1 = this.d0;
        goto L6
    }

    private void G() {
        if (getParent() == null) goto L6;
        getParent().requestDisallowInterceptTouchEvent(true);
        return;
    }

    private WhichThumb J(float r4, float r5) {
        this.c0.copyBounds(this.R);
        Rect r0 = this.R;
        r0.inset(r0.width() / 4, this.R.height() / 4);
        this.d0.copyBounds(this.S);
        Rect r1 = this.S;
        r1.inset(r1.width() / 4, this.S.height() / 4);
        float r2 = Math.abs(r4 - this.R.centerX());
        float r3 = Math.abs(r4 - this.S.centerX());
        int r6 = (int) r4;
        int r7 = (int) r5;
        if (this.R.contains(r6, r7) == false) goto L7;
        return WhichThumb.Start;
    L7:
        if (this.S.contains(r6, r7) == false) goto L11;
        return WhichThumb.End;
    L11:
        if (r2 >= r3) goto L14;
        return WhichThumb.Start;
    L14:
        return WhichThumb.End;
    }

    private void O(float r1, float r2) {
    }

    private void Q(int r6, Drawable r7, float r8, WhichThumb r9, int r10) {
        m.l("RangeSeekBar", "setThumbPos(%d, %g, %s, %d)", new Object[]{Integer.valueOf(r6), Float.valueOf(r8), r9, Integer.valueOf(r10)});
        int r11 = (int) ((r8 * (((((r6 - this.M) - this.N) - getProgressOffset()) - this.U) + (this.W * 2))) + 0.5f);
        if (r10 != Integer.MIN_VALUE) goto L5;
        Rect r12 = r7.getBounds();
        r10 = r12.top;
        int r13 = r12.bottom;
    L6:
        int r0 = this.U + r11;
        if (r9 != WhichThumb.End) goto L9;
        r11 = r11 + getProgressOffset();
        r0 = r0 + getProgressOffset();
    L9:
        Drawable r1 = getBackground();
        if (r1 != null) goto L12;
    L14:
        r7.setBounds(r11, r10, r0, r13);
        return;
    L12:
        if (r9 != this.v0) goto L14;
        int r14 = this.M - this.W;
        int r2 = this.L;
        int r3 = r11 + r14;
        int r4 = r10 + r2;
        int r15 = r14 + r0;
        int r5 = r2 + r13;
        r1.setBounds(r3, r4, r15, r5);
        androidx.core.graphics.drawable.a.l(r1, r3, r4, r15, r5);
        goto L14
    L5:
        r13 = this.V + r10;
        goto L6
    }

    private void R(MotionEvent r10) {
        m.l("RangeSeekBar", "startDrag", new Object[0]);
        if (this.c0 != null) goto L5;
    L20:
        m.d("RangeSeekBar", "missing one of the thumbs!", new Object[0]);
        return;
    L5:
        if (this.d0 == null) goto L20;
        this.v0 = J(r10.getX() - (this.M - this.W), r10.getY());
        setPressed(true);
        WhichThumb r0 = this.v0;
        if (r0 == WhichThumb.None) goto L18;
        WhichThumb r1 = WhichThumb.Start;
        if (r0 != r1) goto L12;
        Drawable r2 = this.c0;
    L13:
        if (r2 == null) goto L18;
        if (r0 != r1) goto L16;
        float r3 = getScaleStart();
    L17:
        Q(getWidth(), r2, r3, this.v0, Integer.MIN_VALUE);
        invalidate(r2.getBounds());
        goto L18
    L16:
        r3 = getScaleEnd();
        goto L17
    L12:
        r2 = this.d0;
    L18:
        L();
        S(r10);
        G();
    }

    private void S(MotionEvent r8) {
        if (this.c0 != null) goto L5;
        return;
    L5:
        if (this.d0 == null) goto L27;
        float r0 = r8.getX();
        float r9 = r8.getY();
        int r1 = getWidth();
        WhichThumb r2 = this.v0;
        WhichThumb r3 = WhichThumb.End;
        if (r2 != r3) goto L10;
        r0 = r0 - getProgressOffset();
    L10:
        int r4 = this.c0.getIntrinsicWidth();
        int r5 = (((r1 - this.M) - this.N) - getProgressOffset()) - r4;
        int r6 = this.W;
        int r7 = r5 + (r6 * 2);
        float r10 = (r0 - (r4 / 2.0f)) + r6;
        int r11 = this.M;
        if (r10 >= r11) goto L15;
        float r12 = 0.0f;
    L13:
        float r13 = 0.0f;
    L18:
        float r14 = r13 + (r12 * getMax());
        O(r10, r9);
        WhichThumb r15 = this.v0;
        if (r15 != WhichThumb.Start) goto L21;
        v(Math.round(b.a(r14, 0.0f, getProgressStartMaxValue())), getProgressEnd(), true, false);
        return;
    L21:
        if (r15 != r3) goto L26;
        v(getProgressStart(), Math.round(b.a(r14, getProgressEndMinValue(), getMax())), true, false);
        return;
    L26:
        return;
    L15:
        if (r10 <= (r1 - this.N)) goto L17;
        r12 = 1.0f;
        goto L13
    L17:
        r12 = (r10 - r11) / r7;
        r13 = this.o0;
        goto L18
    }

    private void T(int r13, int r14) {
        int r15 = (r14 - this.L) - this.K;
        Drawable r0 = getCurrentDrawable();
        Drawable r1 = this.c0;
        int r2 = Math.min(this.l, r15);
        if (r1 != null) goto L5;
        int r4 = 0;
    L6:
        if (r4 <= r2) goto L8;
        int r16 = (r15 - r4) / 2;
        int r5 = ((r4 - r2) / 2) + r16;
    L9:
        if (r0 == null) goto L11;
        r0.setBounds(0, r5, (r13 - this.N) - this.M, r2 + r5);
    L11:
        Drawable r7 = this.c0;
        if (r7 != null) goto L14;
    L16:
        Drawable r17 = getBackground();
        if (r17 == null) goto L21;
        if (r1 == null) goto L22;
        Rect r18 = r1.getBounds();
        r17.setBounds(r18);
        androidx.core.graphics.drawable.a.l(r17, r18.left, r18.top, r18.right, r18.bottom);
        return;
    L22:
        return;
    L21:
        return;
    L14:
        if (this.d0 == null) goto L16;
        int r10 = r16;
        Q(r13, r7, getScaleStart(), WhichThumb.Start, r10);
        Q(r13, this.d0, getScaleEnd(), WhichThumb.End, r10);
        goto L16
    L8:
        int r19 = (r15 - r2) / 2;
        int r6 = ((r2 - r4) / 2) + r19;
        r5 = r19;
        r16 = r6;
        goto L9
    L5:
        r4 = r1.getIntrinsicHeight();
        goto L6
    }

    private float getScaleEnd() {
        float r0 = getMax();
        if (r0 > 0.0f) goto L5;
        return 0.0f;
    L5:
        return getProgressEnd() / r0;
    }

    private float getScaleStart() {
        float r0 = getMax();
        if (r0 > 0.0f) goto L5;
        return 0.0f;
    L5:
        return getProgressStart() / r0;
    }

    protected void F() {
        Drawable r0 = this.e0;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.l0 == false) goto L7;
    L8:
        Drawable r1 = androidx.core.graphics.drawable.a.r(r0.mutate());
        this.e0 = r1;
        if (this.l0 == false) goto L12;
        androidx.core.graphics.drawable.a.o(r1, this.g0);
    L12:
        if (this.m0 == false) goto L15;
        androidx.core.graphics.drawable.a.p(this.e0, this.i0);
    L15:
        if (this.e0.isStateful() == false) goto L20;
        this.e0.setState(getDrawableState());
        return;
    L20:
        return;
    L7:
        if (this.m0 == true) goto L8;
    }

    void H(Canvas r4) {
        if (this.c0 != null) goto L5;
        return;
    L5:
        if (this.d0 == null) goto L9;
        int r0 = r4.save();
        r4.translate(this.M - this.W, this.L);
        this.c0.draw(r4);
        this.d0.draw(r4);
        r4.restoreToCount(r0);
        return;
    }

    void I(Canvas r7) {
        if (this.e0 == null) goto L13;
        float r0 = getMax();
        if (r0 <= 1.0f) goto L14;
        float r1 = (getWidth() - (this.M + this.N)) / (r0 / this.a0);
        int r2 = r7.save();
        r7.translate(this.M, getHeight() / 2.0f);
        int r3 = 0;
    L8:
        if (r3 > r0) goto L10;
        this.e0.draw(r7);
        r7.translate(r1, 0.0f);
        r3 = r3 + 1;
        goto L8
    L10:
        r7.restoreToCount(r2);
        return;
    L14:
        return;
    }

    void K() {
    }

    void L() {
        this.u0 = true;
        a r0 = this.T;
        if (r0 == null) goto L6;
        r0.a(this);
        return;
    }

    void M() {
        this.u0 = false;
        a r0 = this.T;
        if (r0 == null) goto L6;
        r0.b(this);
        return;
    }

    protected void N(Drawable r2, int[] r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isStateful() == true) goto L6;
        return;
    L6:
        if (r2.setState(r3) == false) goto L11;
        invalidateDrawable(r2);
        return;
    }

    public void P(Drawable r6, WhichThumb r7) {
        WhichThumb r0 = WhichThumb.Start;
        if (r7 != r0) goto L5;
        Drawable r1 = this.c0;
    L6:
        if (r1 == null) goto L9;
        if (r6 == r1) goto L9;
        r1.setCallback(null);
        boolean r2 = true;
    L10:
        if (r6 == null) goto L18;
        r6.setCallback(this);
        androidx.core.graphics.drawable.a.m(r6, ViewCompat.G(this));
        this.W = r6.getIntrinsicWidth() / 2;
        this.U = r6.getIntrinsicWidth();
        this.V = r6.getIntrinsicHeight();
        if (r2 == false) goto L18;
        if (r6.getIntrinsicWidth() == r1.getIntrinsicWidth()) goto L16;
    L17:
        requestLayout();
        goto L18
    L16:
        if (r6.getIntrinsicHeight() != r1.getIntrinsicHeight()) goto L17;
    L18:
        if (r7 != r0) goto L20;
        this.c0 = r6;
    L21:
        E(r7);
        invalidate();
        if (r2 == false) goto L29;
        T(getWidth(), getHeight());
        if (r6 != null) goto L26;
        return;
    L26:
        if (r6.isStateful() == false) goto L31;
        r6.setState(getDrawableState());
        return;
    L31:
        return;
    L29:
        return;
    L20:
        this.d0 = r6;
    L9:
        r2 = false;
        goto L10
    L5:
        r1 = this.d0;
        goto L6
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    public void drawableHotspotChanged(float r2, float r3) {
        super.drawableHotspotChanged(r2, r3);
        Drawable r0 = this.c0;
        if (r0 == null) goto L5;
        androidx.core.graphics.drawable.a.k(r0, r2, r3);
    L5:
        Drawable r1 = this.d0;
        if (r1 == null) goto L9;
        androidx.core.graphics.drawable.a.k(r1, r2, r3);
        return;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m.l("RangeSeekBar", "drawableStateChanged(%s)", new Object[]{this.v0});
        Drawable r0 = getProgressDrawable();
        if (r0 != null) goto L5;
    L11:
        WhichThumb r1 = this.v0;
        if (r1 != WhichThumb.None) goto L14;
        N(this.c0, getDrawableState());
        N(this.d0, getDrawableState());
    L19:
        Drawable r2 = this.e0;
        if (r2 != null) goto L22;
        return;
    L22:
        if (r2.isStateful() == true) goto L24;
        return;
    L24:
        if (r2.setState(getDrawableState()) == false) goto L29;
        invalidateDrawable(r2);
        return;
    L29:
        return;
    L14:
        if (r1 != WhichThumb.Start) goto L16;
        Drawable r3 = this.c0;
    L17:
        N(r3, getDrawableState());
        goto L19
    L16:
        r3 = this.d0;
        goto L17
    L5:
        if (this.r0 >= 1.0f) goto L11;
        if (isEnabled() == false) goto L9;
        int r4 = 255;
    L10:
        r0.setAlpha(r4);
        goto L11
    L9:
        r4 = (int) (this.r0 * 255.0f);
        goto L10
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    public CharSequence getAccessibilityClassName() {
        return RangeSeekBar.class.getName();
    }

    public float getKeyProgressIncrement() {
        return this.q0;
    }

    public boolean getSplitTrack() {
        return this.n0;
    }

    public Drawable getThumbEnd() {
        return this.d0;
    }

    public int getThumbOffset() {
        return this.W;
    }

    public Drawable getThumbStart() {
        return this.c0;
    }

    @Nullable
    public ColorStateList getThumbTintList() {
        return this.f0;
    }

    @Nullable
    public PorterDuff.Mode getThumbTintMode() {
        return this.h0;
    }

    public Drawable getTickMark() {
        return this.e0;
    }

    @Nullable
    public ColorStateList getTickMarkTintList() {
        return this.g0;
    }

    @Nullable
    public PorterDuff.Mode getTickMarkTintMode() {
        return this.i0;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    void j(Canvas r5) {
        Drawable r0 = this.c0;
        if (r0 != null) goto L5;
    L7:
        super.j(r5);
        I(r5);
        return;
    L5:
        if (this.n0 == false) goto L7;
        Rect r1 = this.R;
        r0.copyBounds(r1);
        r1.offset(this.M - this.W, this.L);
        int r2 = r1.left;
        int r3 = this.b0;
        r1.left = r2 + r3;
        r1.right -= r3;
        int r4 = r5.save();
        r5.clipRect(r1, Region.Op.DIFFERENCE);
        this.d0.copyBounds(r1);
        r1.offset(this.M - this.W, this.L);
        int r6 = r1.left;
        int r7 = this.b0;
        r1.left = r6 + r7;
        r1.right -= r7;
        r5.clipRect(r1, Region.Op.DIFFERENCE);
        super.j(r5);
        I(r5);
        r5.restoreToCount(r4);
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r0 = this.c0;
        if (r0 == null) goto L5;
        r0.jumpToCurrentState();
    L5:
        Drawable r1 = this.d0;
        if (r1 == null) goto L8;
        r1.jumpToCurrentState();
    L8:
        Drawable r2 = this.e0;
        if (r2 == null) goto L12;
        r2.jumpToCurrentState();
        return;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    protected synchronized void onDraw(Canvas r1) {
        monitor-enter(this);
        super.onDraw(r1);     // Catch: Throwable -> L6
        H(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r3) {
        super.onInitializeAccessibilityNodeInfo(r3);
        if (Build.VERSION.SDK_INT < 24) goto L6;
        r3.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        return;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r4, KeyEvent r5) {
        if (isEnabled() == false) goto L21;
        int r0 = this.q0;
        if (r4 != 21) goto L7;
    L15:
        r0 = -r0;
    L17:
        if (v(getProgressStart() - r0, getProgressEnd() + r0, true, true) == false) goto L21;
        K();
        return true;
    L7:
        if (r4 == 22) goto L17;
        if (r4 == 69) goto L15;
        if (r4 == 70) goto L17;
        if (r4 == 81) goto L17;
    L21:
        return super.onKeyDown(r4, r5);
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    protected synchronized void onMeasure(int r7, int r8) {
        monitor-enter(this);
        Drawable r0 = getCurrentDrawable();     // Catch: Throwable -> L13
        Drawable r1 = this.c0;     // Catch: Throwable -> L13
        if (r1 != null) goto L6;
        int r2 = 0;
    L7:
        if (r0 == null) goto L9;
        int r3 = Math.max(this.i, Math.min(this.j, r0.getIntrinsicWidth()));     // Catch: Throwable -> L13
        int r4 = Math.max(r2, Math.max(this.k, Math.min(this.l, r0.getIntrinsicHeight())));     // Catch: Throwable -> L13
    L10:
        int r5 = r3 + (this.M + this.N);     // Catch: Throwable -> L13
        int r6 = r4 + (this.L + this.K);     // Catch: Throwable -> L13
        setMeasuredDimension(View.resolveSizeAndState(r5, r7, 0), View.resolveSizeAndState(r6, r8, 0));     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L9:
        r4 = 0;
        r3 = 0;
        goto L10
    L6:
        r2 = r1.getIntrinsicHeight();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        T(r1, r2);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent r6) {
        if (this.p0 == true) goto L5;
    L34:
        return false;
    L5:
        if (isEnabled() == false) goto L34;
        int r0 = r6.getAction();
        if (r0 == 0) goto L29;
        if (r0 == 1) goto L26;
        if (r0 == 2) goto L20;
        if (r0 == 3) goto L16;
    L33:
        return true;
    L16:
        if (this.u0 == false) goto L18;
    L17:
        M();
        setPressed(false);
    L18:
        invalidate();
        goto L33
    L20:
        if (this.u0 == false) goto L23;
        S(r6);
        goto L33
    L23:
        if (Math.abs(r6.getX() - this.t0) <= this.s0) goto L33;
    L32:
        R(r6);
        goto L33
    L26:
        if (this.u0 == false) goto L28;
        S(r6);
        goto L17
    L28:
        L();
        S(r6);
        M();
        performClick();
        goto L18
    L29:
        m.l("RangeSeekBar", "ACTION_DOWN", new Object[0]);
        if (g.a(this) == false) goto L32;
        m.w("RangeSeekBar", "isInScrollContainer", new Object[0]);
        this.t0 = r6.getX();
        goto L33
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    public void p(boolean r2, int r3, int r4) {
        super.p(r2, r3, r4);
        a r0 = this.T;
        if (r0 == null) goto L6;
        r0.c(this, r3, r4, r2);
        return;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int r1, Bundle r2) {
        return super.performAccessibilityAction(r1, r2);
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    public void q(int r13, float r14, float r15) {
        super.q(r13, r14, r15);
        if (r13 == 16908301) goto L5;
        return;
    L5:
        if (this.c0 != null) goto L7;
        return;
    L7:
        if (this.d0 == null) goto L12;
        Q(getWidth(), this.c0, r14, WhichThumb.Start, Integer.MIN_VALUE);
        Q(getWidth(), this.d0, r15, WhichThumb.End, Integer.MIN_VALUE);
        invalidate();
        return;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    protected void s(int r4, int r5) {
        m.l("RangeSeekBar", "setInitialProgress: %d - %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
        this.P = r4;
        this.Q = r5;
        C();
    }

    public void setKeyProgressIncrement(int r1) {
        if (r1 >= 0) goto L4;
        r1 = -r1;
    L4:
        this.q0 = r1;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    public synchronized void setMax(int r3) {
        monitor-enter(this);
        super.setMax(r3);     // Catch: Throwable -> L10
        if (this.q0 != 0) goto L6;
    L7:
        setKeyProgressIncrement(getMax() / 20);     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);
        return;
    L6:
        if ((getMax() / this.q0) <= 20) goto L8;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    public void setMinMaxStepSize(int r4) {
        super.setMinMaxStepSize(r4);
        int r0 = this.f;
        if (r0 == 0) goto L7;
        int r1 = this.a0;
        if ((r0 % r1) == 0) goto L7;
        this.f = Math.max(r1, r0 - (r0 % r1));
    L7:
        m.l("RangeSeekBar", "setMinMaxStepSize(%d --> %d)", new Object[]{Integer.valueOf(r4), Integer.valueOf(this.f)});
        if (this.q == false) goto L11;
        u(getProgressStart(), getProgressEnd());
        return;
    }

    public void setOnRangeSeekBarChangeListener(a r1) {
        this.T = r1;
    }

    @Override // android.view.View
    public void setPressed(boolean r2) {
        if (r2 == true) goto L4;
        this.v0 = WhichThumb.None;
    L4:
        super.setPressed(r2);
    }

    public void setSplitTrack(boolean r1) {
        this.n0 = r1;
        invalidate();
    }

    public void setStepSize(int r4) {
        m.l("RangeSeekBar", "setStepSize(%d)", new Object[]{Integer.valueOf(r4)});
        this.a0 = r4;
        setMinMaxStepSize(getMinMapStepSize());
        u(getProgressStart(), getProgressEnd());
    }

    public void setThumbOffset(int r1) {
        this.W = r1;
        invalidate();
    }

    public void setThumbTintList(@Nullable ColorStateList r1) {
        this.f0 = r1;
        this.j0 = true;
        D();
    }

    public void setThumbTintMode(@Nullable PorterDuff.Mode r1) {
        this.h0 = r1;
        this.k0 = true;
        D();
    }

    public void setTickMark(Drawable r5) {
        Drawable r0 = this.e0;
        if (r0 == null) goto L5;
        r0.setCallback(null);
    L5:
        this.e0 = r5;
        if (r5 == null) goto L17;
        setProgressOffset(0);
        r5.setCallback(this);
        if (r5.isStateful() == false) goto L10;
        r5.setState(getDrawableState());
    L10:
        int r1 = r5.getIntrinsicWidth();
        int r2 = r5.getIntrinsicHeight();
        int r3 = 1;
        if (r1 < 0) goto L13;
        int r4 = r1 / 2;
    L14:
        if (r2 < 0) goto L16;
        r3 = r2 / 2;
    L16:
        r5.setBounds(-r4, -r3, r4, r3);
        F();
        goto L17
    L13:
        r4 = 1;
    L17:
        invalidate();
    }

    public void setTickMarkTintList(@Nullable ColorStateList r1) {
        this.g0 = r1;
        this.l0 = true;
        F();
    }

    public void setTickMarkTintMode(@Nullable PorterDuff.Mode r1) {
        this.i0 = r1;
        this.m0 = true;
        F();
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    synchronized boolean v(int r8, int r9, boolean r10, boolean r11) {
        monitor-enter(this);
        int r0 = this.a0;     // Catch: Throwable -> L35
        if (r0 <= 1) goto L17;
        int r1 = r8 % r0;     // Catch: Throwable -> L35
        if (r1 > 0) goto L8;
    L11:
        int r2 = r9 % r0;     // Catch: Throwable -> L35
        if (r2 <= 0) goto L17;
        if ((r2 / r0) <= 0.5d) goto L16;
        r9 = r9 + (r0 - r2);     // Catch: Throwable -> L35
        goto L17
    L16:
        r9 = r9 - r2;     // Catch: Throwable -> L35
        goto L17
    L8:
        if ((r1 / r0) <= 0.5d) goto L10;
        r8 = r8 + (r0 - r1);     // Catch: Throwable -> L35
        goto L11
    L10:
        r8 = r8 - r1;     // Catch: Throwable -> L35
    L17:
        int r3 = this.g;     // Catch: Throwable -> L35
        if (r3 == (-1)) goto L20;
    L27:
        if (r3 == (-1)) goto L29;
        r8 = b.b(r8, 0, r3);     // Catch: Throwable -> L35
    L29:
        int r4 = this.h;     // Catch: Throwable -> L35
        if (r4 == (-1)) goto L32;
        r9 = b.b(r9, r4, getMax());     // Catch: Throwable -> L35
    L32:
        boolean r12 = super.v(r8, r9, r10, r11);     // Catch: Throwable -> L35
        monitor-exit(this);
        return r12;
    L20:
        if (this.h != (-1)) goto L27;
        int r5 = this.f;     // Catch: Throwable -> L35
        if (r5 == 0) goto L32;
        if ((r9 - r8) >= r5) goto L32;
        r9 = getMinMapStepSize() + r8;     // Catch: Throwable -> L35
    L35:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar, android.view.View
    protected boolean verifyDrawable(@NonNull Drawable r2) {
        if (r2 != this.c0) goto L5;
    L12:
        return true;
    L5:
        if (r2 == this.d0) goto L12;
        if (r2 == this.e0) goto L12;
        if (super.verifyDrawable(r2) == true) goto L12;
        return false;
    }

    @Override // com.yy.weight.rangebar.RangeProgressBar
    public void w(int r1, int r2) {
        super.w(r1, r2);
        if (this.q == false) goto L6;
        u(getProgressStart(), getProgressEnd());
        return;
    }
}
