package com.bytedance.adsdk.lottie.vG.pvs;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vG extends IP<com.bytedance.adsdk.lottie.vG.icD.Jd, com.bytedance.adsdk.lottie.vG.icD.Jd> {
    public vG(List<com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd>> r1) {
        super(pvs(r1));
    }

    private static com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd> pvs(com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd> r4) {
        com.bytedance.adsdk.lottie.vG.icD.Jd r0 = r4.pvs;
        com.bytedance.adsdk.lottie.vG.icD.Jd r1 = r4.icD;
        if (r0 == null) goto L10;
        if (r1 != null) goto L6;
        return r4;
    L6:
        if (r0.pvs().length == r1.pvs().length) goto L12;
        float[] r2 = pvs(r0.pvs(), r1.pvs());
        return r4.pvs(r0.pvs(r2), r1.pvs(r2));
    L12:
        return r4;
    L10:
        return r4;
    }

    private static List<com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd>> pvs(List<com.bytedance.adsdk.lottie.yiw.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd>> r2) {
        int r0 = 0;
    L4:
        if (r0 >= r2.size()) goto L6;
        r2.set(r0, pvs(r2.get(r0)));
        r0 = r0 + 1;
        goto L4
    L6:
        return r2;
    }

    static float[] pvs(float[] r6, float[] r7) {
        int r0 = r6.length + r7.length;
        float[] r1 = new float[r0];
        System.arraycopy(r6, 0, r1, 0, r6.length);
        System.arraycopy(r7, 0, r1, r6.length, r7.length);
        Arrays.sort(r1);
        float r8 = Float.NaN;
        int r9 = 0;
        int r2 = 0;
    L3:
        if (r9 >= r0) goto L9;
        float r4 = r1[r9];
        if (r4 == r8) goto L7;
        r1[r2] = r4;
        r2 = r2 + 1;
        r8 = r1[r9];
    L7:
        r9 = r9 + 1;
        goto L3
    L9:
        return Arrays.copyOfRange(r1, 0, r2);
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.IP, com.bytedance.adsdk.lottie.vG.pvs.Ju
    public /* bridge */ /* synthetic */ boolean icD() {
        return super.icD();
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.Ju
    public com.bytedance.adsdk.lottie.pvs.icD.pvs<com.bytedance.adsdk.lottie.vG.icD.Jd, com.bytedance.adsdk.lottie.vG.icD.Jd> pvs() {
        return new com.bytedance.adsdk.lottie.pvs.icD.NB(this.pvs);
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.IP
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.bytedance.adsdk.lottie.vG.pvs.IP, com.bytedance.adsdk.lottie.vG.pvs.Ju
    public /* bridge */ /* synthetic */ List vG() {
        return super.vG();
    }
}
