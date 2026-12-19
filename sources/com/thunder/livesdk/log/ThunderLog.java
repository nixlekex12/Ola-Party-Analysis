package com.thunder.livesdk.log;

import com.thunder.livesdk.helper.ThunderNative;

/* JADX INFO: loaded from: classes4.dex */
public class ThunderLog {
    private static volatile ThunderLog instance = null;
    private static int logLevel = 10;
    private static Object syncLock;

    public static final class YYLogModule {
        public YYLogModule() {
        }
    }

    static {
        syncLock = new Object();
    }

    public ThunderLog() {
    }

    public static void debug(String r2, String r3) {
        logM(1, 100, r2, r3);
    }

    public static void debug(String r2, String r3, Object... r4) {
        logM(1, 100, r2, r3, r4);
    }

    public static void error(String r2, String r3) {
        logM(4, 100, r2, r3);
    }

    public static void error(String r2, String r3, Object... r4) {
        logM(4, 100, r2, r3, r4);
    }

    public static void info(String r2, String r3) {
        logM(2, 100, r2, r3);
    }

    public static void info(String r2, String r3, Object... r4) {
        logM(2, 100, r2, r3, r4);
    }

    public static ThunderLog instance() {
        if (instance != null) goto L15;
        Object r0 = syncLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new ThunderLog();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public static boolean isErrorValid() {
        if (logLevel > 4) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isInfoValid() {
        if (logLevel > 2) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean isWarnValid() {
        if (logLevel > 3) goto L5;
        return true;
    L5:
        return false;
    }

    public static void logM(int r0, int r1, String r2, String r3) {
        ThunderNative.logText(r0, r1, r2, r3);
    }

    public static void logM(int r1, int r2, String r3, String r4, Object... r5) {
        if (r1 < logLevel) goto L6;
        ThunderNative.logText(r1, r2, r3, String.format(r4, r5));
        return;
    }

    public static void release(String r2, String r3) {
        logM(10, 100, r2, r3);
    }

    public static void release(String r2, String r3, Object... r4) {
        logM(10, 100, r2, r3, r4);
    }

    public static void setLogLevel(int r0) {
        logLevel = r0;
    }

    public static void trace(String r2, String r3) {
        logM(0, 100, r2, r3);
    }

    public static void trace(String r2, String r3, Object... r4) {
        logM(0, 100, r2, r3, r4);
    }

    public static void warn(String r2, String r3) {
        logM(3, 100, r2, r3);
    }

    public static void warn(String r2, String r3, Object... r4) {
        logM(3, 100, r2, r3, r4);
    }

    public void enableConsoleLogger(boolean r1) {
    }
}
