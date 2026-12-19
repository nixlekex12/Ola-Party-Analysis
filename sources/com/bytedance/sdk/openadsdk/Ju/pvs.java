package com.bytedance.sdk.openadsdk.Ju;

import android.content.Context;
import com.bytedance.sdk.openadsdk.IP.vG;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.so;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static volatile vG pvs;

    public pvs() {
    }

    private static vG icD() {
        return pvs(mnm.pvs(), so.icD().Jd());
    }

    public static vG pvs(final Context r2, final String r3) {
        if (pvs != null) goto L15;
        monitor-enter(pvs.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (pvs != null) goto L9;
        vG r4 = new vG(new AnonymousClass1(r2, r3));     // Catch: Throwable -> L11
        pvs = r4;     // Catch: Throwable -> L11
        r4.pvs(new AnonymousClass2());     // Catch: Throwable -> L11
    L9:
        monitor-exit(pvs.class);     // Catch: Throwable -> L11
    L15:
        return pvs;
    }

    public static void pvs() {
        icD().pvs();
    }
}
