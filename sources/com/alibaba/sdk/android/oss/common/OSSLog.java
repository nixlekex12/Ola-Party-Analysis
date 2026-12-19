package com.alibaba.sdk.android.oss.common;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class OSSLog {
    private static boolean enableLog;

    static {
    }

    public OSSLog() {
    }

    public static void disableLog() {
        enableLog = false;
    }

    public static void enableLog() {
        enableLog = true;
    }

    public static boolean isEnableLog() {
        return enableLog;
    }

    private static void log2Local(String r0, boolean r1) {
        if (r1 == false) goto L5;
        OSSLogToFileUtils.getInstance().write(r0);
        return;
    }

    public static void logDebug(String r1) {
        logDebug("OSS-Android-SDK", r1);
    }

    public static void logDebug(String r1, String r2) {
        logDebug(r1, r2, true);
    }

    public static void logDebug(String r0, String r1, boolean r2) {
        if (enableLog == false) goto L6;
        log2Local(r1, r2);
        return;
    }

    public static void logDebug(String r1, boolean r2) {
        logDebug("OSS-Android-SDK", r1, r2);
    }

    public static void logError(String r1) {
        logError("OSS-Android-SDK", r1);
    }

    public static void logError(String r1, String r2) {
        logDebug(r1, r2, true);
    }

    public static void logError(String r0, String r1, boolean r2) {
        if (enableLog == false) goto L6;
        log2Local(r1, r2);
        return;
    }

    public static void logError(String r1, boolean r2) {
        logError("OSS-Android-SDK", r1, r2);
    }

    public static void logInfo(String r1) {
        logInfo(r1, true);
    }

    public static void logInfo(String r2, boolean r3) {
        if (enableLog == false) goto L6;
        Log.i("OSS-Android-SDK", "[INFO]: ".concat(r2));
        log2Local(r2, r3);
        return;
    }

    public static void logThrowable2Local(Throwable r1) {
        if (enableLog == false) goto L6;
        OSSLogToFileUtils.getInstance().write(r1);
        return;
    }

    public static void logVerbose(String r1) {
        logVerbose(r1, true);
    }

    public static void logVerbose(String r1, boolean r2) {
        if (enableLog == false) goto L6;
        log2Local(r1, r2);
        return;
    }

    public static void logWarn(String r1) {
        logWarn(r1, true);
    }

    public static void logWarn(String r2, boolean r3) {
        if (enableLog == false) goto L6;
        Log.w("OSS-Android-SDK", "[Warn]: ".concat(r2));
        log2Local(r2, r3);
        return;
    }
}
