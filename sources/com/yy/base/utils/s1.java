package com.yy.base.utils;

import android.os.SystemClock;
import android.text.format.Time;
import android.util.Log;
import com.yy.pushsvc.BuildConfig;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class s1 {
    private static long a;
    private static long b;
    private static long c;

    public static class a {
        public static long a(long r2) {
            return s1.a(r2, 86400000);
        }

        public static long b(long r2) {
            return s1.a(r2, 86400);
        }
    }

    public static class b {
        public static long a(long r2) {
            return s1.a(r2, 3600000);
        }

        public static long b(long r2) {
            return s1.a(r2, 3600);
        }
    }

    public static class c {
        public static long a(long r2) {
            return b(r2) / 24;
        }

        public static long b(long r2) {
            return c(r2) / 60;
        }

        public static long c(long r2) {
            return d(r2) / 60;
        }

        public static long d(long r2) {
            return r2 / 1000;
        }
    }

    public static class d {
        public static long a(long r2) {
            return (long) Math.ceil(r2 / 60.0d);
        }

        public static long b(long r2) {
            return r2 / 60;
        }

        public static long c(long r2) {
            return s1.a(r2, 60000);
        }

        public static long d(long r2) {
            return s1.a(r2, 60);
        }
    }

    public static class e {
        public static long a(long r2) {
            return s1.a(r2, 2592000000L);
        }
    }

    public static class f {
        public static long a(long r2) {
            return b(r2) / 24;
        }

        public static long b(long r2) {
            return d(r2) / 60;
        }

        public static long c(long r2) {
            return s1.a(r2, 1000);
        }

        public static long d(long r2) {
            return r2 / 60;
        }
    }

    static {
    }

    static /* bridge */ /* synthetic */ long a(long r0, long r2) {
        return b(r0, r2);
    }

    private static long b(long r5, long r7) {
        if (r5 <= (Long.MAX_VALUE / r7)) goto L6;
        return Long.MAX_VALUE;
    L6:
        if (r5 >= (Long.MIN_VALUE / r7)) goto L9;
        return Long.MIN_VALUE;
    L9:
        return r5 * r7;
    }

    public static String c(long r10) {
        if (r10 >= 1) goto L6;
        return "00:00";
    L6:
        long r2 = r10 / 3600;
        long r11 = r10 % 3600;
        long r4 = r11 / 60;
        long r12 = r11 % 60;
        if (r2 > 0) goto L10;
        return p1.o("%02d:%02d", new Object[]{Long.valueOf(r4), Long.valueOf(r12)});
    L10:
        return p1.o("%02d:%02d:%02d", new Object[]{Long.valueOf(r2), Long.valueOf(r4), Long.valueOf(r12)});
    }

    public static String d(long r1) {
        return e(r1, true);
    }

    public static String e(long r8, boolean r10) {
        if (r8 > 0) goto L9;
        if (r10 == false) goto L7;
        return "0s";
    L7:
        return "0";
    L9:
        DecimalFormat r2 = new DecimalFormat("00", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        StringBuilder r3 = new StringBuilder();
        int r4 = ((int) r8) / 86400;
        if (r4 <= 0) goto L12;
        r3.append(r4);
        r3.append("d");
        r8 = r8 - ((long) (((r4 * 24) * 60) * 60));
    L12:
        int r5 = ((int) r8) / BuildConfig.VERSION_CODE;
        if (r5 <= 0) goto L15;
        r3.append(r5);
        r8 = r8 - ((long) ((r5 * 60) * 60));
    L16:
        if (r10 == false) goto L18;
        r3.append("h");
    L18:
        int r6 = ((int) r8) / 60;
        r3.append(":");
        if (r6 < 0) goto L21;
        r3.append(r2.format(r6));
        r8 = r8 - ((long) (r6 * 60));
    L23:
        if (r10 == false) goto L25;
        r3.append("m");
    L25:
        r3.append(":");
        if (r8 < 0) goto L28;
        String r9 = r2.format(r8);
    L29:
        r3.append(r9);
        if (r10 == false) goto L33;
        r3.append("m");
    L33:
        return r3.toString();
    L28:
        r9 = r2.format(0);
        goto L29
    L21:
        r3.append(r2.format(0));
        goto L23
    L15:
        r3.append(r2.format(0));
        goto L16
    }

    public static String f(long r10) {
        if (r10 > 0) goto L6;
        return "";
    L6:
        DecimalFormat r2 = new DecimalFormat("00", DecimalFormatSymbols.getInstance(Locale.ENGLISH));
        StringBuilder r3 = new StringBuilder();
        int r7 = (int) (r10 / a.a(1));
        if (r7 <= 0) goto L13;
        r3.append(r7);
        if (r7 <= 1) goto L11;
        String r6 = "days ";
    L12:
        r3.append(r6);
        r10 = r10 - a.a(r7);
        goto L13
    L11:
        r6 = "day ";
    L13:
        int r8 = (int) (r10 / b.a(1));
        if (r8 <= 0) goto L16;
        long r9 = r8;
        r3.append(r2.format(r9));
        r3.append(":");
        r10 = r10 - b.a(r9);
    L17:
        int r11 = (int) (r10 / d.c(1));
        if (r11 <= 0) goto L20;
        long r12 = r11;
        r3.append(r2.format(r12));
        r3.append(":");
        r10 = r10 - d.c(r12);
    L21:
        int r13 = (int) (r10 / f.c(1));
        if (r13 <= 0) goto L24;
        String r14 = r2.format(r13);
    L25:
        r3.append(r14);
        return r3.toString();
    L24:
        r14 = r2.format(0);
        goto L25
    L20:
        r3.append(r2.format(0));
        r3.append(":");
        goto L21
    L16:
        r3.append(r2.format(0));
        r3.append(":");
        goto L17
    }

    public static String g(long r9, String r11) {
        if (r11 != null) goto L5;
        return null;
    L5:
        if (r11.length() == 0) goto L42;
        Calendar r1 = Calendar.getInstance();
        r1.setTimeInMillis(r9);
        int r10 = r1.get(1);
        int r2 = r1.get(2) + 1;
        int r12 = r1.get(5);
        int r3 = r1.get(11);
        int r4 = r1.get(12);
        int r5 = r1.get(13);
        String r13 = r11.replaceAll("year", String.valueOf(r10));     // Catch: Exception -> L36
        if (r2 >= 10) goto L13;
        StringBuilder r8 = new StringBuilder();     // Catch: Exception -> L36
        r8.append("0");     // Catch: Exception -> L36
        r8.append(r2);     // Catch: Exception -> L36
    L14:
        String r14 = r13.replaceAll("mon", r8.toString());     // Catch: Exception -> L36
        if (r12 >= 10) goto L18;
        StringBuilder r6 = new StringBuilder();     // Catch: Exception -> L36
        r6.append("0");     // Catch: Exception -> L36
        r6.append(r12);     // Catch: Exception -> L36
    L19:
        String r15 = r14.replaceAll("day", r6.toString());     // Catch: Exception -> L36
        if (r3 >= 10) goto L23;
        StringBuilder r16 = new StringBuilder();     // Catch: Exception -> L36
        r16.append("0");     // Catch: Exception -> L36
        r16.append(r3);     // Catch: Exception -> L36
    L24:
        String r17 = r15.replaceAll("hour", r16.toString());     // Catch: Exception -> L36
        if (r4 >= 10) goto L28;
        StringBuilder r18 = new StringBuilder();     // Catch: Exception -> L36
        r18.append("0");     // Catch: Exception -> L36
        r18.append(r4);     // Catch: Exception -> L36
    L29:
        String r19 = r17.replaceAll("min", r18.toString());     // Catch: Exception -> L36
        if (r5 >= 10) goto L33;
        StringBuilder r110 = new StringBuilder();     // Catch: Exception -> L36
        r110.append("0");     // Catch: Exception -> L36
        r110.append(r5);     // Catch: Exception -> L36
    L34:
        return r19.replaceAll("sec", r110.toString());
    L33:
        r110 = new StringBuilder();     // Catch: Exception -> L36
        r110.append("");     // Catch: Exception -> L36
        r110.append(r5);     // Catch: Exception -> L36
        goto L34
    L28:
        r18 = new StringBuilder();     // Catch: Exception -> L36
        r18.append("");     // Catch: Exception -> L36
        r18.append(r4);     // Catch: Exception -> L36
        goto L29
    L23:
        r16 = new StringBuilder();     // Catch: Exception -> L36
        r16.append("");     // Catch: Exception -> L36
        r16.append(r3);     // Catch: Exception -> L36
        goto L24
    L18:
        r6 = new StringBuilder();     // Catch: Exception -> L36
        r6.append("");     // Catch: Exception -> L36
        r6.append(r12);     // Catch: Exception -> L36
        goto L19
    L13:
        r8 = new StringBuilder();     // Catch: Exception -> L36
        r8.append("");     // Catch: Exception -> L36
        r8.append(r2);     // Catch: Exception -> L36
    L36:
        e = move-exception;
        com.yy.base.a.c("TimeUtils", "getFormatTimeString error! " + e.toString(), new Object[0]);
        return null;
    L42:
        return null;
    }

    public static String h(long r8, String r10, TimeZone r11) {
        if (r10 != null) goto L5;
        return null;
    L5:
        if (r10.length() == 0) goto L42;
        Calendar r1 = Calendar.getInstance();
        r1.setTimeInMillis(r8);
        r1.setTimeZone(r11);
        int r9 = r1.get(1);
        int r12 = r1.get(2) + 1;
        int r13 = r1.get(5);
        int r2 = r1.get(11);
        int r3 = r1.get(12);
        int r4 = r1.get(13);
        String r14 = r10.replaceAll("year", String.valueOf(r9));     // Catch: Exception -> L36
        if (r12 >= 10) goto L13;
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L36
        r7.append("0");     // Catch: Exception -> L36
        r7.append(r12);     // Catch: Exception -> L36
    L14:
        String r15 = r14.replaceAll("mon", r7.toString());     // Catch: Exception -> L36
        if (r13 >= 10) goto L18;
        StringBuilder r16 = new StringBuilder();     // Catch: Exception -> L36
        r16.append("0");     // Catch: Exception -> L36
        r16.append(r13);     // Catch: Exception -> L36
    L19:
        String r17 = r15.replaceAll("day", r16.toString());     // Catch: Exception -> L36
        if (r2 >= 10) goto L23;
        StringBuilder r18 = new StringBuilder();     // Catch: Exception -> L36
        r18.append("0");     // Catch: Exception -> L36
        r18.append(r2);     // Catch: Exception -> L36
    L24:
        String r19 = r17.replaceAll("hour", r18.toString());     // Catch: Exception -> L36
        if (r3 >= 10) goto L28;
        StringBuilder r110 = new StringBuilder();     // Catch: Exception -> L36
        r110.append("0");     // Catch: Exception -> L36
        r110.append(r3);     // Catch: Exception -> L36
    L29:
        String r20 = r19.replaceAll("min", r110.toString());     // Catch: Exception -> L36
        if (r4 >= 10) goto L33;
        StringBuilder r111 = new StringBuilder();     // Catch: Exception -> L36
        r111.append("0");     // Catch: Exception -> L36
        r111.append(r4);     // Catch: Exception -> L36
    L34:
        return r20.replaceAll("sec", r111.toString());
    L33:
        r111 = new StringBuilder();     // Catch: Exception -> L36
        r111.append("");     // Catch: Exception -> L36
        r111.append(r4);     // Catch: Exception -> L36
        goto L34
    L28:
        r110 = new StringBuilder();     // Catch: Exception -> L36
        r110.append("");     // Catch: Exception -> L36
        r110.append(r3);     // Catch: Exception -> L36
        goto L29
    L23:
        r18 = new StringBuilder();     // Catch: Exception -> L36
        r18.append("");     // Catch: Exception -> L36
        r18.append(r2);     // Catch: Exception -> L36
        goto L24
    L18:
        r16 = new StringBuilder();     // Catch: Exception -> L36
        r16.append("");     // Catch: Exception -> L36
        r16.append(r13);     // Catch: Exception -> L36
        goto L19
    L13:
        r7 = new StringBuilder();     // Catch: Exception -> L36
        r7.append("");     // Catch: Exception -> L36
        r7.append(r12);     // Catch: Exception -> L36
    L36:
        e = move-exception;
        com.yy.base.a.c("TimeUtils", "getFormatTimeString error! " + e.toString(), new Object[0]);
        return null;
    L42:
        return null;
    }

    public static long i() {
        return c;
    }

    public static int j(long r1) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r1);
        return r0.get(11);
    }

    public static long k() {
        if (a != 0) goto L5;
        return 0;
    L5:
        long r0 = SystemClock.elapsedRealtime() - b;
        return a + r0;
    }

    public static long l() {
        if (a == 0) goto L5;
        long r0 = SystemClock.elapsedRealtime() - b;
        return a + r0;
    L5:
        return System.currentTimeMillis();
    }

    public static long m() {
        Calendar r0 = Calendar.getInstance(Calendar.getInstance().getTimeZone());
        r0.setTimeInMillis(System.currentTimeMillis());
        r0.set(11, 0);
        r0.set(12, 0);
        r0.set(13, 0);
        r0.set(14, 0);
        return r0.getTimeInMillis();
    }

    public static String n(long r1) {
        return o(r1, "%04d-%02d-%02d %02d:%02d:%2d");
    }

    public static String o(long r10, String r12) {
        if (r12 != null) goto L5;
        return null;
    L5:
        if (r12.length() == 0) goto L16;
        Calendar r1 = Calendar.getInstance();
        r1.setTimeInMillis(r10);
        return p1.p(r12, new Object[]{Integer.valueOf(r1.get(1)), Integer.valueOf(r1.get(2) + 1), Integer.valueOf(r1.get(5)), Integer.valueOf(r1.get(11)), Integer.valueOf(r1.get(12)), Integer.valueOf(r1.get(13))});
    L10:
        e = move-exception;
        Log.e("TimeUtils", "printStackTrace", e);
        return null;
    L16:
        return null;
    }

    public static boolean p() {
        long r0 = System.currentTimeMillis();
        Time r2 = new Time();
        r2.set(r0);
        Time r3 = new Time();
        r3.set(r0);
        r3.hour = 21;
        boolean r4 = false;
        r3.minute = 0;
        Time r5 = new Time();
        r5.set(r0);
        r5.hour = 4;
        r5.minute = 0;
        if (r3.before(r5) == true) goto L13;
        r3.set(r3.toMillis(true) - 86400000);
        if (r2.before(r3) == false) goto L7;
    L9:
        Time r1 = new Time();
        r1.set(r3.toMillis(true) + 86400000);
        if (r2.before(r1) == true) goto L18;
        return true;
    L18:
        return r4;
    L7:
        if (r2.after(r5) == true) goto L9;
        r4 = true;
        goto L9
    L13:
        if (r2.before(r3) == true) goto L18;
        if (r2.after(r5) == true) goto L18;
        r4 = true;
        goto L18
    }

    public static boolean q(Calendar r1, long r2, int r4) {
        if (r1 != null) goto L5;
        return false;
    L5:
        Calendar r0 = Calendar.getInstance(Calendar.getInstance().getTimeZone());
        r0.setTimeInMillis(r2);
        r0.add(5, r4);
        return s(r1, r0);
    }

    public static boolean r(long r1, long r3) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r1);
        Calendar r2 = Calendar.getInstance();
        r2.setTimeInMillis(r3);
        if (r0.get(1) == r2.get(1)) goto L5;
    L9:
        return false;
    L5:
        if (r0.get(2) != r2.get(2)) goto L9;
        if (r0.get(5) != r2.get(5)) goto L9;
        return true;
    }

    private static boolean s(Calendar r4, Calendar r5) {
        if (r4.get(1) == r5.get(1)) goto L6;
        return false;
    L6:
        if (r4.get(2) == r5.get(2)) goto L9;
        return false;
    L9:
        if (r4.get(5) == r5.get(5)) goto L13;
        return false;
    L13:
        return true;
    }

    public static boolean t(long r1, long r3) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r1);
        Calendar r2 = Calendar.getInstance();
        r2.setTimeInMillis(r3);
        if (r0.get(1) == r2.get(1)) goto L5;
    L7:
        return false;
    L5:
        if (r0.get(3) != r2.get(3)) goto L7;
        return true;
    }

    public static boolean u(long r1, long r3) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r1);
        Calendar r2 = Calendar.getInstance();
        r2.setTimeInMillis(r3);
        if (r0.get(1) == r2.get(1)) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean v(Calendar r1, long r2) {
        if (r1 != null) goto L5;
        return false;
    L5:
        Calendar r0 = Calendar.getInstance(Calendar.getInstance().getTimeZone());
        r0.setTimeInMillis(r2);
        r0.add(5, 1);
        return s(r1, r0);
    }

    public static boolean w(Calendar r1, long r2) {
        if (r1 != null) goto L5;
        return false;
    L5:
        Calendar r0 = Calendar.getInstance(Calendar.getInstance().getTimeZone());
        r0.setTimeInMillis(r2);
        r0.add(5, 2);
        return s(r1, r0);
    }

    public static void x(long r0) {
        b = r0;
    }

    public static void y(long r0) {
        c = r0;
    }

    public static void z(long r0) {
        a = r0;
    }
}
