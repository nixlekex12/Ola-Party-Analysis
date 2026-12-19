package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.Movie;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.sUS;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class GifView extends ImageView {
    private boolean IP;
    private int Jd;
    private volatile boolean Ju;
    private float Mxy;
    private AnimatedImageDrawable NB;
    private float Wyp;
    private boolean bNS;
    private Movie icD;
    private int kj;
    private int pvs;
    private int qh;
    private boolean sUS;
    private float so;
    private long vG;
    private boolean yiw;

    public GifView(Context r4) {
        super(r4);
        if (Build.VERSION.SDK_INT < 28) goto L5;
        boolean r5 = true;
    L6:
        this.sUS = r5;
        this.yiw = false;
        this.IP = true;
        this.bNS = true;
        pvs();
        return;
    L5:
        r5 = false;
        goto L6
    }

    private AnimatedImageDrawable icD(int r4) {
        if (r4 != (-1)) goto L6;
        return null;
    L6:
        if (Build.VERSION.SDK_INT >= 28) goto L8;
        return null;
    L8:
        return pvs(a.a(getResources(), r4));
    }

    private AnimatedImageDrawable icD(byte[] r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return pvs(vG(r1));
    }

    private void icD() {
        if (this.icD != null) goto L5;
        return;
    L5:
        if (this.sUS == false) goto L7;
        return;
    L7:
        if (this.IP == false) goto L12;
        postInvalidateOnAnimation();
        return;
    }

    private Movie pvs(int r2) {
        return Movie.decodeStream(getResources().openRawResource(r2));
    L4:
        return null;
    }

    private Movie pvs(byte[] r3) {
        return Movie.decodeByteArray(r3, 0, r3.length);
    L5:
        return null;
    }

    private AnimatedImageDrawable pvs(ImageDecoder.Source r4) {
        if (Build.VERSION.SDK_INT >= 28) goto L6;
        return null;
    L6:
        Drawable r5 = com.bytedance.sdk.component.adexpress.Jd.b.a(r4);     // Catch: Throwable -> L13
        setImageDrawable(r5);     // Catch: Throwable -> L13
        if ((r5 instanceof AnimatedImageDrawable) == false) goto L12;
        AnimatedImageDrawable r6 = (AnimatedImageDrawable) r5;     // Catch: Throwable -> L13
        if (this.Ju == true) goto L11;
        com.bytedance.sdk.component.adexpress.dynamic.dynamicview.a.a(r6);     // Catch: Throwable -> L13
    L11:
        return r6;
    L12:
        return null;
    }

    public static File pvs(Context r1, String r2, String r3) {
        return sUS.pvs(r1, com.bytedance.sdk.openadsdk.multipro.icD.vG(), r2, r3);
    }

    private void pvs(Canvas r5) {
        Movie r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setTime(this.Jd);
        float r1 = this.Wyp;
        if (r1 != 0.0f) goto L8;
        r5.scale(1.0f, 1.0f);
        this.icD.draw(r5, 0.0f, 0.0f);
    L9:
        r5.restore();
        return;
    L8:
        r5.scale(r1, r1);
        Movie r2 = this.icD;
        float r3 = this.so;
        float r4 = this.Wyp;
        r2.draw(r5, r3 / r4, this.Mxy / r4);
        goto L9
    }

    private ImageDecoder.Source vG(byte[] r6) {
        Context r1 = getContext();     // Catch: Throwable -> L18
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        String r2 = "GIF_AD_CACHE/";
    L7:
        File r3 = pvs(r1, r2, "TT_GIF_FILE");     // Catch: Throwable -> L18
        FileOutputStream r4 = new FileOutputStream(r3);     // Catch: Throwable -> L18
        r4.write(r6, 0, r6.length);     // Catch: Throwable -> L16
        if (Build.VERSION.SDK_INT < 28) goto L31;
        ImageDecoder.Source r7 = b.a(r3);     // Catch: Throwable -> L16
        r4.close();     // Catch: Throwable -> L28
    L13:
        return r7;
    L31:
        r4.close();     // Catch: Throwable -> L29
    L23:
        return null;
    L16:
        th = th;
    L33:
        Ju.pvs("GifView", "GifView  getSourceByFile fail : ", th);     // Catch: Throwable -> L24
        if (r4 == null) goto L23;
    L24:
        th = move-exception;
        if (r4 != null) goto L39;
    L27:
        throw th;
    L39:
        r4.close();     // Catch: Throwable -> L30
        goto L27
    L6:
        r2 = "/GIF_CACHE/";
    L18:
        th = th;
        r4 = null;
        goto L33
    }

    private void vG() {
        if (this.icD != null) goto L5;
        return;
    L5:
        long r0 = SystemClock.uptimeMillis();
        if (this.vG != 0) goto L8;
        this.vG = r0;
    L8:
        int r2 = this.icD.duration();
        if (r2 != 0) goto L12;
        r2 = 1000;
    L12:
        if (this.bNS == false) goto L14;
    L17:
        this.Jd = (int) ((r0 - this.vG) % ((long) r2));
        return;
    L14:
        if (Math.abs(r2 - this.Jd) >= 60) goto L17;
        this.Jd = r2;
        this.Ju = true;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r3) {
        if (this.icD != null) goto L5;
    L15:
        super.onDraw(r3);
        return;
    L5:
        if (this.sUS == true) goto L15;
    L12:
        th = move-exception;
        Ju.pvs("GifView", "onDraw->Throwable->", th);
        return;
    L7:
        if (this.Ju == true) goto L10;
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
        if (this.icD == null) goto L8;
        if (this.sUS == true) goto L8;
        this.so = (getWidth() - this.qh) / 2.0f;
        this.Mxy = (getHeight() - this.kj) / 2.0f;
    L8:
        if (getVisibility() != 0) goto L10;
        boolean r6 = true;
    L11:
        this.IP = r6;
        return;
    L10:
        r6 = false;
        goto L11
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r5, int r6) {
        super.onMeasure(r5, r6);
        if (this.sUS == true) goto L20;
        Movie r0 = this.icD;
        if (r0 == null) goto L21;
        int r1 = r0.width();
        int r2 = this.icD.height();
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
        this.Wyp = r4;
        int r10 = (int) (r1 * r4);
        this.qh = r10;
        int r11 = (int) (r2 * r4);
        this.kj = r11;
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
        if (this.icD == null) goto L10;
        boolean r0 = true;
        if (r2 == 1) goto L8;
        r0 = false;
    L8:
        this.IP = r0;
        icD();
        return;
    }

    @Override // android.view.View
    @SuppressLint({"NewApi"})
    protected void onVisibilityChanged(View r1, int r2) {
        super.onVisibilityChanged(r1, r2);
        if (this.icD == null) goto L9;
        if (r2 != 0) goto L6;
        boolean r3 = true;
    L7:
        this.IP = r3;
        icD();
        return;
    L6:
        r3 = false;
        goto L7
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r2) {
        super.onWindowVisibilityChanged(r2);
        if (this.icD == null) goto L9;
        if (r2 != 0) goto L6;
        boolean r3 = true;
    L7:
        this.IP = r3;
        icD();
        return;
    L6:
        r3 = false;
        goto L7
    }

    void pvs() {
        if (this.sUS == true) goto L6;
        setLayerType(1, null);
        return;
    }

    public void pvs(int r1, boolean r2) {
        this.Ju = r2;
        this.pvs = r1;
        if (r1 != (-1)) goto L5;
        return;
    L5:
        if (this.sUS == true) goto L8;
        this.icD = pvs(r1);
        return;
    L8:
        this.NB = icD(r1);
    }

    public void pvs(byte[] r1, boolean r2) {
        this.Ju = r2;
        if (r1 != null) goto L5;
        return;
    L5:
        if (this.sUS == true) goto L7;
        this.icD = pvs(r1);
    L8:
        icD();
        return;
    L7:
        this.NB = icD(r1);
        goto L8
    }

    public void setRepeatConfig(boolean r3) {
        this.bNS = r3;
        if (r3 == true) goto L17;
    L10:
        e = move-exception;
        Ju.pvs("GifView", "setRepeatConfig error", e);
        return;
    L5:
        if (Build.VERSION.SDK_INT < 28) goto L15;
        AnimatedImageDrawable r4 = this.NB;     // Catch: Exception -> L10
        if (r4 == null) goto L16;
        com.bytedance.sdk.component.adexpress.widget.a.a(r4, 0);     // Catch: Exception -> L10
        return;
    L16:
        return;
    L15:
        return;
    }
}
