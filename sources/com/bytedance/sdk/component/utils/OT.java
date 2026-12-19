package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class OT {
    private static volatile String pvs;

    public static String pvs() {
        if (TextUtils.isEmpty(pvs) == false) goto L5;
        String r0 = Build.MODEL;
        pvs = r0;
        return r0;
    L5:
        return pvs;
    }
}
