package com.alibaba.sdk.android.oss.common;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public class OSSLogToFileUtils {
    private static long LOG_MAX_SIZE;
    private static OSSLogToFileUtils instance;
    private static LogThreadPoolManager logService;
    private static Context sContext;
    private static File sLogFile;
    private static SimpleDateFormat sLogSDF;
    private boolean useSdCard;

    private static class WriteCall implements Runnable {
        private Object mStr;

        public WriteCall(Object r1) {
            this.mStr = r1;
        }

        private PrintWriter printEx(PrintWriter r4) {
            r4.println("crash_time：" + OSSLogToFileUtils.access$500().format(new Date()));
            ((Throwable) this.mStr).printStackTrace(r4);
            return r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OSSLogToFileUtils.access$000() == null) goto L18;
            OSSLogToFileUtils.getInstance();
            if (OSSLogToFileUtils.getLogFileSize(OSSLogToFileUtils.access$000()) <= OSSLogToFileUtils.access$300()) goto L16;
            OSSLogToFileUtils.getInstance().resetLogFile();
        L16:
            PrintWriter r0 = new PrintWriter(new FileWriter(OSSLogToFileUtils.access$000(), true), true);     // Catch: IOException -> L13
            if ((this.mStr instanceof Throwable) == false) goto L10;
            printEx(r0);     // Catch: IOException -> L13
        L11:
            r0.println("------>end of log");     // Catch: IOException -> L13
            r0.println();     // Catch: IOException -> L13
            r0.close();     // Catch: IOException -> L13
            return;
        L10:
            r0.println(OSSLogToFileUtils.access$400(OSSLogToFileUtils.getInstance(), null) + " - " + this.mStr.toString());     // Catch: IOException -> L13
        L13:
            e = move-exception;
            e.printStackTrace();
            return;
        }
    }

    static {
        logService = LogThreadPoolManager.newInstance();
        sLogSDF = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        LOG_MAX_SIZE = 5242880;
    }

    private OSSLogToFileUtils() {
        this.useSdCard = true;
    }

    static /* synthetic */ File access$000() {
        return sLogFile;
    }

    static /* synthetic */ File access$002(File r0) {
        sLogFile = r0;
        return r0;
    }

    static /* synthetic */ OSSLogToFileUtils access$100() {
        return instance;
    }

    static /* synthetic */ File access$200(OSSLogToFileUtils r0) {
        return r0.getLogFile();
    }

    static /* synthetic */ long access$300() {
        return LOG_MAX_SIZE;
    }

    static /* synthetic */ String access$400(OSSLogToFileUtils r0, StackTraceElement[] r1) {
        return r0.getFunctionInfo(r1);
    }

    static /* synthetic */ SimpleDateFormat access$500() {
        return sLogSDF;
    }

    private String getFunctionInfo(StackTraceElement[] r3) {
        if (r3 == null) goto L6;
        return null;
    L6:
        return "[" + sLogSDF.format(new Date()) + "]";
    }

    public static OSSLogToFileUtils getInstance() {
        if (instance != null) goto L15;
        monitor-enter(OSSLogToFileUtils.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new OSSLogToFileUtils();     // Catch: Throwable -> L11
    L9:
        monitor-exit(OSSLogToFileUtils.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public static long getLocalLogFileSize() {
        return getLogFileSize(sLogFile);
    }

    private File getLogFile() {
        boolean r2 = true;
        if (this.useSdCard == false) goto L12;
        if (Environment.getExternalStorageState().equals("mounted") == false) goto L12;
        if (readSDCardSpace() > (LOG_MAX_SIZE / 1024)) goto L10;
        r2 = false;
    L10:
        File r0 = new File(Environment.getExternalStorageDirectory().getPath() + File.separator + "OSSLog");
    L16:
        File r1 = null;
        if (r2 == true) goto L19;
    L24:
        return r1;
    L19:
        if (r0.exists() == true) goto L21;
        r0.mkdirs();
    L21:
        r1 = new File(r0.getPath() + "/logs.csv");
        if (r1.exists() == true) goto L24;
        createNewFile(r1);
    L12:
        if (readSystemSpace() > (LOG_MAX_SIZE / 1024)) goto L15;
        r2 = false;
    L15:
        r0 = new File(sContext.getFilesDir().getPath() + File.separator + "OSSLog");
        goto L16
    }

    public static long getLogFileSize(File r2) {
        if (r2 != null) goto L4;
    L6:
        return 0;
    L4:
        if (r2.exists() == false) goto L6;
        return r2.length();
    }

    public static void init(Context r4, ClientConfiguration r5) {
        OSSLog.logDebug("init ...", false);
        if (r5 == null) goto L6;
        LOG_MAX_SIZE = r5.getMaxLogSize();
    L6:
        if (sContext != null) goto L8;
    L15:
        sContext = r4.getApplicationContext();
        instance = getInstance();
        logService.addExecuteTask(new AnonymousClass1());
        return;
    L8:
        if (instance == null) goto L15;
        File r6 = sLogFile;
        if (r6 == null) goto L15;
        if (r6.exists() == false) goto L15;
        OSSLog.logDebug("LogToFileUtils has been init ...", false);
    }

    private long readSDCardSpace() {
        if ("mounted".equals(Environment.getExternalStorageState()) == false) goto L5;
        StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getPath());
        long r0 = ((long) r1.getAvailableBlocks()) * r1.getBlockSize();
    L6:
        OSSLog.logDebug("sd卡存储空间:" + String.valueOf(r0) + "kb", false);
        return r0;
    L5:
        r0 = 0;
        goto L6
    }

    private long readSystemSpace() {
        StatFs r1 = new StatFs(Environment.getRootDirectory().getPath());
        long r0 = (((long) r1.getAvailableBlocks()) * r1.getBlockSize()) / 1024;
        OSSLog.logDebug("内部存储空间:" + String.valueOf(r0) + "kb", false);
        return r0;
    }

    public static void reset() {
        sContext = null;
        instance = null;
        sLogFile = null;
    }

    public void createNewFile(File r3) {
        r3.createNewFile();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        OSSLog.logError("Create log file failure !!! " + e.toString(), false);
    }

    public void deleteLogFile() {
        File r0 = new File(sLogFile.getParent() + "/logs.csv");
        if (r0.exists() == false) goto L6;
        OSSLog.logDebug("delete Log File ... ", false);
        r0.delete();
        return;
    }

    public void deleteLogFileDir() {
        deleteLogFile();
        File r0 = new File(Environment.getExternalStorageDirectory().getPath() + File.separator + "OSSLog");
        if (r0.exists() == false) goto L6;
        OSSLog.logDebug("delete Log FileDir ... ", false);
        r0.delete();
        return;
    }

    public void resetLogFile() {
        OSSLog.logDebug("Reset Log File ... ", false);
        if (sLogFile.getParentFile().exists() == true) goto L5;
        OSSLog.logDebug("Reset Log make File dir ... ", false);
        sLogFile.getParentFile().mkdir();
    L5:
        File r0 = new File(sLogFile.getParent() + "/logs.csv");
        if (r0.exists() == false) goto L8;
        r0.delete();
    L8:
        createNewFile(r0);
    }

    public void setUseSdCard(boolean r1) {
        this.useSdCard = r1;
    }

    public synchronized void write(Object r2) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (OSSLog.isEnableLog() == true) goto L6;
    L19:
        monitor-exit(this);
        return;
    L6:
        if (sContext != null) goto L8;
    L17:
        monitor-exit(this);
        return;
    L8:
        if (instance == null) goto L17;
        File r0 = sLogFile;     // Catch: Throwable -> L21
        if (r0 == null) goto L17;
        if (r0.exists() == true) goto L15;
        resetLogFile();     // Catch: Throwable -> L21
    L15:
        WriteCall r1 = new WriteCall(r2);     // Catch: Throwable -> L21
        logService.addExecuteTask(r1);     // Catch: Throwable -> L21
        goto L19
    }
}
