package com.bytedance.sdk.openadsdk.mnm.pvs;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.jlb;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    private static final Map<Integer, icD> pvs = null;

    public static class pvs {
        public int icD;
        public int pvs;

        public pvs(int r2) {
            this.icD = -1;
            this.pvs = r2;
        }
    }

    static {
        pvs = new ConcurrentHashMap();
    }

    public static Integer icD(cR r2) {
        return Integer.valueOf((r2.Yjw() + r2.neB()).hashCode());
    }

    public static void icD(Integer r1) {
        pvs.remove(r1);
    }

    private static icD pvs(View r3, cR r4, boolean r5, pvs r6) {
        if (r3 == null) goto L15;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.neB() == null) goto L18;
        Integer r0 = icD(r4);
        Map<Integer, icD> r1 = pvs;
        if (r1.containsKey(r0) == false) goto L13;
        icD r7 = r1.get(r0);
        if (r7 == null) goto L12;
        r7.pvs(r3);
    L12:
        return r7;
    L13:
        icD r8 = icD.pvs(r5, r0, r3, r4, r6);
        r1.put(r0, r8);
        return r8;
    L18:
        return null;
    L15:
        return null;
    }

    public static icD pvs(Integer r1) {
        return pvs.get(r1);
    }

    public static void pvs(View r2, cR r3, pvs r4) {
        if (r2 == null) goto L13;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.GcG() == true) goto L15;
        boolean r0 = vG(r3);
        if (rCZ.icD(r3) == false) goto L11;
        if (r4 == null) goto L11;
        r4.pvs = -1;
    L11:
        pvs(pvs(r2, r3, r0, r4));
        return;
    L15:
        return;
    }

    public static void pvs(cR r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.neB() == null) goto L15;
        Integer r3 = icD(r2);
        Map<Integer, icD> r0 = pvs;
        icD r1 = r0.get(r3);
        if (r1 == null) goto L9;
        r1.Wyp();
    L9:
        icD(r3);
        if (r0.size() > 0) goto L14;
        yiw.pvs();
        return;
    L14:
        return;
    }

    public static void pvs(cR r1, int r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.neB() == null) goto L9;
        Integer r3 = icD(r1);
        pvs(pvs.get(r3), r2);
        return;
    }

    private static void pvs(icD r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.pvs();
    }

    public static void pvs(icD r0, int r1) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.pvs(r1);
    }

    private static boolean vG(cR r4) {
        if (r4 != null) goto L5;
        return false;
    L5:
        String r1 = jlb.pvs(r4);
        if ("open_ad".equals(r1) == false) goto L8;
    L13:
        boolean r2 = true;
    L14:
        if (r2 == true) goto L16;
    L18:
        boolean r3 = false;
    L19:
        if (r3 == true) goto L21;
    L23:
        boolean r5 = false;
    L24:
        if (r5 == true) goto L26;
    L28:
        boolean r6 = false;
    L29:
        if (r6 == true) goto L31;
    L35:
        return false;
    L31:
        if (cR.NB(r4) == false) goto L35;
        if (r4.od() == null) goto L35;
        return true;
    L26:
        if (r4.mnm() == 33) goto L28;
        r6 = true;
        goto L29
    L21:
        if (r4.mnm() == 5) goto L23;
        r5 = true;
        goto L24
    L16:
        if (rCZ.icD(r4) == true) goto L18;
        r3 = true;
        goto L19
    L8:
        if ("fullscreen_interstitial_ad".equals(r1) == true) goto L13;
        if ("rewarded_video".equals(r1) == true) goto L13;
        r2 = false;
        goto L14
    }
}
