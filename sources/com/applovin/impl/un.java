package com.applovin.impl;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class un {
    public static Boolean a(int r5, String r6) {
        if (a(r6) == true) goto L5;
        return null;
    L5:
        String[] r7 = r6.split("~", -1);
        List r0 = Arrays.asList(r7[1].split("\\."));
        String r8 = String.valueOf(r5);
        boolean r1 = r0.contains(r8);
        if (r7[0].equals("1") == true) goto L8;
        if (r1 == false) goto L13;
        return Boolean.TRUE;
    L13:
        if (Arrays.asList(r7[2].split("\\.")).contains(r8) == true) goto L15;
        return null;
    L15:
        return Boolean.FALSE;
    L8:
        return Boolean.valueOf(r1);
    }

    public static boolean a(String r7) {
        if (r7 != null) goto L5;
        return false;
    L5:
        if (r7.length() < 2) goto L34;
        String[] r8 = r7.split("~", -1);
        if (r8.length != 2) goto L14;
        if ("1".equals(r8[0]) == false) goto L14;
        return Pattern.matches("(\\d+(\\.\\d+)*)?", r8[1]);
    L14:
        if (r8.length == 3) goto L16;
        return false;
    L16:
        if ("2".equals(r8[0]) == true) goto L18;
        return false;
    L18:
        if (Pattern.matches("(\\d+(\\.\\d+)*)?", r8[1]) == true) goto L20;
        return false;
    L20:
        if (r8[2].length() >= 3) goto L22;
        return false;
    L22:
        if (r8[2].startsWith("dv.") == true) goto L24;
        return false;
    L24:
        if (Pattern.matches("(\\d+(\\.\\d+)*)?", r8[2].substring(3)) == false) goto L33;
        return true;
    L33:
        return false;
    L34:
        return false;
    }

    public static boolean a(String r2, int r3) {
        if (r2 == null) goto L12;
        if (r3 >= 0) goto L6;
        return false;
    L6:
        if (r2.length() > r3) goto L9;
        return false;
    L9:
        if (r2.charAt(r3) != '1') goto L14;
        return true;
    L14:
        return false;
    L12:
        return false;
    }

    public static boolean b(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return false;
    L5:
        String[] r5 = r4.split("\\.");
        int r0 = r5.length;
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L11;
        if (c(r5[r2]) == false) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }

    private static boolean c(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        return false;
    L7:
        return r1.matches("^[a-zA-Z\\d_-]*$");
    }
}
