package com.yy.hiyo.auto;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Debug;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.q1;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static long a;
    private static boolean b;

    /* JADX INFO: renamed from: com.yy.hiyo.auto.a$a, reason: collision with other inner class name */
    class C1070a implements MessageQueue.IdleHandler {
        final /* synthetic */ Context a;

        C1070a(Context r1) {
            this.a = r1;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            long r0 = SystemClock.uptimeMillis() - a.a;
            a.a = 0;
            a.a(this.a, r0);
            return false;
        }
    }

    class b implements Runnable {
        final /* synthetic */ Context a;
        final /* synthetic */ long b;

        b(Context r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityManager r0 = q1.b(this.a);
            int r1 = Process.myPid();
            Debug.MemoryInfo[] r2 = r0.getProcessMemoryInfo(new int[]{r1});
            if (r2 != null) goto L5;
        L9:
            m.l("StartupMonitor", "memoryInfoList error", new Object[0]);
            int r3 = 0;
        L10:
            m.l("StartupMonitor", "startTime: %s  memory: %sM", new Object[]{Long.valueOf(this.b), Integer.valueOf(r3)});
            Intent r4 = new Intent("com.yy.hiyo.startup.broadcast");
            r4.putExtra("startupTime", this.b);
            r4.putExtra("startupMemory", r3);
            r4.putExtra("isDebug", g.f);
            this.a.sendBroadcast(r4);
            System.exit(0);
            Process.killProcess(r1);
            return;
        L5:
            if (r2.length <= 0) goto L9;
            Debug.MemoryInfo r5 = r2[0];
            if (r5 == null) goto L9;
            r3 = r5.getTotalPss() / Segment.SHARE_MINIMUM;
            goto L10
        }
    }

    static {
    }

    static /* synthetic */ void a(Context r0, long r1) {
        d(r0, r1);
    }

    public static void b(Context r5) {
        if (e() == true) goto L5;
        return;
    L5:
        if (a <= 0) goto L9;
        Looper.myQueue().addIdleHandler(new C1070a(r5));
        return;
    }

    public static void c(Intent r4) {
        if (g.f == true) goto L6;
        return;
    L6:
        if (r4 != null) goto L15;
    L10:
        b = false;     // Catch: Throwable -> L12
    L14:
        return;
    L12:
        b = false;
        return;
    L15:
        if (r4.getIntExtra("cmdMonitor", 0) != 1) goto L10;
        m.l("StartupMonitor", "start app is cmd monitor", new Object[0]);     // Catch: Throwable -> L12
        b = true;     // Catch: Throwable -> L12
        goto L14
    }

    private static void d(Context r1, long r2) {
        u.X(new b(r1, r2), 12000);
    }

    public static boolean e() {
        return b;
    }
}
