package com.yy.base.utils;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.File;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class s {
    private static final String[] a = null;

    static {
        a = new String[]{"/", "\\", "?", "*", ":", "<", ">", HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "\""};
    }

    public static boolean a(String r5) {
        if (p1.E(r5) == false) goto L5;
        return false;
    L5:
        int r0 = r5.length();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L18;
        char r3 = r5.charAt(r2);
        if (55296 > r3) goto L12;
        if (r3 > 57343) goto L12;
        return true;
    L12:
        r2 = r2 + 1;
        goto L6
    L18:
        return false;
    }

    public static File b(String r1) {
        return c(r1, false);
    }

    public static File c(String r0, boolean r1) {
        return w1.z(r0, r1);
    }

    public static boolean d(File r0) {
        return w1.B(r0);
    }

    public static boolean e(String r1) {
        return d(new File(r1));
    }

    public static byte f(File r0) {
        return w1.C(r0);
    }

    public static String g(String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        String r6 = r5.toString();
        String[] r0 = a;
        int r1 = r0.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L9;
        r6 = r6.replace(r0[r2], "");
        r2 = r2 + 1;
        goto L6
    L9:
        if (a(r6) == true) goto L11;
        return r6;
    L11:
        return n(r6);
    }

    public static String h(String r2) {
        int r0 = l(r2);
        if (r0 >= 0) goto L5;
        return null;
    L5:
        if (r0 < r2.length()) goto L8;
        return null;
    L8:
        return r2.substring(r0 + 1);
    }

    public static long i(File r2) {
        return w1.R(r2);
    }

    public static String j(double r4) {
        if (r4 > 1048576.0d) goto L5;
        DecimalFormat r1 = new DecimalFormat("#.##");
        StringBuilder r0 = new StringBuilder();
        r0.append(r1.format(r4 / 1024.0d));
        String r5 = "K";
    L6:
        r0.append(r5);
        return r0.toString();
    L5:
        DecimalFormat r3 = new DecimalFormat("#.##");
        r0 = new StringBuilder();
        r0.append(r3.format(r4 / 1048576.0d));
        r5 = "M";
        goto L6
    }

    public static String k(long r2) {
        return j(r2 * 1.0d);
    }

    public static int l(String r2) {
        if (p1.E(r2) == false) goto L7;
        return -1;
    L7:
        return Math.max(r2.lastIndexOf("/"), r2.lastIndexOf("\\"));
    }

    public static boolean m(String r0) {
        return w1.l0(r0);
    }

    public static String n(String r5) {
        if (p1.E(r5) == false) goto L5;
        return r5;
    L5:
        int r0 = r5.length();
        StringBuilder r1 = new StringBuilder(r0);
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L14;
        char r3 = r5.charAt(r2);
        if (r3 >= 55296) goto L10;
    L11:
        r1.append(r3);
    L12:
        r2 = r2 + 1;
        goto L6
    L10:
        if (r3 <= 57343) goto L12;
    L14:
        return r1.toString();
    }
}
