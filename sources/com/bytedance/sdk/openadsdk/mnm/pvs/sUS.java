package com.bytedance.sdk.openadsdk.mnm.pvs;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.Gp;

/* JADX INFO: loaded from: classes2.dex */
public class sUS {
    public static boolean pvs(View r1, int r2) {
        return pvs(r1, false, r2);
    }

    public static boolean pvs(View r0, boolean r1, int r2) {
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r1 == false) goto L7;
        int r3 = 30;
    L9:
        return Gp.pvs(r0, r3, r2);
    L7:
        r3 = 50;
        goto L9
    }
}
