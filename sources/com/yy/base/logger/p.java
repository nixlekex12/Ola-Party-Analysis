package com.yy.base.logger;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class p {
    static {
    }

    public static String a(String r3, Object... r4) {
        if (r4 == null) goto L13;
    L8:
        e = move-exception;
        com.yy.base.logger.printer.a.a("E/:", "Utils format error:", e, r3, new Object[0]);
        return r3;
    L4:
        if (r4.length == 0) goto L14;
        return c(r3, r4);
    L14:
        return r3;
    L13:
        return r3;
    }

    public static String b(String r1, Object... r2) {
        if (r1 != null) goto L5;
        return "";
    L5:
        if (r2 == null) goto L14;
        if (r2.length == 0) goto L15;
        return c(r1, r2);
    L15:
        return r1;
    L16:
        return r1;
    L14:
        return r1;
    }

    public static String c(String r1, Object... r2) {
        return String.format(Locale.US, r1, r2);
    L4:
        return "";
    }
}
