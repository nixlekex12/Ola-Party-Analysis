package tv.athena.live.component.business.activitybar.webview.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes12.dex */
public final class c {
    private static c d;
    private Looper a;
    private Handler b;
    private HandlerThread c;

    private c() {
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("ScheduledTask", "\u200btv.athena.live.component.business.activitybar.webview.util.ScheduledTask", "tv.athena.live.component.business.activitybar.webview.util.ScheduledTask#<init>");
        this.c = r0;
        f.h(r0, "\u200btv.athena.live.component.business.activitybar.webview.util.ScheduledTask").start();
        this.a = this.c.getLooper();
        this.b = new Handler(this.a);
    }

    public static c a() {
        if (d != null) goto L15;
        monitor-enter(c.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (d != null) goto L9;
        d = new c();     // Catch: Throwable -> L11
    L9:
        monitor-exit(c.class);     // Catch: Throwable -> L11
    L15:
        return d;
    }

    public boolean b(Runnable r2, long r3) {
        this.b.removeCallbacks(r2);
        return this.b.postDelayed(r2, r3);
    }
}
