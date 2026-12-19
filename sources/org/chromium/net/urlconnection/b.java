package org.chromium.net.urlconnection;

import java.io.IOException;
import java.net.HttpRetryException;
import java.nio.ByteBuffer;
import org.chromium.net.c0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
final class b extends g {
    private final e d;
    private final h f;
    private final ByteBuffer g;
    private final z h;
    private boolean i;

    static /* synthetic */ class a {
    }

    /* JADX INFO: renamed from: org.chromium.net.urlconnection.b$b, reason: collision with other inner class name */
    private class C2826b extends z {
        final /* synthetic */ b a;

        private C2826b(b r1) {
            this.a = r1;
        }

        /* synthetic */ C2826b(b r1, a r2) {
            this(r1);
        }

        @Override // org.chromium.net.z
        public long a() {
            return -1;
        }

        @Override // org.chromium.net.z
        public void b(c0 r5, ByteBuffer r6) {
            if (r6.remaining() < b.h(this.a).remaining()) goto L7;
            r6.put(b.h(this.a));
            b.h(this.a).clear();
            r5.b(b.i(this.a));
            if (b.i(this.a) == true) goto L9;
            b.j(this.a).c();
            return;
        L9:
            return;
        L7:
            int r0 = b.h(this.a).limit();
            b.h(this.a).limit(b.h(this.a).position() + r6.remaining());
            r6.put(b.h(this.a));
            b.h(this.a).limit(r0);
            r5.b(false);
        }

        @Override // org.chromium.net.z
        public void c(c0 r4) {
            r4.c(new HttpRetryException("Cannot retry streamed Http body", -1));
        }
    }

    b(e r3, int r4, h r5) {
        this.h = new C2826b(this, null);
        r3.getClass();
        if (r4 <= 0) goto L7;
        this.g = ByteBuffer.allocate(r4);
        this.d = r3;
        this.f = r5;
        return;
    L7:
        throw new IllegalArgumentException("chunkLength should be greater than 0");
    }

    static /* synthetic */ ByteBuffer h(b r0) {
        return r0.g;
    }

    static /* synthetic */ boolean i(b r0) {
        return r0.i;
    }

    static /* synthetic */ h j(b r0) {
        return r0.f;
    }

    private void k() throws IOException {
        if (this.g.hasRemaining() == true) goto L6;
        m();
        return;
    }

    private void m() throws IOException {
        b();
        this.g.flip();
        this.f.a();
        a();
    }

    @Override // org.chromium.net.urlconnection.g
    void c() throws IOException {
    }

    @Override // org.chromium.net.urlconnection.g, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.i == true) goto L6;
        this.i = true;
        this.g.flip();
        return;
    }

    @Override // org.chromium.net.urlconnection.g
    z d() {
        return this.h;
    }

    @Override // org.chromium.net.urlconnection.g
    void e() throws IOException {
    }

    @Override // java.io.OutputStream
    public void write(int r2) throws IOException {
        k();
        this.g.put((byte) r2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r5, int r6, int r7) throws IOException {
        b();
        if ((r5.length - r6) < r7) goto L11;
        if (r6 < 0) goto L11;
        if (r7 < 0) goto L11;
        int r0 = r7;
    L7:
        if (r0 <= 0) goto L9;
        int r1 = Math.min(r0, this.g.remaining());
        this.g.put(r5, (r6 + r7) - r0, r1);
        r0 = r0 - r1;
        k();
        goto L7
    L9:
        return;
    L11:
        throw new IndexOutOfBoundsException();
    }
}
