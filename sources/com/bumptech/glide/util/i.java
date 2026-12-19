package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class i extends FilterInputStream {
    private int a;

    public i(@NonNull InputStream r1) {
        super(r1);
        this.a = Integer.MIN_VALUE;
    }

    private long a(long r5) {
        int r0 = this.a;
        if (r0 != 0) goto L7;
        return -1;
    L7:
        if (r0 != Integer.MIN_VALUE) goto L9;
        return r5;
    L9:
        if (r5 > r0) goto L11;
        return r5;
    L11:
        return r0;
    }

    private void b(long r5) {
        int r0 = this.a;
        if (r0 != Integer.MIN_VALUE) goto L5;
        return;
    L5:
        if (r5 == (-1)) goto L9;
        this.a = (int) (((long) r0) - r5);
        return;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int r0 = this.a;
        if (r0 != Integer.MIN_VALUE) goto L6;
        return super.available();
    L6:
        return Math.min(r0, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r1) {
        monitor-enter(this);
        super.mark(r1);     // Catch: Throwable -> L6
        this.a = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (a(1) != (-1)) goto L6;
        return -1;
    L6:
        int r2 = super.read();
        b(1);
        return r2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] r3, int r4, int r5) throws IOException {
        int r6 = (int) a(r5);
        if (r6 != (-1)) goto L5;
        return -1;
    L5:
        int r7 = super.read(r3, r4, r6);
        b(r7);
        return r7;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        monitor-enter(this);
        super.reset();     // Catch: Throwable -> L6
        this.a = Integer.MIN_VALUE;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r4) throws IOException {
        long r5 = a(r4);
        if (r5 != (-1)) goto L6;
        return 0;
    L6:
        long r6 = super.skip(r5);
        b(r6);
        return r6;
    }
}
