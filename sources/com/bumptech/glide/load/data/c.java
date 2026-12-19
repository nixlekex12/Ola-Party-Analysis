package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    @NonNull
    private final OutputStream a;
    private byte[] b;
    private com.bumptech.glide.load.engine.bitmap_recycle.b c;
    private int d;

    public c(@NonNull OutputStream r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) {
        this(r2, r3, 65536);
    }

    @VisibleForTesting
    c(@NonNull OutputStream r1, com.bumptech.glide.load.engine.bitmap_recycle.b r2, int r3) {
        this.a = r1;
        this.c = r2;
        this.b = (byte[]) r2.d(r3, byte[].class);
    }

    private void a() throws IOException {
        int r0 = this.d;
        if (r0 <= 0) goto L6;
        this.a.write(this.b, 0, r0);
        this.d = 0;
        return;
    }

    private void b() throws IOException {
        if (this.d != this.b.length) goto L6;
        a();
        return;
    }

    private void release() {
        byte[] r0 = this.b;
        if (r0 == null) goto L6;
        this.c.put(r0);
        this.b = null;
        return;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();     // Catch: Throwable -> L5
        this.a.close();
        release();
        return;
    L5:
        th = move-exception;
        this.a.close();
        throw th;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int r4) throws IOException {
        byte[] r0 = this.b;
        int r1 = this.d;
        this.d = r1 + 1;
        r0[r1] = (byte) r4;
        b();
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] r3) throws IOException {
        write(r3, 0, r3.length);
    }

    @Override // java.io.OutputStream
    public void write(@NonNull byte[] r6, int r7, int r8) throws IOException {
        int r0 = 0;
    L3:
        int r1 = r8 - r0;
        int r2 = r7 + r0;
        int r3 = this.d;
        if (r3 == 0) goto L6;
    L9:
        int r4 = Math.min(r1, this.b.length - r3);
        System.arraycopy(r6, r2, this.b, this.d, r4);
        this.d += r4;
        r0 = r0 + r4;
        b();
        if (r0 < r8) goto L3;
        return;
    L6:
        if (r1 < this.b.length) goto L9;
        this.a.write(r6, r2, r1);
    }
}
