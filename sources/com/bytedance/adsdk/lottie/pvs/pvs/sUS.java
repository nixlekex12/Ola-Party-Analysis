package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class sUS implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, Ju, qh {
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, PointF> Jd;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, PointF> NB;
    private final String icD;
    private final Path pvs;
    private final com.bytedance.adsdk.lottie.vG.icD.icD sUS;
    private boolean so;
    private final com.bytedance.adsdk.lottie.so vG;
    private final icD yiw;

    public sUS(com.bytedance.adsdk.lottie.so r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3, com.bytedance.adsdk.lottie.vG.icD.icD r4) {
        this.pvs = new Path();
        this.yiw = new icD();
        this.icD = r4.pvs();
        this.vG = r2;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r5 = r4.vG().pvs();
        this.Jd = r5;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<PointF, PointF> r0 = r4.icD().pvs();
        this.NB = r0;
        this.sUS = r4;
        r3.pvs(r5);
        r3.pvs(r0);
        r5.pvs(this);
        r0.pvs(this);
    }

    private void icD() {
        this.so = false;
        this.vG.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Ju
    public Path Jd() {
        if (this.so == true) goto L5;
        this.pvs.reset();
        if (this.sUS.NB() == false) goto L10;
    L8:
        this.so = true;
        return this.pvs;
    L10:
        PointF r1 = this.Jd.yiw();
        float r3 = r1.x / 2.0f;
        float r2 = r1.y / 2.0f;
        float r12 = r3 * 0.55228f;
        float r4 = 0.55228f * r2;
        this.pvs.reset();
        if (this.sUS.Jd() == false) goto L13;
        float r11 = -r2;
        this.pvs.moveTo(0.0f, r11);
        float r8 = 0.0f - r12;
        float r6 = -r3;
        float r21 = 0.0f - r4;
        this.pvs.cubicTo(r8, r11, r6, r21, r6, 0.0f);
        float r5 = r4 + 0.0f;
        this.pvs.cubicTo(r6, r5, r8, r2, 0.0f, r2);
        float r13 = r12 + 0.0f;
        this.pvs.cubicTo(r13, r2, r3, r5, r3, 0.0f);
        this.pvs.cubicTo(r3, r21, r13, r11, 0.0f, r11);
    L14:
        PointF r7 = this.NB.yiw();
        this.pvs.offset(r7.x, r7.y);
        this.pvs.close();
        this.yiw.pvs(this.pvs);
        goto L8
    L13:
        float r15 = -r2;
        this.pvs.moveTo(0.0f, r15);
        float r14 = r12 + 0.0f;
        float r16 = 0.0f - r4;
        this.pvs.cubicTo(r14, r15, r3, r16, r3, 0.0f);
        float r9 = r4 + 0.0f;
        this.pvs.cubicTo(r3, r9, r14, r2, 0.0f, r2);
        float r17 = 0.0f - r12;
        float r10 = -r3;
        this.pvs.cubicTo(r17, r2, r10, r9, r10, 0.0f);
        this.pvs.cubicTo(r10, r16, r17, r15, 0.0f, r15);
        goto L14
    L5:
        return this.pvs;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        icD();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r4, List<vG> r5) {
        int r6 = 0;
    L4:
        if (r6 >= r4.size()) goto L11;
        vG r0 = r4.get(r6);
        if ((r0 instanceof rCZ) == false) goto L10;
        rCZ r1 = (rCZ) r0;
        if (r1.icD() != com.bytedance.adsdk.lottie.vG.icD.zM.pvs.pvs) goto L10;
        this.yiw.pvs(r1);
        r1.pvs(this);
    L10:
        r6 = r6 + 1;
        goto L4
    }
}
