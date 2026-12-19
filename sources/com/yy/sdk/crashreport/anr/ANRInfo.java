package com.yy.sdk.crashreport.anr;

import android.app.ActivityManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.sdk.crashreport.ActivityHistory;
import com.yy.sdk.crashreport.CrashHandler;
import com.yy.sdk.crashreport.ReportInfo;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class ANRInfo extends ReportInfo {
    private static boolean sUploadWithUserLogs = true;

    static {
    }

    public ANRInfo() {
    }

    private static String generateANRFile() {
        String r0 = com.yy.sdk.crashreport.i.t() + File.separator + "main_stack.txt";
        File r1 = new File(r0);
        FileOutputStream r2 = null;
    L13:
        th = th;
    L19:
        com.yy.sdk.crashreport.util.b.a(r2);
        throw th;
    L15:
        e = e;
    L16:
        e.printStackTrace();     // Catch: Throwable -> L13
        com.yy.sdk.crashreport.util.b.a(r2);
    L18:
        return r0;
    L4:
        if (r1.exists() == true) goto L6;
        r1.createNewFile();     // Catch: Throwable -> L13 Exception -> L15
    L6:
        FileOutputStream r3 = new FileOutputStream(r1);     // Catch: Throwable -> L13 Exception -> L15
        r3.write(g.a().c(System.currentTimeMillis() - 10000, System.currentTimeMillis()).toString().getBytes());     // Catch: Throwable -> L9 Exception -> L11
        com.yy.sdk.crashreport.util.b.a(r3);
        goto L18
    L11:
        e = e;
        r2 = r3;
    L9:
        th = th;
        r2 = r3;
        goto L19
    }

    public static ANRInfo generateANRInfo(ActivityManager.ProcessErrorStateInfo r7, @Nullable j r8) {
        ANRInfo r9 = new ANRInfo();
        r9.crashId = com.yy.sdk.crashreport.i.n();
        r9.history = ActivityHistory.INSTANCE.getHistory();
        r9.nyyData = com.yy.sdk.crashreport.i.y(r9.crashId, "ANR_CRASH", System.currentTimeMillis(), r7.shortMsg, 0);
        if (sUploadWithUserLogs == true) goto L5;
    L7:
        r9.fileList.add(generateANRFile());
        r9.fileList.add(generateErrorStateLogFile(r9.crashId, r7));
        String r10 = getLastAnrFile();
        if (TextUtils.isEmpty(r10) == false) goto L10;
    L12:
        com.yy.sdk.crashreport.f.d("CrashReport.ANRInfo", "last trace file not valid: path = " + r10);
    L13:
        r9.fileList.add(generateCrashLog());
        String r11 = AnrTracesInfo.b();
        if (TextUtils.isEmpty(r11) == false) goto L16;
    L18:
        com.yy.sdk.crashreport.f.d("CrashReport.ANRInfo", "Call generateANRInfo trace file not valid: path = " + r11);
    L19:
        return r9;
    L16:
        if (new File(r11).exists() == false) goto L18;
        r9.fileList.add(r11);
        goto L19
    L10:
        if (new File(r10).exists() == false) goto L12;
        r9.fileList.add(r10);
        goto L13
    L5:
        if (com.yy.sdk.crashreport.c.h() == false) goto L7;
        r9.fileList.addAll(com.yy.sdk.crashreport.c.j());
        goto L7
    }

    protected static String generateCrashLog() {
        com.yy.sdk.crashreport.i.Q();     // Catch: Exception -> L4
        com.yy.sdk.crashreport.i.P();     // Catch: Exception -> L4
        CrashHandler.writeCrashInfo(31);     // Catch: Exception -> L4
    L7:
        return com.yy.sdk.crashreport.b.a();
    L4:
        e = move-exception;
        com.yy.sdk.crashreport.f.c("CrashReport.ANRInfo", "generateCrashLog", e);
        goto L7
    }

    private static String generateErrorStateLogFile(String r3, ActivityManager.ProcessErrorStateInfo r4) {
        String r5 = com.yy.sdk.crashreport.i.t() + File.separator + "crash_" + r3 + ".log";
        File r0 = new File(r5);
        FileOutputStream r1 = null;
    L15:
        e = e;
    L16:
        e.printStackTrace();     // Catch: Throwable -> L13
        com.yy.sdk.crashreport.util.b.a(r1);
    L18:
        return r5;
    L13:
        th = th;
    L19:
        com.yy.sdk.crashreport.util.b.a(r1);
        throw th;
    L4:
        if (r0.exists() == true) goto L6;
        r0.createNewFile();     // Catch: Throwable -> L13 Exception -> L15
    L6:
        FileOutputStream r2 = new FileOutputStream(r0);     // Catch: Throwable -> L13 Exception -> L15
        r2.write(r4.longMsg.getBytes());     // Catch: Throwable -> L9 Exception -> L11
        r2.close();     // Catch: Throwable -> L9 Exception -> L11
        com.yy.sdk.crashreport.util.b.a(r2);
        goto L18
    L11:
        e = e;
        r1 = r2;
    L9:
        th = th;
        r1 = r2;
        goto L19
    }

    private static String generateEvilMethodsFile(@NonNull j r2) {
        File r3 = new File(com.yy.sdk.crashreport.i.t(), "evil_methods.json");
        com.yy.sdk.crashreport.util.b.b(r3);     // Catch: Throwable -> L5 Exception -> L7
        r3.createNewFile();     // Catch: Throwable -> L5 Exception -> L7
        new JSONObject();     // Catch: Throwable -> L5 Exception -> L7
        throw null;     // Catch: Throwable -> L5 Exception -> L7
    L7:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L5
        com.yy.sdk.crashreport.util.b.a(null);
        return r3.getAbsolutePath();
    L5:
        th = move-exception;
        com.yy.sdk.crashreport.util.b.a(null);
        throw th;
    }

    private static String getLastAnrFile() {
        File[] r1 = new File("/data/anr").listFiles();     // Catch: Exception -> L13
        if (r1 != null) goto L6;
        return "/data/anr/traces.txt";
    L6:
        long r2 = -1;
        int r4 = r1.length;     // Catch: Exception -> L13
        int r5 = 0;
        String r6 = "/data/anr/traces.txt";
    L7:
        if (r5 >= r4) goto L12;
        File r7 = r1[r5];     // Catch: Exception -> L13
        if (r7.lastModified() <= r2) goto L11;
        r2 = r7.lastModified();     // Catch: Exception -> L13
        r6 = r7.getAbsolutePath();     // Catch: Exception -> L13
    L11:
        r5 = r5 + 1;
        goto L7
    L12:
        return r6;
    L13:
        return "/data/anr/traces.txt";
    }

    public static void setANRUploadWithUserLog(boolean r0) {
        sUploadWithUserLogs = r0;
    }

    @Override // com.yy.sdk.crashreport.ReportInfo
    public void clearFiles(List<String> r3) {
        Iterator<String> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        String r0 = r4.next();
        if (r0 == null) goto L4;
        if (r0.equals("traces.txt") == true) goto L4;
        File r1 = new File(r0);
        if (r1.exists() == false) goto L4;
        r1.delete();
        goto L4
    }
}
