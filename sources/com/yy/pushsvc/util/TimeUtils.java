package com.yy.pushsvc.util;

import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes10.dex */
public class TimeUtils {
    public TimeUtils() {
    }

    public static String getFormatTimeString(long r9, String r11) {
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
        String r13 = r11.replaceAll("year", String.valueOf(r10));     // Catch: Throwable -> L36
        if (r2 >= 10) goto L13;
        StringBuilder r8 = new StringBuilder();     // Catch: Throwable -> L36
        r8.append("0");     // Catch: Throwable -> L36
        r8.append(r2);     // Catch: Throwable -> L36
    L14:
        String r14 = r13.replaceAll("mon", r8.toString());     // Catch: Throwable -> L36
        if (r12 >= 10) goto L18;
        StringBuilder r6 = new StringBuilder();     // Catch: Throwable -> L36
        r6.append("0");     // Catch: Throwable -> L36
        r6.append(r12);     // Catch: Throwable -> L36
    L19:
        String r15 = r14.replaceAll("day", r6.toString());     // Catch: Throwable -> L36
        if (r3 >= 10) goto L23;
        StringBuilder r16 = new StringBuilder();     // Catch: Throwable -> L36
        r16.append("0");     // Catch: Throwable -> L36
        r16.append(r3);     // Catch: Throwable -> L36
    L24:
        String r17 = r15.replaceAll("hour", r16.toString());     // Catch: Throwable -> L36
        if (r4 >= 10) goto L28;
        StringBuilder r18 = new StringBuilder();     // Catch: Throwable -> L36
        r18.append("0");     // Catch: Throwable -> L36
        r18.append(r4);     // Catch: Throwable -> L36
    L29:
        String r19 = r17.replaceAll("min", r18.toString());     // Catch: Throwable -> L36
        if (r5 >= 10) goto L33;
        StringBuilder r110 = new StringBuilder();     // Catch: Throwable -> L36
        r110.append("0");     // Catch: Throwable -> L36
        r110.append(r5);     // Catch: Throwable -> L36
    L34:
        return r19.replaceAll("sec", r110.toString());
    L33:
        r110 = new StringBuilder();     // Catch: Throwable -> L36
        r110.append("");     // Catch: Throwable -> L36
        r110.append(r5);     // Catch: Throwable -> L36
        goto L34
    L28:
        r18 = new StringBuilder();     // Catch: Throwable -> L36
        r18.append("");     // Catch: Throwable -> L36
        r18.append(r4);     // Catch: Throwable -> L36
        goto L29
    L23:
        r16 = new StringBuilder();     // Catch: Throwable -> L36
        r16.append("");     // Catch: Throwable -> L36
        r16.append(r3);     // Catch: Throwable -> L36
        goto L24
    L18:
        r6 = new StringBuilder();     // Catch: Throwable -> L36
        r6.append("");     // Catch: Throwable -> L36
        r6.append(r12);     // Catch: Throwable -> L36
        goto L19
    L13:
        r8 = new StringBuilder();     // Catch: Throwable -> L36
        r8.append("");     // Catch: Throwable -> L36
        r8.append(r2);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        PushLog.inst().log("getFormatTimeString," + th);
        return null;
    L42:
        return null;
    }

    public static int getHourOf24HClock(long r1) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r1);
        return r0.get(11);
    }

    public static int getMinute(long r1) {
        Calendar r0 = Calendar.getInstance();
        r0.setTimeInMillis(r1);
        return r0.get(12);
    }

    public static String getTimeStringFromMillis(long r10, String r12) {
        if (r12 != null) goto L5;
        return null;
    L5:
        if (r12.length() == 0) goto L16;
        Calendar r1 = Calendar.getInstance();
        r1.setTimeInMillis(r10);
        return String.format(r12, new Object[]{Integer.valueOf(r1.get(1)), Integer.valueOf(r1.get(2) + 1), Integer.valueOf(r1.get(5)), Integer.valueOf(r1.get(11)), Integer.valueOf(r1.get(12)), Integer.valueOf(r1.get(13))});
    L10:
        e = move-exception;
        Log.e("TimeUtils", "printStackTrace", e);
        return null;
    L16:
        return null;
    }
}
