package com.bytedance.adsdk.pvs.icD.vG.pvs;

import com.bytedance.adsdk.pvs.icD.icD.pvs.uc;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class icD extends sUS {
    public icD() {
    }

    @Override // com.bytedance.adsdk.pvs.icD.vG.pvs.sUS
    public int pvs(String r4, int r5, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r6, com.bytedance.adsdk.pvs.icD.vG.pvs r7) {
        if ('\'' != pvs(r5, r4)) goto L5;
        int r8 = r5 + 1;
        int r9 = r4.length();
        int r0 = r8;
    L7:
        if (r0 >= r9) goto L12;
        if (pvs(r0, r4) == '\'') goto L12;
        r0 = r0 + 1;
    L12:
        if (pvs(r0, r4) != '\'') goto L16;
        r6.push(new uc(r4.substring(r8, r0)));
        return r0 + 1;
    L16:
        throw new com.bytedance.adsdk.pvs.pvs.pvs("String expression not surrounded by '", r4.substring(r8 - 1));
    L5:
        return r7.pvs(r4, r5, r6);
    }
}
