package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class bNS implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, Ju, qh {
    private final boolean Jd;
    private final icD Mxy;
    private final com.bytedance.adsdk.lottie.so NB;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> Wyp;
    private final RectF icD;
    private final Path pvs;
    private boolean qh;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, PointF> sUS;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> so;
    private final String vG;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, PointF> yiw;

    public bNS(com.bytedance.adsdk.lottie.so r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3, com.bytedance.adsdk.lottie.vG.icD.qh r4) {
        this.pvs = new Path();
        this.icD = new RectF();
        this.Mxy = new icD();
        this.Wyp = null;
        this.vG = r4.pvs();
        this.Jd = r4.NB();
        this.NB = r2;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r5 = r4.Jd().pvs();
        this.sUS = r5;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r0 = r4.vG().pvs();
        this.yiw = r0;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r6 = r4.icD().pvs();
        this.so = r6;
        r3.pvs(r5);
        r3.pvs(r0);
        r3.pvs(r6);
        r5.pvs(this);
        r0.pvs(this);
        r6.pvs(this);
    }

    private void icD() {
        this.qh = false;
        this.NB.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Ju
    public Path Jd() {
        if (this.qh == true) goto L5;
        this.pvs.reset();
        if (this.Jd == false) goto L10;
    L8:
        this.qh = true;
        return this.pvs;
    L10:
        PointF r1 = this.yiw.yiw();
        float r3 = r1.x / 2.0f;
        float r2 = r1.y / 2.0f;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r5 = this.so;
        if (r5 != null) goto L13;
        float r6 = 0.0f;
    L15:
        if (r6 != 0.0f) goto L19;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r7 = this.Wyp;
        if (r7 == null) goto L19;
        r6 = Math.min(r7.yiw().floatValue(), Math.min(r3, r2));
    L19:
        float r8 = Math.min(r3, r2);
        if (r6 <= r8) goto L22;
        r6 = r8;
    L22:
        PointF r9 = this.sUS.yiw();
        this.pvs.moveTo(r9.x + r3, (r9.y - r2) + r6);
        this.pvs.lineTo(r9.x + r3, (r9.y + r2) - r6);
        if (r6 <= 0.0f) goto L25;
        RectF r11 = this.icD;
        float r12 = r9.x;
        float r14 = r6 * 2.0f;
        float r15 = r9.y;
        r11.set((r12 + r3) - r14, (r15 + r2) - r14, r12 + r3, r15 + r2);
        this.pvs.arcTo(this.icD, 0.0f, 90.0f, false);
    L25:
        this.pvs.lineTo((r9.x - r3) + r6, r9.y + r2);
        if (r6 <= 0.0f) goto L28;
        RectF r10 = this.icD;
        float r13 = r9.x;
        float r16 = r9.y;
        float r17 = r6 * 2.0f;
        r10.set(r13 - r3, (r16 + r2) - r17, (r13 - r3) + r17, r16 + r2);
        this.pvs.arcTo(this.icD, 90.0f, 90.0f, false);
    L28:
        this.pvs.lineTo(r9.x - r3, (r9.y - r2) + r6);
        if (r6 <= 0.0f) goto L31;
        RectF r18 = this.icD;
        float r19 = r9.x;
        float r110 = r9.y;
        float r111 = r6 * 2.0f;
        r18.set(r19 - r3, r110 - r2, (r19 - r3) + r111, (r110 - r2) + r111);
        this.pvs.arcTo(this.icD, 180.0f, 90.0f, false);
    L31:
        this.pvs.lineTo((r9.x + r3) - r6, r9.y - r2);
        if (r6 <= 0.0f) goto L34;
        RectF r20 = this.icD;
        float r112 = r9.x;
        float r21 = r6 * 2.0f;
        float r4 = r9.y;
        r20.set((r112 + r3) - r21, r4 - r2, r112 + r3, (r4 - r2) + r21);
        this.pvs.arcTo(this.icD, 270.0f, 90.0f, false);
    L34:
        this.pvs.close();
        this.Mxy.pvs(this.pvs);
        goto L8
    L13:
        r6 = ((com.bytedance.adsdk.lottie.pvs.icD.Jd) r5).Mxy();
        goto L15
    L5:
        return this.pvs;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        icD();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r5, List<vG> r6) {
        int r7 = 0;
    L4:
        if (r7 >= r5.size()) goto L14;
        vG r0 = r5.get(r7);
        if ((r0 instanceof rCZ) == false) goto L11;
        rCZ r1 = (rCZ) r0;
        if (r1.icD() != com.bytedance.adsdk.lottie.vG.icD.zM.pvs.pvs) goto L11;
        this.Mxy.pvs(r1);
        r1.pvs(this);
    L13:
        r7 = r7 + 1;
    L11:
        if ((r0 instanceof vA) == false) goto L13;
        this.Wyp = ((vA) r0).icD();
        goto L13
    }
}
