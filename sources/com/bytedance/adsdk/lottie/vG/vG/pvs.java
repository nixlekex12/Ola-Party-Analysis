package com.bytedance.adsdk.lottie.vG.vG;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.bytedance.adsdk.lottie.NB.Wyp;
import com.bytedance.adsdk.lottie.pvs.icD.mnm;
import com.bytedance.adsdk.lottie.vG.icD.IP;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB {
    private boolean CvL;
    private boolean Gp;
    private final Paint IP;
    final mnm Jd;
    private final Paint Ju;
    private final Matrix Mxy;
    float NB;
    private com.bytedance.adsdk.lottie.pvs.icD.Jd OT;
    private final Paint Wyp;
    private pvs ZhG;
    private Paint ae;
    private final RectF bNS;
    private final RectF cR;
    private final List<com.bytedance.adsdk.lottie.pvs.icD.pvs<?, ?>> dX;
    private List<pvs> dyT;
    final com.bytedance.adsdk.lottie.so icD;
    private final Paint kj;
    private final RectF mnm;
    private pvs ny;
    final Matrix pvs;
    private final Paint qh;
    private com.bytedance.adsdk.lottie.pvs.icD.so rCZ;
    BlurMaskFilter sUS;
    private final Matrix so;
    private final String uc;
    private final RectF vA;
    final Jd vG;
    private final Path yiw;
    private final RectF zM;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.vG.vG.pvs$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] icD = null;
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[com.bytedance.adsdk.lottie.vG.icD.so.pvs.values().length];
            icD = r0;
            r0[com.bytedance.adsdk.lottie.vG.icD.so.pvs.Jd.ordinal()] = 1;     // Catch: NoSuchFieldError -> L19
        L32:
            icD[com.bytedance.adsdk.lottie.vG.icD.so.pvs.icD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L20
        L40:
            icD[com.bytedance.adsdk.lottie.vG.icD.so.pvs.vG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L21
        L50:
            icD[com.bytedance.adsdk.lottie.vG.icD.so.pvs.pvs.ordinal()] = 4;     // Catch: NoSuchFieldError -> L22
        L10:
            int[] r4 = new int[Jd.pvs.values().length];
            pvs = r4;
            r4[Jd.pvs.NB.ordinal()] = 1;     // Catch: NoSuchFieldError -> L23
        L34:
            pvs[Jd.pvs.pvs.ordinal()] = 2;     // Catch: NoSuchFieldError -> L24
        L38:
            pvs[Jd.pvs.icD.ordinal()] = 3;     // Catch: NoSuchFieldError -> L25
        L44:
            pvs[Jd.pvs.vG.ordinal()] = 4;     // Catch: NoSuchFieldError -> L26
        L30:
            pvs[Jd.pvs.Jd.ordinal()] = 5;     // Catch: NoSuchFieldError -> L27
        L36:
            pvs[Jd.pvs.sUS.ordinal()] = 6;     // Catch: NoSuchFieldError -> L28
        L48:
            pvs[Jd.pvs.yiw.ordinal()] = 7;     // Catch: NoSuchFieldError -> L29
            return;
        }
    }

    pvs(com.bytedance.adsdk.lottie.so r5, Jd r6) {
        this.yiw = new Path();
        this.so = new Matrix();
        this.Mxy = new Matrix();
        this.Wyp = new com.bytedance.adsdk.lottie.pvs.pvs(1);
        this.qh = new com.bytedance.adsdk.lottie.pvs.pvs(1, PorterDuff.Mode.DST_IN);
        this.kj = new com.bytedance.adsdk.lottie.pvs.pvs(1, PorterDuff.Mode.DST_OUT);
        com.bytedance.adsdk.lottie.pvs.pvs r0 = new com.bytedance.adsdk.lottie.pvs.pvs(1);
        this.Ju = r0;
        this.IP = new com.bytedance.adsdk.lottie.pvs.pvs(PorterDuff.Mode.CLEAR);
        this.bNS = new RectF();
        this.mnm = new RectF();
        this.vA = new RectF();
        this.cR = new RectF();
        this.zM = new RectF();
        this.pvs = new Matrix();
        this.dX = new ArrayList();
        this.CvL = true;
        this.NB = 0.0f;
        this.icD = r5;
        this.vG = r6;
        this.uc = r6.sUS() + "#draw";
        if (r6.kj() != Jd.icD.vG) goto L5;
        PorterDuffXfermode r7 = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    L6:
        r0.setXfermode(r7);
        mnm r8 = r6.bNS().Wyp();
        this.Jd = r8;
        r8.pvs(this);
        if (r6.Wyp() != null) goto L9;
    L18:
        so();
        return;
    L9:
        if (r6.Wyp().isEmpty() == true) goto L18;
        com.bytedance.adsdk.lottie.pvs.icD.so r9 = new com.bytedance.adsdk.lottie.pvs.icD.so(r6.Wyp());
        this.rCZ = r9;
        Iterator<com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path>> r10 = r9.icD().iterator();
    L12:
        if (r10.hasNext() == false) goto L14;
        r10.next().pvs(this);
        goto L12
    L14:
        Iterator<com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer>> r11 = this.rCZ.vG().iterator();
    L16:
        if (r11.hasNext() == false) goto L18;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r12 = r11.next();
        pvs(r12);
        r12.pvs(this);
        goto L16
    L5:
        r7 = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
        goto L6
    }

    private void Jd(Canvas r3, Matrix r4, com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path> r5, com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r6) {
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r3, this.bNS, this.qh);
        this.yiw.set(r5.yiw());
        this.yiw.transform(r4);
        this.Wyp.setAlpha((int) (r6.yiw().intValue() * 2.55f));
        r3.drawPath(this.yiw, this.Wyp);
        r3.restore();
    }

    private void Mxy() {
        this.icD.invalidateSelf();
    }

    private void NB(Canvas r3, Matrix r4, com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path> r5, com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r6) {
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r3, this.bNS, this.qh);
        r3.drawRect(this.bNS, this.Wyp);
        this.kj.setAlpha((int) (r6.yiw().intValue() * 2.55f));
        this.yiw.set(r5.yiw());
        this.yiw.transform(r4);
        r3.drawPath(this.yiw, this.kj);
        r3.restore();
    }

    private boolean Wyp() {
        if (this.rCZ.icD().isEmpty() == false) goto L5;
        return false;
    L5:
        int r0 = 0;
    L7:
        if (r0 >= this.rCZ.pvs().size()) goto L12;
        if (this.rCZ.pvs().get(r0).pvs() != com.bytedance.adsdk.lottie.vG.icD.so.pvs.Jd) goto L10;
        r0 = r0 + 1;
        goto L7
    L10:
        return false;
    L12:
        return true;
    }

    private void icD(Canvas r3, Matrix r4, com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path> r5, com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r6) {
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r3, this.bNS, this.Wyp);
        r3.drawRect(this.bNS, this.Wyp);
        this.yiw.set(r5.yiw());
        this.yiw.transform(r4);
        this.Wyp.setAlpha((int) (r6.yiw().intValue() * 2.55f));
        r3.drawPath(this.yiw, this.kj);
        r3.restore();
    }

    private void icD(RectF r5, Matrix r6) {
        if (vG() == true) goto L6;
        return;
    L6:
        if (this.vG.kj() != Jd.icD.vG) goto L8;
        return;
    L8:
        this.cR.set(0.0f, 0.0f, 0.0f, 0.0f);
        this.ny.pvs(this.cR, r6, true);
        if (r5.intersect(this.cR) == true) goto L12;
        r5.set(0.0f, 0.0f, 0.0f, 0.0f);
        return;
    }

    private void icD(boolean r2) {
        if (r2 == this.CvL) goto L6;
        this.CvL = r2;
        Mxy();
        return;
    }

    static pvs pvs(icD r2, Jd r3, com.bytedance.adsdk.lottie.so r4, com.bytedance.adsdk.lottie.sUS r5) {
        switch(AnonymousClass2.pvs[r3.qh().ordinal()]) {
            case 1: goto L17;
            case 2: goto L15;
            case 3: goto L13;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L7;
            default: goto L4;
        };
    L4:
        Objects.toString(r3.qh());
        return null;
    L7:
        return new so(r4, r3);
    L9:
        return new NB(r4, r3);
    L11:
        return new vG(r4, r3);
    L13:
        return new yiw(r4, r3);
    L15:
        return new icD(r4, r3, r5.icD(r3.yiw()), r5);
    L17:
        return new sUS(r4, r3, r2, r5);
    }

    private void pvs(Canvas r11) {
        com.bytedance.adsdk.lottie.NB.pvs("Layer#clearLayer");
        RectF r1 = this.bNS;
        r11.drawRect(r1.left - 1.0f, r1.top - 1.0f, r1.right + 1.0f, r1.bottom + 1.0f, this.IP);
        com.bytedance.adsdk.lottie.NB.icD("Layer#clearLayer");
    }

    private void pvs(Canvas r8, Matrix r9) {
        com.bytedance.adsdk.lottie.NB.pvs("Layer#saveLayer");
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r8, this.bNS, this.qh, 19);
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        pvs(r8);
    L5:
        com.bytedance.adsdk.lottie.NB.icD("Layer#saveLayer");
        int r0 = 0;
    L7:
        if (r0 >= this.rCZ.pvs().size()) goto L35;
        com.bytedance.adsdk.lottie.vG.icD.so r1 = this.rCZ.pvs().get(r0);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path> r2 = this.rCZ.icD().get(r0);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r3 = this.rCZ.vG().get(r0);
        int r4 = AnonymousClass2.icD[r1.pvs().ordinal()];
        if (r4 == 1) goto L32;
        if (r4 != 2) goto L13;
        if (r0 != 0) goto L28;
        this.Wyp.setColor(-16777216);
        this.Wyp.setAlpha(255);
        r8.drawRect(this.bNS, this.Wyp);
    L28:
        if (r1.Jd() == false) goto L30;
        vG(r8, r9, r2, r3);
    L34:
        r0 = r0 + 1;
        goto L7
    L30:
        pvs(r8, r9, r2);
        goto L34
    L13:
        if (r4 == 3) goto L22;
        if (r4 != 4) goto L34;
        if (r1.Jd() == false) goto L20;
        icD(r8, r9, r2, r3);
        goto L34
    L20:
        pvs(r8, r9, r2, r3);
        goto L34
    L22:
        if (r1.Jd() == false) goto L24;
        NB(r8, r9, r2, r3);
        goto L34
    L24:
        Jd(r8, r9, r2, r3);
        goto L34
    L32:
        if (Wyp() == false) goto L34;
        this.Wyp.setAlpha(255);
        r8.drawRect(this.bNS, this.Wyp);
        goto L34
    L35:
        com.bytedance.adsdk.lottie.NB.pvs("Layer#restoreLayer");
        r8.restore();
        com.bytedance.adsdk.lottie.NB.icD("Layer#restoreLayer");
    }

    private void pvs(Canvas r2, Matrix r3, com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path> r4) {
        Path r5 = r4.yiw();
        this.yiw.set(r5);
        this.yiw.transform(r3);
        r2.drawPath(this.yiw, this.kj);
    }

    private void pvs(Canvas r2, Matrix r3, com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path> r4, com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r5) {
        this.yiw.set(r4.yiw());
        this.yiw.transform(r3);
        this.Wyp.setAlpha((int) (r5.yiw().intValue() * 2.55f));
        r2.drawPath(this.yiw, this.Wyp);
    }

    private void pvs(RectF r11, Matrix r12) {
        this.vA.set(0.0f, 0.0f, 0.0f, 0.0f);
        if (Jd() == true) goto L5;
        return;
    L5:
        int r0 = this.rCZ.pvs().size();
        int r3 = 0;
    L6:
        if (r3 >= r0) goto L28;
        com.bytedance.adsdk.lottie.vG.icD.so r4 = this.rCZ.pvs().get(r3);
        Path r5 = this.rCZ.icD().get(r3).yiw();
        if (r5 == null) goto L26;
        this.yiw.set(r5);
        this.yiw.transform(r12);
        int r6 = AnonymousClass2.icD[r4.pvs().ordinal()];
        if (r6 == 1) goto L25;
        if (r6 == 2) goto L38;
        if (r6 == 3) goto L19;
        if (r6 == 4) goto L19;
    L21:
        this.yiw.computeBounds(this.zM, false);
        RectF r7 = this.vA;
        if (r3 != 0) goto L24;
        r7.set(this.zM);
        goto L26
    L24:
        r7.set(Math.min(r7.left, this.zM.left), Math.min(this.vA.top, this.zM.top), Math.max(this.vA.right, this.zM.right), Math.max(this.vA.bottom, this.zM.bottom));
    L19:
        if (r4.Jd() == false) goto L21;
        return;
    L38:
        return;
    L25:
        return;
    L26:
        r3 = r3 + 1;
        goto L6
    L28:
        if (r11.intersect(this.vA) == true) goto L39;
        r11.set(0.0f, 0.0f, 0.0f, 0.0f);
        return;
    }

    static /* synthetic */ void pvs(pvs r0, boolean r1) {
        r0.icD(r1);
    }

    private void qh() {
        if (this.dyT == null) goto L6;
        return;
    L6:
        if (this.ZhG != null) goto L9;
        this.dyT = Collections.emptyList();
        return;
    L9:
        this.dyT = new ArrayList();
        pvs r0 = this.ZhG;
    L10:
        if (r0 == null) goto L12;
        this.dyT.add(r0);
        r0 = r0.ZhG;
        goto L10
    }

    private void so() {
        boolean r1 = true;
        if (this.vG.Jd().isEmpty() == true) goto L10;
        com.bytedance.adsdk.lottie.pvs.icD.Jd r0 = new com.bytedance.adsdk.lottie.pvs.icD.Jd(this.vG.Jd());
        this.OT = r0;
        r0.pvs();
        this.OT.pvs(new AnonymousClass1(this));
        if (this.OT.yiw().floatValue() == 1.0f) goto L8;
        r1 = false;
    L8:
        icD(r1);
        pvs(this.OT);
        return;
    L10:
        icD(true);
    }

    static /* synthetic */ com.bytedance.adsdk.lottie.pvs.icD.Jd vG(pvs r0) {
        return r0.OT;
    }

    private void vG(float r3) {
        this.icD.OT().vG().pvs(this.vG.sUS(), r3);
    }

    private void vG(Canvas r3, Matrix r4, com.bytedance.adsdk.lottie.pvs.icD.pvs<IP, Path> r5, com.bytedance.adsdk.lottie.pvs.icD.pvs<Integer, Integer> r6) {
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r3, this.bNS, this.kj);
        r3.drawRect(this.bNS, this.Wyp);
        this.kj.setAlpha((int) (r6.yiw().intValue() * 2.55f));
        this.yiw.set(r5.yiw());
        this.yiw.transform(r4);
        r3.drawPath(this.yiw, this.kj);
        r3.restore();
    }

    boolean Jd() {
        com.bytedance.adsdk.lottie.pvs.icD.so r0 = this.rCZ;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.icD().isEmpty() == true) goto L10;
        return true;
    L10:
        return false;
    }

    public String NB() {
        return this.vG.sUS();
    }

    public BlurMaskFilter icD(float r4) {
        if (this.NB == r4) goto L5;
        BlurMaskFilter r0 = new BlurMaskFilter(r4 / 2.0f, BlurMaskFilter.Blur.NORMAL);
        this.sUS = r0;
        this.NB = r4;
        return r0;
    L5:
        return this.sUS;
    }

    Jd icD() {
        return this.vG;
    }

    abstract void icD(Canvas r1, Matrix r2, int r3);

    void icD(pvs r1) {
        this.ZhG = r1;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        Mxy();
    }

    void pvs(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r4) {
        this.Jd.pvs(r4);
        int r1 = 0;
        if (this.rCZ == null) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= this.rCZ.icD().size()) goto L8;
        this.rCZ.icD().get(r0).pvs(r4);
        r0 = r0 + 1;
    L8:
        com.bytedance.adsdk.lottie.pvs.icD.Jd r2 = this.OT;
        if (r2 == null) goto L11;
        r2.pvs(r4);
    L11:
        pvs r3 = this.ny;
        if (r3 == null) goto L15;
        r3.pvs(r4);
    L15:
        if (r1 >= this.dX.size()) goto L17;
        this.dX.get(r1).pvs(r4);
        r1 = r1 + 1;
        goto L15
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(Canvas r7, Matrix r8, int r9) {
        com.bytedance.adsdk.lottie.NB.pvs(this.uc);
        if (this.CvL == true) goto L5;
    L45:
        com.bytedance.adsdk.lottie.NB.icD(this.uc);
        return;
    L5:
        if (this.vG.OT() == true) goto L45;
        qh();
        com.bytedance.adsdk.lottie.NB.pvs("Layer#parentMatrix");
        this.so.reset();
        this.so.set(r8);
        int r1 = this.dyT.size() - 1;
    L8:
        if (r1 < 0) goto L10;
        this.so.preConcat(this.dyT.get(r1).Jd.Jd());
        r1 = r1 - 1;
        goto L8
    L10:
        com.bytedance.adsdk.lottie.NB.icD("Layer#parentMatrix");
        int r0 = 100;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Integer> r2 = this.Jd.pvs();
        if (r2 == null) goto L15;
        Integer r3 = r2.yiw();
        if (r3 == null) goto L15;
        r0 = r3.intValue();
    L15:
        int r10 = (int) ((((r9 / 255.0f) * r0) / 100.0f) * 255.0f);
        if (vG() == false) goto L18;
    L21:
        com.bytedance.adsdk.lottie.NB.pvs("Layer#computeBounds");
        pvs(this.bNS, this.so, false);
        icD(this.bNS, r8);
        this.so.preConcat(this.Jd.Jd());
        pvs(this.bNS, this.so);
        this.mnm.set(0.0f, 0.0f, r7.getWidth(), r7.getHeight());
        r7.getMatrix(this.Mxy);
        if (this.Mxy.isIdentity() == true) goto L25;
        Matrix r4 = this.Mxy;
        r4.invert(r4);
        this.Mxy.mapRect(this.mnm);
    L25:
        if (this.bNS.intersect(this.mnm) == true) goto L27;
        this.bNS.set(0.0f, 0.0f, 0.0f, 0.0f);
    L27:
        com.bytedance.adsdk.lottie.NB.icD("Layer#computeBounds");
        if (this.bNS.width() < 1.0f) goto L39;
        if (this.bNS.height() < 1.0f) goto L39;
        com.bytedance.adsdk.lottie.NB.pvs("Layer#saveLayer");
        this.Wyp.setAlpha(255);
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r7, this.bNS, this.Wyp);
        com.bytedance.adsdk.lottie.NB.icD("Layer#saveLayer");
        pvs(r7);
        com.bytedance.adsdk.lottie.NB.pvs("Layer#drawLayer");
        icD(r7, this.so, r10);
        com.bytedance.adsdk.lottie.NB.icD("Layer#drawLayer");
        if (Jd() == false) goto L35;
        pvs(r7, this.so);
    L35:
        if (vG() == false) goto L37;
        com.bytedance.adsdk.lottie.NB.pvs("Layer#drawMatte");
        com.bytedance.adsdk.lottie.NB.pvs("Layer#saveLayer");
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r7, this.bNS, this.Ju, 19);
        com.bytedance.adsdk.lottie.NB.icD("Layer#saveLayer");
        pvs(r7);
        this.ny.pvs(r7, r8, r10);
        com.bytedance.adsdk.lottie.NB.pvs("Layer#restoreLayer");
        r7.restore();
        com.bytedance.adsdk.lottie.NB.icD("Layer#restoreLayer");
        com.bytedance.adsdk.lottie.NB.icD("Layer#drawMatte");
    L37:
        com.bytedance.adsdk.lottie.NB.pvs("Layer#restoreLayer");
        r7.restore();
        com.bytedance.adsdk.lottie.NB.icD("Layer#restoreLayer");
    L39:
        if (this.Gp == false) goto L43;
        Paint r11 = this.ae;
        if (r11 == null) goto L43;
        r11.setStyle(Paint.Style.STROKE);
        this.ae.setColor(-251901);
        this.ae.setStrokeWidth(4.0f);
        r7.drawRect(this.bNS, this.ae);
        this.ae.setStyle(Paint.Style.FILL);
        this.ae.setColor(1357638635);
        r7.drawRect(this.bNS, this.ae);
    L43:
        vG(com.bytedance.adsdk.lottie.NB.icD(this.uc));
        return;
    L18:
        if (Jd() == true) goto L21;
        this.so.preConcat(this.Jd.Jd());
        com.bytedance.adsdk.lottie.NB.pvs("Layer#drawLayer");
        icD(r7, this.so, r10);
        com.bytedance.adsdk.lottie.NB.icD("Layer#drawLayer");
        vG(com.bytedance.adsdk.lottie.NB.icD(this.uc));
    }

    public void pvs(RectF r2, Matrix r3, boolean r4) {
        this.bNS.set(0.0f, 0.0f, 0.0f, 0.0f);
        qh();
        this.pvs.set(r3);
        if (r4 == false) goto L12;
        List<pvs> r5 = this.dyT;
        if (r5 == null) goto L9;
        int r6 = r5.size() - 1;
    L7:
        if (r6 < 0) goto L12;
        this.pvs.preConcat(this.dyT.get(r6).Jd.Jd());
        r6 = r6 - 1;
        goto L7
    L9:
        pvs r7 = this.ZhG;
        if (r7 == null) goto L12;
        this.pvs.preConcat(r7.Jd.Jd());
    L12:
        this.pvs.preConcat(this.Jd.Jd());
    }

    public void pvs(com.bytedance.adsdk.lottie.pvs.icD.pvs<?, ?> r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.dX.add(r2);
    }

    void pvs(pvs r1) {
        this.ny = r1;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<com.bytedance.adsdk.lottie.pvs.pvs.vG> r1, List<com.bytedance.adsdk.lottie.pvs.pvs.vG> r2) {
    }

    void pvs(boolean r2) {
        if (r2 == true) goto L4;
    L6:
        this.Gp = r2;
        return;
    L4:
        if (this.ae != null) goto L6;
        this.ae = new com.bytedance.adsdk.lottie.pvs.pvs();
        goto L6
    }

    public com.bytedance.adsdk.lottie.vG.icD.pvs sUS() {
        return this.vG.ny();
    }

    boolean vG() {
        if (this.ny == null) goto L6;
        return true;
    L6:
        return false;
    }

    public Wyp yiw() {
        return this.vG.ZhG();
    }
}
