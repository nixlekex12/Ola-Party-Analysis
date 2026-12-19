package com.bytedance.sdk.openadsdk.core.settings;

import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class kj {
    private static final AtomicInteger pvs = null;

    static {
        pvs = new AtomicInteger(1);
    }

    protected static void pvs(int r5) {
        boolean r1 = true;
        if (r5 == 1) goto L27;
        if (r5 == 2) goto L27;
        return;
    L27:
        AtomicInteger r3 = pvs;     // Catch: Throwable -> L15
        if (r3.get() != r5) goto L25;
        r1 = false;
    L18:
        if (r1 == false) goto L29;
        Log.e("SdkSwitch", "switch status changed: " + pvs());
        if (pvs() == false) goto L23;
        com.bytedance.sdk.openadsdk.icD.pvs.Jd.icD();
        return;
    L23:
        com.bytedance.sdk.openadsdk.icD.pvs.Jd.vG();
        return;
    L29:
        return;
    L25:
        r3.set(r5);     // Catch: Throwable -> L12
    L12:
        th = th;
    L17:
        com.bytedance.sdk.component.utils.Ju.pvs("SdkSwitch", th.getMessage());
    L15:
        th = th;
        r1 = false;
        goto L17
    }

    public static boolean pvs() {
        if (pvs.get() != 1) goto L5;
        return true;
    L5:
        return false;
    }
}
