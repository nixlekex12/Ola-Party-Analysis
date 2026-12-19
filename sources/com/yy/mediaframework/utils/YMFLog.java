package com.yy.mediaframework.utils;

import android.util.Log;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.f;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.IllegalFormatException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes9.dex */
public class YMFLog {
    private static boolean mCloseLog;
    private static boolean mIsDebug;
    private static boolean mIsSaveToFile;
    private static String mLogPath;
    private static ILog mLogger;
    private static ExecutorService mSingleThreadPool;

    private static class YMFLogThreadFactory implements ThreadFactory {
        private YMFLogThreadFactory() {
        }

        /* synthetic */ YMFLogThreadFactory(AnonymousClass1 r1) {
            this();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            return new f(r5, "YMFLog_Thread", "\u200bcom.yy.mediaframework.utils.YMFLog$YMFLogThreadFactory", "com.yy.mediaframework.utils.YMFLog$YMFLogThreadFactory#newThread");
        }
    }

    static {
        mSingleThreadPool = a.i(new YMFLogThreadFactory(null), "\u200bcom.yy.mediaframework.utils.YMFLog", "com.yy.mediaframework.utils.YMFLog#<clinit>");
    }

    public YMFLog() {
    }

    public static void CloseLog() {
        mCloseLog = true;
    }

    public static void OpenLog() {
        mCloseLog = false;
    }

    public static String debug(Object r1, String r2, String r3) {
        if (mCloseLog == false) goto L7;
        return null;
    L7:
        if (isDebuggable() == false) goto L11;
        String r4 = msgForTextLog(r1, r2, r3);
        ILog r5 = mLogger;
        if (r5 == null) goto L11;
        r5.debug(tag(), r4);
    L11:
        return r3;
    }

