package com.bytedance.adsdk.pvs.icD.vG.pvs;

import com.bytedance.adsdk.pvs.icD.icD.pvs.mnm;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class so extends sUS {
    public so() {
    }

    @Override // com.bytedance.adsdk.pvs.icD.vG.pvs.sUS
    public int pvs(String r7, int r8, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r9, com.bytedance.adsdk.pvs.icD.vG.pvs r10) {
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.Jd(pvs(r8, r7)) == false) goto L5;
        int r2 = r8 + 1;
        String r11 = new String(new char[]{pvs(r8, r7), pvs(r2, r7)});
        if (com.bytedance.adsdk.pvs.icD.Jd.vG.pvs(r11) == null) goto L10;
        r9.push(new mnm(com.bytedance.adsdk.pvs.icD.Jd.vG.pvs(r11)));
        return r8 + 2;
    L10:
        String r12 = String.valueOf(pvs(r8, r7));
        if (com.bytedance.adsdk.pvs.icD.Jd.vG.pvs(r12) == null) goto L15;
        r9.push(new mnm(com.bytedance.adsdk.pvs.icD.Jd.vG.pvs(r12)));
        return r2;
    L15:
        throw new IllegalArgumentException("Unrecognized:" + r12 + "examine:" + r7.substring(0, r8));
    L5:
        return r10.pvs(r7, r8, r9);
    }
}
