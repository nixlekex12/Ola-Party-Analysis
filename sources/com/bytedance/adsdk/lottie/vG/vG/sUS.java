package com.bytedance.adsdk.lottie.vG.vG;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.adsdk.lottie.NB.Wyp;
import com.bytedance.adsdk.lottie.vG.icD.mnm;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends pvs {
    private final icD so;
    private final com.bytedance.adsdk.lottie.pvs.pvs.Jd yiw;

    sUS(com.bytedance.adsdk.lottie.so r3, Jd r4, icD r5, com.bytedance.adsdk.lottie.sUS r6) {
        super(r3, r4);
        this.so = r5;
        com.bytedance.adsdk.lottie.pvs.pvs.Jd r7 = new com.bytedance.adsdk.lottie.pvs.pvs.Jd(r3, this, new mnm("__container", r4.IP(), false), r6);
        this.yiw = r7;
        r7.pvs(Collections.emptyList(), Collections.emptyList());
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    void icD(Canvas r2, Matrix r3, int r4) {
        this.yiw.pvs(r2, r3, r4);
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r2, Matrix r3, boolean r4) {
        super.pvs(r2, r3, r4);
        this.yiw.pvs(r2, this.pvs, r4);
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    public com.bytedance.adsdk.lottie.vG.icD.pvs sUS() {
        com.bytedance.adsdk.lottie.vG.icD.pvs r0 = super.sUS();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.so.sUS();
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    public Wyp yiw() {
        Wyp r0 = super.yiw();
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.so.yiw();
    }
}
