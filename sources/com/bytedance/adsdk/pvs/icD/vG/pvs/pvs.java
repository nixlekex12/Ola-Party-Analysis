package com.bytedance.adsdk.pvs.icD.vG.pvs;

import com.bytedance.adsdk.pvs.icD.icD.pvs.rCZ;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class pvs extends sUS {
    public pvs() {
    }

    @Override // com.bytedance.adsdk.pvs.icD.vG.pvs.sUS
    public int pvs(String r3, int r4, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r5, com.bytedance.adsdk.pvs.icD.vG.pvs r6) {
        if (',' != pvs(r4, r3)) goto L5;
        r5.push(new rCZ(com.bytedance.adsdk.pvs.icD.Jd.Jd.NB));
        return r4 + 1;
    L5:
        return r6.pvs(r3, r4, r5);
    }
}
