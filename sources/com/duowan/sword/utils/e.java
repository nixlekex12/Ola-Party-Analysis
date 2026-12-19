package com.duowan.sword.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.util.Iterator;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private static String a;

    static {
    }

    public static synchronized String a(Context r2) {
        monitor-enter(e.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        a = b(r2, Process.myPid());     // Catch: Throwable -> L10
    L7:
        String r3 = a;     // Catch: Throwable -> L10
        monitor-exit(e.class);
        return r3;
    }

    private static String b(Context r7, int r8) {
        if (r7 == null) goto L43;
        if (r8 <= 0) goto L43;
        Iterator<ActivityManager.RunningAppProcessInfo> r9 = ((ActivityManager) r7.getSystemService("activity")).getRunningAppProcesses().iterator();     // Catch: Exception -> L44
    L8:
        if (r9.hasNext() == false) goto L17;
        ActivityManager.RunningAppProcessInfo r1 = r9.next();     // Catch: Exception -> L44
        if (r1.pid != r8) goto L8;
        String r2 = r1.processName;     // Catch: Exception -> L44
        if (r2 == null) goto L8;
        if (r2.equals("") == true) goto L8;
        return r1.processName;
    L17:
        byte[] r3 = new byte[TJ.FLAG_FORCESSE3];
        BufferedInputStream r4 = null;
        BufferedInputStream r5 = new BufferedInputStream(new FileInputStream("/proc/" + r8 + "/cmdline"));     // Catch: Throwable -> L37 Exception -> L47
        int r10 = r5.read(r3);     // Catch: Throwable -> L34 Exception -> L36
        if (r10 <= 0) goto L32;
        int r6 = 0;
    L22:
        if (r6 >= r10) goto L29;
        byte r11 = r3[r6];     // Catch: Throwable -> L34 Exception -> L36
        if (r11 > 128) goto L28;
        if (r11 <= 0) goto L28;
        r6 = r6 + 1;     // Catch: Throwable -> L34 Exception -> L36
    L28:
        r10 = r6;
    L29:
        String r12 = new String(r3, 0, r10);     // Catch: Throwable -> L34 Exception -> L36
        r5.close();     // Catch: Exception -> L45
    L31:
        return r12;
    L32:
        r5.close();     // Catch: Exception -> L48
    L49:
    L36:
        r4 = r5;
    L34:
        th = th;
        r4 = r5;
    L38:
        if (r4 != null) goto L52;
    L40:
        throw th;
    L52:
        r4.close();     // Catch: Exception -> L46
        goto L40
    L37:
        th = th;
    L41:
        if (r4 == null) goto L43;
        r4.close();     // Catch: Exception -> L48
    L43:
        return "";
    }

    public static boolean c(Context r1) {
        String r0 = a(r1);
        return r1.getPackageName().equalsIgnoreCase(r0);
    }
}