    public static void debug(Object r1, String r2, String r3, Object... r4) {
        if (mCloseLog == false) goto L6;
        return;
    L6:
        if (isDebuggable() == false) goto L24;
        String r5 = msgForTextLog(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
        ILog r6 = mLogger;     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
        if (r6 == null) goto L11;
        r6.debug(tag(), r5);     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
    L11:
        if (isSaveToFile() == true) goto L13;
        return;
    L13:
        if (BasicFileUtils.externalStorageExist() == false) goto L26;
        logToFile(r5);     // Catch: NullPointerException -> L16 IllegalFormatException -> L18
    L27:
        return;
    L26:
        return;
    L16:
        e = e;
        String r7 = tag();
        String r8 = "NullPointerException happened: ";
    L20:
        Log.e(r7, r8, e);
        return;
    L18:
        e = e;
        r7 = tag();
        r8 = "IllegalFormatException happened: ";
        goto L20
    }

    public static void debug(Object r1, String r2, Throwable r3) {
        if (mCloseLog == false) goto L6;
        return;
    L6:
        if (isDebuggable() == false) goto L16;
        String r4 = msgForTextLog(r1, r2, "");
        ILog r5 = mLogger;
        if (r5 == null) goto L11;
        r5.debug(tag(), r4);
    L11:
        if (isSaveToFile() == true) goto L13;
        return;
    L13:
        if (BasicFileUtils.externalStorageExist() == false) goto L18;
        logToFile(r4, r3);
        return;
    L18:
        return;
    }

    public static void error(Object r0, String r1, String r2) {
        String r3 = msgForTextLog(r0, r1, r2);
        ILog r4 = mLogger;
        if (r4 == null) goto L5;
        r4.error(tag(), r3);
        return;
    L5:
        Log.e(tag(), r3);
        logToFile(r3);
    }

    public static void error(Object r1, String r2, String r3, Object... r4) {
        if (mCloseLog == false) goto L17;
        return;
    L17:
        String r5 = msgForTextLog(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        ILog r6 = mLogger;     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        if (r6 == null) goto L8;
        r6.error(tag(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L16:
        return;
    L8:
        Log.e(tag(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        logToFile(r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L10:
        e = e;
        String r7 = tag();
        String r8 = "NullPointerException happened: ";
    L14:
        Log.e(r7, r8, e);
        return;
    L12:
        e = e;
        r7 = tag();
        r8 = "IllegalFormatException happened: ";
        goto L14
    }

    public static void error(Object r1, String r2, Throwable r3) {
        String r4 = msgForTextLog(r1, r2, "");
        ILog r5 = mLogger;
        if (r5 == null) goto L5;
        r5.error(tag(), r4, r3);
        return;
    L5:
        Log.e(tag(), r4, r3);
        logToFile(r4);
    }

    public static void info(Object r1, String r2, String r3) {
        if (mCloseLog == false) goto L5;
        return;
    L5:
        String r4 = msgForTextLog(r1, r2, r3);
        ILog r5 = mLogger;
        if (r5 == null) goto L8;
        r5.info(tag(), r4);
        return;
    L8:
        Log.i(tag(), r4);
        logToFile(r4);
    }

    public static void info(Object r1, String r2, String r3, Object... r4) {
        if (mCloseLog == false) goto L17;
        return;
    L17:
        String r5 = msgForTextLog(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        ILog r6 = mLogger;     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        if (r6 == null) goto L8;
        r6.info(tag(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L16:
        return;
    L8:
        Log.i(tag(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        logToFile(r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L10:
        e = e;
        String r7 = tag();
        String r8 = "NullPointerException happened: ";
    L14:
        Log.e(r7, r8, e);
        return;
    L12:
        e = e;
        r7 = tag();
        r8 = "IllegalFormatException happened: ";
        goto L14
    }

    private static boolean isDebuggable() {
        return mIsDebug;
    }

    private static boolean isSaveToFile() {
        return mIsSaveToFile;
    }

    private static void logToFile(String r0) {
        writeToLog(r0);
    }

    private static void logToFile(String r1, Throwable r2) {
        if (mCloseLog == false) goto L5;
        return;
    L5:
        StringWriter r0 = new StringWriter();
        r0.write(r1);
        r0.write("\n");
        new PrintWriter(r0).println(r2.getMessage());
        writeToLog(r0.toString());
    }

    private static String msgForTextLog(Object r3, String r4, String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(Thread.currentThread().getId());     // Catch: Exception -> L8
        r0.append("/");     // Catch: Exception -> L8
        r0.append(r4);     // Catch: Exception -> L8
        if (r3 == null) goto L6;
        r0.append("[");     // Catch: Exception -> L8
        r0.append(objClassName(r3));     // Catch: Exception -> L8
        r0.append("@");     // Catch: Exception -> L8
        r0.append(Integer.toHexString(System.identityHashCode(r3)));     // Catch: Exception -> L8
        r0.append("]");     // Catch: Exception -> L8
    L6:
        r0.append(r5);     // Catch: Exception -> L8
    L11:
        return r0.toString();
    L8:
        e = move-exception;
        r0.append(r5);
        r0.append(" Exception:");
        r0.append(e.getMessage());
        goto L11
    }

    private static String objClassName(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        return r1.getClass().getSimpleName();
    }

    public static void registerLogger(Object r0) {
        mLogger = (ILog) r0;
    }

    public static void setDebug(boolean r0) {
        mIsDebug = r0;
    }

    public static void setFilePath(String r0) {
        mLogPath = r0;
        LogToES.setLogPath(r0);
    }

    public static void setSaveToFile(boolean r0) {
        mIsSaveToFile = r0;
    }

    public static String stackTraceOf(Throwable r2) {
        StringWriter r0 = new StringWriter();
        r2.printStackTrace(new PrintWriter(r0));
        return r0.toString();
    }

    private static String tag() {
        return "YMFLive";
    }

    public static String threadStack() {
        StringWriter r0 = new StringWriter();
        PrintWriter r1 = new PrintWriter(r0);
        StackTraceElement[] r2 = Thread.currentThread().getStackTrace();
        int r3 = r2.length;
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L6;
        r1.println(r2[r4].toString());
        r4 = r4 + 1;
        goto L3
    L6:
        return r0.toString();
    }

    public static void warn(Object r1, String r2, String r3) {
        if (mCloseLog == false) goto L5;
        return;
    L5:
        String r4 = msgForTextLog(r1, r2, r3);
        ILog r5 = mLogger;
        if (r5 == null) goto L8;
        r5.warn(tag(), r4);
        return;
    L8:
        Log.w(tag(), r4);
    }

    public static void warn(Object r1, String r2, String r3, Object... r4) {
        if (mCloseLog == false) goto L17;
        return;
    L17:
        String r5 = msgForTextLog(r1, r2, String.format(r3, r4));     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        ILog r6 = mLogger;     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
        if (r6 == null) goto L8;
        r6.warn(tag(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L16:
        return;
    L8:
        Log.w(tag(), r5);     // Catch: NullPointerException -> L10 IllegalFormatException -> L12
    L10:
        e = e;
        String r7 = tag();
        String r8 = "NullPointerException happened: ";
    L14:
        Log.e(r7, r8, e);
        return;
    L12:
        e = e;
        r7 = tag();
        r8 = "IllegalFormatException happened: ";
        goto L14
    }

    private static void writeToLog(final String r2) {
        if (mCloseLog == false) goto L6;
        return;
    L6:
        if (mLogPath != null) goto L8;
        return;
    L8:
        mSingleThreadPool.execute(new AnonymousClass1(r2));
    }
}
