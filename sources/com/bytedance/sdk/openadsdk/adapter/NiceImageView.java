package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class NiceImageView extends PAGImageView {
    private final Xfermode IP;
    private int Jd;
    private int Ju;
    private int Mxy;
    private int NB;
    private final Paint OT;
    private int Wyp;
    private Path ZhG;
    private int bNS;
    private final float[] cR;
    private boolean icD;
    private int kj;
    private int mnm;
    private final Path ny;
    private final Context pvs;
    private int qh;
    private final RectF rCZ;
    private int sUS;
    private int so;
    private RectF uc;
    private float vA;
    private boolean vG;
    private int yiw;
    private final float[] zM;

    public NiceImageView(Context r2) {
        this(r2, null);
    }

    public NiceImageView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NiceImageView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.NB = -1;
        this.yiw = -1;
        this.pvs = r1;
        this.so = Pj.icD(r1, 10.0f);
        this.cR = new float[8];
        this.zM = new float[8];
        this.rCZ = new RectF();
        this.uc = new RectF();
        this.OT = new Paint();
        this.ny = new Path();
        if (Build.VERSION.SDK_INT > 27) goto L5;
        this.IP = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    L6:
        vG();
        Jd();
        return;
    L5:
        this.IP = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.ZhG = new Path();
        goto L6
    }

    private void Jd() {
        if (this.icD == true) goto L6;
        this.sUS = 0;
        return;
    }

    private void icD() {
        if (this.icD == false) goto L6;
        float r0 = Math.min(this.bNS, this.mnm) / 2.0f;
        this.vA = r0;
        RectF r2 = this.uc;
        int r3 = this.bNS;
        int r5 = this.mnm;
        r2.set((r3 / 2.0f) - r0, (r5 / 2.0f) - r0, (r3 / 2.0f) + r0, (r5 / 2.0f) + r0);
        return;
    L6:
        this.uc.set(0.0f, 0.0f, this.bNS, this.mnm);
        if (this.vG == false) goto L10;
        this.uc = this.rCZ;
        return;
    }

    private void pvs() {
        if (this.icD == true) goto L6;
        RectF r0 = this.rCZ;
        int r1 = this.Jd;
        r0.set(r1 / 2.0f, r1 / 2.0f, this.bNS - (r1 / 2.0f), this.mnm - (r1 / 2.0f));
        return;
    }

    private void pvs(int r2, int r3) {
        this.ny.reset();
        this.OT.setStrokeWidth(r2);
        this.OT.setColor(r3);
        this.OT.setStyle(Paint.Style.STROKE);
    }

    private void pvs(Canvas r11) {
        if (this.icD == false) goto L11;
        int r0 = this.Jd;
        if (r0 <= 0) goto L7;
        pvs(r11, r0, this.NB, this.vA - (r0 / 2.0f));
    L7:
        int r1 = this.sUS;
        if (r1 <= 0) goto L15;
        pvs(r11, r1, this.yiw, (this.vA - this.Jd) - (r1 / 2.0f));
        return;
    L15:
        return;
    L11:
        int r6 = this.Jd;
        if (r6 <= 0) goto L16;
        pvs(r11, r6, this.NB, this.rCZ, this.cR);
        return;
    }

    private void pvs(Canvas r3, int r4, int r5, float r6) {
        pvs(r4, r5);
        this.ny.addCircle(this.bNS / 2.0f, this.mnm / 2.0f, r6, Path.Direction.CCW);
        r3.drawPath(this.ny, this.OT);
    }

    private void pvs(Canvas r1, int r2, int r3, RectF r4, float[] r5) {
        pvs(r2, r3);
        this.ny.addRoundRect(r4, r5, Path.Direction.CCW);
        r1.drawPath(this.ny, this.OT);
    }

    private void pvs(boolean r1) {
        if (r1 == false) goto L4;
        this.so = 0;
    L4:
        vG();
        pvs();
        invalidate();
    }

    private void vG() {
        if (this.icD == false) goto L5;
        return;
    L5:
        int r2 = 0;
        if (this.so <= 0) goto L11;
    L7:
        float[] r1 = this.cR;
        if (r2 >= r1.length) goto L10;
        int r4 = this.so;
        r1[r2] = r4;
        this.zM[r2] = r4 - (this.Jd / 2.0f);
        r2 = r2 + 1;
        goto L7
    L10:
        return;
    L11:
        float[] r3 = this.cR;
        int r5 = this.Mxy;
        float r6 = r5;
        r3[1] = r6;
        r3[0] = r6;
        int r7 = this.Wyp;
        float r8 = r7;
        r3[3] = r8;
        r3[2] = r8;
        int r9 = this.kj;
        float r10 = r9;
        r3[5] = r10;
        r3[4] = r10;
        int r11 = this.qh;
        float r13 = r11;
        r3[7] = r13;
        r3[6] = r13;
        float[] r12 = this.zM;
        int r14 = this.Jd;
        float r15 = r5 - (r14 / 2.0f);
        r12[1] = r15;
        r12[0] = r15;
        float r16 = r7 - (r14 / 2.0f);
        r12[3] = r16;
        r12[2] = r16;
        float r17 = r9 - (r14 / 2.0f);
        r12[5] = r17;
        r12[4] = r17;
        float r18 = r11 - (r14 / 2.0f);
        r12[7] = r18;
        r12[6] = r18;
    }

    public void isCircle(boolean r1) {
        this.icD = r1;
        Jd();
        icD();
        invalidate();
    }

    public void isCoverSrc(boolean r1) {
        this.vG = r1;
        icD();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r9) {
        r9.saveLayer(this.uc, null, 31);
        if (this.vG == true) goto L5;
        int r0 = this.bNS;
        int r3 = this.Jd;
        int r5 = this.sUS;
        int r7 = this.mnm;
        r9.scale((((r0 - (r3 * 2)) - (r5 * 2)) * 1.0f) / r0, (((r7 - (r3 * 2)) - (r5 * 2)) * 1.0f) / r7, r0 / 2.0f, r7 / 2.0f);
    L5:
        super.onDraw(r9);
        this.OT.reset();
        this.ny.reset();
        if (this.icD == false) goto L8;
        this.ny.addCircle(this.bNS / 2.0f, this.mnm / 2.0f, this.vA, Path.Direction.CCW);
    L9:
        this.OT.setAntiAlias(true);
        this.OT.setStyle(Paint.Style.FILL);
        this.OT.setXfermode(this.IP);
        if (Build.VERSION.SDK_INT > 27) goto L12;
        Path r1 = this.ny;
    L13:
        r9.drawPath(r1, this.OT);
        this.OT.setXfermode(null);
        int r2 = this.Ju;
        if (r2 == 0) goto L16;
        this.OT.setColor(r2);
        r9.drawPath(this.ny, this.OT);
    L16:
        r9.restore();
        pvs(r9);
        return;
    L12:
        this.ZhG.addRect(this.uc, Path.Direction.CCW);
        this.ZhG.op(this.ny, Path.Op.DIFFERENCE);
        r1 = this.ZhG;
        goto L13
    L8:
        this.ny.addRoundRect(this.uc, this.zM, Path.Direction.CCW);
        goto L9
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.bNS = r1;
        this.mnm = r2;
        pvs();
        icD();
    }

    public void setBorderColor(@ColorInt int r1) {
        this.NB = r1;
        invalidate();
    }

    public void setBorderWidth(int r2) {
        this.Jd = Pj.icD(this.pvs, r2);
        pvs(false);
    }

    public void setCornerBottomLeftRadius(int r2) {
        this.qh = Pj.icD(this.pvs, r2);
        pvs(true);
    }

    public void setCornerBottomRightRadius(int r2) {
        this.kj = Pj.icD(this.pvs, r2);
        pvs(true);
    }

    public void setCornerRadius(int r2) {
        this.so = Pj.icD(this.pvs, r2);
        pvs(false);
    }

    public void setCornerTopLeftRadius(int r2) {
        this.Mxy = Pj.icD(this.pvs, r2);
        pvs(true);
    }

    public void setCornerTopRightRadius(int r2) {
        this.Wyp = Pj.icD(this.pvs, r2);
        pvs(true);
    }

    public void setInnerBorderColor(@ColorInt int r1) {
        this.yiw = r1;
        invalidate();
    }

    public void setInnerBorderWidth(int r2) {
        this.sUS = Pj.icD(this.pvs, r2);
        Jd();
        invalidate();
    }

    public void setMaskColor(@ColorInt int r1) {
        this.Ju = r1;
        invalidate();
    }
}
