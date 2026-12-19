package com.huawei.hms.opendevice;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class t {
    public static boolean a(String... r4) {
        int r0 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        if (TextUtils.isEmpty(r4[r2]) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }
}
