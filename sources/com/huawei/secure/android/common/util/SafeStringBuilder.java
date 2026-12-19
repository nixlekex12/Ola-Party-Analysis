package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class SafeStringBuilder {
    static {
    }

    public SafeStringBuilder() {
    }

    public static String substring(StringBuilder r2, int r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L12:
        return "";
    L5:
        if (r2.length() < r3) goto L12;
        if (r3 < 0) goto L12;
        return r2.substring(r3);
    L10:
        e = move-exception;
        Log.e("SafeStringBuilder", "substring exception: " + e.getMessage());
        goto L12
    }

    public static String substring(StringBuilder r2, int r3, int r4) {
        if (TextUtils.isEmpty(r2) == true) goto L13;
        if (r3 < 0) goto L13;
        if (r4 > r2.length()) goto L13;
        if (r4 < r3) goto L13;
        return r2.substring(r3, r4);
    L11:
        e = move-exception;
        Log.e("SafeStringBuilder", "substring: " + e.getMessage());
    L13:
        return "";
    }
}
