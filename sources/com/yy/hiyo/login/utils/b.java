package com.yy.hiyo.login.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private static final String[] a = null;

    static {
        a = new String[]{"a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z"};
    }

    public static String a(String r1) {
        return b(r1, 35);
    }

    public static String b(String r1, int r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return "";
    L5:
        if (r1.toCharArray().length > r2) goto L8;
        return r1;
    L8:
        return r1.substring(0, r2);
    }
}
