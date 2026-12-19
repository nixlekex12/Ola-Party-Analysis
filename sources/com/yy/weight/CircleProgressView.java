package com.yy.weight;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.utils.w0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes10.dex */
public class CircleProgressView extends ProgressBar {
    private Paint A;
    private Paint B;
    private int C;
    private int D;
    private c E;
    ValueAnimator.AnimatorUpdateListener F;
    private ValueAnimator a;
    private int b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private float i;
    private String j;
    private String k;
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean t;
    private RectF u;
    private RectF v;
    private int w;
    private Paint x;
    private Paint y;
    private Paint z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProgressStyle {
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ CircleProgressView a;

        a(CircleProgressView r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            int r3 = ((Integer) r2.getAnimatedValue()).intValue();
            this.a.setProgress(r3);
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        int a;
        int b;
        int c;
        final /* synthetic */ CircleProgressView d;

        b(CircleProgressView r1, int r2) {
            this.d = r1;
            this.b = 1;
            this.c = -1;
            this.a = r2;
        }

        public void a(int r1) {
            this.a = r1;
            this.b = 1;
            this.c = -1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r5) {
            float r0 = r5.getAnimatedFraction();
            int r6 = ((Integer) r5.getAnimatedValue()).intValue();
            int r1 = (int) (r0 * 100.0f);
            if (r1 == 0) goto L5;
            if (r1 == 1) goto L5;
        L6:
            int r2 = this.b;
            if (r2 != this.a) goto L12;
            if (this.c == r1) goto L14;
            this.d.setProgress(r6);
            this.b = 1;
        L14:
            this.c = r1;
            if (r1 != 100) goto L18;
            this.d.setProgress(100);
            return;
        L18:
            return;
        L12:
            if (this.c == r1) goto L14;
            this.b = r2 + 1;
        L5:
            this.d.setProgress(r6);
            goto L6
        }
    }

    public interface c {
        void a(int r1);
    }

    public CircleProgressView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public CircleProgressView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.b = w0.d(2.0f);
        this.c = w0.d(2.0f);
        this.d = Color.parseColor("#108ee9");
        this.f = Color.parseColor("#FFD3D6DA");
        this.g = w0.d(14.0f);
        this.h = Color.parseColor("#108ee9");
        this.j = "%";
        this.k = "";
        this.l = true;
        this.n = w0.d(20.0f);
        this.q = 0;
        this.r = w0.d(1.0f);
        this.w = w0.d(1.0f);
        this.F = new a(this);
        f(r2);
        e();
    }

    private void a(Canvas r10) {
        r10.save();
        r10.translate(this.C / 2, this.D / 2);
        r10.drawArc(this.u, 0.0f, 360.0f, false, this.B);
        float r0 = ((getProgress() * 1.0f) / getMax()) * 360.0f;
        r10.drawArc(this.v, this.o, r0, true, this.z);
        if (r0 == 360.0f) goto L5;
        r10.drawArc(this.v, r0 + this.o, 360.0f - r0, true, this.y);
    L5:
        r10.restore();
    }

    private void b(Canvas r12) {
        r12.save();
        r12.translate(this.C / 2, this.D / 2);
        float r0 = (getProgress() * 1.0f) / getMax();
        int r1 = this.n;
        float r2 = (float) ((Math.acos((r1 - (r0 * (r1 * 2))) / r1) * 180.0d) / 3.141592653589793d);
        float r8 = r2 * 2.0f;
        int r3 = this.n;
        this.u = new RectF(-r3, -r3, r3, r3);
        this.y.setStyle(Paint.Style.FILL);
        r12.drawArc(this.u, r2 + 90.0f, 360.0f - r8, false, this.y);
        r12.rotate(180.0f);
        this.z.setStyle(Paint.Style.FILL);
        r12.drawArc(this.u, 270.0f - r2, r8, false, this.z);
        r12.rotate(180.0f);
        if (this.l == false) goto L6;
        String r4 = this.k + getProgress() + this.j;
        r12.drawText(r4, (-this.x.measureText(r4)) / 2.0f, (-(this.x.descent() + this.x.ascent())) / 2.0f, this.x);
        return;
    }

