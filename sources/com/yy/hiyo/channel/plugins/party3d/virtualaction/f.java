package com.yy.hiyo.channel.plugins.party3d.virtualaction;

import android.os.Handler;
import android.os.HandlerThread;
import com.yy.base.taskexecutor.u;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    private static HandlerThread a;
    private static Handler b;
    private static ConcurrentHashMap<Runnable, Runnable> c;

    class a implements Runnable {
        final /* synthetic */ Runnable a;
        final /* synthetic */ Runnable b;

        a(Runnable r1, Runnable r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
            Runnable r0 = this.b;
            if (r0 == null) goto L5;
            u.W(r0);
        L5:
            f.a().remove(this.a);
        }
    }

    static {
        c = new ConcurrentHashMap();
    }

    static /* synthetic */ ConcurrentHashMap a() {
        return c;
    }

    private static synchronized void b() {
        monitor-enter(f.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("VirtualHandlerThread", 0, "\u200bcom.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualHandlerThread", "com.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualHandlerThread#createBackgroundThread");     // Catch: Throwable -> L9
        a = r1;     // Catch: Throwable -> L9
        com.yy.base.taskexecutor.hook.f.h(r1, "\u200bcom.yy.hiyo.channel.plugins.party3d.virtualaction.VirtualHandlerThread").start();     // Catch: Throwable -> L9
        b = new Handler(a.getLooper());     // Catch: Throwable -> L9
    L7:
        monitor-exit(f.class);
    }

    public static void c(Runnable r1) {
        if (d() == false) goto L5;
        r1.run();
        return;
    L5:
        e(r1);
    }

    public static boolean d() {
        if (Thread.currentThread() != a) goto L5;
        return true;
    L5:
        return false;
    }

    public static void e(Runnable r2) {
        f(r2, null, 0L);
    }

    public static void f(Runnable r1, Runnable r2, Long r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        b();
        a r0 = new a(r1, r2);
        c.put(r1, r0);
        b.postDelayed(r0, r3.longValue());
    }
}
