package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class sUS extends InputStream {
    HttpURLConnection icD;
    InputStream pvs;

    public sUS(InputStream r1, HttpURLConnection r2) {
        this.pvs = r1;
        this.icD = r2;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        InputStream r0 = this.pvs;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.close();
        this.pvs = null;
    L5:
        HttpURLConnection r1 = this.icD;
        if (r1 == null) goto L9;
        r1.disconnect();
        this.icD = null;
        return;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int r2) {
        monitor-enter(this);
        InputStream r0 = this.pvs;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.mark(r2);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        InputStream r0 = this.pvs;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        InputStream r0 = this.pvs;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] r2) throws IOException {
        InputStream r0 = this.pvs;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.read(r2);
    }

    @Override // java.io.InputStream
    public int read(byte[] r2, int r3, int r4) throws IOException {
        InputStream r0 = this.pvs;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.read(r2, r3, r4);
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        InputStream r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.reset();
        return;
    }

    @Override // java.io.InputStream
    public long skip(long r2) throws IOException {
        InputStream r0 = this.pvs;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.skip(r2);
    }
}
