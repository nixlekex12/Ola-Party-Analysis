package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.Matrix;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class mnm {
    private pvs<?, Float> IP;
    private final Matrix Jd;
    private pvs<?, Float> Ju;
    private pvs<Float, Float> Mxy;
    private final float[] NB;
    private pvs<Integer, Integer> Wyp;
    private final Matrix icD;
    private Jd kj;
    private final Matrix pvs;
    private Jd qh;
    private pvs<PointF, PointF> sUS;
    private pvs<com.bytedance.adsdk.lottie.yiw.vG, com.bytedance.adsdk.lottie.yiw.vG> so;
    private final Matrix vG;
    private pvs<?, PointF> yiw;

    public mnm(com.bytedance.adsdk.lottie.vG.pvs.kj r3) {
        this.pvs = new Matrix();
        if (r3.pvs() != null) goto L5;
        pvs<PointF, PointF> r0 = null;
    L6:
        this.sUS = r0;
        if (r3.icD() != null) goto L9;
        pvs<PointF, PointF> r1 = null;
    L10:
        this.yiw = r1;
        if (r3.vG() != null) goto L13;
        pvs<com.bytedance.adsdk.lottie.yiw.vG, com.bytedance.adsdk.lottie.yiw.vG> r2 = null;
    L14:
        this.so = r2;
        if (r3.Jd() != null) goto L17;
        pvs<Float, Float> r4 = null;
    L18:
        this.Mxy = r4;
        if (r3.so() != null) goto L21;
        Jd r5 = null;
    L22:
        this.qh = r5;
        if (r5 == null) goto L25;
        this.icD = new Matrix();
        this.vG = new Matrix();
        this.Jd = new Matrix();
        this.NB = new float[9];
    L27:
        if (r3.Mxy() != null) goto L29;
        Jd r6 = null;
    L30:
        this.kj = r6;
        if (r3.NB() == null) goto L34;
        this.Wyp = r3.NB().pvs();
    L34:
        if (r3.sUS() == null) goto L36;
        this.Ju = r3.sUS().pvs();
    L38:
        if (r3.yiw() == null) goto L41;
        this.IP = r3.yiw().pvs();
        return;
    L41:
        this.IP = null;
        return;
    L36:
        this.Ju = null;
        goto L38
    L29:
        r6 = (Jd) r3.Mxy().pvs();
        goto L30
    L25:
        this.icD = null;
        this.vG = null;
        this.Jd = null;
        this.NB = null;
        goto L27
    L21:
        r5 = (Jd) r3.so().pvs();
        goto L22
    L17:
        r4 = r3.Jd().pvs();
        goto L18
    L13:
        r2 = r3.vG().pvs();
        goto L14
    L9:
        r1 = r3.icD().pvs();
        goto L10
    L5:
        r0 = r3.pvs().pvs();
        goto L6
    }

    private void NB() {
        int r0 = 0;
    L4:
        if (r0 >= 9) goto L6;
        this.NB[r0] = 0.0f;
        r0 = r0 + 1;
        goto L4
    }

    public Matrix Jd() {
        this.pvs.reset();
        pvs<?, PointF> r0 = this.yiw;
        if (r0 == null) goto L11;
        PointF r1 = r0.yiw();
        if (r1 == null) goto L11;
        float r2 = r1.x;
        if (r2 == 0.0f) goto L9;
    L10:
        this.pvs.preTranslate(r2, r1.y);
        goto L11
    L9:
        if (r1.y != 0.0f) goto L10;
    L11:
        pvs<Float, Float> r3 = this.Mxy;
        if (r3 != null) goto L14;
    L20:
        Jd r4 = this.qh;
        if (r4 == null) goto L31;
        Jd r5 = this.kj;
        if (r5 != null) goto L25;
        float r6 = 0.0f;
    L26:
        Jd r7 = this.kj;
        if (r7 != null) goto L29;
        float r8 = 1.0f;
    L30:
        float r9 = (float) Math.tan(Math.toRadians(r4.Mxy()));
        NB();
        float[] r10 = this.NB;
        r10[0] = r6;
        r10[1] = r8;
        float r11 = -r8;
        r10[3] = r11;
        r10[4] = r6;
        r10[8] = 1.0f;
        this.icD.setValues(r10);
        NB();
        float[] r12 = this.NB;
        r12[0] = 1.0f;
        r12[3] = r9;
        r12[4] = 1.0f;
        r12[8] = 1.0f;
        this.vG.setValues(r12);
        NB();
        float[] r13 = this.NB;
        r13[0] = r6;
        r13[1] = r11;
        r13[3] = r8;
        r13[4] = r6;
        r13[8] = 1.0f;
        this.Jd.setValues(r13);
        this.vG.preConcat(this.icD);
        this.Jd.preConcat(this.vG);
        this.pvs.preConcat(this.Jd);
        goto L31
    L29:
        r8 = (float) Math.sin(Math.toRadians((-r7.Mxy()) + 90.0f));
        goto L30
    L25:
        r6 = (float) Math.cos(Math.toRadians((-r5.Mxy()) + 90.0f));
    L31:
        pvs<com.bytedance.adsdk.lottie.yiw.vG, com.bytedance.adsdk.lottie.yiw.vG> r14 = this.so;
        if (r14 == null) goto L38;
        com.bytedance.adsdk.lottie.yiw.vG r15 = r14.yiw();
        if (r15.pvs() == 1.0f) goto L36;
    L37:
        this.pvs.preScale(r15.pvs(), r15.icD());
        goto L38
    L36:
        if (r15.icD() != 1.0f) goto L37;
    L38:
        pvs<PointF, PointF> r16 = this.sUS;
        if (r16 == null) goto L48;
        PointF r17 = r16.yiw();
        if (r17 == null) goto L45;
        if (r17.x == 0.0f) goto L45;
    L46:
        this.pvs.preTranslate(-r17.x, -r17.y);
    L45:
        if (r17.y != 0.0f) goto L46;
    L48:
        return this.pvs;
    L14:
        if ((r3 instanceof vA) == false) goto L16;
        float r18 = r3.yiw().floatValue();
    L18:
        if (r18 == 0.0f) goto L20;
        this.pvs.preRotate(r18);
        goto L20
    L16:
        r18 = ((Jd) r3).Mxy();
        goto L18
    }

    public Matrix icD(float r10) {
        pvs<?, PointF> r0 = this.yiw;
        PointF r1 = null;
        if (r0 != null) goto L5;
        PointF r2 = null;
    L6:
        pvs<com.bytedance.adsdk.lottie.yiw.vG, com.bytedance.adsdk.lottie.yiw.vG> r3 = this.so;
        if (r3 != null) goto L9;
        com.bytedance.adsdk.lottie.yiw.vG r4 = null;
    L10:
        this.pvs.reset();
        if (r2 == null) goto L13;
        this.pvs.preTranslate(r2.x * r10, r2.y * r10);
    L13:
        if (r4 == null) goto L15;
        double r5 = r10;
        this.pvs.preScale((float) Math.pow(r4.pvs(), r5), (float) Math.pow(r4.icD(), r5));
    L15:
        pvs<Float, Float> r6 = this.Mxy;
        if (r6 == null) goto L30;
        float r7 = r6.yiw().floatValue();
        pvs<PointF, PointF> r8 = this.sUS;
        if (r8 == null) goto L21;
        r1 = r8.yiw();
    L21:
        Matrix r9 = this.pvs;
        float r11 = r7 * r10;
        float r12 = 0.0f;
        if (r1 != null) goto L24;
        float r13 = 0.0f;
    L25:
        if (r1 == null) goto L28;
        r12 = r1.y;
    L28:
        r9.preRotate(r11, r13, r12);
        goto L30
    L24:
        r13 = r1.x;
    L30:
        return this.pvs;
    L9:
        r4 = r3.yiw();
        goto L10
    L5:
        r2 = r0.yiw();
        goto L6
    }

    public pvs<?, Float> icD() {
        return this.Ju;
    }

    public pvs<?, Integer> pvs() {
        return this.Wyp;
    }

    public void pvs(float r2) {
        pvs<Integer, Integer> r0 = this.Wyp;
        if (r0 == null) goto L5;
        r0.pvs(r2);
    L5:
        pvs<?, Float> r1 = this.Ju;
        if (r1 == null) goto L8;
        r1.pvs(r2);
    L8:
        pvs<?, Float> r3 = this.IP;
        if (r3 == null) goto L11;
        r3.pvs(r2);
    L11:
        pvs<PointF, PointF> r4 = this.sUS;
        if (r4 == null) goto L14;
        r4.pvs(r2);
    L14:
        pvs<?, PointF> r5 = this.yiw;
        if (r5 == null) goto L17;
        r5.pvs(r2);
    L17:
        pvs<com.bytedance.adsdk.lottie.yiw.vG, com.bytedance.adsdk.lottie.yiw.vG> r6 = this.so;
        if (r6 == null) goto L20;
        r6.pvs(r2);
    L20:
        pvs<Float, Float> r7 = this.Mxy;
        if (r7 == null) goto L23;
        r7.pvs(r2);
    L23:
        Jd r8 = this.qh;
        if (r8 == null) goto L26;
        r8.pvs(r2);
    L26:
        Jd r9 = this.kj;
        if (r9 == null) goto L30;
        r9.pvs(r2);
        return;
    }

    public void pvs(pvs.InterfaceC0194pvs r2) {
        pvs<Integer, Integer> r0 = this.Wyp;
        if (r0 == null) goto L5;
        r0.pvs(r2);
    L5:
        pvs<?, Float> r1 = this.Ju;
        if (r1 == null) goto L8;
        r1.pvs(r2);
    L8:
        pvs<?, Float> r3 = this.IP;
        if (r3 == null) goto L11;
        r3.pvs(r2);
    L11:
        pvs<PointF, PointF> r4 = this.sUS;
        if (r4 == null) goto L14;
        r4.pvs(r2);
    L14:
        pvs<?, PointF> r5 = this.yiw;
        if (r5 == null) goto L17;
        r5.pvs(r2);
    L17:
        pvs<com.bytedance.adsdk.lottie.yiw.vG, com.bytedance.adsdk.lottie.yiw.vG> r6 = this.so;
        if (r6 == null) goto L20;
        r6.pvs(r2);
    L20:
        pvs<Float, Float> r7 = this.Mxy;
        if (r7 == null) goto L23;
        r7.pvs(r2);
    L23:
        Jd r8 = this.qh;
        if (r8 == null) goto L26;
        r8.pvs(r2);
    L26:
        Jd r9 = this.kj;
        if (r9 == null) goto L30;
        r9.pvs(r2);
        return;
    }

    public void pvs(com.bytedance.adsdk.lottie.vG.vG.pvs r2) {
        r2.pvs(this.Wyp);
        r2.pvs(this.Ju);
        r2.pvs(this.IP);
        r2.pvs(this.sUS);
        r2.pvs(this.yiw);
        r2.pvs(this.so);
        r2.pvs(this.Mxy);
        r2.pvs(this.qh);
        r2.pvs(this.kj);
    }

    public pvs<?, Float> vG() {
        return this.IP;
    }
}
