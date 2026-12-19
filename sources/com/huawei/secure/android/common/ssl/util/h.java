package com.huawei.secure.android.common.ssl.util;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class h {
    static {
    }

    public h() {
    }

    public static String a(String r4) {
        Context r1 = c.a();
        if (r1 != null) goto L15;
        return "";
    L15:
        return r1.getPackageManager().getPackageInfo(r4, 0).versionName;
    L10:
        e = e;
        StringBuilder r2 = new StringBuilder();
        String r3 = "getVersion NameNotFoundException : ";
    L12:
        r2.append(r3);
        r2.append(e.getMessage());
        String r5 = r2.toString();
    L13:
        g.b("h", r5);
        return "";
    L8:
        e = e;
        r2 = new StringBuilder();
        r3 = "getVersion: ";
    L7:
        r5 = "throwable";
        goto L13
    }

    public static int b(String r4) {
        Context r1 = c.a();
        if (r1 != null) goto L12;
        return 0;
    L12:
        return r1.getPackageManager().getPackageInfo(r4, 0).versionCode;
    L9:
        String r5 = "getVersion NameNotFoundException";
    L10:
        g.b("h", r5);
        return 0;
    L7:
        e = move-exception;
        r5 = "getVersion: " + e.getMessage();
        goto L10
    }
}
