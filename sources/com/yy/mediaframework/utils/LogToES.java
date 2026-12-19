package com.yy.mediaframework.utils;

import android.os.Environment;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.taskexecutor.hook.f;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class LogToES {
    private static final SimpleDateFormat FILE_NAME_FORMAT = null;
    private static final String[] LOGCAT_CMD = null;
    private static String TAG = "LogToES";
    private static final ThreadLocal<DateFormat> logFormater = null;
    private static String mLogFileName;
    private static String mLogFilePath;
    private static String s_AbsoluteLogPath;
    private static String s_LogPath;

    static {
        logFormater = new AnonymousClass1();
        s_LogPath = null;
        s_AbsoluteLogPath = null;
        FILE_NAME_FORMAT = new SimpleDateFormat("MM-dd_HH-mm-ss", Locale.getDefault());
        LOGCAT_CMD = new String[]{"logcat", "-d", "-v", CrashHianalyticsData.TIME};
        mLogFileName = "";
        mLogFilePath = "";
    }

    public LogToES() {
    }

    static /* synthetic */ String[] access$000() {
        return LOGCAT_CMD;
    }

    static /* synthetic */ SimpleDateFormat access$100() {
        return FILE_NAME_FORMAT;
    }

    private static String createLogFileName() {
        return "yysdk_adapter" + new SimpleDateFormat("-MM-dd-kk-mm").format(new Date()) + ".txt";
    }

    private static void deleteIfOutOfBound(File[] r5) {
        int r1 = 2;
        if (r5.length > 2) goto L5;
        return;
    L5:
        Arrays.sort(r5, new AnonymousClass2());
        int r0 = r5.length;
        int r2 = 0;
    L6:
        if (r2 >= 2) goto L8;
        r2 = r2 + 1;
    L8:
        if (r1 >= r0) goto L13;
        File r3 = r5[r1];
        if (r3.delete() == true) goto L12;
        Log.e("LogToES", "LogToES failed to delete file " + r3);
    L12:
        r1 = r1 + 1;
        goto L8
    }

    private static void deleteOldLogs() {
        File r0 = Environment.getExternalStorageDirectory();
        if (r0.exists() == true) goto L5;
        return;
    L5:
        File r1 = new File(r0.getAbsolutePath() + getLogPath());
        if (r1.exists() == true) goto L8;
        return;
    L8:
        long r2 = System.currentTimeMillis();
        File[] r3 = r1.listFiles();
        if (r3 != null) goto L11;
        return;
    L11:
        int r4 = r3.length;
        int r5 = 0;
    L12:
        if (r5 >= r4) goto L19;
        File r6 = r3[r5];
        if (r6.getName().endsWith(".bak") == false) goto L18;
        if ((r2 - r6.lastModified()) <= 864000000) goto L18;
        r6.delete();
    L18:
        r5 = r5 + 1;
        goto L12
    }

    private static String findLastModifYMFLogFile() {
        File r0 = Environment.getExternalStorageDirectory();
        if (r0.exists() == false) goto L5;
        File r1 = new File(r0.getAbsolutePath() + getLogFilePath());
        if (r1.exists() == false) goto L9;
        File[] r2 = r1.listFiles();
        if (r2 == null) goto L13;
        File r3 = null;
        int r4 = r2.length;
        int r5 = 0;
    L15:
        if (r5 >= r4) goto L23;
        File r6 = r2[r5];
        if (r6.getName().startsWith("yysdk_adapter") == false) goto L22;
        if (r3 != null) goto L20;
    L21:
        r3 = r6;
        goto L22
    L20:
        if (r3.lastModified() < r6.lastModified()) goto L21;
    L22:
        r5 = r5 + 1;
        goto L15
    L23:
        if (r3 == null) goto L27;
        return r3.getName();
    L27:
        return createLogFileName();
    L13:
        return createLogFileName();
    L9:
        return createLogFileName();
    L5:
        return createLogFileName();
    }

    public static String getAbsolutionLogPath() {
        return s_AbsoluteLogPath;
    }

    public static String getLogFileName() {
        String r0 = mLogFileName;
        if (r0 != null) goto L5;
    L6:
        mLogFileName = findLastModifYMFLogFile();
    L8:
        return mLogFileName;
    L5:
        if (r0.trim().length() != 0) goto L8;
        goto L6
    }

    public static String getLogFilePath() {
        String r0 = mLogFilePath;
        if (r0 != null) goto L5;
    L6:
        mLogFilePath = "/yysdk/logs";
    L8:
        return mLogFilePath;
    L5:
        if (r0.trim().length() != 0) goto L8;
        goto L6
    }

    public static String getLogPath() {
        String r0 = s_LogPath;
        if (r0 != null) goto L6;
        return "/yyvideosdk";
    L6:
        return r0;
    }

    private static void limitVolume() {
        File r0 = Environment.getExternalStorageDirectory();
        if (r0.exists() == true) goto L5;
        return;
    L5:
        File r1 = new File(r0.getAbsolutePath() + getLogPath());
        if (r1.exists() == true) goto L8;
        return;
    L8:
        File[] r2 = r1.listFiles();
        if (r2 == null) goto L40;
        int r3 = 0;
        if (r2.length <= Math.max(0, 2)) goto L41;
        int r4 = r2.length;
        int r5 = 0;
        int r6 = 0;
    L15:
        if (r5 >= r4) goto L20;
        if (r2[r5].getName().endsWith(".bak") == false) goto L19;
        r6 = r6 + 1;
    L19:
        r5 = r5 + 1;
        goto L15
    L20:
        if (r6 > 0) goto L22;
        return;
    L22:
        File[] r7 = new File[r6];
        int r8 = r2.length;
        int r9 = 0;
    L23:
        if (r3 >= r8) goto L31;
        File r10 = r2[r3];
        if (r9 >= r6) goto L31;
        if (r10.getName().endsWith(".bak") == false) goto L30;
        r7[r9] = r10;
        r9 = r9 + 1;
    L30:
        r3 = r3 + 1;
    L31:
        deleteIfOutOfBound(r7);
        return;
    L41:
        return;
    }

    public static void setLogFilePath(String r0) {
        mLogFilePath = r0;
    }

    public static void setLogPath(String r2) {
        s_LogPath = File.separator + r2;
        s_AbsoluteLogPath = Environment.getExternalStorageDirectory().getAbsolutePath() + s_LogPath;
    }

    public static void writeAllLogsToFile() {
        f.h(new f(new AnonymousClass3(), "YY_yyvideolib_LogToES_Thread", "\u200bcom.yy.mediaframework.utils.LogToES", "com.yy.mediaframework.utils.LogToES#writeAllLogsToFile"), "\u200bcom.yy.mediaframework.utils.LogToES").start();
    }

    public static void writeLog(String r8, String r9, String r10) throws IOException {
        Date r0 = new Date();
        File r1 = new File(r8);
        if (r1.exists() == true) goto L5;
        r1.mkdirs();
    L5:
        StringBuilder r2 = new StringBuilder();
        r2.append(r8);
        String r3 = File.separator;
        r2.append(r3);
        r2.append(r9);
        File r4 = new File(r2.toString());
        if (r4.exists() == true) goto L13;
        Log.i(TAG, "try to create new log file:" + r4.toString() + " path:" + r8 + " fileName:" + r9);     // Catch: IOException -> L9
        r4.createNewFile();     // Catch: IOException -> L9
    L15:
        String r11 = logFormater.get().format(r0) + ' ' + r10 + '\n';
        FileWriter r12 = new FileWriter(r4, true);
        r12.write(r11);
        r12.flush();
        r12.close();
        return;
    L9:
        e = move-exception;
        Log.e(TAG, "create new log file fail:" + e.getMessage());
        return;
    L13:
        if ((r4.length() >>> 20) <= 2) goto L15;
        deleteOldLogs();
        r4.renameTo(new File(r8 + r3 + r9 + new SimpleDateFormat("-MM-dd-kk-mm-ss", Locale.getDefault()).format(r0) + ".bak"));
        limitVolume();
        goto L15
    }

    public static synchronized void writeLogToCacheFile(String r1, String r2, String r3) throws IOException {
        monitor-enter(LogToES.class);
        writeLog(r1, r2, r3);     // Catch: Throwable -> L7
        monitor-exit(LogToES.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void writeLogToFile(String r1, String r2, String r3) throws IOException {
        monitor-enter(LogToES.class);
        writeLog(r1, r2, r3);     // Catch: Throwable -> L7
        monitor-exit(LogToES.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
