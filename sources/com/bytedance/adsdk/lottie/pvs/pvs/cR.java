package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class cR implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, Ju {
    private final com.bytedance.adsdk.lottie.so Jd;
    private final com.bytedance.adsdk.lottie.pvs.icD.Ju NB;
    private final String icD;
    private final Path pvs;
    private boolean sUS;
    private final boolean vG;
    private final icD yiw;

    public cR(com.bytedance.adsdk.lottie.so r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3, com.bytedance.adsdk.lottie.vG.icD.vA r4) {
        this.pvs = new Path();
        this.yiw = new icD();
        this.icD = r4.pvs();
        this.vG = r4.vG();
        this.Jd = r2;
        com.bytedance.adsdk.lottie.pvs.icD.Ju r5 = r4.icD().Jd();
        this.NB = r5;
        r3.pvs(r5);
        r5.pvs(this);
    }

    private void icD() {
        this.sUS = false;
        this.Jd.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Ju
    public Path Jd() {
        if (this.sUS == true) goto L5;
        this.pvs.reset();
        if (this.vG == false) goto L10;
    L8:
        this.sUS = true;
        return this.pvs;
    L10:
        Path r0 = this.NB.yiw();
        if (r0 == null) goto L13;
        this.pvs.set(r0);
        this.pvs.setFillType(Path.FillType.EVEN_ODD);
        this.yiw.pvs(this.pvs);
        goto L8
    L13:
        return this.pvs;
    L5:
        return this.pvs;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        icD();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r6, List<vG> r7) {
        ArrayList r8 = null;
        int r0 = 0;
    L4:
        if (r0 >= r6.size()) goto L16;
        vG r1 = r6.get(r0);
        if ((r1 instanceof rCZ) == false) goto L11;
        rCZ r2 = (rCZ) r1;
        if (r2.icD() != com.bytedance.adsdk.lottie.vG.icD.zM.pvs.pvs) goto L11;
        this.yiw.pvs(r2);
        r2.pvs(this);
    L15:
        r0 = r0 + 1;
    L11:
        if ((r1 instanceof zM) == false) goto L15;
        if (r8 != null) goto L14;
        r8 = new ArrayList();
    L14:
        r8.add((zM) r1);
        goto L15
    L16:
        this.NB.pvs(r8);
    }
}
