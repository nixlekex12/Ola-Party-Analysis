package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class pvs implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, NB, qh {
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> IP;
    private final PathMeasure Jd;
    private final List<com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float>> Ju;
    private final List<C0195pvs> Mxy;
    private final Path NB;
    private final float[] Wyp;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> bNS;
    final Paint icD;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Integer> kj;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> mnm;
    protected final com.bytedance.adsdk.lottie.vG.vG.pvs pvs;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> qh;
    private final Path sUS;
    private final com.bytedance.adsdk.lottie.so so;
    private com.bytedance.adsdk.lottie.pvs.icD.vG vA;
    float vG;
    private final RectF yiw;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.pvs.pvs.pvs$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.pvs.pvs.pvs$pvs, reason: collision with other inner class name */
    private static final class C0195pvs {
        private final rCZ icD;
        private final List<Ju> pvs;

        private C0195pvs(rCZ r2) {
            this.pvs = new ArrayList();
            this.icD = r2;
        }

        /* synthetic */ C0195pvs(rCZ r1, AnonymousClass1 r2) {
            this(r1);
        }

        static /* synthetic */ rCZ icD(C0195pvs r0) {
            return r0.icD;
        }

        static /* synthetic */ List pvs(C0195pvs r0) {
            return r0.pvs;
        }
    }

    pvs(com.bytedance.adsdk.lottie.so r3, com.bytedance.adsdk.lottie.vG.vG.pvs r4, Paint.Cap r5, Paint.Join r6, float r7, com.bytedance.adsdk.lottie.vG.pvs.Jd r8, com.bytedance.adsdk.lottie.vG.pvs.icD r9, List<com.bytedance.adsdk.lottie.vG.pvs.icD> r10, com.bytedance.adsdk.lottie.vG.pvs.icD r11) {
        this.Jd = new PathMeasure();
        this.NB = new Path();
        this.sUS = new Path();
        this.yiw = new RectF();
        this.Mxy = new ArrayList();
        com.bytedance.adsdk.lottie.pvs.pvs r0 = new com.bytedance.adsdk.lottie.pvs.pvs(1);
        this.icD = r0;
        this.vG = 0.0f;
        this.so = r3;
        this.pvs = r4;
        r0.setStyle(Paint.Style.STROKE);
        r0.setStrokeCap(r5);
        r0.setStrokeJoin(r6);
        r0.setStrokeMiter(r7);
        this.kj = r8.pvs();
        this.qh = r9.pvs();
        if (r11 != null) goto L5;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r12 = null;
    L6:
        this.IP = r12;
        this.Ju = new ArrayList(r10.size());
        this.Wyp = new float[r10.size()];
        int r13 = 0;
        int r14 = 0;
    L8:
        if (r14 >= r10.size()) goto L10;
        this.Ju.add(r10.get(r14).pvs());
        r14 = r14 + 1;
        goto L8
    L10:
        r4.pvs(this.kj);
        r4.pvs(this.qh);
        int r15 = 0;
    L12:
        if (r15 >= this.Ju.size()) goto L14;
        r4.pvs(this.Ju.get(r15));
        r15 = r15 + 1;
        goto L12
    L14:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r16 = this.IP;
        if (r16 == null) goto L17;
        r4.pvs(r16);
    L17:
        this.kj.pvs(this);
        this.qh.pvs(this);
    L19:
        if (r13 >= r10.size()) goto L21;
        this.Ju.get(r13).pvs(this);
        r13 = r13 + 1;
        goto L19
    L21:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r17 = this.IP;
        if (r17 == null) goto L25;
        r17.pvs(this);
    L25:
        if (r4.sUS() == null) goto L28;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r18 = r4.sUS().pvs().pvs();
        this.mnm = r18;
        r18.pvs(this);
        r4.pvs(this.mnm);
    L28:
        if (r4.yiw() == null) goto L34;
        this.vA = new com.bytedance.adsdk.lottie.pvs.icD.vG(this, r4, r4.yiw());
        return;
    L34:
        return;
    L5:
        r12 = r11.pvs();
        goto L6
    }

    private void pvs(Canvas r17, C0195pvs r18, Matrix r19) {
        com.bytedance.adsdk.lottie.NB.pvs("StrokeContent#applyTrimPath");
        if (C0195pvs.icD(r18) != null) goto L6;
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#applyTrimPath");
        return;
    L6:
        this.NB.reset();
        int r4 = C0195pvs.pvs(r18).size() - 1;
    L7:
        if (r4 < 0) goto L9;
        this.NB.addPath(((Ju) C0195pvs.pvs(r18).get(r4)).Jd(), r19);
        r4 = r4 - 1;
        goto L7
    L9:
        float r5 = C0195pvs.icD(r18).vG().yiw().floatValue() / 100.0f;
        float r6 = C0195pvs.icD(r18).Jd().yiw().floatValue() / 100.0f;
        float r7 = C0195pvs.icD(r18).NB().yiw().floatValue() / 360.0f;
        if (r5 < 0.01f) goto L12;
    L15:
        this.Jd.setPath(this.NB, false);
        float r8 = this.Jd.getLength();
    L17:
        if (this.Jd.nextContour() == false) goto L19;
        r8 = r8 + this.Jd.getLength();
        goto L17
    L19:
        float r9 = r7 * r8;
        float r10 = (r5 * r8) + r9;
        float r11 = Math.min((r6 * r8) + r9, (r10 + r8) - 1.0f);
        int r12 = C0195pvs.pvs(r18).size() - 1;
        float r13 = 0.0f;
    L20:
        if (r12 < 0) goto L51;
        this.sUS.set(((Ju) C0195pvs.pvs(r18).get(r12)).Jd());
        this.sUS.transform(r19);
        this.Jd.setPath(this.sUS, false);
        float r14 = this.Jd.getLength();
        if (r11 <= r8) goto L32;
        float r15 = r11 - r8;
        if (r15 >= (r13 + r14)) goto L32;
        if (r13 >= r15) goto L32;
        if (r10 <= r8) goto L30;
        float r16 = (r10 - r8) / r14;
    L31:
        float r110 = Math.min(r15 / r14, 1.0f);
    L49:
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(this.sUS, r16, r110, 0.0f);
    L40:
        r17.drawPath(this.sUS, this.icD);
    L50:
        r13 = r13 + r14;
        r12 = r12 - 1;
        goto L20
    L30:
        r16 = 0.0f;
    L32:
        float r111 = r13 + r14;
        if (r111 < r10) goto L50;
        if (r13 > r11) goto L50;
        if (r111 > r11) goto L42;
        if (r10 < r13) goto L40;
    L42:
        if (r10 >= r13) goto L44;
        r16 = 0.0f;
    L46:
        if (r11 <= r111) goto L48;
        r110 = 1.0f;
        goto L49
    L48:
        r110 = (r11 - r13) / r14;
        goto L49
    L44:
        r16 = (r10 - r13) / r14;
        goto L46
    L51:
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#applyTrimPath");
        return;
    L12:
        if (r6 <= 0.99f) goto L15;
        r17.drawPath(this.NB, this.icD);
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#applyTrimPath");
    }

    private void pvs(Matrix r6) {
        com.bytedance.adsdk.lottie.NB.pvs("StrokeContent#applyDashPattern");
        if (this.Ju.isEmpty() == false) goto L6;
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#applyDashPattern");
        return;
    L6:
        float r7 = com.bytedance.adsdk.lottie.sUS.sUS.pvs(r6);
        int r1 = 0;
    L8:
        if (r1 >= this.Ju.size()) goto L18;
        this.Wyp[r1] = this.Ju.get(r1).yiw().floatValue();
        if ((r1 % 2) != 0) goto L14;
        float[] r2 = this.Wyp;
        if (r2[r1] >= 1.0f) goto L17;
        r2[r1] = 1.0f;
    L17:
        float[] r3 = this.Wyp;
        r3[r1] = r3[r1] * r7;
        r1 = r1 + 1;
        goto L8
    L14:
        float[] r4 = this.Wyp;
        if (r4[r1] >= 0.1f) goto L17;
        r4[r1] = 0.1f;
        goto L17
    L18:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<?, Float> r5 = this.IP;
        if (r5 != null) goto L21;
        float r8 = 0.0f;
    L22:
        this.icD.setPathEffect(new DashPathEffect(this.Wyp, r8));
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#applyDashPattern");
        return;
    L21:
        r8 = r7 * r5.yiw().floatValue();
        goto L22
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        this.so.invalidateSelf();
    }

    public void pvs(Canvas r7, Matrix r8, int r9) {
        com.bytedance.adsdk.lottie.NB.pvs("StrokeContent#draw");
        if (com.bytedance.adsdk.lottie.sUS.sUS.icD(r8) == false) goto L6;
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#draw");
        return;
    L6:
        int r3 = 0;
        this.icD.setAlpha(com.bytedance.adsdk.lottie.sUS.NB.pvs((int) ((((r9 / 255.0f) * ((com.bytedance.adsdk.lottie.pvs.icD.sUS) this.kj).Mxy()) / 100.0f) * 255.0f), 0, 255));
        this.icD.setStrokeWidth(((com.bytedance.adsdk.lottie.pvs.icD.Jd) this.qh).Mxy() * com.bytedance.adsdk.lottie.sUS.sUS.pvs(r8));
        if (this.icD.getStrokeWidth() > 0.0f) goto L10;
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#draw");
        return;
    L10:
        pvs(r8);
        com.bytedance.adsdk.lottie.pvs.icD.pvs<ColorFilter, ColorFilter> r10 = this.bNS;
        if (r10 == null) goto L13;
        this.icD.setColorFilter(r10.yiw());
    L13:
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r11 = this.mnm;
        if (r11 == null) goto L22;
        float r12 = r11.yiw().floatValue();
        if (r12 != 0.0f) goto L19;
        this.icD.setMaskFilter(null);
    L21:
        this.vG = r12;
        goto L22
    L19:
        if (r12 == this.vG) goto L21;
        this.icD.setMaskFilter(this.pvs.icD(r12));
    L22:
        com.bytedance.adsdk.lottie.pvs.icD.vG r13 = this.vA;
        if (r13 == null) goto L26;
        r13.pvs(this.icD);
    L26:
        if (r3 >= this.Mxy.size()) goto L35;
        C0195pvs r14 = this.Mxy.get(r3);
        if (C0195pvs.icD(r14) == null) goto L30;
        pvs(r7, r14, r8);
    L34:
        r3 = r3 + 1;
        goto L26
    L30:
        com.bytedance.adsdk.lottie.NB.pvs("StrokeContent#buildPath");
        this.NB.reset();
        int r2 = C0195pvs.pvs(r14).size() - 1;
    L31:
        if (r2 < 0) goto L33;
        this.NB.addPath(((Ju) C0195pvs.pvs(r14).get(r2)).Jd(), r8);
        r2 = r2 - 1;
        goto L31
    L33:
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#buildPath");
        com.bytedance.adsdk.lottie.NB.pvs("StrokeContent#drawPath");
        r7.drawPath(this.NB, this.icD);
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#drawPath");
        goto L34
    L35:
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#draw");
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r7, Matrix r8, boolean r9) {
        com.bytedance.adsdk.lottie.NB.pvs("StrokeContent#getBounds");
        this.NB.reset();
        int r1 = 0;
    L4:
        if (r1 >= this.Mxy.size()) goto L10;
        C0195pvs r2 = this.Mxy.get(r1);
        int r3 = 0;
    L7:
        if (r3 >= C0195pvs.pvs(r2).size()) goto L9;
        this.NB.addPath(((Ju) C0195pvs.pvs(r2).get(r3)).Jd(), r8);
        r3 = r3 + 1;
        goto L7
    L9:
        r1 = r1 + 1;
        goto L4
    L10:
        this.NB.computeBounds(this.yiw, false);
        float r10 = ((com.bytedance.adsdk.lottie.pvs.icD.Jd) this.qh).Mxy();
        RectF r0 = this.yiw;
        float r11 = r10 / 2.0f;
        r0.set(r0.left - r11, r0.top - r11, r0.right + r11, r0.bottom + r11);
        r7.set(this.yiw);
        r7.set(r7.left - 1.0f, r7.top - 1.0f, r7.right + 1.0f, r7.bottom + 1.0f);
        com.bytedance.adsdk.lottie.NB.icD("StrokeContent#getBounds");
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r8, List<vG> r9) {
        int r0 = r8.size() - 1;
        AnonymousClass1 r1 = null;
        rCZ r2 = null;
    L3:
        if (r0 < 0) goto L10;
        vG r3 = r8.get(r0);
        if ((r3 instanceof rCZ) == false) goto L9;
        rCZ r4 = (rCZ) r3;
        if (r4.icD() != com.bytedance.adsdk.lottie.vG.icD.zM.pvs.icD) goto L9;
        r2 = r4;
    L9:
        r0 = r0 - 1;
        goto L3
    L10:
        if (r2 == null) goto L12;
        r2.pvs(this);
    L12:
        int r10 = r9.size() - 1;
        C0195pvs r5 = null;
    L13:
        if (r10 < 0) goto L27;
        vG r6 = r9.get(r10);
        if ((r6 instanceof rCZ) == false) goto L22;
        rCZ r7 = (rCZ) r6;
        if (r7.icD() != com.bytedance.adsdk.lottie.vG.icD.zM.pvs.icD) goto L22;
        if (r5 == null) goto L20;
        this.Mxy.add(r5);
    L20:
        r5 = new C0195pvs(r7, r1);
        r7.pvs(this);
    L26:
        r10 = r10 - 1;
    L22:
        if ((r6 instanceof Ju) == false) goto L26;
        if (r5 != null) goto L25;
        r5 = new C0195pvs(r2, r1);
    L25:
        C0195pvs.pvs(r5).add((Ju) r6);
        goto L26
    L27:
        if (r5 == null) goto L38;
        this.Mxy.add(r5);
        return;
    }
}
