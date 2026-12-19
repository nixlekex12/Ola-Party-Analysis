package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class BufferOutputStream extends b {
    private com.bykv.vk.openvk.preload.geckox.buffer.a mBuffer;

    public BufferOutputStream(com.bykv.vk.openvk.preload.geckox.buffer.a r1) {
        this.mBuffer = r1;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // java.io.OutputStream
    public void write(int r2) throws IOException {
        this.mBuffer.a(r2);
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.stream.b
    public void write(long r2, int r4) throws IOException {
        monitor-enter(this);
        this.mBuffer.b(r2);     // Catch: Throwable -> L6
        this.mBuffer.a(r4);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.stream.b
    public void write(long r2, byte[] r4) throws IOException {
        monitor-enter(this);
        this.mBuffer.b(r2);     // Catch: Throwable -> L6
        this.mBuffer.a(r4);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bykv.vk.openvk.preload.geckox.buffer.stream.b
    public void write(long r2, byte[] r4, int r5, int r6) throws IOException {
        monitor-enter(this);
        this.mBuffer.b(r2);     // Catch: Throwable -> L6
        this.mBuffer.a(r4, r5, r6);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.OutputStream
    public void write(byte[] r2) throws IOException {
        this.mBuffer.a(r2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r2, int r3, int r4) throws IOException {
        this.mBuffer.a(r2, r3, r4);
    }
}
