package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

/* JADX INFO: loaded from: classes2.dex */
public class TTRoundRectImageView extends PAGImageView {
    private final Matrix Jd;
    private final RectF NB;
    private int icD;
    private final Paint pvs;
    private BitmapShader sUS;
    private int vG;

    public TTRoundRectImageView(Context r2) {
        this(r2, null);
    }

    public TTRoundRectImageView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTRoundRectImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.icD = 25;
        this.vG = 25;
        this.NB = new RectF();
        Paint r4 = new Paint();
        this.pvs = r4;
        r4.setAntiAlias(true);
        r4.setFilterBitmap(true);
        this.Jd = new Matrix();
    }

    private Bitmap pvs(Drawable r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof BitmapDrawable) == false) goto L10;
        return ((BitmapDrawable) r6).getBitmap();
    L10:
        if (r6.getIntrinsicWidth() > 0) goto L12;
        int r0 = getWidth();
    L14:
        if (r6.getIntrinsicHeight() > 0) goto L16;
        int r1 = getHeight();
    L17:
        Bitmap r2 = Bitmap.createBitmap(r0, r1, Bitmap.Config.ARGB_8888);
        Canvas r3 = new Canvas(r2);
        r6.setBounds(0, 0, r0, r1);
        r6.draw(r3);
        return r2;
    L16:
        r1 = r6.getIntrinsicHeight();
        goto L17
    L12:
        r0 = r6.getIntrinsicWidth();
        goto L14
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        Drawable r0 = getDrawable();
        if (r0 != null) goto L7;
        super.onDraw(r5);
        return;
    L7:
        if (this.sUS != null) goto L16;
        Bitmap r1 = pvs(r0);
        if (r1 == null) goto L16;
        Shader.TileMode r2 = Shader.TileMode.REPEAT;
        this.sUS = new BitmapShader(r1, r2, r2);
        float r3 = 1.0f;
        if (r1.getWidth() == getWidth()) goto L13;
    L14:
        r3 = Math.max((getWidth() * 1.0f) / r1.getWidth(), (getHeight() * 1.0f) / r1.getHeight());
    L15:
        this.Jd.setScale(r3, r3);
        this.sUS.setLocalMatrix(this.Jd);
        goto L16
    L13:
        if (r1.getHeight() == getHeight()) goto L15;
    L16:
        BitmapShader r4 = this.sUS;
        if (r4 == null) goto L20;
        this.pvs.setShader(r4);
        r5.drawRoundRect(this.NB, this.icD, this.vG, this.pvs);
        return;
    L20:
        super.onDraw(r5);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.NB.set(0.0f, 0.0f, r1, r2);
    }

    public void setXRound(int r1) {
        this.icD = r1;
        postInvalidate();
    }

    public void setYRound(int r1) {
        this.vG = r1;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable r1) {
        super.unscheduleDrawable(r1);
        this.sUS = null;
    }
}
