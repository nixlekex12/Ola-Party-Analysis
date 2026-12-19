package com.bytedance.sdk.openadsdk.component.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class ButtonFlash extends TextView {
    private LinearGradient Jd;
    private RectF NB;
    private int icD;
    private int pvs;
    private Matrix sUS;
    private boolean so;
    private Paint vG;
    private ValueAnimator yiw;

    public ButtonFlash(Context r1) {
        super(r1);
        this.so = true;
        icD();
    }

    static /* synthetic */ LinearGradient Jd(ButtonFlash r0) {
        return r0.Jd;
    }

    static /* synthetic */ Matrix icD(ButtonFlash r0) {
        return r0.sUS;
    }

    private void icD() {
        this.NB = new RectF();
        this.vG = new Paint();
        vG();
    }

    static /* synthetic */ int pvs(ButtonFlash r0) {
        return r0.pvs;
    }

    static /* synthetic */ int vG(ButtonFlash r0) {
        return r0.icD;
    }

    private void vG() {
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.yiw = r0;
        r0.setDuration(3000);
        this.yiw.addUpdateListener(new AnonymousClass1(this));
        if (this.so == false) goto L8;
        this.yiw.setRepeatCount(-1);
        ValueAnimator r1 = this.yiw;
        if (r1 == null) goto L9;
        r1.start();
        return;
    L9:
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r4) {
        super.onDraw(r4);
        if (this.sUS == null) goto L6;
        r4.drawRoundRect(this.NB, 100.0f, 100.0f, this.vG);
        return;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r9, int r10, int r11, int r12) {
        super.onSizeChanged(r9, r10, r11, r12);
        this.pvs = r9;
        this.icD = r10;
        LinearGradient r13 = new LinearGradient(0.0f, 0.0f, this.pvs / 2.0f, this.icD, new int[]{16777215, 1358954495, 16777215}, new float[]{0.1f, 0.3f, 0.5f}, Shader.TileMode.CLAMP);
        this.Jd = r13;
        this.vG.setShader(r13);
        this.vG.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
        Matrix r14 = new Matrix();
        this.sUS = r14;
        r14.setTranslate(-this.pvs, this.icD);
        this.Jd.setLocalMatrix(this.sUS);
        this.NB.set(0.0f, 0.0f, this.pvs, this.icD);
    }

    public void pvs() {
        ValueAnimator r0 = this.yiw;
        if (r0 == null) goto L6;
        r0.removeAllUpdateListeners();
        this.yiw.cancel();
        invalidate();
        return;
    }

    public void setAutoRun(boolean r1) {
        this.so = r1;
    }
}
