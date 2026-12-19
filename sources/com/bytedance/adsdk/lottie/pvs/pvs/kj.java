package com.bytedance.adsdk.lottie.pvs.pvs;

import android.annotation.TargetApi;
import android.graphics.Path;
import com.huawei.hms.api.ConnectionResult;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
public class kj implements Ju, Wyp {
    private final String Jd;
    private final List<Ju> NB;
    private final Path icD;
    private final Path pvs;
    private final com.bytedance.adsdk.lottie.vG.icD.Mxy sUS;
    private final Path vG;

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.pvs.pvs.kj$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs.values().length];
            pvs = r0;
            r0[com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs.pvs.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            pvs[com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs.icD.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            pvs[com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs.vG.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            pvs[com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs.Jd.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            pvs[com.bytedance.adsdk.lottie.vG.icD.Mxy.pvs.NB.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public kj(com.bytedance.adsdk.lottie.vG.icD.Mxy r2) {
        this.pvs = new Path();
        this.icD = new Path();
        this.vG = new Path();
        this.NB = new ArrayList();
        this.Jd = r2.pvs();
        this.sUS = r2;
    }

    private void pvs() {
        int r0 = 0;
    L4:
        if (r0 >= this.NB.size()) goto L6;
        this.vG.addPath(this.NB.get(r0).Jd());
        r0 = r0 + 1;
        goto L4
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private void pvs(Path.Op r7) {
        this.icD.reset();
        this.pvs.reset();
        int r0 = this.NB.size() - 1;
    L3:
        if (r0 <= 0) goto L11;
        Ju r1 = this.NB.get(r0);
        if ((r1 instanceof Jd) == false) goto L9;
        Jd r2 = (Jd) r1;
        List<Ju> r3 = r2.icD();
        int r4 = r3.size() - 1;
    L7:
        if (r4 < 0) goto L10;
        Path r5 = r3.get(r4).Jd();
        r5.transform(r2.vG());
        this.icD.addPath(r5);
        r4 = r4 - 1;
    L10:
        r0 = r0 - 1;
        goto L3
    L9:
        this.icD.addPath(r1.Jd());
        goto L10
    L11:
        int r6 = 0;
        Ju r8 = this.NB.get(0);
        if ((r8 instanceof Jd) == false) goto L17;
        Jd r9 = (Jd) r8;
        List<Ju> r10 = r9.icD();
    L15:
        if (r6 >= r10.size()) goto L18;
        Path r11 = r10.get(r6).Jd();
        r11.transform(r9.vG());
        this.pvs.addPath(r11);
        r6 = r6 + 1;
    L18:
        this.vG.op(this.pvs, this.icD, r7);
        return;
    L17:
        this.pvs.set(r8.Jd());
        goto L18
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Ju
    public Path Jd() {
        this.vG.reset();
        if (this.sUS.vG() == true) goto L5;
        int r0 = AnonymousClass1.pvs[this.sUS.icD().ordinal()];
        if (r0 != 1) goto L9;
        pvs();
    L24:
        return this.vG;
    L9:
        if (r0 != 2) goto L11;
        Path.Op r1 = Path.Op.UNION;
    L21:
        pvs(r1);
        goto L24
    L11:
        if (r0 != 3) goto L13;
        r1 = Path.Op.REVERSE_DIFFERENCE;
        goto L21
    L13:
        if (r0 != 4) goto L15;
        r1 = Path.Op.INTERSECT;
        goto L21
    L15:
        if (r0 != 5) goto L24;
        r1 = Path.Op.XOR;
        goto L21
    L5:
        return this.vG;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r3, List<vG> r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.NB.size()) goto L6;
        this.NB.get(r0).pvs(r3, r4);
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.Wyp
    public void pvs(ListIterator<vG> r3) {
    L3:
        if (r3.hasPrevious() == false) goto L7;
        if (r3.previous() != this) goto L3;
    L7:
        if (r3.hasPrevious() == false) goto L11;
        vG r0 = r3.previous();
        if ((r0 instanceof Ju) == false) goto L7;
        this.NB.add((Ju) r0);
        r3.remove();
        goto L7
    }
}
