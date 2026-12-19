package com.yy.base.utils.memory;

import android.app.ActivityManager;
import android.os.Build;
import android.os.Debug;
import android.os.Process;
import android.text.format.Formatter;
import com.yy.base.f;
import java.util.Iterator;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static ActivityManager a;

    class a implements Runnable {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runtime r0 = Runtime.getRuntime();
            com.yy.base.a.l("Memory", "MemTotal = " + b.e() + " MemAvailable = " + b.c() + "  info = " + this.a, new Object[0]);
            StringBuilder r1 = new StringBuilder();
            r1.append("maxMemory:");
            long r7 = (long) 1048576;
            r1.append(r0.maxMemory() / r7);
            r1.append("M");
            com.yy.base.a.l("Memory", r1.toString(), new Object[0]);
            com.yy.base.a.l("Memory", "totalMemory:" + (r0.totalMemory() / r7) + "M", new Object[0]);
            com.yy.base.a.l("Memory", "freeMemory:" + (r0.freeMemory() / r7) + "M", new Object[0]);
            Debug.MemoryInfo r2 = b.d();
            if (r2 != null) goto L5;
            return;
        L5:
            if (Build.VERSION.SDK_INT < 23) goto L10;
            Map r3 = com.yy.base.utils.memory.a.a(r2);
            Iterator r4 = r3.keySet().iterator();
        L8:
            if (r4.hasNext() == false) goto L14;
            String r5 = (String) r4.next();
            com.yy.base.a.l("Memory", r5 + ":" + ((String) r3.get(r5)), new Object[0]);
            goto L8
        L14:
            return;
        L10:
            com.yy.base.a.l("Memory", "totalPss:" + (r2.getTotalPss() / Segment.SHARE_MINIMUM) + "K", new Object[0]);
            com.yy.base.a.l("Memory", "dalvikPss:" + (r2.dalvikPss / Segment.SHARE_MINIMUM) + "K", new Object[0]);
            com.yy.base.a.l("Memory", "nativePss:" + (r2.nativePss / Segment.SHARE_MINIMUM) + "K", new Object[0]);
        }
    }

    public static long a() {
        ActivityManager r0 = (ActivityManager) com.yy.base.b.a().getSystemService("activity");
        ActivityManager.MemoryInfo r1 = new ActivityManager.MemoryInfo();
        if (r0 == null) goto L6;
        r0.getMemoryInfo(r1);
    L6:
        return r1.availMem;
    }

    private static ActivityManager b() {
        ActivityManager r0 = a;
        if (r0 == null) goto L5;
        return r0;
    L5:
        ActivityManager r1 = (ActivityManager) com.yy.base.b.a().getSystemService("activity");
        a = r1;
        return r1;
    }

    public static String c() {
        ActivityManager r0 = b();
        ActivityManager.MemoryInfo r1 = new ActivityManager.MemoryInfo();
        if (r0 == null) goto L6;
        r0.getMemoryInfo(r1);
    L6:
        return Formatter.formatFileSize(com.yy.base.b.a(), r1.availMem);
    }

    public static Debug.MemoryInfo d() {
        ActivityManager r1 = b();     // Catch: Exception -> L11
        new ActivityManager.MemoryInfo();     // Catch: Exception -> L11
        if (r1 == null) goto L17;
        Debug.MemoryInfo[] r2 = r1.getProcessMemoryInfo(new int[]{Process.myPid()});     // Catch: Exception -> L11
        if (r2 != null) goto L8;
        return null;
    L8:
        if (r2.length <= 0) goto L19;
        return r2[0];
    L19:
        return null;
    L17:
        return null;
    L11:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.a.l("Memory", "getProcessMemory failed!", new Object[0]);
        return null;
    }

    public static String e() {
        ActivityManager r0 = b();
        ActivityManager.MemoryInfo r1 = new ActivityManager.MemoryInfo();
        if (r0 == null) goto L6;
        r0.getMemoryInfo(r1);
    L6:
        return Formatter.formatFileSize(com.yy.base.b.a(), r1.totalMem);
    }

    public static void f(String r1) {
        f.e(new a(r1));
    }
}
