package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class mnm implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, Ju, NB, Wyp, qh {
    private final com.bytedance.adsdk.lottie.vG.vG.pvs Jd;
    private final com.bytedance.adsdk.lottie.pvs.icD.mnm Mxy;
    private final String NB;
    private Jd Wyp;
    private final Path icD;
    private final Matrix pvs;
    private final boolean sUS;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> so;
    private final com.bytedance.adsdk.lottie.so vG;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> yiw;

    public mnm(com.bytedance.adsdk.lottie.so r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3, com.bytedance.adsdk.lottie.vG.icD.kj r4) {
        this.pvs = new Matrix();
        this.icD = new Path();
        this.vG = r2;
        this.Jd = r3;
        this.NB = r4.pvs();
        this.sUS = r4.NB();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r5 = r4.icD().pvs();
        this.yiw = r5;
        r3.pvs(r5);
        r5.pvs(this);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r6 = r4.vG().pvs();
        this.so = r6;
        r3.pvs(r6);
        r6.pvs(this);
        com.bytedance.adsdk.lottie.pvs.icD.mnm r7 = r4.Jd().Wyp();
        this.Mxy = r7;
        r7.pvs(r3);
        r7.pvs(this);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Ju
    public Path Jd() {
        Path r0 = this.Wyp.Jd();
        this.icD.reset();
        float r1 = this.yiw.yiw().floatValue();
        float r2 = this.so.yiw().floatValue();
        int r3 = ((int) r1) - 1;
    L3:
        if (r3 < 0) goto L6;
        this.pvs.set(this.Mxy.icD(r3 + r2));
        this.icD.addPath(r0, this.pvs);
        r3 = r3 - 1;
        goto L3
    L6:
        return this.icD;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        this.vG.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(Canvas r10, Matrix r11, int r12) {
        float r0 = this.yiw.yiw().floatValue();
        float r1 = this.so.yiw().floatValue();
        float r2 = this.Mxy.icD().yiw().floatValue() / 100.0f;
        float r4 = this.Mxy.vG().yiw().floatValue() / 100.0f;
        int r3 = ((int) r0) - 1;
    L3:
        if (r3 < 0) goto L5;
        this.pvs.set(r11);
        float r7 = r3;
        this.pvs.preConcat(this.Mxy.icD(r7 + r1));
        this.Wyp.pvs(r10, this.pvs, (int) (r12 * com.bytedance.adsdk.lottie.sUS.NB.pvs(r2, r4, r7 / r0)));
        r3 = r3 - 1;
        goto L3
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r2, Matrix r3, boolean r4) {
        this.Wyp.pvs(r2, r3, r4);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r2, List<vG> r3) {
        this.Wyp.pvs(r2, r3);
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Wyp
    public void pvs(ListIterator<vG> r9) {
        if (this.Wyp == null) goto L6;
        return;
    L6:
        if (r9.hasPrevious() == false) goto L9;
        if (r9.previous() != this) goto L6;
    L9:
        ArrayList r6 = new ArrayList();
    L11:
        if (r9.hasPrevious() == false) goto L13;
        r6.add(r9.previous());
        r9.remove();
        goto L11
    L13:
        Collections.reverse(r6);
        this.Wyp = new Jd(this.vG, this.Jd, "Repeater", this.sUS, r6, null);
    }
}
