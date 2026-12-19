package com.yy.sdk.crashreport.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    private Timer a;
    private Context b;
    private c c;
    private int d;
    private TimerTask e;
    private long f;

    class a extends TimerTask {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.a(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.sdk.crashreport.anr.b$b, reason: collision with other inner class name */
    class C2691b extends TimerTask {
        final /* synthetic */ b a;

        C2691b(b r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            b.a(this.a);
        }
    }

    interface c extends d {
        void b();
    }

    public interface d {
        void a(ActivityManager.ProcessErrorStateInfo r1);
    }

    b(Context r3, c r4, long r5, boolean r7) {
        this.f = 1000;
        this.b = r3;
        this.c = r4;
        d(r5, r7);
        this.d = Process.myPid();
    }

    static /* synthetic */ void a(b r0) {
        r0.b();
    }

    private void b() {
        c r1 = this.c;
        boolean r2 = false;
        ActivityManager r3 = (ActivityManager) this.b.getSystemService("activity");     // Catch: Throwable -> L18
        if (r3 == null) goto L20;
        List<ActivityManager.ProcessErrorStateInfo> r4 = r3.getProcessesInErrorState();     // Catch: Throwable -> L18
        if (r4 == null) goto L20;
        Iterator<ActivityManager.ProcessErrorStateInfo> r5 = r4.iterator();     // Catch: Throwable -> L18
    L9:
        if (r5.hasNext() == false) goto L20;
        ActivityManager.ProcessErrorStateInfo r6 = r5.next();     // Catch: Throwable -> L18
        if (r6.pid != this.d) goto L9;
        if (r6.condition != 2) goto L9;
        e();     // Catch: Throwable -> L18
        com.yy.sdk.crashreport.f.b("CrashReport.ANRDetector", "process error: " + r6.condition + ", pid: " + r6.pid + ", name: " + r6.processName + "msg: " + r6.shortMsg);     // Catch: Throwable -> L18
        r2 = true;
        if (r1 == null) goto L9;
        r1.a(r6);     // Catch: Throwable -> L18
    L20:
        if (r2 == true) goto L35;
        if (r1 == null) goto L36;
        r1.b();
        return;
    L36:
        return;
    L35:
        return;
    L18:
        th = move-exception;
        com.yy.sdk.crashreport.f.c("CrashReport.ANRDetector", "detectANR Throwable ", th);
        goto L20
    }

    private void d(long r8, boolean r10) {
        Timer r0 = this.a;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.a = new com.yy.base.taskexecutor.hook.h("\u200bcom.yy.sdk.crashreport.anr.ANRDetector", "com.yy.sdk.crashreport.anr.ANRDetector#start");
        g.a().e(r8, r10);
        C2691b r2 = new C2691b(this);
        this.e = r2;
        this.a.schedule(r2, 0, this.f);
    }

    private void e() {
        Timer r0 = this.a;
        if (r0 == null) goto L5;
        r0.cancel();
        this.a = null;
    L5:
        g.a().f();
    }

    public void c(int r7) {
        if (r7 >= 1000) goto L5;
        long r0 = 1000;
    L6:
        this.f = r0;
        if (this.a != null) goto L9;
        this.a = new com.yy.base.taskexecutor.hook.h("\u200bcom.yy.sdk.crashreport.anr.ANRDetector", "com.yy.sdk.crashreport.anr.ANRDetector#setAnrDetectInterval");
    L9:
        this.e.cancel();
        a r1 = new a(this);
        this.e = r1;
        this.a.schedule(r1, 0, this.f);
        return;
    L5:
        r0 = Math.min(r7, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        goto L6
    }
}
