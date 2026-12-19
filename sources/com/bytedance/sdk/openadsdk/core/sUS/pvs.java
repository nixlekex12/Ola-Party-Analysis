package com.bytedance.sdk.openadsdk.core.sUS;

import android.content.Context;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.yiw.vG.so;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.settings.sUS;
import com.bytedance.sdk.openadsdk.qh.icD;
import com.bytedance.sdk.openadsdk.qh.vG;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static final int icD = 0;
    public static boolean pvs;
    private static long vG;

    static {
        icD = Integer.parseInt("1371");
        vG = System.currentTimeMillis();
    }

    public static void icD() {
        if (pvs == true) goto L5;
        return;
    L5:
        sUS r0 = mnm.Jd();
        if (r0.Mxy() == false) goto L14;
        long r1 = r0.rcB();
        long r2 = System.currentTimeMillis();
        if ((r2 - vG) < r1) goto L15;
        vG = r2;
        Context r3 = mnm.pvs();
        if (r3 != null) goto L12;
        return;
    L12:
        so.pvs().pvs(icD, r3).vG();
        return;
    L15:
        return;
    }

    public static void pvs() {
        if (mnm.Jd().Mxy() == true) goto L6;
        return;
    L6:
        if (pvs == false) goto L8;
        return;
    L8:
        Context r0 = mnm.pvs();
        if (r0 != null) goto L17;
        return;
    L17:
        vG.pvs().icD().pvs(r0, true, new icD(r0));     // Catch: Exception -> L14
        vG.pvs().icD().pvs(r0, com.bytedance.sdk.openadsdk.multipro.icD.vG());     // Catch: Exception -> L14
        vG = System.currentTimeMillis();     // Catch: Exception -> L14
        pvs = true;     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        Ju.pvs("TncHelper", new Object[]{"initTTAdNet: ", e.getMessage()});
    }
}
