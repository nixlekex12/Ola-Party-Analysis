package com.yy.hago.cronet;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes5.dex */
public class c implements Runnable {
    private final b a;
    private final e b;

    public c(b r1, e r2) {
        this.a = r1;
        this.b = r2;
    }

    public void a(ExecutorService r3) {
        r3.execute(this);     // Catch: Throwable -> L4 RejectedExecutionException -> L6
    L11:
        return;
    L4:
        th = move-exception;
        b().f().f(this);
        throw th;
    L6:
        InterruptedIOException r4 = new InterruptedIOException("executor rejected");     // Catch: Throwable -> L4
        this.a.b(this.b, r4);     // Catch: Throwable -> L4
        b().f().f(this);
        goto L11
    }

    public e b() {
        return this.b;
    }

    @Override // java.lang.Runnable
    public void run() {
        r r0 = this.b.e();     // Catch: Throwable -> L4 IOException -> L6
        this.a.a(this.b, r0);     // Catch: Throwable -> L4 IOException -> L6
    L8:
        b().f().f(this);
        return;
    L6:
        e = move-exception;
        this.a.b(this.b, e);     // Catch: Throwable -> L4
    L4:
        th = move-exception;
        b().f().f(this);
        throw th;
    }
}
