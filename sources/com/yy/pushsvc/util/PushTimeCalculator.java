package com.yy.pushsvc.util;

import android.os.SystemClock;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
public class PushTimeCalculator {
    private static PushTimeCalculator mInstance;
    private Long mCalculatedTime;

    static {
    }

    private PushTimeCalculator() {
        this.mCalculatedTime = 0L;
        setCurrentSrvTime(System.currentTimeMillis());
    }

    private long currentTimeMillis() {
        Long r0 = this.mCalculatedTime;
        monitor-enter(r0);
        long r1 = (System.nanoTime() / 1000000) + this.mCalculatedTime.longValue();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static long getCurrentTimeMillis() {
        return getInstance().currentTimeMillis();
    }

    public static long getCurrentTimeSecond() {
        return getCurrentTimeMillis() / 1000;
    }

    public static PushTimeCalculator getInstance() {
        if (mInstance != null) goto L6;
        mInstance = new PushTimeCalculator();
    L6:
        return mInstance;
    }

    public static long getNanoSecond() {
        return System.nanoTime() / 1000000000;
    }

    public static long getSystemElapsedSecond() {
        return SystemClock.elapsedRealtime() / 1000;
    }

    public static String millisToDate(long r2) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS").format(new Date(r2));
    L4:
        return "null";
    }

    public static String secondToDate(long r4) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(r4 * 1000));
    L4:
        return "null";
    }

    public void setCurrentSrvTime(long r6) {
        Long r0 = this.mCalculatedTime;
        monitor-enter(r0);
        this.mCalculatedTime = Long.valueOf(r6 - (System.nanoTime() / 1000000));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
