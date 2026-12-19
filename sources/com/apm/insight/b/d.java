package com.apm.insight.b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static String a = null;
    private static long b = -1;
    private static boolean c;
    private static FileObserver d;
    private static ActivityManager.ProcessErrorStateInfo e;

    static {
    }

    static String a(Context r7, int r8) {
        if (r.a(256) == false) goto L7;
        c = false;
        return "TEST_ANR_INFO";
    L7:
        if ((SystemClock.uptimeMillis() - b) >= 5000) goto L26;
        return null;
    L26:
        ActivityManager.ProcessErrorStateInfo r9 = com.apm.insight.l.a.a(r7, r8);     // Catch: Throwable -> L20
        if (r9 == null) goto L21;
        if (Process.myPid() != r9.pid) goto L21;
        ActivityManager.ProcessErrorStateInfo r10 = e;     // Catch: Throwable -> L20
        if (r10 != null) goto L16;
    L18:
        e = r9;     // Catch: Throwable -> L20
        a = null;     // Catch: Throwable -> L20
        b = SystemClock.uptimeMillis();     // Catch: Throwable -> L20
        c = false;     // Catch: Throwable -> L20
        return a.a(r9);
    L16:
        if (a.a(r10, r9) == false) goto L18;
        return null;
    L21:
        String r11 = a;
        if (r11 == null) goto L25;
        c = true;
        a = null;
        b = SystemClock.uptimeMillis();
        return r11;
    L25:
        return null;
    }

    static /* synthetic */ String a(String r0) {
        a = r0;
        return r0;
    }

    public static JSONObject a(boolean r3) {
        StackTraceElement[] r4 = Looper.getMainLooper().getThread().getStackTrace();     // Catch: Throwable -> L4
        JSONObject r0 = new JSONObject();     // Catch: Throwable -> L4
        r0.put("thread_number", 1);     // Catch: Throwable -> L4
        r0.put("mainStackFromTrace", v.a(r4));     // Catch: Throwable -> L4
        return r0;
    L4:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        return null;
    }

    public static void a(final String r2, final com.apm.insight.f r3) {
        FileObserver r0 = d;
        if (r0 == null) goto L5;
        r0.stopWatching();
    L5:
        final int r1 = 136;
        FileObserver r4 = new AnonymousClass1(r2, r1, r3, r2);
        d = r4;
        r4.startWatching();
    }

    public static boolean a() {
        return c;
    }

    public static void b() {
        e = null;
    }
}
