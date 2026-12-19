package com.huawei.hms.utils;

import android.content.Context;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FileUtil {
    public static final String LOCAL_REPORT_FILE = "hms/HwMobileServiceReport.txt";
    public static final String LOCAL_REPORT_FILE_CONFIG = "hms/config.txt";
    public static final long LOCAL_REPORT_FILE_MAX_SIZE = 10240;
    public static boolean a;
    public static ScheduledExecutorService b;

    public static class a implements Runnable {
        public final /* synthetic */ File a;
        public final /* synthetic */ long b;
        public final /* synthetic */ String c;

        public a(File r1, long r2, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            File r0 = this.a;
            if (r0 != null) goto L7;
            String r1 = "In writeFile Failed to get local file.";
        L5:
            HMSLog.e("FileUtil", r1);
            return;
        L7:
            File r2 = r0.getParentFile();
            if (r2 != null) goto L10;
        L39:
            r1 = "In writeFile, Failed to create directory.";
            goto L5
        L10:
            if (r2.mkdirs() == false) goto L12;
        L14:
            RandomAccessFile r3 = null;
            long r4 = this.a.length();     // Catch: IOException -> L27 Throwable -> L36
            if (r4 <= this.b) goto L22;
            String r5 = this.a.getCanonicalPath();     // Catch: IOException -> L27 Throwable -> L36
            if (this.a.delete() == true) goto L21;
            HMSLog.e("FileUtil", "last file delete failed.");     // Catch: IOException -> L27 Throwable -> L36
        L21:
            r3 = new RandomAccessFile(new File(r5), "rw");     // Catch: IOException -> L27 Throwable -> L36
        L25:
            r3.writeBytes(this.c + System.getProperty("line.separator"));     // Catch: IOException -> L27 Throwable -> L36
        L34:
            IOUtils.closeQuietly(r3);
            return;
        L22:
            RandomAccessFile r6 = new RandomAccessFile(this.a, "rw");     // Catch: IOException -> L27 Throwable -> L36
            r6.seek(r4);     // Catch: Throwable -> L29 IOException -> L31
            r3 = r6;
            goto L25
        L31:
            e = e;
            r3 = r6;
        L33:
            HMSLog.e("FileUtil", "writeFile exception:", e);     // Catch: Throwable -> L36
        L29:
            th = th;
            r3 = r6;
        L37:
            IOUtils.closeQuietly(r3);
            throw th;
        L36:
            th = th;
        L27:
            e = e;
            goto L33
        L12:
            if (r2.isDirectory() == true) goto L14;
            goto L14
        }
    }

    static {
        b = com.yy.base.taskexecutor.hook.a.j("\u200bcom.huawei.hms.utils.FileUtil", "com.huawei.hms.utils.FileUtil#<clinit>");
    }

    public FileUtil() {
    }

    public static boolean verifyHash(String r1, File r2) {
        byte[] r3 = SHA256.digest(r2);
        if (r3 != null) goto L5;
    L7:
        return false;
    L5:
        if (HEX.encodeHexString(r3, true).equalsIgnoreCase(r1) == false) goto L7;
        return true;
    }

    public static void writeFile(File r2, String r3, long r4) {
        b.execute(new a(r2, r4, r3));
    }

    public static void writeFileReport(Context r0, File r1, File r2, String r3, long r4, int r6) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.isFile() == true) goto L6;
        return;
    L6:
        if (r1.exists() == true) goto L8;
        return;
    L8:
        if (a == true) goto L16;
        if (r2 != null) goto L11;
    L15:
        a = true;
        goto L16
    L11:
        if (r2.exists() == false) goto L15;
        if (r2.delete() == true) goto L15;
        HMSLog.e("FileUtil", "file delete failed.");
    L16:
        writeFile(r2, r3 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r4 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r6, LOCAL_REPORT_FILE_MAX_SIZE);
    }
}
