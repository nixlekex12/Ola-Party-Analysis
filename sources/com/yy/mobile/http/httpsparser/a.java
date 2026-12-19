package com.yy.mobile.http.httpsparser;

import java.net.URI;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private static ConcurrentMap<String, Integer> a;

    public static String a(String r4) {
        if (r4 != null) goto L4;
        return r4;
    L4:
        if (r4.isEmpty() == false) goto L6;
        return r4;
    L6:
        if (r4.startsWith("https:") == false) goto L24;
        String r1 = c(r4);
        if (r1 != null) goto L11;
        return r4;
    L11:
        if (r1.isEmpty() == false) goto L13;
        return r4;
    L13:
        if (r1.startsWith("http:") == false) goto L16;
        return r4;
    L16:
        if (d(r1) == true) goto L18;
        return r4;
    L18:
        return r4.replaceFirst("https:", "http:");
    L24:
        return r4;
    }

    public static String b(String r4) {
        if (r4 != null) goto L4;
        return r4;
    L4:
        if (r4.isEmpty() == false) goto L6;
        return r4;
    L6:
        if (r4.startsWith("http:") == false) goto L24;
        String r1 = c(r4);
        if (r1 != null) goto L11;
        return r4;
    L11:
        if (r1.isEmpty() == false) goto L13;
        return r4;
    L13:
        if (r1.startsWith("https:") == false) goto L16;
        return r4;
    L16:
        if (d(r1) == true) goto L18;
        return r4;
    L18:
        return r4.replaceFirst("http:", "https:");
    L24:
        return r4;
    }

    public static String c(String r2) {
        if (r2 != null) goto L4;
        return null;
    L4:
        if (r2.startsWith("com/yy/mobile/http") == false) goto L18;
        URI r0 = new URI(r2);     // Catch: Throwable -> L13
        if (r0.getHost() == null) goto L16;
        return r0.getHost();
    L16:
        return r2;
    L17:
        return r2;
    L18:
        return null;
    }

    public static boolean d(String r3) {
        ConcurrentMap<String, Integer> r0 = a;
        if (r0 != null) goto L5;
    L18:
        return false;
    L5:
        if (r0.size() <= 0) goto L18;
        if (a.containsKey(r3) == false) goto L14;
        if (a.get(r3).intValue() != 1) goto L19;
        return true;
    L19:
        return false;
    L14:
        if (a.containsKey("force") == false) goto L18;
        if (a.get("force").intValue() != 1) goto L18;
        return true;
    }
}
