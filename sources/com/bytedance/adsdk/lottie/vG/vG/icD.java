package com.bytedance.adsdk.lottie.vG.vG;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.component.sdk.annotation.FloatRange;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class icD extends pvs {
    private final RectF Mxy;
    private final RectF Wyp;
    private boolean kj;
    private final Paint qh;
    private final List<pvs> so;
    private com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> yiw;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.vG.vG.icD$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[Jd.icD.values().length];
            pvs = r0;
            r0[Jd.icD.icD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            pvs[Jd.icD.vG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public icD(com.bytedance.adsdk.lottie.so r10, Jd r11, List<Jd> r12, com.bytedance.adsdk.lottie.sUS r13) {
        super(r10, r11);
        this.so = new ArrayList();
        this.Mxy = new RectF();
        this.Wyp = new RectF();
        this.qh = new Paint();
        this.kj = true;
        com.bytedance.adsdk.lottie.vG.pvs.icD r14 = r11.rCZ();
        if (r14 == null) goto L5;
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r15 = r14.pvs();
        this.yiw = r15;
        pvs(r15);
        this.yiw.pvs(this);
    L6:
        LongSparseArray r16 = new LongSparseArray(r13.Mxy().size());
        int r2 = r12.size() - 1;
        pvs r3 = null;
    L7:
        int r4 = 0;
        if (r2 < 0) goto L26;
        Jd r5 = r12.get(r2);
        pvs r6 = pvs.pvs(this, r5, r10, r13);
        if (r6 == null) goto L24;
        r16.put(r6.icD().NB(), r6);
        if (r3 == null) goto L14;
        r3.pvs(r6);
        r3 = null;
        goto L24
    L14:
        this.so.add(0, r6);
        if (r5 == null) goto L24;
        Jd.icD r7 = r5.kj();
        if (r7 == null) goto L24;
        int r8 = AnonymousClass1.pvs[r7.ordinal()];
        if (r8 != 1) goto L21;
    L23:
        r3 = r6;
        goto L24
    L21:
        if (r8 == 2) goto L23;
    L24:
        r2 = r2 - 1;
    L26:
        if (r4 >= r16.size()) goto L33;
        pvs r17 = (pvs) r16.get(r16.keyAt(r4));
        if (r17 == null) goto L32;
        pvs r18 = (pvs) r16.get(r17.icD().Ju());
        if (r18 == null) goto L32;
        r17.icD(r18);
    L32:
        r4 = r4 + 1;
        goto L26
    L33:
        return;
    L5:
        this.yiw = null;
        goto L6
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    void icD(Canvas r8, Matrix r9, int r10) {
        com.bytedance.adsdk.lottie.NB.pvs("CompositionLayer#draw");
        this.Wyp.set(0.0f, 0.0f, this.vG.so(), this.vG.Mxy());
        r9.mapRect(this.Wyp);
        if (this.icD.yiw() == true) goto L5;
    L8:
        boolean r1 = false;
    L9:
        if (r1 == false) goto L11;
        this.qh.setAlpha(r10);
        com.bytedance.adsdk.lottie.sUS.sUS.pvs(r8, this.Wyp, this.qh);
    L12:
        if (r1 == false) goto L14;
        r10 = 255;
    L14:
        int r2 = this.so.size() - 1;
    L15:
        if (r2 < 0) goto L30;
        if (this.kj == false) goto L19;
    L21:
        boolean r3 = false;
    L22:
        if (r3 == false) goto L24;
    L26:
        boolean r4 = true;
    L27:
        if (r4 == false) goto L29;
        this.so.get(r2).pvs(r8, r9, r10);
    L29:
        r2 = r2 - 1;
        goto L15
    L24:
        if (this.Wyp.isEmpty() == true) goto L26;
        r4 = r8.clipRect(this.Wyp);
        goto L27
    L19:
        if ("__container".equals(this.vG.sUS()) == false) goto L21;
        r3 = true;
        goto L22
    L30:
        r8.restore();
        com.bytedance.adsdk.lottie.NB.icD("CompositionLayer#draw");
        return;
    L11:
        r8.save();
        goto L12
    L5:
        if (this.so.size() <= 1) goto L8;
        if (r10 == 255) goto L8;
        r1 = true;
        goto L9
    }

    public void icD(boolean r1) {
        this.kj = r1;
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    public void pvs(@FloatRange(from = 0.0d, to = CrashConfig.DEFAULT_CRASH_SAMPLING_PERCENT) float r4) {
        super.pvs(r4);
        if (this.yiw == null) goto L6;
        r4 = ((this.yiw.yiw().floatValue() * this.vG.pvs().so()) - this.vG.pvs().sUS()) / (this.icD.OT().Ju() + 0.01f);
    L6:
        if (this.yiw != null) goto L9;
        r4 = r4 - this.vG.vG();
    L9:
        if (this.vG.icD() != 0.0f) goto L11;
    L13:
        int r0 = this.so.size() - 1;
    L14:
        if (r0 < 0) goto L16;
        this.so.get(r0).pvs(r4);
        r0 = r0 - 1;
        goto L14
    L16:
        return;
    L11:
        if ("__container".equals(this.vG.sUS()) == true) goto L13;
        r4 = r4 / this.vG.icD();
        goto L13
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs, com.bytedance.adsdk.lottie.pvs.pvs.NB
    public void pvs(RectF r4, Matrix r5, boolean r6) {
        super.pvs(r4, r5, r6);
        int r7 = this.so.size() - 1;
    L3:
        if (r7 < 0) goto L5;
        this.Mxy.set(0.0f, 0.0f, 0.0f, 0.0f);
        this.so.get(r7).pvs(this.Mxy, this.pvs, true);
        r4.union(this.Mxy);
        r7 = r7 - 1;
        goto L3
    }

    @Override // com.bytedance.adsdk.lottie.vG.vG.pvs
    public void pvs(boolean r3) {
        super.pvs(r3);
        Iterator<pvs> r0 = this.so.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().pvs(r3);
        goto L4
    }
}
