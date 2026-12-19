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
import androidx.annotation.ColorInt;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes10.dex */
public class RoundConerImageView extends RecycleImageView {
    private static final ImageView.ScaleType B = null;
    private static final Bitmap.Config C = null;
    protected RectF A;
    private final RectF m;
    private final RectF n;
    private final Matrix o;
    protected final Paint p;
    protected final Paint q;
    private int r;
    protected int s;
    private Bitmap t;
    private BitmapShader u;
    private int v;
    private int w;
    protected int x;
    private boolean y;
    private boolean z;

    static {
        B = ImageView.ScaleType.CENTER_CROP;
        C = Bitmap.Config.ARGB_8888;
    }

    public RoundConerImageView(Context r2) {
        super(r2);
        this.m = new RectF();
        this.n = new RectF();
        this.o = new Matrix();
        this.p = new Paint();
        this.q = new Paint();
        this.r = -16777216;
        this.s = 0;
        this.x = 4;
        this.A = new RectF();
        this.y = true;
        if (this.z == false) goto L6;
        o();
        this.z = false;
        return;
    }

    public RoundConerImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
        this.y = true;
        if (this.z == false) goto L6;
        o();
        this.z = false;
        return;
    }

    public RoundConerImageView(Context r5, AttributeSet r6, int r7) {
        super(r5, r6, r7);
        this.m = new RectF();
        this.n = new RectF();
        this.o = new Matrix();
        this.p = new Paint();
        this.q = new Paint();
        this.r = -16777216;
        this.s = 0;
        this.x = 4;
        this.A = new RectF();
        super.setScaleType(B);
        TypedArray r8 = r5.obtainStyledAttributes(r6, new int[]{R.attr.border_color, R.attr.border_radius, R.attr.border_width}, r7, 0);
        this.s = r8.getDimensionPixelSize(2, 0);
        this.x = r8.getDimensionPixelSize(1, 4);
        this.r = r8.getColor(0, -16777216);
        r8.recycle();
        this.y = true;
        if (this.z == false) goto L6;
        o();
        this.z = false;
        return;
    }

    private Bitmap n(Drawable r7) {
        if (r7 != null) goto L6;
        return null;
    L6:
        if ((r7 instanceof BitmapDrawable) == false) goto L10;
        return ((BitmapDrawable) r7).getBitmap();
    L10:
        if (isInEditMode() == false) goto L12;
        return null;
    L12:
        Bitmap r1 = g.m(r7);
        if (r1 == null) goto L16;
        return r1;
    L16:
        if ((r7 instanceof TransitionDrawable) == false) goto L34;
        Drawable r2 = ((TransitionDrawable) r7).getDrawable(1);     // Catch: Exception -> L24
        if ((r2 instanceof BitmapDrawable) == true) goto L20;
        Bitmap r3 = g.m(r2);     // Catch: Exception -> L24
        if (r3 == null) goto L34;
        return r3;
    L20:
        return ((BitmapDrawable) r2).getBitmap();
    L24:
        e = move-exception;
        m.c(this, "Get TransitionDrawable error.", e, new Object[0]);
    L34:
    L32:
        return null;
    L27:
        if ((r7 instanceof ColorDrawable) == false) goto L29;
        Bitmap r4 = b.a(1, 1, C);     // Catch: OutOfMemoryError -> L32
    L30:
        Canvas r5 = new Canvas(r4);     // Catch: OutOfMemoryError -> L32
        r7.setBounds(0, 0, r5.getWidth(), r5.getHeight());     // Catch: OutOfMemoryError -> L32
        r7.draw(r5);     // Catch: OutOfMemoryError -> L32
        return r4;
    L29:
        r4 = b.a(r7.getIntrinsicWidth(), r7.getIntrinsicHeight(), C);     // Catch: OutOfMemoryError -> L32
        goto L30
    }

    private void o() {
        boolean r1 = true;
        if (this.y == true) goto L6;
        this.z = true;
        return;
    L6:
        Bitmap r0 = this.t;
        if (r0 == null) goto L14;
        if (r0.isRecycled() == true) goto L14;
        Bitmap r2 = this.t;
        Shader.TileMode r3 = Shader.TileMode.CLAMP;
        this.u = new BitmapShader(r2, r3, r3);
        this.p.setAntiAlias(true);
        this.p.setShader(this.u);
        this.q.setStyle(getBorderPaintStyle());
        this.q.setAntiAlias(true);
        this.q.setColor(this.r);
        this.q.setStrokeWidth(this.s);
        this.w = this.t.getHeight();
        this.v = this.t.getWidth();
        this.n.set(0.0f, 0.0f, getWidth(), getHeight());
        RectF r4 = this.m;
        int r5 = this.s;
        r4.set(r5, r5, this.n.width() - this.s, this.n.height() - this.s);
        p();
        invalidate();
        return;
    L14:
        if (com.yy.base.g.f == false) goto L21;
        Object[] r6 = new Object[1];
        if (this.t == null) goto L19;
        r1 = false;
    L19:
        r6[0] = Boolean.valueOf(r1);
        m.l("RCImageView", "setup mBitmap == null: %b", r6);
        return;
    }

    private void p() {
        this.o.set(null);
        float r2 = 0.0f;
        if ((this.v * this.m.height()) <= (this.m.width() * this.w)) goto L5;
        float r0 = this.m.height() / this.w;
        r2 = (this.m.width() - (this.v * r0)) * 0.5f;
        float r1 = 0.0f;
    L6:
        this.o.setScale(r0, r0);
        Matrix r3 = this.o;
        int r4 = this.s;
        r3.postTranslate(((int) (r2 + 0.5f)) + r4, ((int) (r1 + 0.5f)) + r4);
        this.u.setLocalMatrix(this.o);
        return;
    L5:
        r0 = this.m.width() / this.v;
        r1 = (this.m.height() - (this.w * r0)) * 0.5f;
        goto L6
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    public int getBorderColor() {
        return this.r;
    }

    protected Paint.Style getBorderPaintStyle() {
        return Paint.Style.STROKE;
    }

    public int getBorderWidth() {
        return this.s;
    }

    public int getRoundConerRadius() {
        return this.x;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return B;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r7) {
    L9:
        th = move-exception;
        m.e(this, th);
        return;
    L3:
        if (getDrawable() != null) goto L5;
        return;
    L5:
        this.A.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());     // Catch: Throwable -> L9
        RectF r0 = this.A;     // Catch: Throwable -> L9
        int r1 = this.x;     // Catch: Throwable -> L9
        r7.drawRoundRect(r0, r1, r1, this.p);     // Catch: Throwable -> L9
        if (this.s == 0) goto L14;
        RectF r2 = this.A;     // Catch: Throwable -> L9
        int r3 = this.x;     // Catch: Throwable -> L9
        r7.drawRoundRect(r2, r3, r3, this.q);     // Catch: Throwable -> L9
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        o();
    }

    public void setBorderColor(@ColorInt int r2) {
        if (r2 != this.r) goto L5;
        return;
    L5:
        this.r = r2;
        this.q.setColor(r2);
        invalidate();
    }

    public void setBorderWidth(int r2) {
        if (r2 != this.s) goto L5;
        return;
    L5:
        this.s = r2;
        o();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        this.t = r1;
        o();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        super.setImageDrawable(r2);
        this.t = n(r2);
        o();
        if (r2 == null) goto L5;
        return;
    L5:
        if (k() == false) goto L9;
        this.u = null;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        this.t = n(getDrawable());
        o();
    }

    public void setRoundConerRadius(int r2) {
        if (r2 != this.x) goto L5;
        return;
    L5:
        this.x = r2;
        o();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r4) {
        if (r4 != B) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(p1.p("ScaleType %s not supported.", new Object[]{r4}));
    }
}
