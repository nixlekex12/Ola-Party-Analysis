package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.widget.ImageView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class O6 extends ImageView {
    public float A00;
    public final int A01;
    public final int A02;
    public final Bitmap A03;

    public O6(C3780Yn r2, int r3, int r4) {
        super(r2);
        this.A03 = AbstractC3456Lx.A01(EnumC3455Lw.A0Q);
        this.A00 = 1.0f;
        this.A01 = r3;
        this.A02 = r4;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas r7) {
        super.onDraw(r7);
        Paint r4 = new Paint(2);
        r4.setColorFilter(new PorterDuffColorFilter(this.A01, PorterDuff.Mode.SRC_IN));
        r7.drawBitmap(this.A03, null, new Rect(0, 0, getWidth(), getHeight()), r4);
        r4.setColorFilter(new PorterDuffColorFilter(this.A02, PorterDuff.Mode.SRC_ATOP));
        Rect fillRect = new Rect(0, 0, (int) (this.A00 * this.A03.getWidth()), this.A03.getHeight());
        Rect drawRect = new Rect(0, 0, (int) (this.A00 * getWidth()), getHeight());
        r7.drawBitmap(this.A03, fillRect, drawRect, r4);
    }

    public void setFillRatio(float r1) {
        this.A00 = r1;
        postInvalidate();
    }
}
