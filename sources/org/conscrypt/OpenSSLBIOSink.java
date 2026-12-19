package org.conscrypt;

import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLBIOSink {
    private final ByteArrayOutputStream buffer;
    private final long ctx;
    private int position;

    private OpenSSLBIOSink(ByteArrayOutputStream r3) {
        this.ctx = NativeCrypto.create_BIO_OutputStream(r3);
        this.buffer = r3;
    }

    static OpenSSLBIOSink create() {
        return new OpenSSLBIOSink(new ByteArrayOutputStream());
    }

    int available() {
        return this.buffer.size() - this.position;
    }

    protected void finalize() throws Throwable {
        NativeCrypto.BIO_free_all(this.ctx);     // Catch: Throwable -> L5
        super.finalize();
        return;
    L5:
        th = move-exception;
        super.finalize();
        throw th;
    }

    long getContext() {
        return this.ctx;
    }

    int position() {
        return this.position;
    }

    void reset() {
        this.buffer.reset();
        this.position = 0;
    }

    long skip(long r2) {
        int r3 = Math.min(available(), (int) r2);
        int r4 = this.position + r3;
        this.position = r4;
        if (r4 != this.buffer.size()) goto L6;
        reset();
    L6:
        return r3;
    }

    byte[] toByteArray() {
        return this.buffer.toByteArray();
    }
}
