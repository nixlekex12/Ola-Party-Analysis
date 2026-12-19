package org.chromium.net.urlconnection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
class h implements Executor {
    private final BlockingQueue<Runnable> a;
    private boolean b;
    private boolean c;
    private InterruptedIOException d;
    private RuntimeException f;
    private long g;

    static {
    }

    h() {
        this.g = -1;
        this.a = new LinkedBlockingQueue();
    }

    private Runnable d(boolean r2, long r3) throws InterruptedIOException {
        if (r2 == true) goto L5;
        Runnable r4 = this.a.take();     // Catch: InterruptedException -> L11
    L4:
        Runnable r5 = r4;     // Catch: InterruptedException -> L11
        if (r5 == null) goto L10;
        return r5;
    L10:
        throw new SocketTimeoutException();
    L5:
        r4 = this.a.poll(r3, TimeUnit.NANOSECONDS);     // Catch: InterruptedException -> L11
    L11:
        e = move-exception;
        InterruptedIOException r6 = new InterruptedIOException();
        r6.initCause(e);
        throw r6;
    }

    public void a() throws IOException {
        b(0);
    }

    public void b(int r9) throws IOException {
        long r0 = System.nanoTime();
        long r2 = TimeUnit.NANOSECONDS.convert(r9, TimeUnit.MILLISECONDS);
        if (this.c == false) goto L10;
        InterruptedIOException r10 = this.d;
        if (r10 == null) goto L8;
        throw r10;
    L8:
        throw this.f;
    L10:
        if (this.b == true) goto L29;
        this.b = true;
    L13:
        if (this.b == false) goto L27;
        if (r9 == 0) goto L30;
        Runnable r6 = d(true, (r2 - System.nanoTime()) + r0);     // Catch: RuntimeException -> L21 InterruptedIOException -> L24
    L18:
        r6.run();     // Catch: RuntimeException -> L21 InterruptedIOException -> L24
        goto L13
    L30:
        r6 = d(false, 0);     // Catch: RuntimeException -> L21 InterruptedIOException -> L24
    L24:
        e = move-exception;
        this.b = false;
        this.c = true;
        this.d = e;
        throw e;
    L21:
        e = move-exception;
        this.b = false;
        this.c = true;
        this.f = e;
        throw e;
    L27:
        return;
    L29:
        throw new IllegalStateException("Cannot run loop when it is already running.");
    }

    public void c() {
        this.b = false;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r2) throws RejectedExecutionException {
        if (r2 == null) goto L9;
        this.a.put(r2);     // Catch: InterruptedException -> L5
        return;
    L5:
        e = move-exception;
        throw new RejectedExecutionException(e);
    L9:
        throw new IllegalArgumentException();
    }
}
