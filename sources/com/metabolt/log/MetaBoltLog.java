package com.metabolt.log;

import com.metabolt.IMTBLogCallback;

/* JADX INFO: loaded from: classes4.dex */
public class MetaBoltLog {
    private static int logLevel;
    private static volatile MetaBoltLog mInstance;
    private static IMTBLogCallback mLogCb;
    private static final Object mSyncLock = null;

    static {
        mSyncLock = new Object();
    }

    private MetaBoltLog() {
    }

    public static void debug(String r1, String r2) {
        logM(1, r1, r2);
    }

    public static void debug(String r1, String r2, Object... r3) {
        logM(1, r1, r2, r3);
    }

    public static void error(String r1, String r2) {
        logM(4, r1, r2);
    }

    public static void error(String r1, String r2, Object... r3) {
        logM(4, r1, r2, r3);
    }

    public static void info(String r1, String r2) {
        logM(2, r1, r2);
    }

    public static void info(String r1, String r2, Object... r3) {
        logM(2, r1, r2, r3);
    }

    public static MetaBoltLog instance() {
        if (mInstance != null) goto L6;
        mInstance = new MetaBoltLog();
    L6:
        return mInstance;
    }

    private static void logM(int r1, String r2, String r3) {
        if (r1 < logLevel) goto L6;
        onLogMsgCallback(r1, r2, r3);
        return;
    }

    private static void logM(int r1, String r2, String r3, Object... r4) {
        if (r1 < logLevel) goto L6;
        onLogMsgCallback(r1, r2, String.format(r3, r4));
        return;
    }

    public static void onLogMsgCallback(int r2, String r3, String r4) {
        Object r0 = mSyncLock;
        monitor-enter(r0);
        IMTBLogCallback r1 = mLogCb;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.onMTBLog(r2, r3, r4);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static void setLogLevel(int r0) {
        logLevel = r0;
    }

    public static void trace(String r1, String r2) {
        logM(0, r1, r2);
    }

    public static void trace(String r1, String r2, Object... r3) {
        logM(0, r1, r2, r3);
    }

    public static void warn(String r1, String r2) {
        logM(3, r1, r2);
    }

    public static void warn(String r1, String r2, Object... r3) {
        logM(3, r1, r2, r3);
    }

    public void setLogCallback(IMTBLogCallback r2) {
        Object r0 = mSyncLock;
        monitor-enter(r0);
        mLogCb = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
