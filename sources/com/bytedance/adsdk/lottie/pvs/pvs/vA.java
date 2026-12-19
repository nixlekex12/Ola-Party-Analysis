package com.bytedance.adsdk.lottie.pvs.pvs;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vA implements com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs, zM {
    private com.bytedance.adsdk.lottie.vG.icD.IP Jd;
    private final String icD;
    private final com.bytedance.adsdk.lottie.so pvs;
    private final com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> vG;

    public vA(com.bytedance.adsdk.lottie.so r1, com.bytedance.adsdk.lottie.vG.vG.pvs r2, com.bytedance.adsdk.lottie.vG.icD.Ju r3) {
        this.pvs = r1;
        this.icD = r3.pvs();
        com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> r4 = r3.icD().pvs();
        this.vG = r4;
        r2.pvs(r4);
        r4.pvs(this);
    }

    private static int icD(int r2, int r3) {
        int r0 = r2 / r3;
        if ((r2 ^ r3) < 0) goto L5;
        return r0;
    L5:
        if ((r3 * r0) != r2) goto L7;
        return r0;
    L7:
        return r0 - 1;
    }

    private com.bytedance.adsdk.lottie.vG.icD.IP icD(com.bytedance.adsdk.lottie.vG.icD.IP r11) {
        List<com.bytedance.adsdk.lottie.vG.pvs> r0 = r11.vG();
        boolean r1 = r11.icD();
        int r2 = r0.size() - 1;
        int r5 = 0;
    L3:
        if (r2 < 0) goto L28;
        com.bytedance.adsdk.lottie.vG.pvs r6 = r0.get(r2);
        com.bytedance.adsdk.lottie.vG.pvs r7 = r0.get(pvs(r2 - 1, r0.size()));
        if (r2 != 0) goto L8;
        if (r1 == true) goto L8;
        PointF r8 = r11.pvs();
    L9:
        if (r2 != 0) goto L12;
        if (r1 == true) goto L12;
        PointF r9 = r8;
    L13:
        PointF r10 = r6.pvs();
        if (r11.icD() == true) goto L19;
        if (r2 != 0) goto L19;
        if (r2 != (r0.size() - 1)) goto L19;
        boolean r12 = true;
    L21:
        if (r9.equals(r8) == true) goto L23;
    L26:
        r5 = r5 + 1;
    L27:
        r2 = r2 - 1;
        goto L3
    L23:
        if (r10.equals(r8) == false) goto L26;
        if (r12 == true) goto L26;
        r5 = r5 + 2;
    L19:
        r12 = false;
    L12:
        r9 = r7.icD();
    L8:
        r8 = r7.vG();
        goto L9
    L28:
        com.bytedance.adsdk.lottie.vG.icD.IP r13 = this.Jd;
        if (r13 != null) goto L31;
    L32:
        ArrayList r14 = new ArrayList(r5);
        int r3 = 0;
    L33:
        if (r3 >= r5) goto L35;
        r14.add(new com.bytedance.adsdk.lottie.vG.pvs());
        r3 = r3 + 1;
        goto L33
    L35:
        this.Jd = new com.bytedance.adsdk.lottie.vG.icD.IP(new PointF(0.0f, 0.0f), false, r14);
    L36:
        this.Jd.pvs(r1);
        return this.Jd;
    L31:
        if (r13.vG().size() == r5) goto L36;
        goto L32
    }

    private static int pvs(int r1, int r2) {
        return r1 - (icD(r1, r2) * r2);
    }

    public com.bytedance.adsdk.lottie.pvs.icD.pvs<Float, Float> icD() {
        return this.vG;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.zM
    public com.bytedance.adsdk.lottie.vG.icD.IP pvs(com.bytedance.adsdk.lottie.vG.icD.IP r19) {
        List<com.bytedance.adsdk.lottie.vG.pvs> r0 = r19.vG();
        if (r0.size() > 2) goto L5;
        return r19;
    L5:
        float r2 = this.vG.yiw().floatValue();
        if (r2 != 0.0f) goto L8;
        return r19;
    L8:
        com.bytedance.adsdk.lottie.vG.icD.IP r3 = icD(r19);
        r3.pvs(r19.pvs().x, r19.pvs().y);
        List<com.bytedance.adsdk.lottie.vG.pvs> r4 = r3.vG();
        boolean r5 = r19.icD();
        int r7 = 0;
        int r8 = 0;
    L10:
        if (r7 >= r0.size()) goto L38;
        com.bytedance.adsdk.lottie.vG.pvs r9 = r0.get(r7);
        com.bytedance.adsdk.lottie.vG.pvs r10 = r0.get(pvs(r7 - 1, r0.size()));
        com.bytedance.adsdk.lottie.vG.pvs r11 = r0.get(pvs(r7 - 2, r0.size()));
        if (r7 != 0) goto L15;
        if (r5 == true) goto L15;
        PointF r12 = r19.pvs();
    L16:
        if (r7 != 0) goto L19;
        if (r5 == true) goto L19;
        PointF r13 = r12;
    L20:
        PointF r14 = r9.pvs();
        PointF r15 = r11.vG();
        PointF r16 = r9.vG();
        if (r19.icD() == true) goto L26;
        if (r7 != 0) goto L26;
        if (r7 != (r0.size() - 1)) goto L26;
        boolean r6 = true;
    L28:
        if (r13.equals(r12) == true) goto L30;
    L36:
        com.bytedance.adsdk.lottie.vG.pvs r1 = r4.get(pvs(r8 - 1, r4.size()));
        com.bytedance.adsdk.lottie.vG.pvs r17 = r4.get(r8);
        r1.icD(r10.icD().x, r10.icD().y);
        r1.vG(r10.vG().x, r10.vG().y);
        r17.pvs(r9.pvs().x, r9.pvs().y);
    L37:
        r8 = r8 + 1;
        r7 = r7 + 1;
        r0 = r0;
        goto L10
    L30:
        if (r14.equals(r12) == false) goto L36;
        if (r6 == true) goto L36;
        float r18 = r12.x;
        float r20 = r18 - r15.x;
        float r110 = r12.y;
        float r111 = r110 - r15.y;
        float r112 = r16.x - r18;
        float r21 = r16.y - r110;
        float r22 = (float) Math.hypot(r20, r111);
        float r23 = (float) Math.hypot(r112, r21);
        float r24 = Math.min(r2 / r22, 0.5f);
        float r25 = Math.min(r2 / r23, 0.5f);
        float r26 = r12.x;
        float r27 = ((r15.x - r26) * r24) + r26;
        float r113 = r12.y;
        float r114 = ((r15.y - r113) * r24) + r113;
        float r28 = ((r16.x - r26) * r25) + r26;
        float r115 = ((r16.y - r113) * r25) + r113;
        float r29 = r27 - ((r27 - r26) * 0.5519f);
        float r116 = r114 - ((r114 - r113) * 0.5519f);
        float r30 = r28 - ((r28 - r26) * 0.5519f);
        float r117 = r115 - ((r115 - r113) * 0.5519f);
        com.bytedance.adsdk.lottie.vG.pvs r118 = r4.get(pvs(r8 - 1, r4.size()));
        com.bytedance.adsdk.lottie.vG.pvs r119 = r4.get(r8);
        r118.icD(r27, r114);
        r118.vG(r27, r114);
        if (r7 != 0) goto L35;
        r3.pvs(r27, r114);
    L35:
        r119.pvs(r29, r116);
        r8 = r8 + 1;
        com.bytedance.adsdk.lottie.vG.pvs r31 = r4.get(r8);
        r119.icD(r30, r117);
        r119.vG(r28, r115);
        r31.pvs(r28, r115);
    L26:
        r6 = false;
    L19:
        r13 = r10.icD();
    L15:
        r12 = r10.vG();
        goto L16
    L38:
        return r3;
    }

    @Override // com.bytedance.adsdk.lottie.pvs.icD.pvs.InterfaceC0194pvs
    public void pvs() {
        this.pvs.invalidateSelf();
    }

    @Override // com.bytedance.adsdk.lottie.pvs.pvs.vG
    public void pvs(List<vG> r1, List<vG> r2) {
    }
}
