package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class r {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f614a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f615a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile b f616a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f617a;
    private final boolean b;

    private class a extends Thread {
        final /* synthetic */ r a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final LinkedBlockingQueue<b> f618a;

        public a(r r2) {
            this.a = r2;
            super(com.yy.base.taskexecutor.hook.f.f("PackageProcessor", "\u200bcom.xiaomi.push.r$a"));
            this.f618a = new LinkedBlockingQueue();
        }

        private void a(int r3, b r4) {
            r.m586a(this.a).sendMessage(r.m586a(this.a).obtainMessage(r3, r4));     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }

        public void a(b r2) {
            this.f618a.add(r2);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (r.a(this.a) <= 0) goto L5;
            long r0 = r.a(this.a);
        L7:
            if (r.m588a(this.a) == true) goto L17;
            b r2 = this.f618a.poll(r0, TimeUnit.SECONDS);     // Catch: InterruptedException -> L15
            r.a(this.a, r2);     // Catch: InterruptedException -> L15
            if (r2 != null) goto L10;
            if (r.a(this.a) <= 0) goto L7;
            r.m587a(this.a);     // Catch: InterruptedException -> L15
            goto L7
        L10:
            a(0, r2);     // Catch: InterruptedException -> L15
            r2.b();     // Catch: InterruptedException -> L15
            a(1, r2);     // Catch: InterruptedException -> L15
        L15:
            e = move-exception;
            com.xiaomi.channel.commonutils.logger.b.a(e);
            goto L7
        L17:
            return;
        L5:
            r0 = Long.MAX_VALUE;
            goto L7
        }
    }

    public static abstract class b {
        public b() {
        }

        public void a() {
        }

        public abstract void b();

        public void c() {
        }
    }

    public r() {
        this(false);
    }

    public r(boolean r2) {
        this(r2, 0);
    }

    public r(boolean r3, int r4) {
        this.f614a = new s(this, Looper.getMainLooper());
        this.b = r3;
        this.a = r4;
    }

    static /* synthetic */ int a(r r0) {
        return r0.a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ Handler m586a(r r0) {
        return r0.f614a;
    }

    static /* synthetic */ b a(r r0, b r1) {
        r0.f616a = r1;
        return r1;
    }

    private synchronized void a() {
        monitor-enter(this);
        this.f615a = null;     // Catch: Throwable -> L7
        this.f617a = true;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ void m587a(r r0) {
        r0.a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static /* synthetic */ boolean m588a(r r0) {
        return r0.f617a;
    }

    public synchronized void a(b r3) {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.f615a != null) goto L6;
        a r0 = new a(this);     // Catch: Throwable -> L9
        this.f615a = r0;     // Catch: Throwable -> L9
        r0.setDaemon(this.b);     // Catch: Throwable -> L9
        this.f617a = false;     // Catch: Throwable -> L9
        com.yy.base.taskexecutor.hook.f.h(this.f615a, "\u200bcom.xiaomi.push.r").start();     // Catch: Throwable -> L9
    L6:
        this.f615a.a(r3);     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public void a(b r3, long r4) {
        this.f614a.postDelayed(new t(this, r3), r4);
    }
}
