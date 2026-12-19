package com.yy.voice.yyvoicemanager;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.u;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes10.dex */
public class b {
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
            b.a().remove(this.a);
        }
    }

    static {
        c = new ConcurrentHashMap();
    }

    static /* synthetic */ ConcurrentHashMap a() {
        return c;
    }

    private static synchronized void b() {
        monitor-enter(b.class);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L7;
        com.yy.base.taskexecutor.hook.b r1 = new com.yy.base.taskexecutor.hook.b("YYVoiceHandlerThread", 0, "\u200bcom.yy.voice.yyvoicemanager.VoiceHandlerThread", "com.yy.voice.yyvoicemanager.VoiceHandlerThread#createBackgroundThread");     // Catch: Throwable -> L9
        a = r1;     // Catch: Throwable -> L9
        f.h(r1, "\u200bcom.yy.voice.yyvoicemanager.VoiceHandlerThread").start();     // Catch: Throwable -> L9
        b = new Handler(a.getLooper());     // Catch: Throwable -> L9
    L7:
        monitor-exit(b.class);
    }

    public static void c(Runnable r1) {
        if (e() == false) goto L5;
        r1.run();
        return;
    L5:
        f(r1);
    }

    public static Looper d() {
        b();
        return a.getLooper();
    }

    public static boolean e() {
        if (Thread.currentThread() != a) goto L5;
        return true;
    L5:
        return false;
    }

    public static void f(Runnable r2) {
        g(r2, null, 0L);
    }

    public static void g(Runnable r1, Runnable r2, Long r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        b();
        a r0 = new a(r1, r2);
        c.put(r1, r0);
        b.postDelayed(r0, r3.longValue());
    }
}
