package org.chromium.net.urlconnection;

import java.io.IOException;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import org.chromium.net.c0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
final class a extends g {
    private final int d;
    private final e f;
    private final z g;
    private ByteBuffer h;
    private boolean i;

    /* JADX INFO: renamed from: org.chromium.net.urlconnection.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C2825a {
    }

    private class b extends z {
        final /* synthetic */ a a;

        private b(a r1) {
            this.a = r1;
        }

        /* synthetic */ b(a r1, C2825a r2) {
            this(r1);
        }

        @Override // org.chromium.net.z
        public long a() {
            if (a.h(this.a) != (-1)) goto L11;
            if (a.i(this.a) == false) goto L7;
            int r0 = a.j(this.a).limit();
        L9:
            return r0;
        L7:
            r0 = a.j(this.a).position();
            goto L9
        L11:
            return a.h(this.a);
        }

        @Override // org.chromium.net.z
        public void b(c0 r4, ByteBuffer r5) {
            int r0 = r5.remaining();
            if (r0 >= a.j(this.a).remaining()) goto L5;
            r5.put(a.j(this.a).array(), a.j(this.a).position(), r0);
            a.j(this.a).position(a.j(this.a).position() + r0);
        L6:
            r4.b(false);
            return;
        L5:
            r5.put(a.j(this.a));
            goto L6
        }

        @Override // org.chromium.net.z
        public void c(c0 r3) {
            a.j(this.a).position(0);
            r3.d();
        }
    }

    a(e r3) {
        this.g = new b(this, null);
        r3.getClass();
        this.f = r3;
        this.d = -1;
        this.h = ByteBuffer.allocate(16384);
    }

    a(e r4, long r5) {
        this.g = new b(this, null);
        if (r4 == null) goto L15;
        if (r5 > 2147483647L) goto L13;
        if (r5 < 0) goto L11;
        this.f = r4;
        int r6 = (int) r5;
        this.d = r6;
        this.h = ByteBuffer.allocate(r6);
        return;
    L11:
        throw new IllegalArgumentException("Content length < 0.");
    L13:
        throw new IllegalArgumentException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for requests larger than 2GB.");
    L15:
        throw new NullPointerException("Argument connection cannot be null.");
    }

    static /* synthetic */ int h(a r0) {
        return r0.d;
    }

    static /* synthetic */ boolean i(a r0) {
        return r0.i;
    }

    static /* synthetic */ ByteBuffer j(a r0) {
        return r0.h;
    }

    private void k(int r4) throws IOException {
        if (this.d == (-1)) goto L10;
        if ((this.h.position() + r4) <= this.d) goto L10;
        throw new ProtocolException("exceeded content-length limit of " + this.d + " bytes");
    L10:
        if (this.i == true) goto L20;
        if (this.d == (-1)) goto L15;
        return;
    L15:
        if ((this.h.limit() - this.h.position()) <= r4) goto L17;
        return;
    L17:
        ByteBuffer r5 = ByteBuffer.allocate(Math.max(this.h.capacity() * 2, this.h.capacity() + r4));
        this.h.flip();
        r5.put(this.h);
        this.h = r5;
        return;
    L20:
        throw new IllegalStateException("Use setFixedLengthStreamingMode() or setChunkedStreamingMode() for writing after connect");
    }

    @Override // org.chromium.net.urlconnection.g
    void c() throws IOException {
    }

    @Override // org.chromium.net.urlconnection.g
    z d() {
        return this.g;
    }

    @Override // org.chromium.net.urlconnection.g
    void e() throws IOException {
        this.i = true;
        if (this.h.position() < this.d) goto L7;
        this.h.flip();
        return;
    L7:
        throw new ProtocolException("Content received is less than Content-Length");
    }

    @Override // java.io.OutputStream
    public void write(int r2) throws IOException {
        b();
        k(1);
        this.h.put((byte) r2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] r2, int r3, int r4) throws IOException {
        b();
        k(r4);
        this.h.put(r2, r3, r4);
    }
}
