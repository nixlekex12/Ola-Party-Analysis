package com.bytedance.adsdk.pvs.icD.vG.pvs;

import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class NB extends sUS {
    public NB() {
    }

    @Override // com.bytedance.adsdk.pvs.icD.vG.pvs.sUS
    public int pvs(String r4, int r5, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r6, com.bytedance.adsdk.pvs.icD.vG.pvs r7) {
        int r0 = r5;
    L3:
        char r1 = pvs(r0, r4);
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.icD(r1) == true) goto L14;
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.vG(r1) == true) goto L14;
        if (r1 != '(') goto L11;
        r6.push(new com.bytedance.adsdk.pvs.icD.icD.pvs.Wyp(r4.substring(r5, r0)));
        return r0 + 1;
    L11:
        return r7.pvs(r4, r5, r6);
    L14:
        r0 = r0 + 1;
        goto L3
    }
}
