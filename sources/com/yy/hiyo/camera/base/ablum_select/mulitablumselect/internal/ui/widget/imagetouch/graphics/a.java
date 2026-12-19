package com.yy.hiyo.camera.base.ablum_select.mulitablumselect.internal.ui.widget.imagetouch.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public class a extends Drawable {
    protected Bitmap a;
    protected Paint b;
    protected int c;
    protected int d;

    public a(Bitmap r2) {
        this.a = r2;
        if (r2 == null) goto L5;
        this.c = r2.getWidth();
        int r3 = this.a.getHeight();
    L6:
        this.d = r3;
        Paint r4 = new Paint();
        this.b = r4;
        r4.setDither(true);
        this.b.setFilterBitmap(true);
        return;
    L5:
        r3 = 0;
        this.c = 0;
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Bitmap r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isRecycled() == true) goto L12;
        Rect r1 = getBounds();
        if (r1.isEmpty() == true) goto L9;
        r5.drawBitmap(this.a, null, r1, this.b);
        return;
    L9:
        r5.drawBitmap(this.a, 0.0f, 0.0f, this.b);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.b.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        this.b.setColorFilter(r2);
    }
}
