package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes.dex */
public class u {
    static final b<d, Runnable> a = null;
    static final b<Message, Runnable> b = null;
    private final HandlerThread c;
    private final Queue<d> d;
    private final Queue<Message> e;
    private volatile Handler f;
    private final Object g;

    class a implements Runnable {
        final /* synthetic */ u a;

        a(u r1) {
            this.a = r1;
        }

        void a() {
        L3:
            if (u.c(this.a).isEmpty() == true) goto L9;
            d r0 = (d) u.c(this.a).poll();
            if (u.b(this.a) == null) goto L3;
            u.b(this.a).sendMessageAtTime(r0.a, r0.b);     // Catch: Throwable -> L8
            goto L3
        }

        void b() {
        L3:
            if (u.d(this.a).isEmpty() == true) goto L9;
            if (u.b(this.a) == null) goto L3;
            u.b(this.a).sendMessageAtFrontOfQueue((Message) u.d(this.a).poll());     // Catch: Throwable -> L8
            goto L3
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
            a();
        }
    }

    public interface b<A, B> {
    }

    class c extends HandlerThread {
        volatile int a;
        volatile boolean b;
        final /* synthetic */ u c;

        c(u r1, String r2) {
            this.c = r1;
            super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200bcom.apm.insight.runtime.u$c"));
        }

        /* JADX INFO: Infinite loop detected, blocks: 19, insns: 0 */
        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            Object r0 = u.a(this.c);
            monitor-enter(r0);
            u.a(this.c, new Handler());     // Catch: Throwable -> L18
            monitor-exit(r0);     // Catch: Throwable -> L18
            u.b(this.c).post(new a(this.c));
        L26:
            Looper.loop();     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            com.apm.insight.b.g.a(com.apm.insight.i.g()).a().c();     // Catch: Throwable -> L21
            if (this.a >= 5) goto L14;
            com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L21
        L16:
            this.a++;     // Catch: Throwable -> L21
            goto L26
        L14:
            if (this.b == true) goto L16;
            this.b = true;     // Catch: Throwable -> L21
            com.apm.insight.c.a().a("NPTH_ERR_MAX", new RuntimeException());     // Catch: Throwable -> L21
        L18:
            th = move-exception;
            throw th;
        }
    }

    static class d {
        Message a;
        long b;

        d(Message r1, long r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        a = new AnonymousClass1();
        b = new AnonymousClass2();
    }

    public u(String r2) {
        this.d = new ConcurrentLinkedQueue();
        this.e = new ConcurrentLinkedQueue();
        this.g = new Object();
        this.c = new c(this, r2);
    }

    static /* synthetic */ Handler a(u r0, Handler r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ Object a(u r0) {
        return r0.g;
    }

    static /* synthetic */ Handler b(u r0) {
        return r0.f;
    }

    private Message b(Runnable r2) {
        return Message.obtain(this.f, r2);
    }

    static /* synthetic */ Queue c(u r0) {
        return r0.d;
    }

    static /* synthetic */ Queue d(u r0) {
        return r0.e;
    }

    @Nullable
    public Handler a() {
        return this.f;
    }

    public final boolean a(Message r4, long r5) {
        if (r5 >= 0) goto L6;
        r5 = 0;
    L6:
        return b(r4, SystemClock.uptimeMillis() + r5);
    }

    public final boolean a(Runnable r3) {
        return a(b(r3), 0);
    }

    public final boolean a(Runnable r1, long r2) {
        return a(b(r1), r2);
    }

    public void b() {
        com.yy.base.taskexecutor.hook.f.h(this.c, "\u200bcom.apm.insight.runtime.u").start();
    }

    public final boolean b(Message r5, long r6) {
        if (this.f != null) goto L19;
        Object r0 = this.g;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (this.f != null) goto L11;
        this.d.add(new d(r5, r6));     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
    L19:
        return this.f.sendMessageAtTime(r5, r6);
    L18:
        return true;
    }

    public HandlerThread c() {
        return this.c;
    }
}
