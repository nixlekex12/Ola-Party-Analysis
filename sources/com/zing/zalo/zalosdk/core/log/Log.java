package com.zing.zalo.zalosdk.core.log;

import android.content.Context;
import android.os.Environment;
import com.zing.zalo.zalosdk.ZaloSDKContext;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class Log {
    public static Boolean LOG_WRITABLE;
    private static int logLevel;

    static {
        LOG_WRITABLE = Boolean.FALSE;
        logLevel = 5;
    }

    public Log() {
    }

    public static void d(Class<?> r1, String r2) {
        log(3, r1.getSimpleName(), r2);
    }

    public static void d(Class<?> r1, String r2, Object... r3) {
        log(3, r1.getSimpleName(), r2, r3);
    }

    public static void d(String r1) {
        d("ZDK", r1);
    }

    public static void d(String r1, String r2) {
        log(3, r1, r2);
    }

    public static void d(String r1, String r2, Object... r3) {
        log(3, r1, r2, r3);
    }

    public static void d(String r1, Object... r2) {
        d("ZDK", r1, r2);
    }

    public static void e(Class<?> r1, Exception r2) {
        String r3 = android.util.Log.getStackTraceString(r2);
        log(6, r1.getSimpleName(), r3);
    }

    public static void e(Class<?> r1, String r2) {
        log(6, r1.getSimpleName(), r2);
    }

    public static void e(Class<?> r1, String r2, Object... r3) {
        log(6, r1.getSimpleName(), r2, r3);
    }

    public static void e(Exception r1) {
        e("ZDK", r1);
    }

    public static void e(String r1) {
        e("ZDK", r1);
    }

    public static void e(String r1, Exception r2) {
        log(6, r1, android.util.Log.getStackTraceString(r2));
    }

    public static void e(String r1, String r2) {
        log(6, r1, r2);
    }

    public static void e(String r1, String r2, Object... r3) {
        log(6, r1, r2, r3);
    }

    public static void e(String r1, Object... r2) {
        e("ZDK", r1, r2);
    }

    public static int getLogLevel() {
        return logLevel;
    }

    public static void i(Class<?> r1, String r2) {
        log(4, r1.getSimpleName(), r2);
    }

    public static void i(Class<?> r1, String r2, Object... r3) {
        log(4, r1.getSimpleName(), r2, r3);
    }

    public static void i(String r1) {
        i("ZDK", r1);
    }

    public static void i(String r1, String r2) {
        log(4, r1, r2);
    }

    public static void i(String r1, String r2, Object... r3) {
        log(4, r1, r2, r3);
    }

    public static void i(String r1, Object... r2) {
        i("ZDK", r1, r2);
    }

    private static void log(int r1, String r2, String r3) {
        if (r1 >= logLevel) goto L5;
        return;
    L5:
        writeLogFile(r1, r2, r3);
    }

    private static void log(int r1, String r2, String r3, Object... r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        String r5 = String.format(Locale.getDefault(), r3, r4);
        log(r1, r2, r5);
        writeLogFile(r1, r2, r5);
    }

    private static File prepareFileInExternalStore() {
        Context r0 = ZaloSDKContext.getInstance().getApplicationContext();
        if (r0 != null) goto L5;
        return null;
    L5:
        File r1 = new File(r0.getExternalFilesDir(null) + "zalosdk-log-trace.txt");
        r1.getParentFile().mkdirs();
        if (r1.exists() == false) goto L12;
    L11:
        return r1;
    L12:
        r1.createNewFile();     // Catch: IOException -> L9
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    private static void removeLogFileInDevice() {
        File r1 = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/com.google.android.zdt.data/zalosdk-log-trace.txt");
        r1.getParentFile().mkdirs();
        if (r1.exists() == false) goto L6;
        r1.delete();
        return;
    }

    public static void setLogLevel(int r0) {
        logLevel = r0;
    }

    public static void v(Class<?> r1, String r2) {
        log(2, r1.getSimpleName(), r2);
    }

    public static void v(Class<?> r1, String r2, Object... r3) {
        log(2, r1.getSimpleName(), r2, r3);
    }

    public static void v(String r1) {
        v("ZDK", r1);
    }

    public static void v(String r1, String r2) {
        log(2, r1, r2);
    }

    public static void v(String r1, String r2, Object... r3) {
        log(2, r1, r2, r3);
    }

    public static void v(String r1, Object... r2) {
        v("ZDK", r1, r2);
    }

    public static void w(Class<?> r1, String r2) {
        log(5, r1.getSimpleName(), r2);
    }

    public static void w(Class<?> r1, String r2, Object... r3) {
        log(5, r1.getSimpleName(), r2, r3);
    }

    public static void w(String r1) {
        w("ZDK", r1);
    }

    public static void w(String r1, String r2) {
        log(5, r1, r2);
    }

    public static void w(String r1, String r2, Object... r3) {
        log(5, r1, r2, r3);
    }

    public static void w(String r1, Object... r2) {
        w("ZDK", r1, r2);
    }

    private static void writeFileData(String r2, File r3) throws IOException {
        FileOutputStream r0 = new FileOutputStream(r3, true);
        OutputStreamWriter r4 = new OutputStreamWriter(r0);
        r4.write(r2);
        r4.close();
        r0.flush();
        r0.close();
    }

    private static void writeLogFile(int r1, String r2, String r3) {
        if (LOG_WRITABLE.booleanValue() == true) goto L5;
        removeLogFileInDevice();
        return;
    L5:
        if (r1 != 6) goto L7;
    L8:
        writeToFile(r2 + "\n\t" + r3 + "\n\n");
        return;
    L7:
        if (r1 == 5) goto L8;
    }

    private static void writeToFile(String r1) {
        writeFileData(r1, prepareFileInExternalStore());     // Catch: Exception -> L4
        return;
    }
}
