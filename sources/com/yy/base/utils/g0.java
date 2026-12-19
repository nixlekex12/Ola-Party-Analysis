package com.yy.base.utils;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class g0 {
    public static boolean a() {
        String r0 = SystemUtils.e();
        if (r.e(r0) == true) goto L7;
        if (r0.equalsIgnoreCase("IN") == false) goto L7;
    L8:
        return true;
    L7:
        if ("hi".equalsIgnoreCase(Locale.getDefault().getLanguage()) == true) goto L8;
        return false;
    }
}
