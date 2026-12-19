package com.yy.weight.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.bumptech.glide.c;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes10.dex */
public class CircleImageView extends RecycleImageView {
    private static final ImageView.ScaleType D = null;
    private static final Bitmap.Config E = null;
    private boolean A;
    private boolean B;
    private boolean C;
    private final RectF m;
    private final RectF n;
    private final Matrix o;
    private final Paint p;
    private final Paint q;
    public PaintFlagsDrawFilter r;
    private int s;
    private int t;
    private Bitmap u;
    private BitmapShader v;
    private int w;
    private int x;
    private float y;
    private float z;

    public static class RoundPressImageView extends RoundImageView {
        public Drawable B;

        public RoundPressImageView(Context r1, AttributeSet r2) {
            super(r1, r2);
            t();
        }

        public RoundPressImageView(Context r1, AttributeSet r2, int r3) {
            super(r1, r2, r3);
            t();
        }

        private void t() {
            Drawable r0 = getContext().getResources().getDrawable(R.drawable.pressed_recycle_round_corner_pressed_selector);
            this.B = r0;
            r0.setCallback(this);
            if (this.B.isStateful() == false) goto L6;
            this.B.setState(getDrawableState());
            return;
        }

        @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
        public boolean closeAutoRecycleDrawables() {
            return true;
        }

        @Override // com.yy.base.memoryrecycle.views.YYImageView, android.view.View
        public void draw(Canvas r2) {
            super.draw(r2);     // Catch: Throwable -> L4
            this.B.draw(r2);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            m.e(this, th);
        }

        @Override // android.widget.ImageView, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            Drawable r0 = this.B;
            if (r0 != null) goto L5;
        L7:
            invalidate();
            return;
        L5:
            if (r0.isStateful() == false) goto L7;
            this.B.setState(getDrawableState());
            goto L7
        }

        @Override // com.yy.weight.image.RoundImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
        public /* bridge */ /* synthetic */ String getWindowName() {
            return e.b(this);
        }

        @Override // com.yy.weight.image.RoundImageView, android.view.View
        protected void onSizeChanged(int r1, int r2, int r3, int r4) {
            super.onSizeChanged(r1, r2, r3, r4);
            this.B.setBounds(0, 0, r1, r2);
        }

