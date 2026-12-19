package com.xiaomi.push;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public class cu {
    private static Random a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final char[] f271a = null;
    private static final char[] b = null;
    private static final char[] c = null;
    private static final char[] d = null;
    private static final char[] e = null;
    private static char[] f;

    static {
        f271a = "&quot;".toCharArray();
        b = "&apos;".toCharArray();
        c = "&amp;".toCharArray();
        d = "&lt;".toCharArray();
        e = "&gt;".toCharArray();
        a = new Random();
        f = "0123456789abcdefghijklmnopqrstuvwxyz0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    }

    public static String a(int r5) {
        if (r5 >= 1) goto L6;
        return null;
    L6:
        char[] r0 = new char[r5];
        int r1 = 0;
    L7:
        if (r1 >= r5) goto L10;
        r0[r1] = f[a.nextInt(71)];
        r1 = r1 + 1;
        goto L7
    L10:
        return new String(r0);
    }

    public static String a(String r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        char[] r0 = r8.toCharArray();
        int r1 = r0.length;
        StringBuilder r2 = new StringBuilder((int) (((double) r1) * 1.3d));
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r3 >= r1) goto L47;
        char r5 = r0[r3];
        if (r5 > '>') goto L46;
        if (r5 != '<') goto L15;
        if (r3 <= r4) goto L14;
        r2.append(r0, r4, r3 - r4);
    L14:
        r4 = r3 + 1;
        r2.append(d);
        goto L46
    L15:
        if (r5 != '>') goto L20;
        if (r3 <= r4) goto L18;
        r2.append(r0, r4, r3 - r4);
    L18:
        r4 = r3 + 1;
        r2.append(e);
        goto L46
    L20:
        if (r5 != '&') goto L37;
        if (r3 <= r4) goto L23;
        r2.append(r0, r4, r3 - r4);
    L23:
        int r6 = r3 + 5;
        if (r1 > r6) goto L26;
    L35:
        r4 = r3 + 1;
        r2.append(c);
        goto L46
    L26:
        if (r0[r3 + 1] != '#') goto L35;
        if (Character.isDigit(r0[r3 + 2]) == false) goto L35;
        if (Character.isDigit(r0[r3 + 3]) == false) goto L35;
        if (Character.isDigit(r0[r3 + 4]) == false) goto L35;
        if (r0[r6] == ';') goto L46;
    L37:
        if (r5 != '\"') goto L42;
        if (r3 <= r4) goto L40;
        r2.append(r0, r4, r3 - r4);
    L40:
        r4 = r3 + 1;
        r2.append(f271a);
        goto L46
    L42:
        if (r5 != '\'') goto L46;
        if (r3 <= r4) goto L45;
        r2.append(r0, r4, r3 - r4);
    L45:
        r4 = r3 + 1;
        r2.append(b);
    L46:
        r3 = r3 + 1;
        goto L6
    L47:
        if (r4 != 0) goto L49;
        return r8;
    L49:
        if (r3 <= r4) goto L52;
        r2.append(r0, r4, r3 - r4);
    L52:
        return r2.toString();
    }

    public static final String a(String r6, String r7, String r8) {
        if (r6 != null) goto L5;
        return null;
    L5:
        int r1 = r6.indexOf(r7, 0);
        if (r1 < 0) goto L14;
        char[] r2 = r6.toCharArray();
        char[] r9 = r8.toCharArray();
        int r3 = r7.length();
        StringBuilder r4 = new StringBuilder(r2.length);
        r4.append(r2, 0, r1);
        r4.append(r9);
        int r5 = r1 + r3;
    L8:
        int r0 = r6.indexOf(r7, r5);
        if (r0 <= 0) goto L11;
        r4.append(r2, r5, r0 - r5);
        r4.append(r9);
        r5 = r0 + r3;
        goto L8
    L11:
        r4.append(r2, r5, r2.length - r5);
        return r4.toString();
    L14:
        return r6;
    }

    public static String a(byte[] r0) {
        return String.valueOf(aa.a(r0));
    }

    public static final String b(String r2) {
        return a(a(a(a(a(r2, "&lt;", "<"), "&gt;", ">"), "&quot;", "\""), "&apos;", "'"), "&amp;", ContainerUtils.FIELD_DELIMITER);
    }
}
