package com.applovin.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class jc {
    public static final c d = null;
    public static final c e = null;
    public static final c f = null;
    public static final c g = null;
    private final ExecutorService a;
    private d b;
    private IOException c;

    static /* synthetic */ class a {
    }

    public interface b {
        c a(e r1, long r2, long r4, IOException r6, int r7);

        void a(e r1, long r2, long r4);

        void a(e r1, long r2, long r4, boolean r6);
    }

    public static final class c {
        private final int a;
        private final long b;

        private c(int r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ c(int r1, long r2, a r4) {
            this(r1, r2);
        }

        static /* synthetic */ int a(c r0) {
            return r0.a;
        }

        static /* synthetic */ long b(c r2) {
            return r2.b;
        }

        public boolean a() {
            int r0 = this.a;
            if (r0 == 0) goto L8;
            if (r0 == 1) goto L9;
            return false;
        L9:
            return true;
        L8:
            return true;
        }
    }

    private final class d extends Handler implements Runnable {
        public final int a;
        private final e b;
        private final long c;
        private b d;
        private IOException f;
        private int g;
        private Thread h;
        private boolean i;
        private volatile boolean j;
        final /* synthetic */ jc k;

        public d(jc r1, Looper r2, e r3, b r4, int r5, long r6) {
            this.k = r1;
            super(r2);
            this.b = r3;
            this.d = r4;
            this.a = r5;
            this.c = r6;
        }

        private void a() {
            this.f = null;
            jc.b(this.k).execute((Runnable) a1.a(jc.a(this.k)));
        }

        private void b() {
            jc.a(this.k, null);
        }

        private long c() {
            return Math.min((this.g - 1) * 1000, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
        }

        public void a(int r3) {
            IOException r0 = this.f;
            if (r0 != null) goto L5;
            return;
        L5:
            if (this.g <= r3) goto L9;
            throw r0;
        }

        public void a(long r5) {
            if (jc.a(this.k) != null) goto L5;
            boolean r0 = true;
        L6:
            a1.b(r0);
            jc.a(this.k, this);
            if (r5 <= 0) goto L9;
            sendEmptyMessageDelayed(0, r5);
            return;
        L9:
            a();
            return;
        L5:
            r0 = false;
            goto L6
        }

        public void a(boolean r9) {
            this.j = r9;
            this.f = null;
            if (hasMessages(0) == false) goto L7;
            this.i = true;
            removeMessages(0);
            if (r9 == true) goto L12;
            sendEmptyMessage(1);
        L12:
            if (r9 == false) goto L20;
            b();
            long r3 = SystemClock.elapsedRealtime();
            ((b) a1.a(this.d)).a(this.b, r3, r3 - this.c, true);
            this.d = null;
            return;
        L20:
            return;
        L7:
            monitor-enter(this);
            this.i = true;     // Catch: Throwable -> L15
            this.b.b();     // Catch: Throwable -> L15
            Thread r1 = this.h;     // Catch: Throwable -> L15
            if (r1 == null) goto L11;
            r1.interrupt();     // Catch: Throwable -> L15
        L11:
            monitor-exit(this);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        }

        @Override // android.os.Handler
        public void handleMessage(Message r13) {
            if (this.j == false) goto L5;
            return;
        L5:
            int r0 = r13.what;
            if (r0 != 0) goto L10;
            a();
            return;
        L10:
            if (r0 == 3) goto L39;
            b();
            long r4 = SystemClock.elapsedRealtime();
            long r6 = r4 - this.c;
            b r2 = (b) a1.a(this.d);
            if (this.i == false) goto L15;
            r2.a(this.b, r4, r6, false);
            return;
        L15:
            int r1 = r13.what;
            if (r1 != 1) goto L18;
            r2.a(this.b, r4, r6);     // Catch: RuntimeException -> L35
            return;
        L35:
            e = move-exception;
            kc.a("LoadTask", "Unexpected exception handling load completed", e);
            jc.a(this.k, new h(e));
            return;
        L18:
            if (r1 != 2) goto L45;
            IOException r8 = (IOException) r13.obj;
            this.f = r8;
            int r9 = this.g + 1;
            this.g = r9;
            c r14 = r2.a(this.b, r4, r6, r8, r9);
            if (c.a(r14) != 3) goto L24;
            jc.a(this.k, this.f);
            return;
        L24:
            if (c.a(r14) != 2) goto L26;
            return;
        L26:
            if (c.a(r14) != 1) goto L29;
            this.g = 1;
        L29:
            if (c.b(r14) == (-9223372036854775807L)) goto L31;
            long r3 = c.b(r14);
        L32:
            a(r3);
            return;
        L31:
            r3 = c();
            goto L32
        L45:
            return;
        L39:
            throw ((Error) r13.obj);
        }

        @Override // java.lang.Runnable
        public void run() {
            monitor-enter(this);     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
            boolean r1 = !this.i;     // Catch: Throwable -> L24
            this.h = Thread.currentThread();     // Catch: Throwable -> L24
            monitor-exit(this);     // Catch: Throwable -> L24
            if (r1 == false) goto L13;
            lo.a("load:" + this.b.getClass().getSimpleName());     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
            this.b.a();     // Catch: Throwable -> L10
            lo.a();     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
            goto L13
        L10:
            th = move-exception;
            lo.a();     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
            throw th;     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
        L13:
            monitor-enter(this);     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
            this.h = null;     // Catch: Throwable -> L21
            Thread.interrupted();     // Catch: Throwable -> L21
            monitor-exit(this);     // Catch: Throwable -> L21
        L18:
            if (this.j == true) goto L54;
            sendEmptyMessage(1);     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
            return;
        L54:
            return;
        L21:
            th = move-exception;
            throw th;     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
        L24:
            th = move-exception;
            throw th;     // Catch: Error -> L27 OutOfMemoryError -> L32 Exception -> L36 IOException -> L41
        L41:
            e = move-exception;
            if (this.j == true) goto L57;
            Message r0 = obtainMessage(2, e);
        L45:
            r0.sendToTarget();
            return;
        L57:
            return;
        L36:
            e = move-exception;
            if (this.j == true) goto L56;
            kc.a("LoadTask", "Unexpected exception loading stream", e);
            Object r2 = new h(e);
        L40:
            r0 = obtainMessage(2, r2);
            goto L45
        L56:
            return;
        L32:
            e = move-exception;
            if (this.j == true) goto L55;
            kc.a("LoadTask", "OutOfMemory error loading stream", e);
            r2 = new h(e);
            goto L40
        L55:
            return;
        L27:
            e = move-exception;
            if (this.j == true) goto L31;
            kc.a("LoadTask", "Unexpected error loading stream", e);
            obtainMessage(3, e).sendToTarget();
        L31:
            throw e;
        }
    }

    public interface e {
        void a();

        void b();
    }

    public interface f {
        void d();
    }

    private static final class g implements Runnable {
        private final f a;

        public g(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d();
        }
    }

    public static final class h extends IOException {
        public h(Throwable r3) {
            super("Unexpected " + r3.getClass().getSimpleName() + ": " + r3.getMessage(), r3);
        }
    }

    static {
        long r1 = -9223372036854775807L;
        d = a(false, -9223372036854775807L);
        e = a(true, -9223372036854775807L);
        a r4 = null;
        f = new c(2, r1, r4);
        g = new c(3, r1, r4);
    }

    public jc(String r3) {
        this.a = yp.e("ExoPlayer:Loader:" + r3);
    }

    public static c a(boolean r2, long r3) {
        int r4 = r2 ? 1 : 0;
        return new c(r4, r3, null);
    }

    static /* synthetic */ d a(jc r0) {
        return r0.b;
    }

    static /* synthetic */ d a(jc r0, d r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ IOException a(jc r0, IOException r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ ExecutorService b(jc r0) {
        return r0.a;
    }

    public long a(e r12, b r13, int r14) {
        Looper r3 = (Looper) a1.b(Looper.myLooper());
        this.c = null;
        long r9 = SystemClock.elapsedRealtime();
        new d(this, r3, r12, r13, r14, r9).a(0);
        return r9;
    }

    public void a() {
        ((d) a1.b(this.b)).a(false);
    }

    public void a(int r3) {
        IOException r0 = this.c;
        if (r0 != null) goto L11;
        d r1 = this.b;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r3 != Integer.MIN_VALUE) goto L9;
        r3 = r1.a;
    L9:
        r1.a(r3);
        return;
    L11:
        throw r0;
    }

    public void a(f r3) {
        d r0 = this.b;
        if (r0 == null) goto L5;
        r0.a(true);
    L5:
        if (r3 == null) goto L7;
        this.a.execute(new g(r3));
    L7:
        this.a.shutdown();
    }

    public void b() {
        this.c = null;
    }

    public boolean c() {
        if (this.c == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean d() {
        if (this.b == null) goto L5;
        return true;
    L5:
        return false;
    }
}