        @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView, android.view.View
        public void setVisibility(int r3) {
            super.setVisibility(r3);
            Drawable r0 = this.B;
            if (r0 != null) goto L5;
            return;
        L5:
            if (r3 != 0) goto L7;
            boolean r4 = true;
        L8:
            r0.setVisible(r4, false);
            return;
        L7:
            r4 = false;
            goto L8
        }
    }

    static {
        D = ImageView.ScaleType.CENTER_CROP;
        E = Bitmap.Config.ARGB_8888;
    }

    public CircleImageView(Context r3) {
        super(r3);
        this.m = new RectF();
        this.n = new RectF();
        this.o = new Matrix();
        this.p = new Paint();
        this.q = new Paint();
        this.r = new PaintFlagsDrawFilter(0, 3);
        this.s = -16777216;
        this.t = 0;
        this.C = true;
        this.A = true;
        if (this.B == false) goto L6;
        o();
        this.B = false;
        return;
    }

    public CircleImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
        this.A = true;
        if (this.B == false) goto L6;
        o();
        this.B = false;
        return;
    }

    public CircleImageView(Context r6, AttributeSet r7, int r8) {
        super(r6, r7, r8);
        this.m = new RectF();
        this.n = new RectF();
        this.o = new Matrix();
        this.p = new Paint();
        this.q = new Paint();
        this.r = new PaintFlagsDrawFilter(0, 3);
        this.s = -16777216;
        this.t = 0;
        this.C = true;
        super.setScaleType(D);
        TypedArray r9 = r6.obtainStyledAttributes(r7, new int[]{R.attr.border_color, R.attr.border_radius, R.attr.border_width}, r8, 0);
        this.t = r9.getDimensionPixelSize(2, 0);
        this.s = r9.getColor(0, -16777216);
        r9.recycle();
        this.A = true;
        if (this.B == false) goto L6;
        o();
        this.B = false;
        return;
    }

    private Bitmap n(Drawable r10) {
        if (r10 != null) goto L6;
        return null;
    L6:
        if ((r10 instanceof BitmapDrawable) == false) goto L10;
        this.C = false;
        return ((BitmapDrawable) r10).getBitmap();
    L10:
        if (isInEditMode() == true) goto L14;
        Bitmap r1 = g.m(r10);
        if (r1 == null) goto L15;
        return r1;
    L15:
        boolean r5 = true;
        if ((r10 instanceof TransitionDrawable) == false) goto L27;
        Drawable r3 = ((TransitionDrawable) r10).getDrawable(1);     // Catch: Exception -> L24
        if ((r3 instanceof BitmapDrawable) == true) goto L20;
        r1 = g.m(r3);     // Catch: Exception -> L24
        if (r1 == null) goto L27;
        return r1;
    L20:
        return ((BitmapDrawable) r3).getBitmap();
    L24:
        e = move-exception;
        m.c("CircleImageView", "Get TransitionDrawable error.", e, new Object[0]);
    L27:
        if (this.C == false) goto L35;
        Bitmap r4 = this.u;
        if (r4 == null) goto L35;
        if (r4.isRecycled() == true) goto L35;
        if (isInEditMode() == true) goto L35;
        c.d(getContext()).g().b(this.u);
    L35:
        this.C = true;
    L66:
        return null;
    L38:
        if ((r10 instanceof ColorDrawable) == false) goto L51;
        if (isInEditMode() == true) goto L48;
        r1 = c.d(getContext()).g().d(1, 1, E);     // Catch: OutOfMemoryError -> L66
        if (m.o() == true) goto L48;
        Object[] r6 = new Object[1];     // Catch: OutOfMemoryError -> L66
        if (r1 == null) goto L46;
        boolean r7 = true;
    L47:
        r6[0] = Boolean.valueOf(r7);     // Catch: OutOfMemoryError -> L66
        m.b("CircleImageView", "getBitmapFromDrawable reuse bitmap %b", r6);     // Catch: OutOfMemoryError -> L66
        goto L48
    L46:
        r7 = false;
    L48:
        if (r1 != null) goto L64;
        r1 = b.a(1, 1, E);     // Catch: OutOfMemoryError -> L66
    L64:
        Canvas r8 = new Canvas(r1);     // Catch: OutOfMemoryError -> L66
        r10.setBounds(0, 0, r8.getWidth(), r8.getHeight());     // Catch: OutOfMemoryError -> L66
        r10.draw(r8);     // Catch: OutOfMemoryError -> L66
        return r1;
    L51:
        if (r10.getIntrinsicWidth() >= 0) goto L54;
        return null;
    L54:
        if (isInEditMode() == true) goto L62;
        r1 = c.d(getContext()).g().d(r10.getIntrinsicWidth(), r10.getIntrinsicHeight(), E);     // Catch: OutOfMemoryError -> L66
        if (m.o() == true) goto L62;
        Object[] r9 = new Object[1];     // Catch: OutOfMemoryError -> L66
        if (r1 != null) goto L61;
        r5 = false;
    L61:
        r9[0] = Boolean.valueOf(r5);     // Catch: OutOfMemoryError -> L66
        m.b("CircleImageView", "getBitmapFromDrawable reuse bitmap %b", r9);     // Catch: OutOfMemoryError -> L66
    L62:
        if (r1 != null) goto L64;
        r1 = b.a(r10.getIntrinsicWidth(), r10.getIntrinsicHeight(), E);     // Catch: OutOfMemoryError -> L66
        goto L64
    L14:
        r1 = null;
        goto L15
    }

    private void o() {
        if (this.A == true) goto L6;
        this.B = true;
        return;
    L6:
        Bitmap r0 = this.u;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.isRecycled() == true) goto L14;
        Bitmap r2 = this.u;
        Shader.TileMode r3 = Shader.TileMode.CLAMP;
        this.v = new BitmapShader(r2, r3, r3);
        this.p.setAntiAlias(true);
        this.p.setShader(this.v);
        this.q.setStyle(Paint.Style.STROKE);
        this.q.setAntiAlias(true);
        this.q.setColor(this.s);
        this.q.setStrokeWidth(this.t);
        this.x = this.u.getHeight();
        this.w = this.u.getWidth();
        this.n.set(0.0f, 0.0f, getWidth(), getHeight());
        this.z = Math.min((this.n.height() - this.t) / 2.0f, (this.n.width() - this.t) / 2.0f);
        RectF r1 = this.m;
        int r4 = this.t;
        r1.set(r4, r4, this.n.width() - this.t, this.n.height() - this.t);
        this.y = Math.min(this.m.height() / 2.0f, this.m.width() / 2.0f);
        p();
        invalidate();
        return;
    }

    private void p() {
        this.o.set(null);
        float r2 = 0.0f;
        if ((this.w * this.m.height()) <= (this.m.width() * this.x)) goto L5;
        float r0 = this.m.height() / this.x;
        r2 = (this.m.width() - (this.w * r0)) * 0.5f;
        float r1 = 0.0f;
    L6:
        this.o.setScale(r0, r0);
        Matrix r3 = this.o;
        int r4 = this.t;
        r3.postTranslate(((int) (r2 + 0.5f)) + r4, ((int) (r1 + 0.5f)) + r4);
        this.v.setLocalMatrix(this.o);
        return;
    L5:
        r0 = this.m.width() / this.w;
        r1 = (this.m.height() - (this.x * r0)) * 0.5f;
        goto L6
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    public int getBorderColor() {
        return this.s;
    }

    public int getBorderWidth() {
        return this.t;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return D;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
    L13:
        th = move-exception;
        m.e(this, th);
        return;
    L3:
        if (getDrawable() == null) goto L10;
        Bitmap r0 = this.u;     // Catch: Throwable -> L13
        if (r0 == null) goto L10;
        if (r0.isRecycled() == true) goto L10;
        r5.setDrawFilter(this.r);     // Catch: Throwable -> L13
        r5.drawCircle(getWidth() / 2, getHeight() / 2, this.y, this.p);     // Catch: Throwable -> L13
    L10:
        if (this.t == 0) goto L18;
        r5.drawCircle(getWidth() / 2, getHeight() / 2, this.z, this.q);     // Catch: Throwable -> L13
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        o();
    }

    public void setBorderColor(int r2) {
        if (r2 != this.s) goto L5;
        return;
    L5:
        this.s = r2;
        this.q.setColor(r2);
        invalidate();
    }

    public void setBorderWidth(int r2) {
        if (r2 != this.t) goto L5;
        return;
    L5:
        this.t = r2;
        o();
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        this.u = r1;
        o();
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        super.setImageDrawable(r2);
        this.u = n(r2);
        o();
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
        this.u = n(getDrawable());
        o();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType r4) {
        if (r4 != D) goto L6;
        return;
    L6:
        throw new IllegalArgumentException(p1.p("ScaleType %s not supported.", new Object[]{r4}));
    }
}
