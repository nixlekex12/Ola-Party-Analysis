package com.huawei.secure.android.common.util;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class SafeString {
    static {
    }

    public SafeString() {
    }

    public static String replace(String r1, CharSequence r2, CharSequence r3) {
        if (r1 == null) goto L10;
        if (r2 == null) goto L10;
        if (r3 == null) goto L10;
        return r1.replace(r2, r3);
    L8:
        e = move-exception;
        Log.e("SafeString", "replace: " + e.getMessage());
    L10:
        return r1;
    }

    public static String substring(String r2, int r3) {
        if (r2 != null) goto L5;
    L12:
        return "";
    L5:
        if (r2.length() < r3) goto L12;
        if (r3 < 0) goto L12;
        return r2.substring(r3);
    L10:
        e = move-exception;
        Log.e("SafeString", "substring exception: " + e.getMessage());
        goto L12
    }

    public static String substring(String r2, int r3, int r4) {
        if (r2 == null) goto L13;
        if (r3 < 0) goto L13;
        if (r4 > r2.length()) goto L13;
        if (r4 < r3) goto L13;
        return r2.substring(r3, r4);
    L11:
        e = move-exception;
        Log.e("SafeString", "substring: " + e.getMessage());
    L13:
        return "";
    }
}
