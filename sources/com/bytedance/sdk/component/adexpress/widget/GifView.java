package com.bytedance.sdk.component.adexpress.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.Ju;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class GifView extends ImageView {
    private boolean IP;
    private AnimatedImageDrawable Jd;
    private boolean Ju;
    private float Mxy;
    private boolean NB;
    private int Wyp;
    private long icD;
    private volatile boolean kj;
    private Movie pvs;
    private int qh;
    private boolean sUS;
    private float so;
    private int vG;
    private float yiw;

    public GifView(Context r4) {
        super(r4);
        if (Build.VERSION.SDK_INT < 28) goto L5;
        boolean r5 = true;
    L6:
        this.NB = r5;
        this.sUS = false;
        this.Ju = true;
        this.IP = true;
        pvs();
        return;
    L5:
        r5 = false;
        goto L6
    }

    private void icD() {
        if (this.pvs != null) goto L5;
        return;
    L5:
        if (this.NB == false) goto L7;
        return;
    L7:
        if (this.Ju == false) goto L12;
        postInvalidateOnAnimation();
        return;
    }

    private void pvs(Canvas r5) {
        Movie r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setTime(this.vG);
        float r1 = this.Mxy;
        if (r1 != 0.0f) goto L8;
        r5.scale(1.0f, 1.0f);
        this.pvs.draw(r5, 0.0f, 0.0f);
    L9:
        r5.restore();
        return;
    L8:
        r5.scale(r1, r1);
        Movie r2 = this.pvs;
        float r3 = this.yiw;
        float r4 = this.Mxy;
        r2.draw(r5, r3 / r4, this.so / r4);
        goto L9
    }

    private void setDrawable(Drawable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        setImageDrawable(r3);
        if (Build.VERSION.SDK_INT >= 28) goto L7;
    L14:
        icD();
        return;
    L7:
        if ((r3 instanceof AnimatedImageDrawable) == false) goto L14;
        AnimatedImageDrawable r4 = (AnimatedImageDrawable) r3;
        this.Jd = r4;
        if (this.kj == true) goto L12;
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a.a(r4);
    L12:
        if (this.IP == true) goto L14;
        a.a(r4, 0);
        goto L14
    }

    private void vG() {
        if (this.pvs != null) goto L5;
        return;
    L5:
        long r0 = SystemClock.uptimeMillis();
        if (this.icD != 0) goto L8;
        this.icD = r0;
    L8:
        int r2 = this.pvs.duration();
        if (r2 != 0) goto L12;
        r2 = 1000;
    L12:
        if (this.IP == false) goto L14;
    L17:
        this.vG = (int) ((r0 - this.icD) % ((long) r2));
        return;
    L14:
        if (Math.abs(r2 - this.vG) >= 60) goto L17;
        this.vG = r2;
        this.kj = true;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        if (this.pvs != null) goto L5;
    L15:
        super.onDraw(r3);
        return;
    L5:
        if (this.NB == true) goto L15;
    L12:
        th = move-exception;
        Ju.pvs("GifView", "onDraw->Throwable->", th);
        return;
    L7:
        if (this.kj == true) goto L10;
        vG();     // Catch: Throwable -> L12
        pvs(r3);     // Catch: Throwable -> L12
        icD();     // Catch: Throwable -> L12
        return;
    L10:
        pvs(r3);     // Catch: Throwable -> L12
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.pvs == null) goto L8;
        if (this.NB == true) goto L8;
        this.yiw = (getWidth() - this.Wyp) / 2.0f;
        this.so = (getHeight() - this.qh) / 2.0f;
    L8:
        if (getVisibility() != 0) goto L10;
        boolean r6 = true;
    L11:
        this.Ju = r6;
        return;
    L10:
        r6 = false;
        goto L11
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        if (this.NB == true) goto L20;
        Movie r0 = this.pvs;
        if (r0 == null) goto L21;
        int r1 = r0.width();
        int r2 = this.pvs.height();
        if (View.MeasureSpec.getMode(r5) == 0) goto L11;
        int r7 = View.MeasureSpec.getSize(r5);
        if (r1 <= r7) goto L11;
        float r3 = r1 / r7;
    L13:
        if (View.MeasureSpec.getMode(r6) == 0) goto L17;
        int r8 = View.MeasureSpec.getSize(r6);
        if (r2 <= r8) goto L17;
        float r9 = r2 / r8;
    L18:
        float r4 = 1.0f / Math.max(r3, r9);
        this.Mxy = r4;
        int r10 = (int) (r1 * r4);
        this.Wyp = r10;
        int r11 = (int) (r2 * r4);
        this.qh = r11;
        setMeasuredDimension(r10, r11);
        return;
    L17:
        r9 = 1.0f;
    L11:
        r3 = 1.0f;
        goto L13
    L21:
        return;
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    public void onScreenStateChanged(int r2) {
        super.onScreenStateChanged(r2);
        if (this.pvs == null) goto L10;
        boolean r0 = true;
        if (r2 == 1) goto L8;
        r0 = false;
    L8:
        this.Ju = r0;
        icD();
        return;
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (this.pvs == null) goto L9;
        if (r2 != 0) goto L6;
        boolean r3 = true;
    L7:
        this.Ju = r3;
        icD();
        return;
    L6:
        r3 = false;
        goto L7
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        if (this.pvs == null) goto L9;
        if (r2 != 0) goto L6;
        boolean r3 = true;
    L7:
        this.Ju = r3;
        icD();
        return;
    L6:
        r3 = false;
        goto L7
    }

    void pvs() {
        if (this.NB == true) goto L6;
        setLayerType(1, null);
        return;
    }

    public void setRepeatConfig(boolean r3) {
        this.IP = r3;
        if (r3 == true) goto L17;
    L10:
        e = move-exception;
        Ju.pvs("GifView", "setRepeatConfig error", e);
        return;
    L5:
        if (Build.VERSION.SDK_INT < 28) goto L15;
        AnimatedImageDrawable r4 = this.Jd;     // Catch: Exception -> L10
        if (r4 == null) goto L16;
        a.a(r4, 0);     // Catch: Exception -> L10
        return;
    L16:
        return;
    L15:
        return;
    }
}
