package org.chromium.net.urlconnection;

import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import org.chromium.net.c0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
final class c extends g {

    @VisibleForTesting
    private static int k = 16384;
    private final e d;
    private final h f;
    private final long g;
    private final ByteBuffer h;
    private final z i;
    private long j;

    static /* synthetic */ class a {
    }

    private class b extends z {
        final /* synthetic */ c a;

        private b(c r1) {
            this.a = r1;
        }

        /* synthetic */ b(c r1, a r2) {
            this(r1);
        }

        @Override // org.chromium.net.z
        public long a() {
            return c.h(this.a);
        }

        @Override // org.chromium.net.z
        public void b(c0 r6, ByteBuffer r7) {
            if (r7.remaining() < c.i(this.a).remaining()) goto L5;
            r7.put(c.i(this.a));
            c.i(this.a).clear();
            r6.b(false);
            c.j(this.a).c();
            return;
        L5:
            int r0 = c.i(this.a).limit();
            c.i(this.a).limit(c.i(this.a).position() + r7.remaining());
            r7.put(c.i(this.a));
            c.i(this.a).limit(r0);
            r6.b(false);
        }

        @Override // org.chromium.net.z
        public void c(c0 r4) {
            r4.c(new HttpRetryException("Cannot retry streamed Http body", -1));
        }
    }

    static {
    }

    c(e r5, long r6, h r8) {
        this.i = new b(this, null);
        r5.getClass();
        if (r6 < 0) goto L7;
        this.g = r6;
        this.h = ByteBuffer.allocate((int) Math.min(r6, k));
        this.d = r5;
        this.f = r8;
        this.j = 0;
        return;
    L7:
        throw new IllegalArgumentException("Content length must be larger than 0 for non-chunked upload.");
    }

    static /* synthetic */ long h(c r2) {
        return r2.g;
    }

    static /* synthetic */ ByteBuffer i(c r0) {
        return r0.h;
    }

    static /* synthetic */ h j(c r0) {
        return r0.f;
    }

    private void k(int r7) throws ProtocolException {
        if ((this.j + ((long) r7)) > this.g) goto L6;
        return;
    L6:
        throw new ProtocolException("expected " + (this.g - this.j) + " bytes but received " + r7);
    }

    private void m() throws IOException {
        if (this.h.hasRemaining() == true) goto L6;
        n();
        return;
    }

    private void n() throws IOException {
        b();
        this.h.flip();
        this.f.a();
        a();
    }

    private void p() throws IOException {
        if (this.j != this.g) goto L6;
        n();
        return;
    }

    @Override // org.chromium.net.urlconnection.g
    void c() throws IOException {
        if (this.j < this.g) goto L6;
        return;
    L6:
        throw new ProtocolException("Content received is less than Content-Length.");
    }

    @Override // org.chromium.net.urlconnection.g
    z d() {
        return this.i;
    }

    @Override // org.chromium.net.urlconnection.g
    void e() throws IOException {
    }

    @Override // java.io.OutputStream
    public void write(int r5) throws IOException {
        b();
        k(1);
        m();
        this.h.put((byte) r5);
        this.j++;
        p();
    }

    @Override // java.io.OutputStream
    public void write(byte[] r5, int r6, int r7) throws IOException {
        b();
        if ((r5.length - r6) < r7) goto L12;
        if (r6 < 0) goto L12;
        if (r7 < 0) goto L12;
        k(r7);
        int r0 = r7;
    L7:
        if (r0 <= 0) goto L9;
        m();
        int r1 = Math.min(r0, this.h.remaining());
        this.h.put(r5, (r6 + r7) - r0, r1);
        r0 = r0 - r1;
        goto L7
    L9:
        this.j += (long) r7;
        p();
        return;
    L12:
        throw new IndexOutOfBoundsException();
    }
}
