package com.bytedance.adsdk.pvs.icD.vG.pvs;

import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public abstract class sUS {
    public sUS() {
    }

    protected int icD(int r2, String r3) {
    L3:
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.pvs(pvs(r2, r3)) == false) goto L5;
        r2 = r2 + 1;
        goto L3
    L5:
        return r2;
    }

    protected char pvs(int r2, String r3) {
        if (r2 < r3.length()) goto L7;
        return 26;
    L7:
        return r3.charAt(r2);
    }

    public abstract int pvs(String r1, int r2, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r3, com.bytedance.adsdk.pvs.icD.vG.pvs r4);
}
