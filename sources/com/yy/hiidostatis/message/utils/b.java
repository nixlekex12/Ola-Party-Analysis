package com.yy.hiidostatis.message.utils;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static boolean a(String r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static boolean b(Map r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }

    public static String c(String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }
}
