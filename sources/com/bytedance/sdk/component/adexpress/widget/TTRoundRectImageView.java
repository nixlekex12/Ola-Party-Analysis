package com.bytedance.sdk.component.adexpress.widget;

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
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class TTRoundRectImageView extends ImageView {
    private Matrix Jd;
    private int icD;
    private Paint pvs;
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
        Paint r4 = new Paint();
        this.pvs = r4;
        r4.setAntiAlias(true);
        this.pvs.setFilterBitmap(true);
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
    protected void onDraw(Canvas r6) {
        Drawable r0 = getDrawable();
        if (r0 == null) goto L15;
        Bitmap r1 = pvs(r0);
        if (r1 == null) goto L13;
        Shader.TileMode r2 = Shader.TileMode.REPEAT;
        BitmapShader r3 = new BitmapShader(r1, r2, r2);
        float r4 = 1.0f;
        if (r1.getWidth() == getWidth()) goto L9;
    L10:
        r4 = Math.max((getWidth() * 1.0f) / r1.getWidth(), (getHeight() * 1.0f) / r1.getHeight());
    L11:
        this.Jd.setScale(r4, r4);
        r3.setLocalMatrix(this.Jd);
        this.pvs.setShader(r3);
        r6.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.icD, this.vG, this.pvs);
        return;
    L9:
        if (r1.getHeight() == getHeight()) goto L11;
    L13:
        super.onDraw(r6);
        return;
    L15:
        super.onDraw(r6);
    }

    public void setXRound(int r1) {
        this.icD = r1;
        postInvalidate();
    }

    public void setYRound(int r1) {
        this.vG = r1;
        postInvalidate();
    }
}
