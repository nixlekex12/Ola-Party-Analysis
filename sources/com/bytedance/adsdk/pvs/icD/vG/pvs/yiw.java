package com.bytedance.adsdk.pvs.icD.vG.pvs;

import com.bytedance.adsdk.pvs.icD.icD.pvs.bNS;
import java.util.Deque;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends sUS {
    public yiw() {
    }

    private boolean pvs(String r4, int r5, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r6) {
        if ('-' != pvs(r5, r4)) goto L16;
        if (r6.peek() == null) goto L10;
        if (com.bytedance.adsdk.pvs.icD.Jd.vG.pvs(r6.peek().pvs()) == true) goto L10;
        return false;
    L10:
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.vG(pvs(r5 + 1, r4)) == false) goto L14;
        return true;
    L14:
        throw new IllegalArgumentException("Unrecognized - symbol, not a negative number or operator, problem range:" + r4.substring(0, r5));
    L16:
        return com.bytedance.adsdk.pvs.icD.NB.pvs.vG(pvs(r5, r4));
    }

    @Override // com.bytedance.adsdk.pvs.icD.vG.pvs.sUS
    public int pvs(String r5, int r6, Deque<com.bytedance.adsdk.pvs.icD.icD.pvs> r7, com.bytedance.adsdk.pvs.icD.vG.pvs r8) {
        if (pvs(r5, r6, r7) == true) goto L7;
        return r8.pvs(r5, r6, r7);
    L7:
        if (pvs(r6, r5) != '-') goto L9;
        int r9 = r6 + 1;
    L10:
        boolean r0 = false;
    L11:
        char r1 = pvs(r9, r5);
        if (com.bytedance.adsdk.pvs.icD.NB.pvs.vG(r1) == true) goto L21;
        if (r0 == true) goto L16;
        if (r1 == '.') goto L21;
    L16:
        if (r1 == '.') goto L20;
        r7.push(new bNS(r5.substring(r6, r9)));
        return r9;
    L20:
        throw new IllegalArgumentException("Illegal negative number format, problem interval:" + r5.substring(r6, r9));
    L21:
        r9 = r9 + 1;
        if (r1 != '.') goto L11;
        r0 = true;
        goto L11
    L9:
        r9 = r6;
        goto L10
    }
}
