package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;

/* JADX INFO: loaded from: classes.dex */
public class Mxy extends pvs {
    private com.bytedance.adsdk.lottie.pvs.icD.vA IP;
    private final String Jd;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> Ju;
    private final com.bytedance.adsdk.lottie.vG.icD.yiw Mxy;
    private final boolean NB;
    private final int Wyp;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> kj;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd, com.bytedance.adsdk.lottie.vG.icD.Jd> qh;
    private final LongSparseArray<LinearGradient> sUS;
    private final RectF so;
    private final LongSparseArray<RadialGradient> yiw;

    public Mxy(com.bytedance.adsdk.lottie.so r12, com.bytedance.adsdk.lottie.vG.vG.pvs r13, com.bytedance.adsdk.lottie.vG.icD.sUS r14) {
        super(r12, r13, r14.so().pvs(), r14.Mxy().pvs(), r14.kj(), r14.Jd(), r14.yiw(), r14.Wyp(), r14.qh());
        this.sUS = new LongSparseArray();
        this.yiw = new LongSparseArray();
        this.so = new RectF();
        this.Jd = r14.pvs();
        this.Mxy = r14.icD();
        this.NB = r14.Ju();
        this.Wyp = (int) (r12.OT().NB() / 32.0f);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd, com.bytedance.adsdk.lottie.vG.icD.Jd> r15 = r14.vG().pvs();
        this.qh = r15;
        r15.pvs(this);
        r13.pvs(r15);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r16 = r14.NB().pvs();
        this.kj = r16;
        r16.pvs(this);
        r13.pvs(r16);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r17 = r14.sUS().pvs();
        this.Ju = r17;
        r17.pvs(this);
        r13.pvs(r17);
    }

    private int Jd() {
        int r0 = Math.round(this.kj.so() * this.Wyp);
        int r1 = Math.round(this.Ju.so() * this.Wyp);
        int r2 = Math.round(this.qh.so() * this.Wyp);
        if (r0 == 0) goto L5;
        int r3 = r0 * 527;
    L6:
        if (r1 == 0) goto L8;
        r3 = (r3 * 31) * r1;
    L8:
        if (r2 != 0) goto L10;
        return r3;
    L10:
        return (r3 * 31) * r2;
    L5:
        r3 = 17;
        goto L6
    }

    private LinearGradient icD() {
        long r2 = Jd();
        LinearGradient r0 = this.sUS.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        PointF r1 = this.kj.yiw();
        PointF r3 = this.Ju.yiw();
        com.bytedance.adsdk.lottie.vG.icD.Jd r4 = this.qh.yiw();
        LinearGradient r5 = new LinearGradient(r1.x, r1.y, r3.x, r3.y, pvs(r4.icD()), r4.pvs(), Shader.TileMode.CLAMP);
        this.sUS.put(r2, r5);
        return r5;
    }

    private int[] pvs(int[] r2) {
        if (this.IP != null) goto L6;
        return r2;
    L6:
        throw null;
    }

    private RadialGradient vG() {
        long r2 = Jd();
        RadialGradient r0 = this.yiw.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        PointF r1 = this.kj.yiw();
        PointF r3 = this.Ju.yiw();
        com.bytedance.adsdk.lottie.vG.icD.Jd r4 = this.qh.yiw();
        int[] r10 = pvs(r4.icD());
        float[] r11 = r4.pvs();
        float r7 = r1.x;
        float r8 = r1.y;
        RadialGradient r5 = new RadialGradient(r7, r8, (float) Math.hypot(r3.x - r7, r3.y - r8), r10, r11, Shader.TileMode.CLAMP);
        this.yiw.put(r2, r5);
        return r5;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(Canvas r3, Matrix r4, int r5) {
        if (this.NB == false) goto L5;
        return;
    L5:
        pvs(this.so, r4, false);
        if (this.Mxy != com.bytedance.adsdk.lottie.vG.icD.yiw.pvs) goto L8;
        Shader r0 = icD();
    L9:
        r0.setLocalMatrix(r4);
        this.icD.setShader(r0);
        super.pvs(r3, r4, r5);
        return;
    L8:
        r0 = vG();
        goto L9
    }
}
