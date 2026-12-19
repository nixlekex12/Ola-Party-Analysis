package com.applovin.impl;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class oa {
    private static final Pattern a = null;
    private static final Pattern b = null;

    static {
        a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
        b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");
    }

    public static long a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return -1;
    L5:
        Matcher r4 = b.matcher(r3);
        if (r4.matches() == true) goto L8;
        return -1;
    L8:
        return Long.parseLong((String) a1.a(r4.group(1)));
    }

    public static long a(String r9, String r10) {
        if (TextUtils.isEmpty(r9) == false) goto L22;
    L7:
        long r3 = -1;
    L9:
        if (TextUtils.isEmpty(r10) == true) goto L26;
        Matcher r0 = a.matcher(r10);
        if (r0.matches() == true) goto L24;
        return r3;
    L24:
        long r5 = (Long.parseLong((String) a1.a(r0.group(2))) - Long.parseLong((String) a1.a(r0.group(1)))) + 1;     // Catch: NumberFormatException -> L20
        if (r3 >= 0) goto L17;
        return r5;
    L17:
        if (r3 == r5) goto L29;
        kc.d("HttpUtil", "Inconsistent headers [" + r9 + "] [" + r10 + "]");     // Catch: NumberFormatException -> L20
        return Math.max(r3, r5);
    L29:
        return r3;
    L20:
        kc.b("HttpUtil", "Unexpected Content-Range [" + r10 + "]");
        return r3;
    L26:
        return r3;
    L22:
        r3 = Long.parseLong(r9);     // Catch: NumberFormatException -> L6
    L6:
        kc.b("HttpUtil", "Unexpected Content-Length [" + r9 + "]");
        goto L7
    }

    public static String a(long r5, long r7) {
        if (r5 == 0) goto L5;
    L8:
        StringBuilder r2 = new StringBuilder();
        r2.append("bytes=");
        r2.append(r5);
        r2.append("-");
        if (r7 == (-1)) goto L12;
        r2.append((r5 + r7) - 1);
    L12:
        return r2.toString();
    L5:
        if (r7 != (-1)) goto L8;
        return null;
    }
}
