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
public class RoundImageView extends RecycleImageView {
    private Paint A;
    private int m;
    private int n;
    private int o;
    private Paint p;
    private Paint q;
    private int r;
    private Matrix s;
    private BitmapShader t;
    private int u;
    private RectF v;
    private float w;
    private float x;
    private int y;
    private boolean z;

    public RoundImageView(Context r2) {
        super(r2);
        this.m = 1;
        this.o = 15;
        q(r2, null);
    }

    public RoundImageView(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.m = 1;
        this.o = 15;
        q(r2, r3);
    }

    public RoundImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = 1;
        this.o = 15;
        q(r1, r2);
    }

    private int n(boolean r1) {
        return r1 ? 1 : 0;
    }

    private Bitmap o(Drawable r7) {
        if ((r7 instanceof BitmapDrawable) == false) goto L11;
        BitmapDrawable r0 = (BitmapDrawable) r7;
        if (r0.getBitmap() != null) goto L7;
    L10:
        boolean r1 = true;
    L12:
        boolean r2 = r7 instanceof NinePatchDrawable;
        if (r2 == false) goto L15;
        int r3 = getWidth();
    L16:
        if (r2 == false) goto L18;
        int r4 = getHeight();
    L19:
        if (r3 > 0) goto L21;
        r3 = getMeasuredWidth();
    L21:
        if (r4 > 0) goto L23;
        r4 = getMeasuredHeight();
    L23:
        if (r3 <= 0) goto L35;
        if (r4 > 0) goto L27;
        return null;
    L27:
        if (isInEditMode() == false) goto L29;
        Bitmap r5 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
    L30:
        Canvas r6 = new Canvas(r5);
        r7.setBounds(0, 0, r3, r4);
        if (r1 == false) goto L33;
        return r5;
    L33:
        r7.draw(r6);
        return r5;
    L29:
        r5 = b.a(r3, r4, Bitmap.Config.ARGB_8888);
        goto L30
    L35:
        return null;
    L18:
        r4 = r7.getIntrinsicHeight();
        goto L19
    L15:
        r3 = r7.getIntrinsicWidth();
        goto L16
    L7:
        if (r0.getBitmap().isRecycled() == true) goto L10;
        return r0.getBitmap();
    L11:
        r1 = false;
        goto L12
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
        this.s = new Matrix();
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
        boolean r2 = true;
        if (r1 != null) goto L8;
    L21:
        Object[] r3 = new Object[1];
        if (r1 == null) goto L25;
        r2 = false;
    L25:
        r3[0] = Boolean.valueOf(r2);
        m.d("RoundImageView", "setUpShader bmp == null: %b", r3);
        return;
    L8:
        if (r1.isRecycled() == true) goto L21;
        Shader.TileMode r4 = Shader.TileMode.CLAMP;
        this.t = new BitmapShader(r1, r4, r4);
        int r5 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int r6 = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int r7 = this.m;
        float r8 = 1.0f;
        if (r7 != 0) goto L13;
        r8 = (this.u * 1.0f) / Math.min(r1.getWidth(), r1.getHeight());
    L16:
        if ((r0 instanceof NinePatchDrawable) == true) goto L19;
        this.s.setScale(r8, r8);
        float r9 = (r6 - (r1.getHeight() * r8)) * this.x;
        this.s.postTranslate((r5 - (r1.getWidth() * r8)) * this.w, r9);
        this.t.setLocalMatrix(this.s);
    L19:
        this.p.setShader(this.t);
        return;
    L13:
        if (r7 != 1) goto L16;
        r8 = Math.max((getWidth() * 1.0f) / r1.getWidth(), (getHeight() * 1.0f) / r1.getHeight());
        goto L16
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r11) {
        if (this.z == false) goto L5;
    L11:
        this.q.setColor(this.y);
    L12:
        Paint r0 = this.q;
    L13:
        this.A = r0;
        if (this.m != 1) goto L18;
        RectF r1 = this.v;
        if (r1 == null) goto L18;
        int r2 = this.n;
        r11.drawRoundRect(r1, r2, r2, this.A);
        p(r11, this.v, this.o, this.n, this.A);
        return;
    L18:
        int r3 = this.r;
        r11.drawCircle(r3, r3, r3, this.A);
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
        this.u = r3;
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
        this.v = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        return;
    }

    public void r(boolean r4, boolean r5, boolean r6, boolean r7) {
        if (isInEditMode() == false) goto L5;
    L7:
        int r8 = ((n(r4) | (n(r5) << 1)) | (n(r6) << 2)) | (n(r7) << 3);
        if (this.o == r8) goto L11;
        this.o = r8;
        requestLayout();
        return;
    L11:
        return;
    L5:
        if (e0.i() == false) goto L7;
        r5 = r4;
        r4 = r5;
        r7 = r6;
        r6 = r7;
        goto L7
    }

    public void setBorderPxRadius(int r2) {
        if (this.n == r2) goto L6;
        this.n = r2;
        invalidate();
        return;
    }

    public void setBorderRadius(int r2) {
        if (this.n == r2) goto L6;
        this.n = r2;
        invalidate();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r2) {
        this.z = false;
        super.setImageBitmap(r2);
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageDrawable(Drawable r2) {
        this.z = false;
        super.setImageDrawable(r2);
        if (r2 == null) goto L5;
        return;
    L5:
        if (k() == false) goto L9;
        this.t = null;
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView
    public void setImageResource(int r2) {
        this.z = false;
        super.setImageResource(r2);
    }

    public void setLoadingColor(int r2) {
        this.z = true;
        this.y = r2;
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
