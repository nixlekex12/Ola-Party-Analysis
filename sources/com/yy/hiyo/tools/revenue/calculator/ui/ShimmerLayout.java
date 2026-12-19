package com.yy.hiyo.tools.revenue.calculator.ui;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import com.google.android.gms.common.ConnectionResult;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes9.dex */
public class ShimmerLayout extends YYFrameLayout {
    private int a;
    private Rect b;
    private Paint c;
    private ValueAnimator d;
    private Bitmap f;
    private Bitmap g;
    private Canvas h;
    private boolean i;
    private boolean j;
    private boolean k;
    private int l;
    private int m;
    private int n;
    private float o;
    private float p;
    private ViewTreeObserver.OnPreDrawListener q;
    private Animator.AnimatorListener r;

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int a;
        final /* synthetic */ int b;
        final /* synthetic */ ShimmerLayout c;

        a(ShimmerLayout r1, int r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r3) {
            ShimmerLayout.jc(this.c, this.a + ((Integer) r3.getAnimatedValue()).intValue());
            if ((ShimmerLayout.hc(this.c) + this.b) < 0) goto L6;
            this.c.invalidate();
            return;
        }
    }

    public ShimmerLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ShimmerLayout(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        setWillNotDraw(false);
        TypedArray r5 = r2.getTheme().obtainStyledAttributes(r3, new int[]{R.attr.shimmer_angle, R.attr.shimmer_animation_duration, R.attr.shimmer_auto_start, R.attr.shimmer_color, R.attr.shimmer_gradient_center_color_width, R.attr.shimmer_mask_width, R.attr.shimmer_reverse_animation}, 0, 0);
        this.n = r5.getInteger(0, 20);     // Catch: Throwable -> L10
        this.l = r5.getInteger(1, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);     // Catch: Throwable -> L10
        this.m = r5.getColor(3, Ac(R.color.shimmer_color));     // Catch: Throwable -> L10
        this.k = r5.getBoolean(2, false);     // Catch: Throwable -> L10
        this.o = r5.getFloat(5, 0.5f);     // Catch: Throwable -> L10
        this.p = r5.getFloat(4, 0.1f);     // Catch: Throwable -> L10
        this.i = r5.getBoolean(6, false);     // Catch: Throwable -> L10
        r5.recycle();
        setMaskWidth(this.o);
        setGradientCenterColorWidth(this.p);
        setShimmerAngle(this.n);
        xc();
        if (this.k == true) goto L7;
        return;
    L7:
        if (getVisibility() != 0) goto L16;
        Jc();
        return;
    L16:
        return;
    L10:
        th = move-exception;
        r5.recycle();
        throw th;
    }

    private int Ac(int r3) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return androidx.core.content.c.a(getContext(), r3);
    L7:
        return getResources().getColor(r3);
    }

    private /* synthetic */ boolean Bc() {
        post(new g(this));
        return true;
    }

    private int Cc(int r4) {
        return Color.argb(0, Color.red(r4), Color.green(r4), Color.blue(r4));
    }

    private void Ec() {
        this.h = null;
        Bitmap r1 = this.g;
        if (r1 == null) goto L6;
        r1.recycle();
        this.g = null;
        return;
    }

    private void Fc() {
        if (this.j == false) goto L6;
        Ic();
        Jc();
        return;
    }

    private void Ic() {
        ValueAnimator r0 = this.d;
        if (r0 == null) goto L5;
        r0.end();
        this.d.removeAllUpdateListeners();
    L5:
        this.d = null;
        this.c = null;
        this.j = false;
        Ec();
    }

    public static /* synthetic */ boolean gc(ShimmerLayout r0) {
        return r0.Bc();
    }

    private float[] getGradientColorDistribution() {
        float[] r0 = {0.0f, 0.5f - (r1 / 2.0f), (r1 / 2.0f) + 0.5f, 1.0f};
        float r1 = this.p;
        return r0;
    }

    private Bitmap getMaskBitmap() {
        if (this.g != null) goto L6;
        this.g = pc(this.b.width(), getHeight());
    L6:
        return this.g;
    }

    private Animator getShimmerAnimation() {
        ValueAnimator r0 = this.d;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.b != null) goto L8;
        this.b = lc();
    L8:
        int r1 = getWidth();
        if (getWidth() <= this.b.width()) goto L11;
        int r2 = -r1;
    L12:
        int r3 = this.b.width();
        int r4 = r1 - r2;
        if (this.i == false) goto L15;
        ValueAnimator r5 = h.ofInt(new int[]{r4, 0});
    L16:
        this.d = r5;
        com.yy.base.ani.a.c(r5, this, "");
        this.d.setDuration(this.l);
        this.d.setRepeatCount(-1);
        Animator.AnimatorListener r6 = this.r;
        if (r6 == null) goto L19;
        this.d.addListener(r6);
    L19:
        this.d.addUpdateListener(new a(this, r2, r3));
        return this.d;
    L15:
        r5 = h.ofInt(new int[]{0, r4});
        goto L16
    L11:
        r2 = -this.b.width();
        goto L12
    }

    static /* synthetic */ int hc(ShimmerLayout r0) {
        return r0.a;
    }

    static /* synthetic */ int jc(ShimmerLayout r0, int r1) {
        r0.a = r1;
        return r1;
    }

    private Rect lc() {
        return new Rect(0, 0, mc(), getHeight());
    }

    private int mc() {
        return (int) ((((double) ((getWidth() / 2) * this.o)) / Math.cos(Math.toRadians(Math.abs(this.n)))) + (((double) getHeight()) * Math.tan(Math.toRadians(Math.abs(this.n)))));
    }

    private Bitmap pc(int r2, int r3) {
        return com.yy.base.memoryrecycle.b.a(r2, r3, Bitmap.Config.ALPHA_8);
    L4:
        System.gc();
        return null;
    }

    private void qc() {
        if (this.c == null) goto L5;
        return;
    L5:
        Cc(this.m);
        float r0 = (getWidth() / 2) * this.o;
        if (this.n < 0) goto L8;
        float r5 = getHeight();
    L9:
        float r6 = ((float) Math.cos(Math.toRadians(this.n))) * r0;
        float r7 = r5 + (((float) Math.sin(Math.toRadians(this.n))) * r0);
        int r1 = this.m;
        LinearGradient r2 = new LinearGradient(0.0f, r5, r6, r7, new int[]{Ac(R.color.transparent), r1, r1, Ac(R.color.transparent)}, getGradientColorDistribution(), Shader.TileMode.CLAMP);
        Bitmap r3 = this.f;
        Shader.TileMode r4 = Shader.TileMode.CLAMP;
        ComposeShader r8 = new ComposeShader(r2, new BitmapShader(r3, r4, r4), PorterDuff.Mode.DST_IN);
        Paint r9 = new Paint();
        this.c = r9;
        r9.setAntiAlias(true);
        this.c.setDither(true);
        this.c.setFilterBitmap(true);
        this.c.setShader(r8);
        return;
    L8:
        r5 = 0.0f;
        goto L9
    }

    private void uc(Canvas r4) {
        super.dispatchDraw(r4);
        Bitmap r0 = getMaskBitmap();
        this.f = r0;
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.h != null) goto L8;
        this.h = new Canvas(this.f);
    L8:
        this.h.drawColor(0, PorterDuff.Mode.CLEAR);
        this.h.save();
        this.h.translate(-this.a, 0.0f);
        super.dispatchDraw(this.h);
        this.h.restore();
        wc(r4);
        this.f = null;
    }

    private void wc(Canvas r9) {
        qc();
        r9.save();
        r9.translate(this.a, 0.0f);
        Rect r0 = this.b;
        r9.drawRect(r0.left, 0.0f, r0.width(), this.b.height(), this.c);
        r9.restore();
    }

    private void xc() {
    }

    public void Jc() {
        if (this.j == false) goto L6;
        return;
    L6:
        if (getWidth() != 0) goto L11;
        if (this.q != null) goto L15;
        this.q = new f(this);
        getViewTreeObserver().addOnPreDrawListener(this.q);
        return;
    L15:
        return;
    L11:
        if (this.q == null) goto L13;
        getViewTreeObserver().removeOnPreDrawListener(this.q);
    L13:
        this.j = true;
        getShimmerAnimation().start();
    }

    public void Kc() {
        if (this.q == null) goto L5;
        getViewTreeObserver().removeOnPreDrawListener(this.q);
    L5:
        Ic();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r2) {
        if (this.j == true) goto L5;
    L10:
        super.dispatchDraw(r2);
        return;
    L5:
        if (getWidth() <= 0) goto L10;
        if (getHeight() <= 0) goto L10;
        uc(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Ic();
        super.onDetachedFromWindow();
    }

    public void setAnimationListener(Animator.AnimatorListener r1) {
        this.r = r1;
    }

    public void setAnimationReversed(boolean r1) {
        this.i = r1;
        Fc();
    }

    public void setGradientCenterColorWidth(float r4) {
        if (r4 <= 0.0f) goto L9;
        if (1.0f <= r4) goto L9;
        this.p = r4;
        Fc();
        return;
    L9:
        throw new IllegalArgumentException(String.format("gradientCenterColorWidth value must be higher than %d and less than %d", new Object[]{(byte) 0, (byte) 1}));
    }

    public void setMaskWidth(float r4) {
        if (r4 <= 0.0f) goto L9;
        if (1.0f < r4) goto L9;
        this.o = r4;
        Fc();
        return;
    L9:
        throw new IllegalArgumentException(String.format("maskWidth value must be higher than %d and less or equal to %d", new Object[]{(byte) 0, (byte) 1}));
    }

    public void setShimmerAngle(int r5) {
        if (r5 < (-45)) goto L8;
        if (45 < r5) goto L8;
        this.n = r5;
        Fc();
        return;
    L8:
        throw new IllegalArgumentException(String.format("shimmerAngle value must be between %d and %d", new Object[]{(byte) -45, (byte) 45}));
    }

    public void setShimmerAnimationDuration(int r1) {
        this.l = r1;
        Fc();
    }

    public void setShimmerColor(int r1) {
        this.m = r1;
        Fc();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L5;
        Kc();
        return;
    L5:
        if (this.k == false) goto L9;
        Jc();
        return;
    }
}
