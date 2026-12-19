package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class so implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, NB, qh {
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> IP;
    private final com.bytedance.adsdk.lottie.vG.vG.pvs Jd;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> Ju;
    private final RectF Mxy;
    private final LongSparseArray<LinearGradient> NB;
    private final List<Ju> Wyp;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> bNS;
    private final com.bytedance.adsdk.lottie.so cR;
    private final String icD;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd, com.bytedance.adsdk.lottie.vG.icD.Jd> kj;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> mnm;
    float pvs;
    private final com.bytedance.adsdk.lottie.vG.icD.yiw qh;
    private com.bytedance.adsdk.lottie.pvs.icD.vG rCZ;
    private final LongSparseArray<RadialGradient> sUS;
    private final Paint so;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> uc;
    private com.bytedance.adsdk.lottie.pvs.icD.vA vA;
    private final boolean vG;
    private final Path yiw;
    private final int zM;

    public so(com.bytedance.adsdk.lottie.so r4, com.bytedance.adsdk.lottie.sUS r5, com.bytedance.adsdk.lottie.vG.vG.pvs r6, com.bytedance.adsdk.lottie.vG.icD.NB r7) {
        this.NB = new LongSparseArray();
        this.sUS = new LongSparseArray();
        Path r0 = new Path();
        this.yiw = r0;
        this.so = new com.bytedance.adsdk.lottie.pvs.pvs(1);
        this.Mxy = new RectF();
        this.Wyp = new ArrayList();
        this.pvs = 0.0f;
        this.Jd = r6;
        this.icD = r7.pvs();
        this.vG = r7.so();
        this.cR = r4;
        this.qh = r7.icD();
        r0.setFillType(r7.vG());
        this.zM = (int) (r5.NB() / 32.0f);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd, com.bytedance.adsdk.lottie.vG.icD.Jd> r8 = r7.Jd().pvs();
        this.kj = r8;
        r8.pvs(this);
        r6.pvs(r8);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r9 = r7.NB().pvs();
        this.Ju = r9;
        r9.pvs(this);
        r6.pvs(r9);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r10 = r7.sUS().pvs();
        this.IP = r10;
        r10.pvs(this);
        r6.pvs(r10);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r11 = r7.yiw().pvs();
        this.bNS = r11;
        r11.pvs(this);
        r6.pvs(r11);
        if (r6.sUS() == null) goto L6;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r12 = r6.sUS().pvs().pvs();
        this.uc = r12;
        r12.pvs(this);
        r6.pvs(this.uc);
    L6:
        if (r6.yiw() == null) goto L9;
        this.rCZ = new com.bytedance.adsdk.lottie.pvs.icD.vG(this, r6, r6.yiw());
        return;
    }

    private int Jd() {
        int r0 = Math.round(this.IP.so() * this.zM);
        int r1 = Math.round(this.bNS.so() * this.zM);
        int r2 = Math.round(this.kj.so() * this.zM);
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
        LinearGradient r0 = this.NB.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        PointF r1 = this.IP.yiw();
        PointF r3 = this.bNS.yiw();
        com.bytedance.adsdk.lottie.vG.icD.Jd r4 = this.kj.yiw();
        LinearGradient r5 = new LinearGradient(r1.x, r1.y, r3.x, r3.y, pvs(r4.icD()), r4.pvs(), Shader.TileMode.CLAMP);
        this.NB.put(r2, r5);
        return r5;
    }

    private int[] pvs(int[] r2) {
        if (this.vA != null) goto L6;
        return r2;
    L6:
        throw null;
    }

    private RadialGradient vG() {
        long r2 = Jd();
        RadialGradient r0 = this.sUS.get(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        PointF r1 = this.IP.yiw();
        PointF r3 = this.bNS.yiw();
        com.bytedance.adsdk.lottie.vG.icD.Jd r4 = this.kj.yiw();
        int[] r10 = pvs(r4.icD());
        float[] r11 = r4.pvs();
        float r7 = r1.x;
        float r8 = r1.y;
        float r5 = (float) Math.hypot(r3.x - r7, r3.y - r8);
        if (r5 > 0.0f) goto L8;
        float r9 = 0.001f;
    L9:
        RadialGradient r6 = new RadialGradient(r7, r8, r9, r10, r11, Shader.TileMode.CLAMP);
        this.sUS.put(r2, r6);
        return r6;
    L8:
        r9 = r5;
        goto L9
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        this.cR.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(Canvas r6, Matrix r7, int r8) {
        if (this.vG == false) goto L5;
        return;
    L5:
        com.bytedance.adsdk.lottie.NB.pvs("GradientFillContent#draw");
        this.yiw.reset();
        int r2 = 0;
    L7:
        if (r2 >= this.Wyp.size()) goto L9;
        this.yiw.addPath(this.Wyp.get(r2).Jd(), r7);
        r2 = r2 + 1;
        goto L7
    L9:
        this.yiw.computeBounds(this.Mxy, false);
        if (this.qh != com.bytedance.adsdk.lottie.vG.icD.yiw.pvs) goto L12;
        Shader r3 = icD();
    L13:
        r3.setLocalMatrix(r7);
        this.so.setShader(r3);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> r9 = this.mnm;
        if (r9 == null) goto L16;
        this.so.setColorFilter(r9.yiw());
    L16:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r10 = this.uc;
        if (r10 == null) goto L25;
        float r11 = r10.yiw().floatValue();
        if (r11 != 0.0f) goto L22;
        this.so.setMaskFilter(null);
    L24:
        this.pvs = r11;
        goto L25
    L22:
        if (r11 == this.pvs) goto L24;
        this.so.setMaskFilter(new BlurMaskFilter(r11, BlurMaskFilter.Blur.NORMAL));
    L25:
        com.bytedance.adsdk.lottie.pvs.icD.vG r12 = this.rCZ;
        if (r12 == null) goto L28;
        r12.pvs(this.so);
    L28:
        this.so.setAlpha(com.bytedance.adsdk.lottie.sUS.NB.pvs((int) ((((r8 / 255.0f) * this.Ju.yiw().intValue()) / 100.0f) * 255.0f), 0, 255));
        r6.drawPath(this.yiw, this.so);
        com.bytedance.adsdk.lottie.NB.icD("GradientFillContent#draw");
        return;
    L12:
        r3 = vG();
        goto L13
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r4, Matrix r5, boolean r6) {
        this.yiw.reset();
        int r0 = 0;
    L4:
        if (r0 >= this.Wyp.size()) goto L6;
        this.yiw.addPath(this.Wyp.get(r0).Jd(), r5);
        r0 = r0 + 1;
        goto L4
    L6:
        this.yiw.computeBounds(r4, false);
        r4.set(r4.left - 1.0f, r4.top - 1.0f, r4.right + 1.0f, r4.bottom + 1.0f);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r3, List<vG> r4) {
        int r5 = 0;
    L4:
        if (r5 >= r4.size()) goto L9;
        vG r0 = r4.get(r5);
        if ((r0 instanceof Ju) == false) goto L8;
        this.Wyp.add((Ju) r0);
    L8:
        r5 = r5 + 1;
        goto L4
    }
}