    private void c(Canvas r13) {
        r13.save();
        r13.translate(this.C / 2, this.D / 2);
        if (this.t == false) goto L6;
        r13.drawCircle(0.0f, 0.0f, this.n - (Math.min(this.b, this.c) / 2), this.A);
    L6:
        if (this.l == false) goto L8;
        String r0 = this.k + getProgress() + this.j;
        r13.drawText(r0, (-this.x.measureText(r0)) / 2.0f, (-(this.x.descent() + this.x.ascent())) / 2.0f, this.x);
    L8:
        float r5 = ((getProgress() * 1.0f) / getMax()) * 360.0f;
        if (r5 == 360.0f) goto L11;
        r13.drawArc(this.u, r5 + this.o, 360.0f - r5, false, this.y);
    L11:
        r13.drawArc(this.u, this.o, r5, false, this.z);
        r13.restore();
    }

    private void e() {
        Paint r0 = new Paint();
        this.x = r0;
        r0.setColor(this.h);
        this.x.setStyle(Paint.Style.FILL);
        this.x.setTextSize(this.g);
        this.x.setTextSkewX(this.i);
        this.x.setAntiAlias(true);
        Paint r1 = new Paint();
        this.y = r1;
        r1.setColor(this.f);
        Paint r2 = this.y;
        if (this.q != 2) goto L5;
        Paint.Style r3 = Paint.Style.FILL;
    L6:
        r2.setStyle(r3);
        this.y.setAntiAlias(true);
        this.y.setStrokeWidth(this.c);
        Paint r4 = new Paint();
        this.z = r4;
        r4.setColor(this.d);
        Paint r5 = this.z;
        if (this.q != 2) goto L9;
        Paint.Style r6 = Paint.Style.FILL;
    L10:
        r5.setStyle(r6);
        this.z.setAntiAlias(true);
        Paint r7 = this.z;
        if (this.m == false) goto L13;
        Paint.Cap r8 = Paint.Cap.ROUND;
    L14:
        r7.setStrokeCap(r8);
        this.z.setStrokeWidth(this.b);
        if (this.t == false) goto L18;
        Paint r9 = new Paint();
        this.A = r9;
        r9.setStyle(Paint.Style.FILL);
        this.A.setAntiAlias(true);
        this.A.setColor(this.p);
    L18:
        if (this.q != 2) goto L21;
        Paint r10 = new Paint();
        this.B = r10;
        r10.setStyle(Paint.Style.STROKE);
        this.B.setColor(this.s);
        this.B.setStrokeWidth(this.w);
        this.B.setAntiAlias(true);
        return;
    L21:
        return;
    L13:
        r8 = Paint.Cap.BUTT;
        goto L14
    L9:
        r6 = Paint.Style.STROKE;
        goto L10
    L5:
        r3 = Paint.Style.STROKE;
        goto L6
    }

