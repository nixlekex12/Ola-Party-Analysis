package com.yy.appbase.util;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public static String a(String r2, int r3) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (r2.length() <= r3) goto L8;
        r2 = r2.substring(0, r3) + "...";
    L8:
        return r2 + ":";
    }

    public static String b(String r2, int r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return r2;
    L5:
        if (r2.length() > r3) goto L7;
        return r2;
    L7:
        return r2.substring(0, r3) + "...";
    }
}
