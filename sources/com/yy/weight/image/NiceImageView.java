package com.yy.weight.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes10.dex */
public class NiceImageView extends RecycleImageView {
    private int A;
    private int B;
    private float C;
    private float[] D;
    private float[] E;
    private RectF F;
    private RectF G;
    private RectF H;
    private Paint I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private Path f1018J;
    private Path K;
    private Context m;
    private boolean n;
    private boolean o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int w;
    private int x;
    private int y;
    private Xfermode z;

    public NiceImageView(Context r2) {
        this(r2, null);
    }

    public NiceImageView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NiceImageView(Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.q = -1;
        this.s = -1;
        this.m = r2;
        int r0 = 0;
        TypedArray r5 = r2.obtainStyledAttributes(r3, new int[]{R.attr.corner_bottom_left_radius, R.attr.corner_bottom_right_radius, R.attr.corner_radius, R.attr.corner_top_left_radius, R.attr.corner_top_right_radius, R.attr.inner_border_color, R.attr.inner_border_width, R.attr.is_circle, R.attr.is_cover_src, R.attr.mask_color, R.attr.outer_border_color, R.attr.outer_border_width}, 0, 0);
    L4:
        if (r0 >= r5.getIndexCount()) goto L41;
        int r6 = r5.getIndex(r0);
        if (r6 != 8) goto L9;
        this.o = r5.getBoolean(r6, this.o);
    L40:
        r0 = r0 + 1;
        goto L4
    L9:
        if (r6 != 7) goto L12;
        this.n = r5.getBoolean(r6, this.n);
        goto L40
    L12:
        if (r6 != 11) goto L15;
        this.p = r5.getDimensionPixelSize(r6, this.p);
        goto L40
    L15:
        if (r6 != 10) goto L18;
        this.q = r5.getColor(r6, this.q);
        goto L40
    L18:
        if (r6 != 6) goto L21;
        this.r = r5.getDimensionPixelSize(r6, this.r);
        goto L40
    L21:
        if (r6 != 5) goto L24;
        this.s = r5.getColor(r6, this.s);
        goto L40
    L24:
        if (r6 != 2) goto L27;
        this.t = r5.getDimensionPixelSize(r6, this.t);
        goto L40
    L27:
        if (r6 != 3) goto L30;
        this.u = r5.getDimensionPixelSize(r6, this.u);
        goto L40
    L30:
        if (r6 != 4) goto L32;
        this.v = r5.getDimensionPixelSize(r6, this.v);
        goto L40
    L32:
        if (r6 != 0) goto L35;
        this.w = r5.getDimensionPixelSize(r6, this.w);
        goto L40
    L35:
        if (r6 != 1) goto L38;
        this.x = r5.getDimensionPixelSize(r6, this.x);
        goto L40
    L38:
        if (r6 != 9) goto L40;
        this.y = r5.getColor(r6, this.y);
        goto L40
    L41:
        r5.recycle();
        if (e0.i() == false) goto L44;
        int r7 = this.u;
        this.u = this.v;
        this.v = r7;
        int r8 = this.w;
        this.w = this.x;
        this.x = r8;
    L44:
        this.D = new float[8];
        this.E = new float[8];
        this.H = new RectF();
        this.F = new RectF();
        this.G = new RectF();
        this.I = new Paint();
        this.f1018J = new Path();
        if (Build.VERSION.SDK_INT > 27) goto L47;
        this.z = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    L48:
        n();
        p();
        return;
    L47:
        this.z = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.K = new Path();
        goto L48
    }

    private void n() {
        if (this.n == false) goto L5;
        return;
    L5:
        int r2 = 0;
        if (this.t <= 0) goto L10;
    L7:
        float[] r1 = this.D;
        if (r2 >= r1.length) goto L13;
        int r4 = this.t;
        r1[r2] = r4;
        this.E[r2] = r4 - (this.p / 2.0f);
        r2 = r2 + 1;
        goto L7
    L13:
        return;
    L10:
        float[] r3 = this.D;
        int r5 = this.u;
        float r6 = r5;
        r3[1] = r6;
        r3[0] = r6;
        int r7 = this.v;
        float r8 = r7;
        r3[3] = r8;
        r3[2] = r8;
        int r9 = this.x;
        float r10 = r9;
        r3[5] = r10;
        r3[4] = r10;
        int r11 = this.w;
        float r13 = r11;
        r3[7] = r13;
        r3[6] = r13;
        float[] r12 = this.E;
        int r14 = this.p;
        float r15 = r5 - (r14 / 2.0f);
        r12[1] = r15;
        r12[0] = r15;
        float r16 = r7 - (r14 / 2.0f);
        r12[3] = r16;
        r12[2] = r16;
        float r17 = r9 - (r14 / 2.0f);
        r12[5] = r17;
        r12[4] = r17;
        float r18 = r11 - (r14 / 2.0f);
        r12[7] = r18;
        r12[6] = r18;
    }

    private void o(boolean r1) {
        if (r1 == false) goto L4;
        this.t = 0;
    L4:
        n();
        u();
        invalidate();
    }