    private void f(AttributeSet r8) {
        TypedArray r9 = getContext().obtainStyledAttributes(r8, new int[]{R.attr.innerBackgroundColor, R.attr.innerPadding, R.attr.innerProgressColor, R.attr.outerColor, R.attr.outerSize, R.attr.progressNormalColor, R.attr.progressNormalSize, R.attr.progressNormalWidth, R.attr.progressOuterColor, R.attr.progressRadius, R.attr.progressReachColor, R.attr.progressReachSize, R.attr.progressReachWidth, R.attr.progressStartArc, R.attr.progressStyle, R.attr.progressTextColor, R.attr.progressTextOffset, R.attr.progressTextPrefix, R.attr.progressTextSize, R.attr.progressTextSkewX, R.attr.progressTextSuffix, R.attr.progressTextVisible, R.attr.radius, R.attr.reachCapRound});
        this.q = r9.getInt(14, 0);
        this.c = (int) r9.getDimension(6, this.c);
        this.f = r9.getColor(5, this.f);
        this.b = (int) r9.getDimension(11, this.b);
        this.d = r9.getColor(10, this.d);
        this.g = (int) r9.getDimension(18, this.g);
        this.h = r9.getColor(15, this.h);
        this.i = r9.getDimension(19, 0.0f);
        if (r9.hasValue(20) == false) goto L6;
        this.j = r9.getString(20);
    L6:
        if (r9.hasValue(17) == false) goto L8;
        this.k = r9.getString(17);
    L8:
        this.l = r9.getBoolean(21, this.l);
        this.n = (int) r9.getDimension(9, this.n);
        int r3 = this.n;
        this.u = new RectF(-r3, -r3, r3, r3);
        int r0 = this.q;
        if (r0 == 0) goto L19;
        if (r0 != 1) goto L12;
        this.b = 0;
        this.c = 0;
        this.w = 0;
    L22:
        r9.recycle();
        return;
    L12:
        if (r0 != 2) goto L22;
        this.o = r9.getInt(13, 0) + 270;
        this.r = (int) r9.getDimension(1, this.r);
        this.s = r9.getColor(8, this.d);
        this.w = (int) r9.getDimension(4, this.w);
        this.b = 0;
        this.c = 0;
        if (r9.hasValue(5) == true) goto L17;
        this.f = 0;
    L17:
        int r1 = (this.n - (this.w / 2)) - this.r;
        float r2 = -r1;
        float r4 = r1;
        this.v = new RectF(r2, r2, r4, r4);
        goto L22
    L19:
        this.m = r9.getBoolean(23, true);
        this.o = r9.getInt(13, 0) + 270;
        if (r9.hasValue(0) == false) goto L22;
        this.p = r9.getColor(0, Color.argb(0, 0, 0, 0));
        this.t = true;
        goto L22
    }

    public void d() {
        ValueAnimator r0 = this.a;
        if (r0 == null) goto L6;
        r0.end();
        return;
    }

    public void g(long r2) {
        j(0, r2);
    }

    public int getInnerBackgroundColor() {
        return this.p;
    }

    public int getInnerPadding() {
        return this.r;
    }

    public int getNormalBarColor() {
        return this.f;
    }

    public int getNormalBarSize() {
        return this.c;
    }

    public int getOuterColor() {
        return this.s;
    }

    public int getOuterSize() {
        return this.w;
    }

    public int getProgressStyle() {
        return this.q;
    }

    public int getRadius() {
        return this.n;
    }

    public int getReachBarColor() {
        return this.d;
    }

    public int getReachBarSize() {
        return this.b;
    }

    public int getStartArc() {
        return this.o;
    }

    public int getTextColor() {
        return this.h;
    }

    public String getTextPrefix() {
        return this.k;
    }

    public int getTextSize() {
        return this.g;
    }

    public float getTextSkewX() {
        return this.i;
    }

    public String getTextSuffix() {
        return this.j;
    }

    public void h(int r3, int r4, long r5) {
        d();
        if (this.a != null) goto L5;
        ValueAnimator r6 = h.ofInt(new int[]{r3, r4});
        this.a = r6;
        r6.addUpdateListener(this.F);
        this.a.setDuration(r5);
    L5:
        this.a.start();
    }

    public void i(int r3, int r4, long r5, int r7) {
        d();
        ValueAnimator r6 = h.ofInt(new int[]{r3, r4});
        this.a = r6;
        r6.setDuration(r5);
        b r8 = new b(this, r7);
        r8.a(r7);
        this.a.addUpdateListener(r8);
        this.a.start();
    }

    @Override // android.view.View
    public void invalidate() {
        e();
        super.invalidate();
    }

