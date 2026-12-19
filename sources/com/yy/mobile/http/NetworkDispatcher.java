package com.yy.mobile.http;

import android.os.Process;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class NetworkDispatcher extends Thread {
    private final BlockingQueue<Request> a;
    private volatile boolean b;
    private v c;

    class RequestMonitor implements Runnable {
        private Request a;
        int b;
        final /* synthetic */ NetworkDispatcher c;

        RequestMonitor(NetworkDispatcher r1, Request r2) {
            this.c = r1;
            this.b = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkDispatcher.a(this.c);     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            n.f(this.c.getName() + " Network queue take", new Object[]{this.a.getUrl()});     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            if (this.a.isCanceled() == false) goto L7;
            this.a.k(this.c.getName() + " Network discard cancelled");     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            return;
        L7:
            x r1 = this.a.T().a(this.a);     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            this.b = r1.a;     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            n.f(this.c.getName() + " Network com.yy.mobile.http complete response=" + r1, new Object[0]);     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            if (r1.c == true) goto L10;
        L13:
            this.a.m(r1);     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            n.f(this.c.getName() + " Network parse complete", new Object[0]);     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            this.a.markDelivered();     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            this.a.V();     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            if (this.a.shouldCache() == true) goto L16;
            return;
        L16:
            if (this.a.getResponse().b == null) goto L29;
            this.a.N().a(this.a.getKey(), this.a.getResponse().b);     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            n.f(this.c.getName() + " Network cache written", new Object[0]);     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            return;
        L29:
            return;
        L10:
            if (this.a.hasHadResponseDelivered() == false) goto L13;
            this.a.finish(this.c.getName() + " Network not modified");     // Catch: Error -> L19 Exception -> L21 RequestError -> L24
            return;
        L24:
            e = move-exception;
            NetworkDispatcher.b(this.c, this.a, e);
            return;
        L19:
            e = move-exception;
            n.c(e, this.c.getName() + " Unhandled error " + e.toString(), new Object[0]);
            Request r0 = this.a;
            RequestError r2 = new AnonymousClass2(this, e);
        L23:
            r0.J(r2);
            return;
        L21:
            e = move-exception;
            n.c(e, this.c.getName() + " Unhandled exception " + e.toString(), new Object[0]);
            r0 = this.a;
            r2 = new AnonymousClass1(this, e);
            goto L23
        }
    }

    public NetworkDispatcher(BlockingQueue<Request> r2, String r3, v r4) {
        super(com.yy.base.taskexecutor.hook.f.f(r3 + "NetworkThread", "\u200bcom.yy.mobile.http.NetworkDispatcher"));
        this.b = false;
        this.a = r2;
        this.c = r4;
    }

    static /* synthetic */ void a(NetworkDispatcher r0) {
        r0.e();
    }

    static /* synthetic */ void b(NetworkDispatcher r0, Request r1, RequestError r2) {
        r0.c(r1, r2);
    }

    private void c(Request<?> r1, RequestError r2) {
        r1.J(r2);
    }

    private void e() {
        AtomicBoolean r0 = this.c.e();
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r0.get() == false) goto L13;
        n.f(getName() + " Network Wait for pause", new Object[0]);     // Catch: Throwable -> L15
        r0.wait();     // Catch: InterruptedException -> L9 Throwable -> L15
        n.f(getName() + " Network Resume pause", new Object[0]);     // Catch: Throwable -> L15
        goto L13
    L9:
        e = move-exception;
        n.c(e, getName() + " Network Wait for pause interrupted", new Object[0]);     // Catch: Throwable -> L15
        return;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    public void d() {
        this.b = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
    L17:
        goto L9
    L5:
        com.yy.base.taskexecutor.u.s(new RequestMonitor(this, this.a.take()), 0, com.yy.base.taskexecutor.u.a);
    L6:
        e = move-exception;
        n.c(e, getName() + " Unhandled exception " + e.toString(), new Object[0]);
    L9:
        if (n.e() == false) goto L12;
        n.a(getName() + " NetworkDispatcher interrupted.", new Object[0]);
    L12:
        if (this.b == false) goto L17;
        if (n.e() == false) goto L25;
        n.a(getName() + " NetworkDispatcher quit.", new Object[0]);
        return;
    }
}
