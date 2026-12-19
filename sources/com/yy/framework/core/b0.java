package com.yy.framework.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b0 extends Handler {
    protected final int a;
    private final b b;
    private boolean c;

    private static final class a {
        private static final List<a> d = null;
        y a;
        WeakReference<t> b;
        a c;

        static {
            d = new ArrayList();
        }

        private a(y r1, t r2) {
            this.a = r1;
            this.b = new WeakReference(r2);
        }

        static a b(t r5, y r6) {
            List<a> r0 = d;
            monitor-enter(r0);
            int r1 = r0.size();     // Catch: Throwable -> L12
            if (r1 <= 0) goto L9;
            com.yy.base.a.b("NotifyPoster", "obtainPendingPost inner...", new Object[0]);     // Catch: Throwable -> L12
            a r2 = r0.remove(r1 - 1);     // Catch: Throwable -> L12
            r2.a = r6;     // Catch: Throwable -> L12
            r2.b = new WeakReference(r5);     // Catch: Throwable -> L12
            r2.c = null;     // Catch: Throwable -> L12
            monitor-exit(r0);     // Catch: Throwable -> L12
            return r2;
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L12
            com.yy.base.a.b("NotifyPoster", "obtainPendingPost new ....", new Object[0]);
            return new a(r6, r5);
        L12:
            th = move-exception;
            throw th;
        }

        static void c(a r4) {
            r4.b = null;
            r4.a = null;
            r4.c = null;
            List<a> r0 = d;
            monitor-enter(r0);
        L9:
            th = move-exception;
            throw th;
        L5:
            if (r0.size() >= 50) goto L7;
            com.yy.base.a.b("NotifyPoster", "add recycle pool", new Object[0]);     // Catch: Throwable -> L9
            r0.add(r4);     // Catch: Throwable -> L9
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L9
        }

        public void a() {
            t r0 = this.b.get();
            if (r0 == null) goto L9;
            com.yy.base.a.b("NotifyPoster", "execute notify=%s, notificationId=%s", new Object[]{r0.getClass().getName(), Integer.valueOf(this.a.a)});
            r0.notify(this.a);     // Catch: Exception -> L7
        L10:
            c(this);
            return;
        L7:
            e = move-exception;
            com.yy.base.a.c("NotifyPoster", "execute notify=%s, notificationId=%s, error=%s", new Object[]{r0.getClass().getName(), Integer.valueOf(this.a.a), e.getMessage()});
            goto L10
        L9:
            com.yy.base.a.q("NotifyPoster", "notify recycled ", new Object[0]);
            goto L10
        }
    }

    private static final class b {
        private a a;
        private a b;

        private b() {
        }

        /* synthetic */ b(c0 r1) {
            this();
        }

        synchronized void a(a r2) {
            monitor-enter(this);
            if (r2 != null) goto L7;
            com.yy.base.a.f("NotifyPoster", "null cannot be enqueued");     // Catch: Throwable -> L18
            monitor-exit(this);
            return;
        L7:
            a r0 = this.b;     // Catch: Throwable -> L18
            if (r0 == null) goto L11;
            r0.c = r2;     // Catch: Throwable -> L18
            this.b = r2;     // Catch: Throwable -> L18
        L13:
            monitor-exit(this);
            return;
        L11:
            if (this.a != null) goto L15;
            this.b = r2;     // Catch: Throwable -> L18
            this.a = r2;     // Catch: Throwable -> L18
            goto L13
        L15:
            com.yy.base.a.f("NotifyPoster", "Head present, but no tail");     // Catch: Throwable -> L18
            monitor-exit(this);
            return;
        L18:
            th = move-exception;
            throw th;
        }

        synchronized a b() {
            monitor-enter(this);
            a r0 = this.a;     // Catch: Throwable -> L10
            if (r0 == null) goto L8;
            a r1 = r0.c;     // Catch: Throwable -> L10
            this.a = r1;     // Catch: Throwable -> L10
            if (r1 != null) goto L8;
            this.b = null;     // Catch: Throwable -> L10
        L8:
            monitor-exit(this);
            return r0;
        L10:
            th = move-exception;
            throw th;
        }
    }

    public b0(Looper r1, int r2) {
        super(r1);
        this.a = r2;
        this.b = new b(null);
    }

    public void a(t r7, y r8) {
        com.yy.base.a.b("NotifyPoster", "enqueue notify=%s, notificationId=%s", new Object[]{r7.getClass().getName(), Integer.valueOf(r8.a)});
        a r9 = a.b(r7, r8);
        monitor-enter(this);
        this.b.a(r9);     // Catch: Throwable -> L11
        if (this.c == true) goto L9;
        this.c = true;     // Catch: Throwable -> L11
        com.yy.base.a.b("NotifyPoster", "send message...", new Object[0]);     // Catch: Throwable -> L11
        if (sendMessage(obtainMessage()) == true) goto L9;
        com.yy.base.a.f("NotifyPoster", "Could not send handler message");     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // android.os.Handler
    public void handleMessage(@NonNull Message r8) {
        boolean r9 = false;
        long r0 = SystemClock.uptimeMillis();     // Catch: Throwable -> L27 Exception -> L29
    L4:
        a r2 = this.b.b();     // Catch: Throwable -> L27 Exception -> L29
        if (r2 != null) goto L18;
        monitor-enter(this);     // Catch: Throwable -> L27 Exception -> L29
        com.yy.base.a.b("NotifyPoster", "Check again, this time in synchronized...", new Object[0]);     // Catch: Throwable -> L15
        r2 = this.b.b();     // Catch: Throwable -> L15
        if (r2 == null) goto L9;
        monitor-exit(this);     // Catch: Throwable -> L15
        goto L18
    L9:
        this.c = false;     // Catch: Throwable -> L15
        com.yy.base.a.b("NotifyPoster", "queue empty,  end", new Object[0]);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        this.c = false;
        return;
    L15:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27 Exception -> L29
    L18:
        r2.a();     // Catch: Throwable -> L27 Exception -> L29
        if ((SystemClock.uptimeMillis() - r0) < this.a) goto L4;
        com.yy.base.a.b("NotifyPoster", "to reach max millis. resend message..", new Object[0]);     // Catch: Throwable -> L27 Exception -> L29
        if (sendMessage(obtainMessage()) == true) goto L24;
        com.yy.base.a.f("NotifyPoster", "Could not send handler message");     // Catch: Throwable -> L27 Exception -> L29
    L25:
        this.c = r9;
        return;
    L24:
        r9 = true;
    L27:
        th = move-exception;
        this.c = false;
        throw th;
    L29:
        e = move-exception;
        com.yy.base.a.g("NotifyPoster", "handleMessage error", e, new Object[0]);     // Catch: Throwable -> L27
        this.c = false;
    }
}
