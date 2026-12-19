package com.yy.sdk.crashreport;

import android.os.Build;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public class k {
    public static void a(int r4) {
        StringBuilder r2 = new StringBuilder(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L5
        r2.append("system *** *** *** *** *** *** *** *** *** *** *** *** *** *** *** ***");     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("Crash type: ");     // Catch: Throwable -> L5
        r2.append(CrashInfo.CrashType.valueOf(r4).toString());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("Crash time: ");     // Catch: Throwable -> L5
        r2.append(i.o());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("App id: ");     // Catch: Throwable -> L5
        r2.append(i.d());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("App version: ");     // Catch: Throwable -> L5
        r2.append(i.h());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("OS version: ");     // Catch: Throwable -> L5
        r2.append(i.A());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("Crash version: ");     // Catch: Throwable -> L5
        r2.append("2.8.6");     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("Current process: ");     // Catch: Throwable -> L5
        r2.append(i.p());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("Package name: ");     // Catch: Throwable -> L5
        r2.append(i.B());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("Phone Brand: ");     // Catch: Throwable -> L5
        r2.append(Build.BRAND);     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        r2.append("Phone Model: ");     // Catch: Throwable -> L5
        r2.append(i.C());     // Catch: Throwable -> L5
        r2.append("\n");     // Catch: Throwable -> L5
        b.e("SystemInfo", r2.toString(), false);     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        f.c("SystemInfo", "writeSystemInfo error", th);
    }
}
