package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a extends InputStream {
    private com.bykv.vk.openvk.preload.geckox.buffer.a a;
    private long b;

    public a(com.bykv.vk.openvk.preload.geckox.buffer.a r1) {
        this.a = r1;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long r0 = this.a.b() - this.a.c();
        if (r0 <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        return (int) r0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int r3) {
        monitor-enter(this);
        this.b = r3;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return this.a.d();
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2) throws IOException {
        return this.a.b(r2);
    }

    @Override // java.io.InputStream
    public final int read(byte[] r2, int r3, int r4) throws IOException {
        return this.a.b(r2, r3, r4);
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        monitor-enter(this);
        this.a.b(this.b);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public final long skip(long r2) throws IOException {
        return this.a.a(r2);
    }
}
