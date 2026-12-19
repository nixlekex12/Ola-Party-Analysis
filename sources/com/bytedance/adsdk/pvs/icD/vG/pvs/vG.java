package com.bytedance.adsdk.pvs.icD.vG.pvs;

import com.bytedance.adsdk.pvs.icD.icD.pvs.OT;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class vG extends sUS {
    public vG() {
    }

    private int pvs(String r5, int r6, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r7) {
        int r0 = 0;
    L3:
        int r1 = r0 + r6;
        char r2 = pvs(r1, r5);
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.icD(r2) == true) goto L24;
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.vG(r2) == true) goto L24;
        if ('.' == r2) goto L24;
        if ('[' == r2) goto L24;
        if (']' == r2) goto L24;
        if ('_' == r2) goto L24;
        if ('-' == r2) goto L24;
        String r8 = r5.substring(r6, r1);
        if (com.bytedance.adsdk.pvs.icD.Jd.pvs.pvs(r8) == null) goto L21;
        com.bytedance.adsdk.pvs.icD.icD.pvs r9 = new com.bytedance.adsdk.pvs.icD.icD.pvs.yiw(r8);
    L22:
        r7.push(r9);
        return r1;
    L21:
        r9 = new OT(r8);
    L24:
        r0 = r0 + 1;
        goto L3
    }

    @Override // com.bytedance.adsdk.pvs.icD.vG.pvs.sUS
    public int pvs(String r2, int r3, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r4, com.bytedance.adsdk.pvs.icD.vG.pvs r5) {
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.icD(pvs(r3, r2)) == true) goto L7;
        return r5.pvs(r2, r3, r4);
    L7:
        return pvs(r2, r3, r4);
    }
}
