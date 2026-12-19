package com.yy.sdk.crashreport.anr;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.FileWriter;

/* JADX INFO: loaded from: classes10.dex */
public final class AnrTracesInfo {

    @Nullable
    private static File a;

    public AnrTracesInfo() {
    }

    public static /* synthetic */ void a(String r0) {
        e(r0);
    }

    @NonNull
    public static String b() {
        File r0 = a;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getAbsolutePath();
    }

    public static int c(Context r3, final String r4) {
        a = new File(r4, "traces.txt");
        if (Build.VERSION.SDK_INT >= 24) goto L16;
        g.a().b().i("CrashReport.AnrTracesInfo", "Android N less app can get traces");
        return -1;
    L16:
        System.loadLibrary("nativeanr");     // Catch: Throwable -> L13
        Runnable r5 = new f(r4);
        if (Looper.myLooper() != Looper.getMainLooper()) goto L10;
        r5.run();
        return 0;
    L10:
        new Handler(Looper.getMainLooper()).postAtFrontOfQueue(r5);
        return 0;
    L13:
        th = move-exception;
        g.a().b().e("CrashReport.AnrTracesInfo", "NativeHandler System.loadLibrary failed", th);
        return -1;
    }

    @MainThread
    private static void d(String r3) {
    L8:
        th = move-exception;
        g.a().b().e("CrashReport.AnrTracesInfo", "nativeInit init exception", th);
        return;
    L4:
        if (nativeInit(Build.VERSION.SDK_INT, r3, true, true, true) == 0) goto L6;
        g.a().b().e("CrashReport.AnrTracesInfo", "nativeInit init failed");     // Catch: Throwable -> L8
    L11:
        return;
    L6:
        g.a().b().i("CrashReport.AnrTracesInfo", "nativeInit init success");     // Catch: Throwable -> L8
        goto L11
    }

    private static /* synthetic */ void e(String r0) {
        d(r0);
    }

    private static void logJNI(String r2) {
        g.a().b().i("CrashReport.AnrTracesInfo", r2);
    }

    private static native int nativeInit(int r0, String r1, boolean r2, boolean r3, boolean r4);

    private static void traceCallbackJNI(String r5, String r6) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        g.a().b().i("CrashReport.AnrTracesInfo", "Call traceCallbackJNI: logPath = " + r5);
        FileWriter r0 = null;
        File r1 = new File(r5);     // Catch: Throwable -> L34 Exception -> L36
        if (r1.exists() == true) goto L10;
        g.a().b().e("CrashReport.AnrTracesInfo", "Call traceCallbackJNI logFile not exists");     // Catch: Throwable -> L34 Exception -> L36
        return;
    L10:
        File r7 = a;     // Catch: Throwable -> L34 Exception -> L36
        if (r7 != null) goto L15;
        g.a().b().e("CrashReport.AnrTracesInfo", "traceCallbackJNI tracesFile is null");     // Catch: Throwable -> L34 Exception -> L36
        return;
    L15:
        if (r7.exists() == false) goto L20;
        if (r7.delete() == true) goto L20;
        g.a().b().e("CrashReport.AnrTracesInfo", "traceCallbackJNI delete old tracesFile fail");     // Catch: Throwable -> L34 Exception -> L36
    L20:
        if (r1.renameTo(r7) == true) goto L23;
        g.a().b().e("CrashReport.AnrTracesInfo", "traceCallbackJNI fail: rename result is false");     // Catch: Throwable -> L34 Exception -> L36
        return;
    L23:
        if (r6 == null) goto L31;
        FileWriter r2 = new FileWriter(r7, true);     // Catch: Throwable -> L34 Exception -> L36
        r2.write(r6);     // Catch: Throwable -> L27 Exception -> L29
        r0 = r2;
        goto L31
    L29:
        e = e;
        r0 = r2;
    L37:
        g.a().b().e("CrashReport.AnrTracesInfo", "javaTraceCallback error", e);     // Catch: Throwable -> L34
        if (r0 == null) goto L54;
    L48:
        r0.close();     // Catch: Exception -> L45
        return;
    L56:
        return;
    L54:
        return;
    L27:
        th = th;
        r0 = r2;
    L41:
        if (r0 != null) goto L46;
    L43:
        throw th;
    L46:
        r0.close();     // Catch: Exception -> L44
    L31:
        if (r0 != null) goto L48;
        return;
    L36:
        e = e;
    L34:
        th = th;
        goto L41
    }
}
