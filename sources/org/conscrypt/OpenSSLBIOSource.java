package org.conscrypt;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLBIOSource {
    private OpenSSLBIOInputStream source;

    private static class ByteBufferInputStream extends InputStream {
        private final ByteBuffer source;

        ByteBufferInputStream(ByteBuffer r1) {
            this.source = r1;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.source.limit() - this.source.position();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.source.remaining() > 0) goto L5;
            return -1;
        L5:
            return this.source.get();
        }

        @Override // java.io.InputStream
        public int read(byte[] r3) throws IOException {
            int r0 = this.source.position();
            this.source.get(r3);
            return this.source.position() - r0;
        }

        @Override // java.io.InputStream
        public int read(byte[] r3, int r4, int r5) throws IOException {
            int r6 = Math.min(this.source.remaining(), r5);
            int r0 = this.source.position();
            this.source.get(r3, r4, r6);
            return this.source.position() - r0;
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            this.source.reset();
        }

        @Override // java.io.InputStream
        public long skip(long r4) throws IOException {
            long r0 = this.source.position();
            this.source.position((int) (r4 + r0));
            return ((long) this.source.position()) - r0;
        }
    }

    private OpenSSLBIOSource(OpenSSLBIOInputStream r1) {
        this.source = r1;
    }

    private synchronized void release() {
        monitor-enter(this);
        OpenSSLBIOInputStream r0 = this.source;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        NativeCrypto.BIO_free_all(r0.getBioContext());     // Catch: Throwable -> L8
        this.source = null;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    static OpenSSLBIOSource wrap(ByteBuffer r3) {
        return new OpenSSLBIOSource(new OpenSSLBIOInputStream(new ByteBufferInputStream(r3), false));
    }

    protected void finalize() throws Throwable {
        release();     // Catch: Throwable -> L5
        super.finalize();
        return;
    L5:
        th = move-exception;
        super.finalize();
        throw th;
    }

    long getContext() {
        return this.source.getBioContext();
    }
}
