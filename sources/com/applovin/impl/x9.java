package com.applovin.impl;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class x9 {
    private static final Pattern c = null;
    public int a;
    public int b;

    static {
        c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    }

    public x9() {
        this.a = -1;
        this.b = -1;
    }

    private boolean a(String r5) {
        Matcher r6 = c.matcher(r5);
        if (r6.find() == true) goto L13;
        return false;
    L13:
        int r1 = Integer.parseInt((String) yp.a(r6.group(1)), 16);     // Catch: NumberFormatException -> L12
        int r7 = Integer.parseInt((String) yp.a(r6.group(2)), 16);     // Catch: NumberFormatException -> L12
        if (r1 > 0) goto L8;
        if (r7 > 0) goto L8;
        return false;
    L8:
        this.a = r1;     // Catch: NumberFormatException -> L12
        this.b = r7;     // Catch: NumberFormatException -> L12
        return true;
    L16:
        return false;
    }

    public boolean a() {
        if (this.a != (-1)) goto L5;
    L7:
        return false;
    L5:
        if (this.b == (-1)) goto L7;
        return true;
    }

    public boolean a(int r2) {
        int r0 = r2 >> 12;
        int r3 = r2 & 4095;
        if (r0 > 0) goto L8;
        if (r3 > 0) goto L8;
        return false;
    L8:
        this.a = r0;
        this.b = r3;
        return true;
    }

    public boolean a(we r8) {
        int r1 = 0;
    L4:
        if (r1 >= r8.c()) goto L22;
        we.b r2 = r8.a(r1);
        if ((r2 instanceof s3) == false) goto L13;
        s3 r3 = (s3) r2;
        if ("iTunSMPB".equals(r3.c) == false) goto L21;
        if (a(r3.d) == false) goto L21;
        return true;
    L21:
        r1 = r1 + 1;
        goto L4
    L13:
        if ((r2 instanceof nb) == false) goto L21;
        nb r4 = (nb) r2;
        if ("com.apple.iTunes".equals(r4.b) == false) goto L21;
        if ("iTunSMPB".equals(r4.c) == false) goto L21;
        if (a(r4.d) == false) goto L21;
        return true;
    L22:
        return false;
    }
}
