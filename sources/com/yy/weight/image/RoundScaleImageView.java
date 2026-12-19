package com.yy.weight.image;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.b;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes10.dex */
public class RoundScaleImageView extends RecycleImageView {
    private int m;
    private int n;
    private int o;
    private Paint p;
    private Paint q;
    private int r;
    private BitmapShader s;
    private int t;
    private RectF u;
    private int v;
    private boolean w;
    private Paint x;

    public RoundScaleImageView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.m = 1;
        this.o = 15;
        q(r2, r3);
    }

    public RoundScaleImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = 1;
        this.o = 15;
        q(r1, r2);
    }

    private int n(boolean r1) {
        return r1 ? 1 : 0;
    }

    private Bitmap o(Drawable r6) {
        if ((r6 instanceof BitmapDrawable) == false) goto L10;
        BitmapDrawable r0 = (BitmapDrawable) r6;
        if (r0.getBitmap() == null) goto L10;
        if (r0.getBitmap().isRecycled() == true) goto L10;
        return r0.getBitmap();
    L10:
        boolean r1 = r6 instanceof NinePatchDrawable;
        if (r1 == false) goto L13;
        int r2 = getWidth();
    L14:
        if (r1 == false) goto L16;
        int r3 = getHeight();
    L17:
        if (r2 > 0) goto L19;
        r2 = getMeasuredWidth();
    L19:
        if (r3 > 0) goto L21;
        r3 = getMeasuredHeight();
    L21:
        if (r2 <= 0) goto L26;
        if (r3 <= 0) goto L28;
        Bitmap r4 = b.a(r2, r3, Bitmap.Config.ARGB_8888);
        Canvas r5 = new Canvas(r4);
        r6.setBounds(0, 0, r2, r3);
        r6.draw(r5);
        return r4;
    L28:
        return null;
    L26:
        return null;
    L16:
        r3 = r6.getIntrinsicHeight();
        goto L17
    L13:
        r2 = r6.getIntrinsicWidth();
        goto L14
    }

    private void p(Canvas r8, RectF r9, int r10, int r11, Paint r12) {
        int r13 = r10 ^ 15;
        if ((r13 & 1) == 0) goto L6;
        float r5 = r11;
        r8.drawRect(0.0f, 0.0f, r5, r5, r12);
    L6:
        if ((r13 & 2) == 0) goto L9;
        float r4 = r9.right;
        float r6 = r11;
        r8.drawRect(r4 - r6, 0.0f, r4, r6, r12);
    L9:
        if ((r13 & 4) == 0) goto L12;
        float r7 = r9.bottom;
        float r14 = r11;
        r8.drawRect(0.0f, r7 - r14, r14, r7, r12);
    L12:
        if ((r13 & 8) == 0) goto L15;
        float r3 = r9.right;
        float r15 = r11;
        float r16 = r9.bottom;
        r8.drawRect(r3 - r15, r16 - r15, r3, r16, r12);
        return;
    }

    private void q(Context r5, AttributeSet r6) {
        this.p = new Paint();
        Paint r0 = new Paint();
        this.q = r0;
        r0.setAntiAlias(true);
        this.p.setAntiAlias(true);
        if (r6 == null) goto L6;
        TypedArray r7 = r5.obtainStyledAttributes(r6, new int[]{R.attr.borderRadius, R.attr.cornerBottomLeft, R.attr.cornerBottomRight, R.attr.cornerTopLeft, R.attr.cornerTopRight, R.attr.type});
        this.n = r7.getDimensionPixelSize(0, w0.d(4.0f));
        this.m = r7.getInt(5, 1);
        r(r7.getBoolean(3, true), r7.getBoolean(4, true), r7.getBoolean(1, true), r7.getBoolean(2, true));
        r7.recycle();
        return;
    }

    private void s() {
        Drawable r0 = getDrawable();
        if (r0 != null) goto L5;
        return;
    L5:
        Bitmap r1 = o(r0);
        if (r1 != null) goto L8;
    L16:
        boolean r2 = true;
        Object[] r3 = new Object[1];
        if (r1 == null) goto L20;
        r2 = false;
    L20:
        r3[0] = Boolean.valueOf(r2);
        m.d("RoundScaleImageView", "setUpShader bmp == null: %b", r3);
        return;
    L8:
        if (r1.isRecycled() == true) goto L16;
        Shader.TileMode r4 = Shader.TileMode.CLAMP;
        BitmapShader r5 = new BitmapShader(r1, r4, r4);
        this.s = r5;
        if ((r0 instanceof NinePatchDrawable) == true) goto L14;
        r5.setLocalMatrix(getImageMatrix());
    L14:
        this.p.setShader(this.s);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r11) {
        if (this.w == false) goto L5;
    L11:
        this.q.setColor(this.v);
    L12:
        Paint r0 = this.q;
    L13:
        this.x = r0;
        if (this.m != 1) goto L18;
        RectF r1 = this.u;
        if (r1 == null) goto L18;
        int r2 = this.n;
        r11.drawRoundRect(r1, r2, r2, this.x);
        p(r11, this.u, this.o, this.n, this.x);
        return;
    L18:
        int r3 = this.r;
        r11.drawCircle(r3, r3, r3, this.x);
        return;
    L5:
        if (getDrawable() == null) goto L11;
        if ((getDrawable() instanceof ColorDrawable) == false) goto L10;
        this.q.setColor(((ColorDrawable) getDrawable()).getColor());
        goto L12
    L10:
        s();
        r0 = this.p;
        goto L13
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (this.m != 0) goto L6;
        int r3 = Math.min(getMeasuredWidth(), getMeasuredHeight());
        this.t = r3;
        this.r = r3 / 2;
        setMeasuredDimension(r3, r3);
        return;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof Bundle) == false) goto L5;
        Bundle r3 = (Bundle) r2;
        super.onRestoreInstanceState(r3.getParcelable("state_instance"));
        this.m = r3.getInt("state_type");
        this.n = r3.getInt("state_border_radius");
        return;
    L5:
        super.onRestoreInstanceState(r2);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        r0.putParcelable("state_instance", super.onSaveInstanceState());
        r0.putInt("state_type", this.m);
        r0.putInt("state_border_radius", this.n);
        return r0;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        if (this.m != 1) goto L6;
        this.u = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        return;
    }

    public void r(boolean r4, boolean r5, boolean r6, boolean r7) {
        if (e0.i() == false) goto L5;
        r5 = r4;
        r4 = r5;
        r7 = r6;
        r6 = r7;
    L5:
        int r8 = ((n(r4) | (n(r5) << 1)) | (n(r6) << 2)) | (n(r7) << 3);
        if (this.o == r8) goto L9;
        this.o = r8;
        requestLayout();
        return;
    }

    public void setBorderPxRadius(int r2) {
        if (this.n == r2) goto L6;
        this.n = r2;
        invalidate();
        return;
    }

    public void setBorderRadius(int r2) {
        int r3 = w0.d(r2);
        if (this.n == r3) goto L6;
        this.n = r3;
        invalidate();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r2) {
        this.w = false;
        super.setImageBitmap(r2);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        this.w = false;
        super.setImageDrawable(r2);
        if (r2 == null) goto L5;
        return;
    L5:
        if (k() == false) goto L9;
        this.s = null;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r2) {
        this.w = false;
        super.setImageResource(r2);
    }

    public void setLoadingColor(int r2) {
        this.w = true;
        this.v = r2;
        invalidate();
    }

    public void setType(int r2) {
        if (this.m == r2) goto L10;
        this.m = r2;
        if (r2 == 1) goto L8;
        if (r2 == 0) goto L8;
        this.m = 0;
    L8:
        requestLayout();
        return;
    }
}
