package com.bumptech.glide.util;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class d extends InputStream {

    @GuardedBy
    private static final Queue<d> c = null;
    private InputStream a;
    private IOException b;

    static {
        c = m.g(0);
    }

    d() {
    }

    @NonNull
    public static d b(@NonNull InputStream r2) {
        Queue<d> r0 = c;
        monitor-enter(r0);
        d r1 = r0.poll();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        if (r1 != null) goto L8;
        r1 = new d();
    L8:
        r1.c(r2);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    @Nullable
    public IOException a() {
        return this.b;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this.a.available();
    }

    void c(@NonNull InputStream r1) {
        this.a = r1;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public void mark(int r2) {
        this.a.mark(r2);
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return this.a.read();
    L4:
        e = move-exception;
        this.b = e;
        throw e;
    }

    @Override // java.io.InputStream
    public int read(byte[] r2) throws IOException {
        return this.a.read(r2);
    L4:
        e = move-exception;
        this.b = e;
        throw e;
    }

    @Override // java.io.InputStream
    public int read(byte[] r2, int r3, int r4) throws IOException {
        return this.a.read(r2, r3, r4);
    L4:
        e = move-exception;
        this.b = e;
        throw e;
    }

    public void release() {
        this.b = null;
        this.a = null;
        Queue<d> r0 = c;
        monitor-enter(r0);
        r0.offer(this);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        monitor-enter(this);
        this.a.reset();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public long skip(long r2) throws IOException {
        return this.a.skip(r2);
    L4:
        e = move-exception;
        this.b = e;
        throw e;
    }
}
