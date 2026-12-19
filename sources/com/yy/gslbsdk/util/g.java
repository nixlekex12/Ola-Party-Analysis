package com.yy.gslbsdk.util;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static String a(String r1) {
        return b(r1, "");
    }

    public static String b(String r1, String r2) {
        if (r1 != null) goto L4;
    L6:
        return r2;
    L4:
        if (r1.length() <= 0) goto L6;
        return r1;
    }
}
