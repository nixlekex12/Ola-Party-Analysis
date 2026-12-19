package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.bytedance.component.sdk.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.Ju;

/* JADX INFO: loaded from: classes.dex */
public class BrushMaskView extends View {
    private static final String pvs = null;
    private Canvas Jd;
    private Path Mxy;
    private Paint NB;
    private Paint Wyp;
    private Paint icD;
    private BitmapDrawable sUS;
    private Path so;
    private Bitmap vG;
    private Paint yiw;

    static {
        pvs = BrushMaskView.class.getSimpleName();
    }

    public BrushMaskView(Context r1) {
        super(r1);
        pvs(r1);
    }

    static /* synthetic */ Paint icD(BrushMaskView r0) {
        return r0.yiw;
    }

    private void icD(float r2, float r3) {
        this.so.reset();
        this.Mxy.reset();
        this.so.moveTo(r2, r3);
        this.Mxy.moveTo(r2, r3);
    }

    private int pvs(int r4) {
        int r0 = View.MeasureSpec.getMode(r4);
        int r5 = View.MeasureSpec.getSize(r4);
        if (r0 != 1073741824) goto L6;
        return r5;
    L6:
        if (r0 == Integer.MIN_VALUE) goto L10;
        return 0;
    L10:
        return Math.min(0, r5);
    }

    static /* synthetic */ Canvas pvs(BrushMaskView r0) {
        return r0.Jd;
    }

    private void pvs(int r5, int r6) {
        if (r5 <= 0) goto L19;
        if (r6 <= 0) goto L20;
        Bitmap r0 = Bitmap.createBitmap(r5, r6, Bitmap.Config.ARGB_8888);     // Catch: Exception -> L13
        this.vG = r0;     // Catch: Exception -> L13
        Canvas r1 = this.Jd;     // Catch: Exception -> L13
        if (r1 != null) goto L8;
        this.Jd = new Canvas(this.vG);     // Catch: Exception -> L13
    L9:
        this.Jd.drawRoundRect(new RectF(0.0f, 0.0f, r5, r6), 120.0f, 120.0f, this.icD);     // Catch: Exception -> L13
        if (this.sUS == null) goto L18;
        this.sUS.setBounds(new Rect(0, 0, r5, r6));     // Catch: Exception -> L13
        this.sUS.draw(this.Jd);     // Catch: Exception -> L13
        return;
    L18:
        return;
    L8:
        r1.setBitmap(r0);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        Ju.pvs(pvs, e.getMessage());
        return;
    L20:
        return;
    }

    private void pvs(Context r3) {
        Paint r4 = new Paint();
        this.icD = r4;
        r4.setAntiAlias(true);
        this.icD.setDither(true);
        setMaskColor(-1426063361);
        Paint r5 = new Paint();
        this.NB = r5;
        r5.setAntiAlias(true);
        this.NB.setDither(true);
        Paint r6 = new Paint();
        this.Wyp = r6;
        r6.setColor(-7829368);
        this.Wyp.setAlpha(100);
        this.Wyp.setAntiAlias(true);
        this.Wyp.setDither(true);
        this.Wyp.setStyle(Paint.Style.STROKE);
        this.Wyp.setStrokeCap(Paint.Cap.ROUND);
        setWatermark(-1);
        Paint r7 = new Paint();
        this.yiw = r7;
        r7.setAntiAlias(true);
        this.yiw.setDither(true);
        this.yiw.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.yiw.setStyle(Paint.Style.STROKE);
        this.yiw.setStrokeCap(Paint.Cap.ROUND);
        setEraserSize(60.0f);
        this.so = new Path();
        this.Mxy = new Path();
    }

    public void icD() {
        vG();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r4) {
        super.onDraw(r4);
        Bitmap r0 = this.vG;
        if (r0 == null) goto L6;
        r4.drawBitmap(r0, 0.0f, 0.0f, this.NB);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        setMeasuredDimension(pvs(r1), pvs(r2));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        pvs(r1, r2);
    }

    public void pvs() {
        pvs(getWidth(), getHeight());
        invalidate();
    }

    public void pvs(float r1, float r2) {
        icD(r1, r2);
        invalidate();
    }

    public void setEraserSize(float r2) {
        this.yiw.setStrokeWidth(r2);
        this.Wyp.setStrokeWidth(r2);
    }

    public void setMaskColor(int r2) {
        this.icD.setColor(r2);
    }

    @RequiresApi(api = 21)
    public void setWatermark(int r2) {
        if (r2 != (-1)) goto L6;
        this.sUS = null;
        return;
    L6:
        this.sUS = new BitmapDrawable(BitmapFactory.decodeResource(getResources(), r2));
    }

    public void vG() {
        final int r0 = getWidth();
        final int r1 = getHeight();
        ValueAnimator r2 = new ValueAnimator();
        r2.setDuration(400);
        r2.setIntValues(new int[]{0, r0});
        r2.setInterpolator(new AnonymousClass1(this, r0, r1));
        r2.start();
    }
}
