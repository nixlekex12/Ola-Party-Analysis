package com.yy.appbase.util;

import com.yy.base.utils.p1;

/* JADX INFO: loaded from: classes5.dex */
public class z {
    public static String a(String r3) {
        if (p1.E(r3) == false) goto L7;
        return "";
    L7:
        if (r3.length() > 13) goto L9;
        return r3;
    L9:
        return r3.substring(0, 10) + "...";
    }

    public static String b(String r2, int r3) {
        if (p1.E(r2) == false) goto L7;
        return "";
    L7:
        if (r2.length() > r3) goto L9;
        return r2;
    L9:
        return r2.substring(0, r3) + "...";
    }
}
