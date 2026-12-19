package com.tp.adx.sdk.ui.views;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class InnerRoundAngleImageView extends ImageView {
    public int a;
    public int b;

    public InnerRoundAngleImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = 15;
        this.b = 15;
        a(r1);
    }

    public InnerRoundAngleImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = 15;
        this.b = 15;
        a(r1);
    }

    public final void a(Context r2) {
        float r3 = r2.getResources().getDisplayMetrics().density;
        this.a = (int) (this.a * r3);
        this.b = (int) (this.b * r3);
    }

    @Override // android.view.View
    public void draw(Canvas r10) {
        Bitmap r0 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        Canvas r1 = new Canvas(r0);
        if (r0.isRecycled() == false) goto L5;
        r0 = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        r1 = new Canvas(r0);
    L5:
        super.draw(r1);
        Paint r2 = new Paint();
        r2.setAntiAlias(true);
        r2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Path r3 = new Path();
        r3.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.a, this.b, Path.Direction.CW);
        r3.setFillType(Path.FillType.INVERSE_WINDING);
        r1.drawPath(r3, r2);
        Paint r4 = new Paint();
        r4.setXfermode(null);
        r10.drawBitmap(r0, 0.0f, 0.0f, r4);
        r0.recycle();
    }
}
