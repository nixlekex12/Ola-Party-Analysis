package com.bytedance.adsdk.lottie.vG.icD;

import android.graphics.PointF;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class IP {
    private PointF icD;
    private final List<com.bytedance.adsdk.lottie.vG.pvs> pvs;
    private boolean vG;

    public IP() {
        this.pvs = new ArrayList();
    }

    public IP(PointF r1, boolean r2, List<com.bytedance.adsdk.lottie.vG.pvs> r3) {
        this.icD = r1;
        this.vG = r2;
        this.pvs = new ArrayList(r3);
    }

    public boolean icD() {
        return this.vG;
    }

    public PointF pvs() {
        return this.icD;
    }

    public void pvs(float r2, float r3) {
        if (this.icD != null) goto L5;
        this.icD = new PointF();
    L5:
        this.icD.set(r2, r3);
    }

    public void pvs(IP r11, IP r12, @FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r13) {
        if (this.icD != null) goto L6;
        this.icD = new PointF();
    L6:
        if (r11.icD() == false) goto L8;
    L11:
        boolean r0 = true;
    L12:
        this.vG = r0;
        if (r11.vG().size() == r12.vG().size()) goto L15;
        r11.vG().size();
        r12.vG().size();
    L15:
        int r1 = Math.min(r11.vG().size(), r12.vG().size());
        if (this.pvs.size() >= r1) goto L21;
        int r2 = this.pvs.size();
    L18:
        if (r2 >= r1) goto L25;
        this.pvs.add(new com.bytedance.adsdk.lottie.vG.pvs());
        r2 = r2 + 1;
    L25:
        PointF r3 = r11.pvs();
        PointF r4 = r12.pvs();
        pvs(com.bytedance.adsdk.lottie.sUS.NB.pvs(r3.x, r4.x, r13), com.bytedance.adsdk.lottie.sUS.NB.pvs(r3.y, r4.y, r13));
        int r5 = this.pvs.size() - 1;
    L26:
        if (r5 < 0) goto L28;
        com.bytedance.adsdk.lottie.vG.pvs r6 = r11.vG().get(r5);
        com.bytedance.adsdk.lottie.vG.pvs r7 = r12.vG().get(r5);
        PointF r8 = r6.pvs();
        PointF r9 = r6.icD();
        PointF r10 = r6.vG();
        PointF r14 = r7.pvs();
        PointF r15 = r7.icD();
        PointF r16 = r7.vG();
        this.pvs.get(r5).pvs(com.bytedance.adsdk.lottie.sUS.NB.pvs(r8.x, r14.x, r13), com.bytedance.adsdk.lottie.sUS.NB.pvs(r8.y, r14.y, r13));
        this.pvs.get(r5).icD(com.bytedance.adsdk.lottie.sUS.NB.pvs(r9.x, r15.x, r13), com.bytedance.adsdk.lottie.sUS.NB.pvs(r9.y, r15.y, r13));
        this.pvs.get(r5).vG(com.bytedance.adsdk.lottie.sUS.NB.pvs(r10.x, r16.x, r13), com.bytedance.adsdk.lottie.sUS.NB.pvs(r10.y, r16.y, r13));
        r5 = r5 - 1;
        goto L26
    L28:
        return;
    L21:
        if (this.pvs.size() <= r1) goto L25;
        int r17 = this.pvs.size() - 1;
    L23:
        if (r17 < r1) goto L25;
        List<com.bytedance.adsdk.lottie.vG.pvs> r18 = this.pvs;
        r18.remove(r18.size() - 1);
        r17 = r17 - 1;
        goto L23
    L8:
        if (r12.icD() == true) goto L11;
        r0 = false;
        goto L12
    }

    public void pvs(boolean r1) {
        this.vG = r1;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.pvs.size() + "closed=" + this.vG + '}';
    }

    public List<com.bytedance.adsdk.lottie.vG.pvs> vG() {
        return this.pvs;
    }
}
