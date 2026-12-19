package com.yy.hago.urlconnection;

import com.yy.hago.cronet.l;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.c0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes5.dex */
final class c extends g {
    private final com.yy.hago.cronet.h d;
    private final l f;
    private final e g;
    private final z h;
    private boolean i;

    class a extends z {
        private volatile FileChannel a;
        private long b;
        final /* synthetic */ c c;

        a(c r1) {
            this.c = r1;
        }

        private FileChannel d() throws IOException {
            if (this.a != null) goto L14;
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L6:
            if (this.a != null) goto L8;
            this.a = new FileInputStream(c.h(this.c).g()).getChannel();     // Catch: Throwable -> L10
            this.a.position(c.h(this.c).h());     // Catch: Throwable -> L10
        L8:
            monitor-exit(this);     // Catch: Throwable -> L10
        L14:
            return this.a;
        }

        @Override // org.chromium.net.z
        public long a() throws IOException {
            return c.h(this.c).b();
        }

        @Override // org.chromium.net.z
        public void b(c0 r9, ByteBuffer r10) throws IOException {
            if (r10.hasRemaining() == false) goto L15;
            FileChannel r0 = d();
            r0.position();
            int r2 = 0;
        L5:
            if (r2 != 0) goto L10;
            int r3 = r0.read(r10);
            if (r3 == (-1)) goto L10;
            this.b += (long) r3;
            r2 = r2 + r3;
        L10:
            r9.b(false);
            if (c.i(this.c) == null) goto L18;
            long r4 = c.h(this.c).b();
            c.i(this.c).a((int) ((this.b * 100) / r4), this.b, r4);
            return;
        L18:
            return;
        L15:
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
        }

        @Override // org.chromium.net.z
        public void c(c0 r4) throws IOException {
            d().position(c.h(this.c).h());
            this.b = 0;
            r4.d();
        }

        @Override // org.chromium.net.z, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            FileChannel r0 = this.a;
            if (r0 == null) goto L6;
            r0.close();
            return;
        }
    }

    c(e r2, com.yy.hago.cronet.h r3, l r4) {
        this.h = new a(this);
        this.g = r2;
        this.d = r3;
        this.f = r4;
    }

    static /* synthetic */ com.yy.hago.cronet.h h(c r0) {
        return r0.d;
    }

    static /* synthetic */ l i(c r0) {
        return r0.f;
    }

    @Override // com.yy.hago.urlconnection.g
    void c() throws IOException {
    }

    @Override // com.yy.hago.urlconnection.g
    z d() {
        return this.h;
    }

    @Override // com.yy.hago.urlconnection.g
    void e() throws IOException {
        this.i = true;
    }

    @Override // java.io.OutputStream
    public void write(int r1) throws IOException {
    }
}
