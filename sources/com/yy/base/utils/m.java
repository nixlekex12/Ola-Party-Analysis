package com.yy.base.utils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class m {
    public static long a = 86400000;

    static {
    }

    public static boolean a(String r5) {
        long r0 = m(r5, "yyyy-MM-dd");
        if (r0 != 0) goto L6;
        r0 = m(r5, "yyyy - MM - dd");
    L6:
        if (r0 <= System.currentTimeMillis()) goto L8;
        return true;
    L8:
        return false;
    }

    @Deprecated
    public static String b(long r1, String r3) {
        return c(new Date(r1), r3);
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    @Deprecated
    public static String c(Date r0, String r1) {
        return k(r1).format(r0);
    L5:
        return "";
    }

    public static String d(long r6) {
        if (r6 >= 1) goto L6;
        return "0:00:00";
    L6:
        long r2 = r6 / 3600;
        long r7 = r6 % 3600;
        return String.format("%d:%02d:%02d", new Object[]{Long.valueOf(r2), Long.valueOf(r7 / 60), Long.valueOf(r7 % 60)});
    }

    public static int e(String r2) {
        if (r.e(r2) == false) goto L13;
        return 0;
    L13:
        Date r0 = g(r2, "yyyy-MM-dd");     // Catch: Exception -> L10
        if (r0 != null) goto L8;
        r0 = g(r2, "yyyy - MM - dd");     // Catch: Exception -> L10
    L8:
        return f(r0);
    L10:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static int f(Date r7) {
        Calendar r0 = Calendar.getInstance();
        if (r0.before(r7) == true) goto L11;
        int r2 = r0.get(1);
        int r4 = r0.get(2);
        int r6 = r0.get(5);
        r0.setTime(r7);
        int r8 = r0.get(1);
        int r1 = r0.get(2);
        int r3 = r0.get(5);
        int r5 = r2 - r8;
        if (r4 > r1) goto L12;
        if (r4 != r1) goto L9;
        if (r6 < r3) goto L9;
        return r5;
    L9:
        return r5 - 1;
    L12:
        return r5;
    L11:
        throw new IllegalArgumentException("The birthDay is before Now.It's unbelievable!");
    }

    public static Date g(String r2, String r3) {
        if (r.e(r2) == false) goto L10;
        return null;
    L10:
        return new SimpleDateFormat(r3).parse(r2);
    L7:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public static int h(long r6, long r8) {
        Calendar r1 = Calendar.getInstance();     // Catch: Exception -> L7
        r1.setTimeInMillis(r6);     // Catch: Exception -> L7
        Calendar r2 = Calendar.getInstance();     // Catch: Exception -> L7
        r2.setTimeInMillis(r8);     // Catch: Exception -> L7
        int r4 = ((int) (r8 - r6)) / 86400000;     // Catch: Exception -> L7
        r2.add(5, -r4);     // Catch: Exception -> L7
        r2.add(5, -1);     // Catch: Exception -> L7
        if (r1.get(5) == r2.get(5)) goto L6;
        return r4;
    L6:
        return r4 + 1;
    L7:
        e = move-exception;
        com.yy.base.a.c("DateUtils", "getIntervalDays begin: %d, end: %d, failed", new Object[]{e, Long.valueOf(r6), Long.valueOf(r8)});
        return 0;
    }

    public static int i(String r6) {
        Date r0 = k("yyyy-MM-dd").parse(r6);     // Catch: Exception -> L8
        if (r0 != null) goto L6;
        return 0;
    L6:
        return h(r0.getTime(), System.currentTimeMillis());
    L8:
        e = move-exception;
        com.yy.base.a.c("DateUtils", "getIntervalDays = " + r6 + ", failed", new Object[]{e});
        return 0;
    }

    @Deprecated
    public static String j() {
        return c(Calendar.getInstance().getTime(), "yyyy-MM-dd HH:mm:ss");
    }

    public static SimpleDateFormat k(String r0) {
        return com.yy.base.utils.xml.a.a(r0);
    }

    @Deprecated
    public static String l(Long r3, SimpleDateFormat r4) {
        return r4.format(new Date(r3.longValue()));
    }

    public static long m(String r0, String r1) {
        return g(r0, r1).getTime();
    L4:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    @Deprecated
    public static String n() {
        return c(Calendar.getInstance().getTime(), "yyyy-MM-dd");
    }

    public static boolean o(String r2, String r3) {
        String r0 = d1.p(r2, "");
        String r4 = c(new Date(), r3);
        if (r4.equals(r0) == true) goto L6;
        d1.y(r2, r4);
        return false;
    L6:
        return true;
    }

    public static boolean p() {
        return o("key_video_every_month", "yyyy-MM");
    }

    public static boolean q(long r5) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r5);
        r0.set(11, 24);
        r0.set(13, 0);
        r0.set(12, 0);
        r0.set(14, 0);
        if (Calendar.getInstance().getTimeInMillis() <= r0.getTimeInMillis()) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean r(Calendar r2, long r3) {
        Calendar r0 = Calendar.getInstance();
        r0.setTime(new Date(r3));
        if (r0.get(1) == r2.get(1)) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean s(Calendar r2, long r3) {
        Calendar r0 = Calendar.getInstance();
        r0.setTime(new Date(r3));
        if (r0.get(5) == r2.get(5)) goto L6;
        return false;
    L6:
        if (r0.get(2) == r2.get(2)) goto L9;
        return false;
    L9:
        if (r0.get(1) != r2.get(1)) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean t() {
        return o("key_video_every_day", "yyyy-MM-dd");
    }

    public static Date u(String r2, String r3) {
        SimpleDateFormat r4 = k(r3);
        r4.setLenient(false);     // Catch: Exception -> L5
        return r4.parse(r2);
    L6:
        return new Date(-1);
    }
}