    public void j(int r2, long r3) {
        h(r2, getProgress(), r3);
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas r3) {
        monitor-enter(this);
        int r0 = this.q;     // Catch: Throwable -> L15
        if (r0 != 0) goto L6;
        c(r3);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L6:
        if (r0 != 1) goto L8;
        b(r3);     // Catch: Throwable -> L15
        goto L13
    L8:
        if (r0 != 2) goto L13;
        a(r3);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int r7, int r8) {
        monitor-enter(this);
        int r0 = Math.max(this.b, this.c);     // Catch: Throwable -> L17
        int r1 = Math.max(r0, this.w);     // Catch: Throwable -> L17
        int r2 = this.q;     // Catch: Throwable -> L17
        int r3 = 0;
        if (r2 != 0) goto L6;
        int r4 = ((getPaddingTop() + getPaddingBottom()) + Math.abs(this.n * 2)) + r0;     // Catch: Throwable -> L17
        int r5 = r0 + ((getPaddingLeft() + getPaddingRight()) + Math.abs(this.n * 2));     // Catch: Throwable -> L17
    L13:
        int r6 = r4;
        r3 = r5;
        int r9 = r6;
    L14:
        this.C = View.resolveSize(r3, r7);     // Catch: Throwable -> L17
        int r10 = View.resolveSize(r9, r8);     // Catch: Throwable -> L17
        this.D = r10;     // Catch: Throwable -> L17
        setMeasuredDimension(this.C, r10);     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L6:
        if (r2 == 1) goto L10;
        if (r2 == 2) goto L9;
        r9 = 0;
        goto L14
    L9:
        r4 = ((getPaddingTop() + getPaddingBottom()) + Math.abs(this.n * 2)) + r1;     // Catch: Throwable -> L17
        int r11 = (getPaddingLeft() + getPaddingRight()) + Math.abs(this.n * 2);     // Catch: Throwable -> L17
    L11:
        r5 = r11 + r1;     // Catch: Throwable -> L17
        goto L13
    L10:
        r4 = (getPaddingTop() + getPaddingBottom()) + Math.abs(this.n * 2);     // Catch: Throwable -> L17
        r11 = getPaddingLeft() + getPaddingRight();     // Catch: Throwable -> L17
        r1 = Math.abs(this.n * 2);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    public void setInnerBackgroundColor(int r1) {
        this.p = r1;
        invalidate();
    }

    public void setInnerPadding(int r3) {
        int r4 = w0.d(r3);
        this.r = r4;
        int r0 = (this.n - (this.w / 2)) - r4;
        float r1 = -r0;
        float r2 = r0;
        this.v = new RectF(r1, r1, r2, r2);
        invalidate();
    }

    public void setNormalBarColor(int r1) {
        this.f = r1;
        invalidate();
    }

    public void setNormalBarSize(int r1) {
        this.c = w0.d(r1);
        invalidate();
    }

    public void setOuterColor(int r1) {
        this.s = r1;
        invalidate();
    }

    public void setOuterSize(int r1) {
        this.w = w0.d(r1);
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int r2) {
        monitor-enter(this);
        super.setProgress(r2);     // Catch: Throwable -> L8
        c r0 = this.E;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.a(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void setProgressListener(c r1) {
        this.E = r1;
    }

    public void setProgressStyle(int r1) {
        this.q = r1;
        invalidate();
    }

    public void setRadius(int r1) {
        this.n = w0.d(r1);
        invalidate();
    }

    public void setReachBarColor(int r1) {
        this.d = r1;
        invalidate();
    }

    public void setReachBarSize(int r1) {
        this.b = w0.d(r1);
        invalidate();
    }

    public void setReachCapRound(boolean r1) {
        this.m = r1;
        invalidate();
    }

    public void setStartArc(int r1) {
        this.o = r1;
        invalidate();
    }

    public void setTextColor(int r1) {
        this.h = r1;
        invalidate();
    }

    public void setTextPrefix(String r1) {
        this.k = r1;
        invalidate();
    }

    public void setTextSize(int r1) {
        this.g = w0.d(r1);
        invalidate();
    }

    public void setTextSkewX(float r1) {
        this.i = r1;
        invalidate();
    }

    public void setTextSuffix(String r1) {
        this.j = r1;
        invalidate();
    }

    public void setTextVisible(boolean r1) {
        this.l = r1;
        invalidate();
    }
}
