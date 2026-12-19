package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NK extends ProgressBar {
    public static final int A02 = 0;
    public static final int A03 = 0;
    public Paint A00;
    public Rect A01;

    static {
        A02 = Color.argb(26, 0, 0, 0);
        A03 = Color.rgb(88, 144, 255);
    }

    public NK(C3780Yn r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        A01();
    }

    private Drawable A00() {
        return new LayerDrawable(new Drawable[]{new ColorDrawable(0), new ClipDrawable(new ColorDrawable(A03), 3, 1)});
    }

    private void A01() {
        setIndeterminate(false);
        setMax(100);
        setProgressDrawable(A00());
        this.A01 = new Rect();
        Paint r1 = new Paint();
        this.A00 = r1;
        r1.setStyle(Paint.Style.FILL);
        this.A00.setColor(A02);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas r3) {
        monitor-enter(this);
        r3.drawRect(this.A01, this.A00);     // Catch: Throwable -> L6
        super.onDraw(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int r5, int r6) {
        monitor-enter(this);
        super.onMeasure(r5, r6);     // Catch: Throwable -> L6
        this.A01.set(0, 0, getMeasuredWidth(), 2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int r2) {
        monitor-enter(this);
        if (r2 != 100) goto L14;
        int r0 = 0;
    L8:
        super.setProgress(r0);     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    L14:
        r0 = Math.max(r2, 5);     // Catch: Throwable -> L11
        goto L8
    }
}
