package com.yy.mobile.http;

import android.util.Log;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class m {
    private static final String[] a = null;

    static {
        a = new String[]{"EEE, dd MMM yyyy HH:mm:ss"};
    }

    public static String a(Map<String, String> r2) {
        String r0 = r2.get("ETag");
        if (r0 != null) goto L5;
        r0 = r2.get("Etag");
    L5:
        if (r0 != null) goto L7;
        return r0;
    L7:
        return r0.replace("\"", "");
    }

    public static c.a b(x r15, d r16, Request r17) {
        long r2 = System.currentTimeMillis();
        Map<String, String> r4 = r15.b;
        String r0 = r4.get("Date");
        long r5 = 0;
        if (r0 == null) goto L5;
        long r7 = d(r0);
    L6:
        String r1 = r4.get("Cache-Control");
        int r9 = 0;
        if (r1 == null) goto L32;
        String[] r10 = r1.split(",");
        long r11 = 0;
    L10:
        if (r9 >= r10.length) goto L31;
        String r3 = r10[r9].trim();
        if (r3.equals("no-cache") == true) goto L29;
        if (r3.equals("no-store") == true) goto L56;
        if (r3.startsWith("max-age=") == false) goto L24;
        r11 = Long.parseLong(r3.substring(8));     // Catch: Exception -> L21
    L28:
        r9 = r9 + 1;
    L21:
        e = move-exception;
        Log.e("HttpHeaderParser", "Empty Catch on parseCacheHeaders", e);
        goto L28
    L24:
        if (r3.equals("must-revalidate") == false) goto L26;
    L27:
        r11 = 0;
        goto L28
    L26:
        if (r3.equals("proxy-revalidate") == false) goto L28;
    L56:
        return null;
    L29:
        return null;
    L31:
        r9 = 1;
    L33:
        String r6 = r4.get("Expires");
        if (r6 == null) goto L36;
        long r13 = d(r6);
    L37:
        String r8 = a(r4);
        if (r9 == 0) goto L41;
        r5 = r2 + (r11 * 1000);
    L45:
        c.a r12 = new c.a();
        r12.a = r15.d;
        r12.b = r8;
        r12.e = r5;
        r12.d = r5;
        r12.c = r7;
        r12.f = r4;
        return r16.a(r17, r12);
    L41:
        if (r7 <= 0) goto L45;
        if (r13 < r7) goto L45;
        r5 = r2 + (r13 - r7);
        goto L45
    L36:
        r13 = 0;
        goto L37
    L32:
        r11 = 0;
        goto L33
    L5:
        r7 = 0;
        goto L6
    }

    public static String c(Map<String, String> r5) {
        String r6 = r5.get("Content-Type");
        if (r6 == null) goto L14;
        String[] r7 = r6.split(";");
        int r1 = 1;
    L6:
        if (r1 >= r7.length) goto L20;
        String[] r2 = r7[r1].trim().split(ContainerUtils.KEY_VALUE_DELIMITER);
        if (r2.length != 2) goto L13;
        if (r2[0].equals("charset") == false) goto L13;
        return r2[1];
    L13:
        r1 = r1 + 1;
        goto L6
    L20:
        return "UTF-8";
    L14:
        return "UTF-8";
    }

    public static long d(String r2) {
        return g.c(r2).getTime();
    L4:
        return g.d(r2, a).getTime();
    L6:
        e = move-exception;
        n.c(e, "Parse server date error", new Object[0]);
        return 0;
    }
}
