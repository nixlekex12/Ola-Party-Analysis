package com.bytedance.adsdk.lottie.pvs.icD;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class Mxy extends com.bytedance.adsdk.lottie.yiw.pvs<PointF> {
    private Path Wyp;
    private final com.bytedance.adsdk.lottie.yiw.pvs<PointF> qh;

    public Mxy(com.bytedance.adsdk.lottie.sUS r10, com.bytedance.adsdk.lottie.yiw.pvs<PointF> r11) {
        super(r10, r11.pvs, r11.icD, r11.vG, r11.Jd, r11.NB, r11.sUS, r11.yiw);
        this.qh = r11;
        pvs();
    }

    Path icD() {
        return this.Wyp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void pvs() {
        T r0 = this.icD;
        if (r0 == 0) goto L9;
        T r1 = this.pvs;
        if (r1 == 0) goto L9;
        if (((PointF) r1).equals(((PointF) r0).x, ((PointF) r0).y) == false) goto L9;
        boolean r2 = true;
    L10:
        T r3 = this.pvs;
        if (r3 == 0) goto L17;
        T r4 = this.icD;
        if (r4 == 0) goto L18;
        if (r2 == true) goto L19;
        com.bytedance.adsdk.lottie.yiw.pvs<PointF> r5 = this.qh;
        this.Wyp = com.bytedance.adsdk.lottie.sUS.sUS.pvs((PointF) r3, (PointF) r4, r5.so, r5.Mxy);
        return;
    L19:
        return;
    L18:
        return;
    L17:
        return;
    L9:
        r2 = false;
        goto L10
    }
}
