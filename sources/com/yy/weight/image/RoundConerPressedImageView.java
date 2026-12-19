package com.yy.weight.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.PressedRecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes10.dex */
public class RoundConerPressedImageView extends PressedRecycleImageView {
    private static final ImageView.ScaleType C = null;
    private static final Bitmap.Config D = null;
    private boolean A;
    private RectF B;
    private final RectF n;
    private final RectF o;
    private final Matrix p;
    private final Paint q;
    private final Paint r;
    private int s;
    private int t;
    private Bitmap u;
    private BitmapShader v;
    private int w;
    private int x;
    private int y;
    private boolean z;

    static {
        C = ImageView.ScaleType.CENTER_CROP;
        D = Bitmap.Config.ARGB_8888;
    }

    public RoundConerPressedImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
        this.m = getContext().getResources().getDrawable(R.drawable.pressed_recycle_round_corner_pressed_selector);
        this.z = true;
        if (this.A == false) goto L6;
        p();
        this.A = false;
        return;
    }

    public RoundConerPressedImageView(Context r5, AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.n = new RectF();
        this.o = new RectF();
        this.p = new Matrix();
        this.q = new Paint();
        this.r = new Paint();
        this.s = -16777216;
        this.t = 0;
        this.y = (int) w0.b(4.0f, getContext());
        this.B = new RectF();
        super.setScaleType(C);
        this.m = getContext().getResources().getDrawable(R.drawable.pressed_recycle_round_corner_pressed_selector);
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{R.attr.border_color, R.attr.border_radius, R.attr.border_width}, r7, 0);
        this.t = r8.getDimensionPixelSize(2, 0);
        this.s = r8.getColor(0, -16777216);
        r8.recycle();
        this.z = true;
        if (this.A == false) goto L6;
        p();
        this.A = false;
        return;
    }

    private Bitmap o(Drawable r7) {
        if (r7 != null) goto L6;
        return null;
    L6:
        if ((r7 instanceof BitmapDrawable) == true) goto L8;
        Bitmap r1 = g.m(r7);
        if (r1 == null) goto L13;
        return r1;
    L13:
        if ((r7 instanceof TransitionDrawable) == true) goto L32;
    L30:
    L29:
        return null;
    L24:
        if ((r7 instanceof ColorDrawable) == false) goto L26;
        Bitmap r2 = b.a(1, 1, D);     // Catch: OutOfMemoryError -> L29
    L27:
        Canvas r3 = new Canvas(r2);     // Catch: OutOfMemoryError -> L29
        r7.setBounds(0, 0, r3.getWidth(), r3.getHeight());     // Catch: OutOfMemoryError -> L29
        r7.draw(r3);     // Catch: OutOfMemoryError -> L29
        return r2;
    L26:
        r2 = b.a(r7.getIntrinsicWidth(), r7.getIntrinsicHeight(), D);     // Catch: OutOfMemoryError -> L29
        goto L27
    L32:
        Drawable r4 = ((TransitionDrawable) r7).getDrawable(1);     // Catch: Exception -> L21
        if ((r4 instanceof BitmapDrawable) == true) goto L17;
        Bitmap r5 = g.m(r4);     // Catch: Exception -> L21
        if (r5 == null) goto L30;
        return r5;
    L17:
        return ((BitmapDrawable) r4).getBitmap();
    L21:
        e = move-exception;
        m.c(this, "Get TransitionDrawable error.", e, new Object[0]);
        goto L30
    L8:
        return ((BitmapDrawable) r7).getBitmap();
    }

    private void p() {
        boolean r1 = true;
        if (this.z == true) goto L6;
        this.A = true;
        return;
    L6:
        Bitmap r0 = this.u;
        if (r0 != null) goto L9;
    L13:
        Object[] r2 = new Object[1];
        if (this.u == null) goto L17;
        r1 = false;
    L17:
        r2[0] = Boolean.valueOf(r1);
        m.d("RoundConerPressedImageView", "setup bmp == null: %b", r2);
        return;
    L9:
        if (r0.isRecycled() == true) goto L13;
        Bitmap r3 = this.u;
        Shader.TileMode r4 = Shader.TileMode.CLAMP;
        this.v = new BitmapShader(r3, r4, r4);
        this.q.setAntiAlias(true);
        this.q.setShader(this.v);
        this.r.setStyle(Paint.Style.STROKE);
        this.r.setAntiAlias(true);
        this.r.setColor(this.s);
        this.r.setStrokeWidth(this.t);
        this.x = this.u.getHeight();
        this.w = this.u.getWidth();
        this.o.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF r5 = this.n;
        int r6 = this.t;
        r5.set(r6, r6, this.o.width() - this.t, this.o.height() - this.t);
        q();
        invalidate();
    }

    private void q() {
        this.p.set(null);
        float r2 = 0.0f;
        if ((this.w * this.n.height()) <= (this.n.width() * this.x)) goto L5;
        float r0 = this.n.height() / this.x;
        r2 = (this.n.width() - (this.w * r0)) * 0.5f;
        float r1 = 0.0f;
    L6:
        this.p.setScale(r0, r0);
        Matrix r3 = this.p;
        int r4 = this.t;
        r3.postTranslate(((int) (r2 + 0.5f)) + r4, ((int) (r1 + 0.5f)) + r4);
        this.v.setLocalMatrix(this.p);
        return;
    L5:
        r0 = this.n.width() / this.w;
        r1 = (this.n.height() - (this.x * r0)) * 0.5f;
        goto L6
    }

    public int getBorderColor() {
        return this.s;
    }

    public int getBorderWidth() {
        return this.t;
    }

    public int getRoundConerRadius() {
        return this.y;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return C;
    }

    @Override // com.yy.base.imageloader.view.PressedRecycleImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
    L9:
        th = move-exception;
        m.e(this, th);
        return;
    L3:
        if (getDrawable() != null) goto L5;
        return;
    L5:
        this.B.set(0.0f, 0.0f, getWidth(), getHeight());     // Catch: Throwable -> L9
        RectF r0 = this.B;     // Catch: Throwable -> L9
        int r1 = this.y;     // Catch: Throwable -> L9
        r5.drawRoundRect(r0, r1, r1, this.q);     // Catch: Throwable -> L9
        if (this.t == 0) goto L14;
        RectF r2 = this.B;     // Catch: Throwable -> L9
        int r3 = this.y;     // Catch: Throwable -> L9
        r5.drawRoundRect(r2, r3, r3, this.r);     // Catch: Throwable -> L9
        return;
    }

    @Override // com.yy.base.imageloader.view.PressedRecycleImageView, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        p();
    }

    public void setBorderColor(int r2) {
        if (r2 != this.s) goto L5;
        return;
    L5:
        this.s = r2;
        this.r.setColor(r2);
        invalidate();
    }

    public void setBorderWidth(int r2) {
        if (r2 != this.t) goto L5;
        return;
    L5:
        this.t = r2;
        p();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        this.u = r1;
        p();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        super.setImageDrawable(r2);
        this.u = o(r2);
        p();
        if (r2 == null) goto L5;
        return;
    L5:
        if (k() == false) goto L9;
        this.v = null;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        this.u = o(getDrawable());
        p();
    }

    public void setRoundConerRadius(int r2) {
        if (r2 != this.y) goto L5;
        return;
    L5:
        this.y = r2;
        p();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r4) {
        if (r4 != C) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(p1.p("ScaleType %s not supported.", new Object[]{r4}));
    }
}
