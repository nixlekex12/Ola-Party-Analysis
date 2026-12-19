package com.applovin.impl;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class as {
    private static final Pattern a = null;

    static {
        a = Pattern.compile("^NOTE([ \t].*)?$");
    }

    public static float a(String r2) {
        if (r2.endsWith("%") == false) goto L7;
        return Float.parseFloat(r2.substring(0, r2.length() - 1)) / 100.0f;
    L7:
        throw new NumberFormatException("Percentages must end with %");
    }

    public static boolean a(yg r1) {
        String r2 = r1.l();
        if (r2 != null) goto L5;
    L7:
        return false;
    L5:
        if (r2.startsWith("WEBVTT") == false) goto L7;
        return true;
    }

    public static long b(String r8) {
        String[] r9 = yp.b(r8, "\\.");
        int r0 = 0;
        String[] r1 = yp.a(r9[0], ":");
        int r2 = r1.length;
        long r3 = 0;
    L3:
        if (r0 >= r2) goto L5;
        r3 = (r3 * 60) + Long.parseLong(r1[r0]);
        r0 = r0 + 1;
        goto L3
    L5:
        long r4 = r3 * 1000;
        if (r9.length != 2) goto L9;
        r4 = r4 + Long.parseLong(r9[1]);
    L9:
        return r4 * 1000;
    }

    public static void b(yg r2) {
        int r0 = r2.d();
        if (a(r2) == false) goto L5;
        return;
    L5:
        r2.f(r0);
        throw ah.a("Expected WEBVTT. Got " + r2.l(), null);
    }
}