    private void p() {
        if (this.n == true) goto L6;
        this.r = 0;
        return;
    }

    private void q(Canvas r11) {
        if (this.n == false) goto L10;
        int r0 = this.p;
        if (r0 <= 0) goto L7;
        r(r11, r0, this.q, this.C - (r0 / 2.0f));
    L7:
        int r1 = this.r;
        if (r1 <= 0) goto L14;
        r(r11, r1, this.s, (this.C - this.p) - (r1 / 2.0f));
        return;
    L14:
        return;
    L10:
        int r6 = this.p;
        if (r6 <= 0) goto L16;
        s(r11, r6, this.q, this.H, this.D);
        return;
    }

    private void r(Canvas r3, int r4, int r5, float r6) {
        t(r4, r5);
        this.f1018J.addCircle(this.A / 2.0f, this.B / 2.0f, r6, Path.Direction.CCW);
        r3.drawPath(this.f1018J, this.I);
    }

    private void s(Canvas r1, int r2, int r3, RectF r4, float[] r5) {
        t(r2, r3);
        this.f1018J.addRoundRect(r4, r5, Path.Direction.CCW);
        r1.drawPath(this.f1018J, this.I);
    }

    private void t(int r2, int r3) {
        this.f1018J.reset();
        this.I.setStrokeWidth(r2);
        this.I.setColor(r3);
        this.I.setStyle(Paint.Style.STROKE);
    }

    private void u() {
        if (this.n == true) goto L6;
        RectF r0 = this.H;
        int r1 = this.p;
        r0.set(r1 / 2.0f, r1 / 2.0f, this.A - (r1 / 2.0f), this.B - (r1 / 2.0f));
        return;
    }

    private void v() {
        if (this.n == false) goto L5;
        float r0 = Math.min(this.A, this.B) / 2.0f;
        this.C = r0;
        RectF r2 = this.F;
        int r3 = this.A;
        int r5 = this.B;
        r2.set((r3 / 2.0f) - r0, (r5 / 2.0f) - r0, (r3 / 2.0f) + r0, (r5 / 2.0f) + r0);
        return;
    L5:
        this.F.set(0.0f, 0.0f, this.A, this.B);
        if (this.o == false) goto L8;
        this.F = this.H;
    L8:
        this.G.set(this.F);
        this.G.inset(-1.0f, -1.0f);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r9) {
        r9.saveLayer(this.F, null, 31);
        if (this.o == true) goto L5;
        int r0 = this.A;
        int r3 = this.p;
        int r5 = this.r;
        int r7 = this.B;
        r9.scale((((r0 - (r3 * 2)) - (r5 * 2)) * 1.0f) / r0, (((r7 - (r3 * 2)) - (r5 * 2)) * 1.0f) / r7, r0 / 2.0f, r7 / 2.0f);
    L5:
        super.onDraw(r9);
        this.I.reset();
        this.f1018J.reset();
        if (this.n == false) goto L8;
        this.f1018J.addCircle(this.A / 2.0f, this.B / 2.0f, this.C, Path.Direction.CCW);
    L9:
        this.I.setAntiAlias(true);
        this.I.setStyle(Paint.Style.FILL);
        this.I.setXfermode(this.z);
        if (Build.VERSION.SDK_INT > 27) goto L12;
        r9.drawPath(this.f1018J, this.I);
    L13:
        this.I.setXfermode(null);
        int r1 = this.y;
        if (r1 == 0) goto L16;
        this.I.setColor(r1);
        r9.drawPath(this.f1018J, this.I);
    L16:
        r9.restore();
        q(r9);
        return;
    L12:
        this.K.addRect(this.G, Path.Direction.CCW);
        this.K.op(this.f1018J, Path.Op.DIFFERENCE);
        r9.drawPath(this.K, this.I);
        this.K.reset();
        goto L13
    L8:
        this.f1018J.addRoundRect(this.F, this.E, Path.Direction.CCW);
        goto L9
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.A = r1;
        this.B = r2;
        u();
        v();
    }

    public void setBorderColor(@ColorInt int r1) {
        this.q = r1;
        invalidate();
    }

    public void setBorderWidth(float r1) {
        this.p = w0.d(r1);
        o(false);
    }

    public void setCornerBottomLeftRadius(int r1) {
        this.w = r1;
        o(true);
    }

    public void setCornerBottomRightRadius(int r1) {
        this.x = r1;
        o(true);
    }

    public void setCornerRadius(int r1) {
        this.t = r1;
        o(false);
    }

    public void setCornerTopLeftRadius(int r1) {
        this.u = r1;
        o(true);
    }

    public void setCornerTopRightRadius(int r1) {
        this.v = r1;
        o(true);
    }

    public void setInnerBorderColor(@ColorInt int r1) {
        this.s = r1;
        invalidate();
    }

    public void setInnerBorderWidth(int r1) {
        this.r = w0.d(r1);
        p();
        invalidate();
    }

    public void setMaskColor(@ColorInt int r1) {
        this.y = r1;
        invalidate();
    }
}
