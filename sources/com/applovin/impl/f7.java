package com.applovin.impl;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class f7 extends Surface {
    private static int d;
    private static boolean f;
    public final boolean a;
    private final b b;
    private boolean c;

    static /* synthetic */ class a {
    }

    private static class b extends HandlerThread implements Handler.Callback {
        private l7 a;
        private Handler b;
        private Error c;
        private RuntimeException d;
        private f7 f;

        public b() {
            super(com.yy.base.taskexecutor.hook.f.f("ExoPlayer:DummySurface", "\u200bcom.applovin.impl.f7$b"));
        }

        private void b() {
            a1.a(this.a);
            this.a.d();
        }

        private void b(int r4) {
            a1.a(this.a);
            this.a.a(r4);
            SurfaceTexture r1 = this.a.c();
            if (r4 == 0) goto L5;
            boolean r5 = true;
        L6:
            this.f = new f7(this, r1, r5, null);
            return;
        L5:
            r5 = false;
            goto L6
        }

        public f7 a(int r4) {
            com.yy.base.taskexecutor.hook.f.h(this, "\u200bcom.applovin.impl.f7$b").start();
            this.b = new Handler(getLooper(), this);
            this.a = new l7(this.b);
            monitor-enter(this);
            boolean r2 = false;
            this.b.obtainMessage(1, r4, 0).sendToTarget();     // Catch: Throwable -> L25
        L6:
            if (this.f != null) goto L14;
            if (this.d != null) goto L14;
            if (this.c != null) goto L14;
            wait();     // Catch: InterruptedException -> L13 Throwable -> L25
        L13:
            r2 = true;
        L14:
            monitor-exit(this);     // Catch: Throwable -> L25
            if (r2 == false) goto L17;
            Thread.currentThread().interrupt();
        L17:
            RuntimeException r5 = this.d;
            if (r5 != null) goto L24;
            Error r6 = this.c;
            if (r6 == null) goto L22;
            throw r6;
        L22:
            return (f7) a1.a(this.f);
        L24:
            throw r5;
        L25:
            th = move-exception;
            throw th;
        }

        public void a() {
            a1.a(this.b);
            this.b.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message r4) {
            int r0 = r4.what;
            if (r0 != 1) goto L5;
            b(r4.arg1);     // Catch: Throwable -> L24 Error -> L26 RuntimeException -> L35
            monitor-enter(this);
            notify();     // Catch: Throwable -> L21
            monitor-exit(this);     // Catch: Throwable -> L21
        L59:
            return true;
        L21:
            th = move-exception;
            throw th;
        L26:
            e = move-exception;
            kc.a("DummySurface", "Failed to initialize dummy surface", e);     // Catch: Throwable -> L24
            this.c = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L32
        L32:
            th = move-exception;
            throw th;
        L35:
            e = move-exception;
            kc.a("DummySurface", "Failed to initialize dummy surface", e);     // Catch: Throwable -> L24
            this.d = e;     // Catch: Throwable -> L24
            monitor-enter(this);
            notify();     // Catch: Throwable -> L41
        L41:
            th = move-exception;
            throw th;
        L5:
            if (r0 == 2) goto L62;
            return true;
        L62:
            b();     // Catch: Throwable -> L9
        L11:
            quit();
            return true;
        L9:
            th = move-exception;
            kc.a("DummySurface", "Failed to release dummy surface", th);     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            quit();
            throw th;
        L24:
            th = move-exception;
            monitor-enter(this);
            notify();     // Catch: Throwable -> L48
            throw th;
        L48:
            th = move-exception;
            throw th;
        }
    }

    private f7(b r1, SurfaceTexture r2, boolean r3) {
        super(r2);
        this.b = r1;
        this.a = r3;
    }

    /* synthetic */ f7(b r1, SurfaceTexture r2, boolean r3, a r4) {
        this(r1, r2, r3);
    }

    private static int a(Context r0) {
        if (z9.a(r0) == true) goto L5;
        return 0;
    L5:
        if (z9.c() == false) goto L8;
        return 1;
    L8:
        return 2;
    }

    public static f7 a(Context r1, boolean r2) {
        int r0 = 0;
        if (r2 == true) goto L5;
    L8:
        boolean r3 = true;
    L9:
        a1.b(r3);
        b r4 = new b();
        if (r2 == false) goto L13;
        r0 = d;
    L13:
        return r4.a(r0);
    L5:
        if (b(r1) == true) goto L8;
        r3 = false;
        goto L9
    }

    public static synchronized boolean b(Context r3) {
        monitor-enter(f7.class);
        boolean r2 = true;
        if (f == true) goto L7;
        d = a(r3);     // Catch: Throwable -> L13
        f = true;     // Catch: Throwable -> L13
    L7:
        if (d != 0) goto L11;
        r2 = false;
    L11:
        monitor-exit(f7.class);
        return r2;
    L13:
        th = move-exception;
        throw th;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        b r0 = this.b;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.c == true) goto L7;
        this.b.a();     // Catch: Throwable -> L9
        this.c = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }
}
