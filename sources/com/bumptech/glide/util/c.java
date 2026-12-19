package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends FilterInputStream {
    private final long a;
    private int b;

    private c(@NonNull InputStream r1, long r2) {
        super(r1);
        this.a = r2;
    }

    private int a(int r6) throws IOException {
        if (r6 < 0) goto L5;
        this.b += r6;
    L6:
        return r6;
    L5:
        if ((this.a - ((long) this.b)) <= 0) goto L6;
        throw new IOException("Failed to read all expected data, expected: " + this.a + ", but read: " + this.b);
    }

    @NonNull
    public static InputStream b(@NonNull InputStream r1, long r2) {
        return new c(r1, r2);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        monitor-enter(this);
        int r1 = (int) Math.max(this.a - ((long) this.b), ((FilterInputStream) this).in.available());
        monitor-exit(this);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        monitor-enter(this);
        int r0 = super.read();     // Catch: Throwable -> L10
        if (r0 < 0) goto L6;
        int r1 = 1;
    L7:
        a(r1);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r0;
    L6:
        r1 = -1;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3) throws IOException {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] r1, int r2, int r3) throws IOException {
        monitor-enter(this);
        int r4 = a(super.read(r1, r2, r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r4;
    L6:
        th = move-exception;
        throw th;
    }
}
