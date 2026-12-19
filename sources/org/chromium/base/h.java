package org.chromium.base;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class h {
    public static void a(String r1, String r2, Object... r3) {
        Throwable r0 = d(r3);
        String r4 = b(r2, r0, r3);
        String r5 = f(r1);
        if (r0 == null) goto L5;
        Log.e(r5, r4, r0);
        return;
    L5:
        Log.e(r5, r4);
    }

    private static String b(String r1, Throwable r2, Object... r3) {
        if (r3 == null) goto L10;
        if (r2 != null) goto L7;
        if (r3.length <= 0) goto L7;
    L9:
        return String.format(Locale.US, r1, r3);
    L7:
        if (r3.length > 1) goto L9;
        return r1;
    L10:
        return r1;
    }

    public static String c(Throwable r0) {
        return Log.getStackTraceString(r0);
    }

    private static Throwable d(Object[] r2) {
        if (r2 != null) goto L5;
    L12:
        return null;
    L5:
        if (r2.length == 0) goto L12;
        Object r3 = r2[r2.length - 1];
        if ((r3 instanceof Throwable) == true) goto L11;
        return null;
    L11:
        return (Throwable) r3;
    }

    public static void e(String r1, String r2, Object... r3) {
        Throwable r0 = d(r3);
        String r4 = b(r2, r0, r3);
        String r5 = f(r1);
        if (r0 == null) goto L5;
        Log.i(r5, r4, r0);
        return;
    L5:
        Log.i(r5, r4);
    }

    public static String f(String r3) {
        if (r3.startsWith("cr_") == false) goto L5;
        return r3;
    L5:
        int r1 = 0;
        if (r3.startsWith("cr.") == false) goto L9;
        r1 = 3;
    L9:
        return "cr_" + r3.substring(r1, r3.length());
    }

    public static void g(String r1, String r2, Object... r3) {
        Throwable r0 = d(r3);
        String r4 = b(r2, r0, r3);
        String r5 = f(r1);
        if (r0 == null) goto L5;
        Log.w(r5, r4, r0);
        return;
    L5:
        Log.w(r5, r4);
    }
}
