package com.yy.mobile.http;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class q extends ByteArrayOutputStream {
    private final b a;

    public q(b r2, int r3) {
        this.a = r2;
        ((ByteArrayOutputStream) this).buf = r2.a(Math.max(r3, 256));
    }

    private void a(int r4) {
        int r0 = ((ByteArrayOutputStream) this).count;
        if ((r0 + r4) > ((ByteArrayOutputStream) this).buf.length) goto L5;
        return;
    L5:
        byte[] r5 = this.a.a((r0 + r4) * 2);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, r5, 0, ((ByteArrayOutputStream) this).count);
        this.a.b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = r5;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.b(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public void finalize() {
        this.a.b(((ByteArrayOutputStream) this).buf);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.base.logger.m.c("PoolingByteArrayOutputStream", "finalize error.", th, new Object[0]);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(int r2) {
        monitor-enter(this);
        a(1);     // Catch: Throwable -> L7
        super.write(r2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public synchronized void write(byte[] r1, int r2, int r3) {
        monitor-enter(this);
        a(r3);     // Catch: Throwable -> L6
        super.write(r1, r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
