package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class uc {
    public static String pvs(Context r2) {
        int r3 = com.bytedance.sdk.component.utils.ny.pvs(r2, 0);
        if (r3 != 2) goto L5;
        return "2g";
    L5:
        if (r3 != 3) goto L7;
        return "3g";
    L7:
        if (r3 != 4) goto L9;
        return "wifi";
    L9:
        if (r3 != 5) goto L11;
        return "4g";
    L11:
        if (r3 == 6) goto L13;
        return "mobile";
    L13:
        return "5g";
    }
}
