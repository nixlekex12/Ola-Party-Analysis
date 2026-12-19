package com.ycloud.toolbox.log;

import android.os.Environment;
import android.util.Log;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static String a = "LogToES";
    private static final ThreadLocal<DateFormat> b = null;
    private static String c;
    private static String d;
    private static final SimpleDateFormat e = null;
    private static final String[] f = null;

    static class a extends ThreadLocal<DateFormat> {
        a() {
        }

        protected DateFormat a() {
            return new SimpleDateFormat("yyyy:MM:dd kk:mm:ss.SSS", Locale.getDefault());
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ DateFormat initialValue() {
            return a();
        }
    }

    /* JADX INFO: renamed from: com.ycloud.toolbox.log.b$b, reason: collision with other inner class name */
    static class C0717b implements Comparator<File> {
        C0717b() {
        }

        public int a(File r1, File r2) {
            return r2.getName().compareTo(r1.getName());
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(File r1, File r2) {
            return a(r1, r2);
        }
    }

    static {
        b = new a();
        c = null;
        d = null;
        e = new SimpleDateFormat("MM-dd_HH-mm-ss", Locale.getDefault());
        f = new String[]{"logcat", "-d", "-v", CrashHianalyticsData.TIME};
    }

    private static void a(File[] r5) {
        int r1 = 2;
        if (r5.length > 2) goto L5;
        return;
    L5:
        Arrays.sort(r5, new C0717b());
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

    private static void b() {
        File r0 = Environment.getExternalStorageDirectory();
        if (r0.exists() == true) goto L5;
        return;
    L5:
        File r1 = new File(r0.getAbsolutePath() + d());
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

    public static String c() {
        return d;
    }

    public static String d() {
        String r0 = c;
        if (r0 != null) goto L6;
        return "/yymediarecordersdk";
    L6:
        return r0;
    }

    private static void e() {
        File r0 = Environment.getExternalStorageDirectory();
        if (r0.exists() == true) goto L5;
        return;
    L5:
        File r1 = new File(r0.getAbsolutePath() + d());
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
        a(r7);
        return;
    L41:
        return;
    }

    public static void f(String r2) {
        c = File.separator + r2;
        d = Environment.getExternalStorageDirectory().getAbsolutePath() + c;
    }

    public static void g(String r8, String r9, String r10) throws IOException {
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
        Log.i(a, "try to create new log file:" + r4.toString() + " path:" + r8 + " fileName:" + r9);     // Catch: IOException -> L9
        r4.createNewFile();     // Catch: IOException -> L9
    L15:
        String r11 = b.get().format(r0) + ' ' + r10 + '\n';
        FileWriter r12 = new FileWriter(r4, true);
        r12.write(r11);
        r12.flush();
        r12.close();
        return;
    L9:
        e = move-exception;
        e.printStackTrace();
        Log.e(a, "create new log file fail:" + e.toString());
        return;
    L13:
        if ((r4.length() >>> 20) <= 2) goto L15;
        b();
        r4.renameTo(new File(r8 + r3 + r9 + new SimpleDateFormat("-MM-dd-kk-mm-ss", Locale.getDefault()).format(r0) + ".bak"));
        e();
        goto L15
    }

    public static synchronized void h(String r1, String r2, String r3) throws IOException {
        monitor-enter(b.class);
        g(r1, r2, r3);     // Catch: Throwable -> L7
        monitor-exit(b.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
