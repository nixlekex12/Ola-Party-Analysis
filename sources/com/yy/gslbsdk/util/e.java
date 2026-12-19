package com.yy.gslbsdk.util;

import android.text.TextUtils;
import com.yy.gslbsdk.GslbEvent;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static final String a = null;
    private static int b;

    static {
        a = c.l;
        b = 6;
    }

    public static void a(String r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        e(3, "debug", r2, r3);
    }

    public static void b(String r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        e(6, "error", r2, r3);
    }

    public static void c(String r2, Throwable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        e(6, "error", r2, r3.getLocalizedMessage());
    }

    public static void d(String r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        e(4, "info", r2, r3);
    }

    private static void e(int r4, String r5, String r6, String r7) {
        if (r4 >= b) goto L5;
        return;
    L5:
        GslbEvent.INSTANCE.onMessage(String.format(Locale.US, "[%s][%s][%s] %s", new Object[]{r5, a + "_3.5.2-duowan-abroad", r6, r7}));
    }

    public static void f(String r2, String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        e(5, "warn", r2, r3);
    }

    public static void g(String r2, Throwable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        e(5, "warn", r2, r3.getLocalizedMessage());
    }

    public static void h(int r0) {
        b = r0;
    }
}
