package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Jd implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, Ju, NB {
    private final Path Jd;
    private final com.bytedance.adsdk.lottie.so Mxy;
    private final RectF NB;
    private List<Ju> Wyp;
    private final RectF icD;
    private final Paint pvs;
    private com.bytedance.adsdk.lottie.pvs.icD.mnm qh;
    private final String sUS;
    private final List<vG> so;
    private final Matrix vG;
    private final boolean yiw;

    public Jd(com.bytedance.adsdk.lottie.so r8, com.bytedance.adsdk.lottie.vG.vG.pvs r9, com.bytedance.adsdk.lottie.vG.icD.mnm r10, com.bytedance.adsdk.lottie.sUS r11) {
        this(r8, r9, r10.pvs(), r10.vG(), pvs(r8, r11, r9, r10.icD()), pvs(r10.icD()));
    }

    Jd(com.bytedance.adsdk.lottie.so r2, com.bytedance.adsdk.lottie.vG.vG.pvs r3, String r4, boolean r5, List<vG> r6, com.bytedance.adsdk.lottie.vG.pvs.kj r7) {
        this.pvs = new com.bytedance.adsdk.lottie.pvs.pvs();
        this.icD = new RectF();
        this.vG = new Matrix();
        this.Jd = new Path();
        this.NB = new RectF();
        this.sUS = r4;
        this.Mxy = r2;
        this.yiw = r5;
        this.so = r6;
        if (r7 == null) goto L5;
        com.bytedance.adsdk.lottie.pvs.icD.mnm r8 = r7.Wyp();
        this.qh = r8;
        r8.pvs(r3);
        this.qh.pvs(this);
    L5:
        ArrayList r9 = new ArrayList();
        int r10 = r6.size() - 1;
    L6:
        if (r10 < 0) goto L11;
        vG r11 = r6.get(r10);
        if ((r11 instanceof Wyp) == false) goto L10;
        r9.add((Wyp) r11);
    L10:
        r10 = r10 - 1;
        goto L6
    L11:
        int r12 = r9.size() - 1;
    L12:
        if (r12 < 0) goto L14;
        ((Wyp) r9.get(r12)).pvs(r6.listIterator(r6.size()));
        r12 = r12 - 1;
        goto L12
    }

    private boolean NB() {
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r1 >= this.so.size()) goto L12;
        if ((this.so.get(r1) instanceof NB) == false) goto L11;
        r2 = r2 + 1;
        if (r2 < 2) goto L11;
        return true;
    L11:
        r1 = r1 + 1;
        goto L4
    L12:
        return false;
    }

    static com.bytedance.adsdk.lottie.vG.pvs.kj pvs(List<com.bytedance.adsdk.lottie.vG.icD.vG> r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.size()) goto L10;
        com.bytedance.adsdk.lottie.vG.icD.vG r1 = r3.get(r0);
        if ((r1 instanceof com.bytedance.adsdk.lottie.vG.pvs.kj) == true) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return (com.bytedance.adsdk.lottie.vG.pvs.kj) r1;
    L10:
        return null;
    }

    private static List<vG> pvs(com.bytedance.adsdk.lottie.so r3, com.bytedance.adsdk.lottie.sUS r4, com.bytedance.adsdk.lottie.vG.vG.pvs r5, List<com.bytedance.adsdk.lottie.vG.icD.vG> r6) {
        ArrayList r0 = new ArrayList(r6.size());
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L9;
        vG r2 = r6.get(r1).pvs(r3, r4, r5);
        if (r2 == null) goto L8;
        r0.add(r2);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Ju
    public Path Jd() {
        this.vG.reset();
        com.bytedance.adsdk.lottie.pvs.icD.mnm r0 = this.qh;
        if (r0 == null) goto L5;
        this.vG.set(r0.Jd());
    L5:
        this.Jd.reset();
        if (this.yiw == true) goto L8;
        int r1 = this.so.size() - 1;
    L10:
        if (r1 < 0) goto L16;
        vG r2 = this.so.get(r1);
        if ((r2 instanceof Ju) == false) goto L14;
        this.Jd.addPath(((Ju) r2).Jd(), this.vG);
    L14:
        r1 = r1 - 1;
        goto L10
    L16:
        return this.Jd;
    L8:
        return this.Jd;
    }

    List<Ju> icD() {
        if (this.Wyp != null) goto L12;
        this.Wyp = new ArrayList();
        int r0 = 0;
    L6:
        if (r0 >= this.so.size()) goto L12;
        vG r1 = this.so.get(r0);
        if ((r1 instanceof Ju) == false) goto L10;
        this.Wyp.add((Ju) r1);
    L10:
        r0 = r0 + 1;
    L12:
        return this.Wyp;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        this.Mxy.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(Canvas r5, Matrix r6, int r7) {
        if (this.yiw == false) goto L5;
        return;
    L5:
        this.vG.set(r6);
        com.bytedance.adsdk.lottie.pvs.icD.mnm r8 = this.qh;
        if (r8 == null) goto L13;
        this.vG.preConcat(r8.Jd());
        if (this.qh.pvs() != null) goto L10;
        int r9 = 100;
    L11:
        r7 = (int) ((((r9 / 100.0f) * r7) / 255.0f) * 255.0f);
        goto L13
    L10:
        r9 = this.qh.pvs().yiw().intValue();
    L13:
        if (this.Mxy.yiw() == true) goto L15;
    L18:
        boolean r10 = false;
    L19:
        if (r10 == false) goto L21;
        this.icD.set(0.0f, 0.0f, 0.0f, 0.0f);
        pvs(this.icD, this.vG, true);
        this.pvs.setAlpha(r7);
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r5, this.icD, this.pvs);
    L21:
        if (r10 == false) goto L23;
        r7 = 255;
    L23:
        int r0 = this.so.size() - 1;
    L24:
        if (r0 < 0) goto L29;
        vG r1 = this.so.get(r0);
        if ((r1 instanceof NB) == false) goto L28;
        ((NB) r1).pvs(r5, this.vG, r7);
    L28:
        r0 = r0 - 1;
        goto L24
    L29:
        if (r10 == false) goto L35;
        r5.restore();
        return;
    L35:
        return;
    L15:
        if (NB() == false) goto L18;
        if (r7 == 255) goto L18;
        r10 = true;
        goto L19
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r4, Matrix r5, boolean r6) {
        this.vG.set(r5);
        com.bytedance.adsdk.lottie.pvs.icD.mnm r7 = this.qh;
        if (r7 == null) goto L5;
        this.vG.preConcat(r7.Jd());
    L5:
        this.NB.set(0.0f, 0.0f, 0.0f, 0.0f);
        int r8 = this.so.size() - 1;
    L6:
        if (r8 < 0) goto L11;
        vG r0 = this.so.get(r8);
        if ((r0 instanceof NB) == false) goto L10;
        ((NB) r0).pvs(this.NB, this.vG, r6);
        r4.union(this.NB);
    L10:
        r8 = r8 - 1;
        goto L6
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r4, List<vG> r5) {
        ArrayList r6 = new ArrayList(r4.size() + this.so.size());
        r6.addAll(r4);
        int r7 = this.so.size() - 1;
    L3:
        if (r7 < 0) goto L5;
        vG r0 = this.so.get(r7);
        r0.pvs(r6, this.so.subList(0, r7));
        r6.add(r0);
        r7 = r7 - 1;
        goto L3
    }

    Matrix vG() {
        com.bytedance.adsdk.lottie.pvs.icD.mnm r0 = this.qh;
        if (r0 != null) goto L5;
        this.vG.reset();
        return this.vG;
    L5:
        return r0.Jd();
    }
}
