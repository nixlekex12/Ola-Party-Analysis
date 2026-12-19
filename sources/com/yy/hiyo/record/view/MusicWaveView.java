package com.yy.hiyo.record.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.yy.base.utils.i;

/* JADX INFO: loaded from: classes9.dex */
public class MusicWaveView extends AppCompatImageView {
    private Paint a;
    private Paint b;
    private int c;
    private int d;
    private int f;
    private int g;
    private int h;
    private Bitmap i;

    public MusicWaveView(Context r2) {
        this(r2, null);
    }

    public MusicWaveView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MusicWaveView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.c = i.e("#FFFFB717");
        this.d = i.e("#FF4B4B54");
        this.f = 0;
        e(r1);
    }

    private void e(Context r1) {
        f();
    }

    private void f() {
        Paint r0 = new Paint(1);
        this.a = r0;
        r0.setStyle(Paint.Style.FILL);
        this.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.a.setColor(this.c);
        Paint r1 = new Paint(1);
        this.b = r1;
        r1.setStyle(Paint.Style.FILL);
        this.b.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP));
        this.b.setColor(this.d);
    }

    public void g() {
        Bitmap r0 = this.i;
        if (r0 != null) goto L5;
    L7:
        this.i = null;
        setImageBitmap(null);
        return;
    L5:
        if (r0.isRecycled() == true) goto L7;
        this.i.recycle();
        goto L7
    }

    public void h(int r2, int r3) {
        if (this.g == r2) goto L5;
    L7:
        this.g = r2;
        this.h = r3;
        invalidate();
        return;
    L5:
        if (this.h != r3) goto L7;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r10) {
        int r0 = r10.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        super.onDraw(r10);
        if (this.b == null) goto L8;
        int r1 = this.h;
        int r2 = this.g;
        if (r1 <= r2) goto L8;
        r10.drawRect(r2, 0.0f, r1, getHeight(), this.b);
    L8:
        if (this.a == null) goto L12;
        int r3 = this.f;
        int r4 = this.g;
        if (r3 <= r4) goto L12;
        r10.drawRect(r4, 0.0f, r3, getHeight(), this.a);
    L12:
        r10.restoreToCount(r0);
    }

    public void setCurProgress(int r2) {
        if (r2 >= this.g) goto L5;
    L9:
        r2 = 0;
    L10:
        this.f = r2;
    L11:
        invalidate();
        return;
    L5:
        if (r2 > this.h) goto L9;
        if (r2 < 0) goto L11;
        goto L11
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        this.i = r1;
    }
}
