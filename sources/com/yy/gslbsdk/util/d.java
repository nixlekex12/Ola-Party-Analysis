package com.yy.gslbsdk.util;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static String a(String[] r4) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        r0.append(r4[r2]);
        if (r2 >= (r1 - 1)) goto L7;
        r0.append('|');
    L7:
        r2 = r2 + 1;
        goto L3
    L9:
        return r0.toString();
    }

    public static boolean b(String r5) {
        if (r5 != null) goto L5;
    L28:
        return false;
    L5:
        if (r5.length() < 1) goto L28;
        if (r5.contains(":") == false) goto L11;
        return false;
    L11:
        if (7 <= r5.length()) goto L13;
    L27:
        return true;
    L13:
        if (r5.length() > 15) goto L27;
        int r1 = 0;
    L16:
        if (r1 >= r5.length()) goto L24;
        if (r5.charAt(r1) == '.') goto L23;
        if (Character.isDigit(r5.charAt(r1)) == true) goto L23;
        boolean r6 = false;
    L25:
        if (r6 == false) goto L27;
        return false;
    L23:
        r1 = r1 + 1;
        goto L16
    L24:
        r6 = true;
        goto L25
    }
}
