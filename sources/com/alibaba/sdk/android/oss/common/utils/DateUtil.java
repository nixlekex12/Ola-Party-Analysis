package com.alibaba.sdk.android.oss.common.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

/* JADX INFO: loaded from: classes.dex */
public class DateUtil {
    private static volatile long amendTimeSkewed;

    static {
    }

    public DateUtil() {
    }

    public static synchronized String currentFixedSkewedTimeInRFC822Format() {
        monitor-enter(DateUtil.class);
        String r1 = formatRfc822Date(new Date(getFixedSkewedTimeMillis()));     // Catch: Throwable -> L7
        monitor-exit(DateUtil.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static String formatAlternativeIso8601Date(Date r1) {
        return getAlternativeIso8601DateFormat().format(r1);
    }

    public static String formatIso8601Date(Date r1) {
        return getIso8601DateFormat().format(r1);
    }

    public static String formatRfc822Date(Date r1) {
        return getRfc822DateFormat().format(r1);
    }

    private static DateFormat getAlternativeIso8601DateFormat() {
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        r0.setTimeZone(new SimpleTimeZone(0, "GMT"));
        return r0;
    }

    public static long getFixedSkewedTimeMillis() {
        return System.currentTimeMillis() + amendTimeSkewed;
    }

    private static DateFormat getIso8601DateFormat() {
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        r0.setTimeZone(new SimpleTimeZone(0, "GMT"));
        return r0;
    }

    private static DateFormat getRfc822DateFormat() {
        SimpleDateFormat r0 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        r0.setTimeZone(new SimpleTimeZone(0, "GMT"));
        return r0;
    }

    public static Date parseIso8601Date(String r1) throws ParseException {
        return getIso8601DateFormat().parse(r1);
    L5:
        return getAlternativeIso8601DateFormat().parse(r1);
    }

    public static Date parseRfc822Date(String r1) throws ParseException {
        return getRfc822DateFormat().parse(r1);
    }

    public static synchronized void setCurrentServerTime(long r3) {
        monitor-enter(DateUtil.class);
        amendTimeSkewed = r3 - System.currentTimeMillis();     // Catch: Throwable -> L7
        monitor-exit(DateUtil.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
