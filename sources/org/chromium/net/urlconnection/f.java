package org.chromium.net.urlconnection;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
class f extends InputStream {
    private final e a;
    private boolean b;
    private ByteBuffer c;
    private IOException d;

    public f(e r1) {
        this.a = r1;
    }

    private void a() throws IOException {
        if (this.b == false) goto L9;
        IOException r0 = this.d;
        if (r0 != null) goto L7;
        return;
    L7:
        throw r0;
    L9:
        if (b() == false) goto L11;
        return;
    L11:
        if (this.c != null) goto L13;
        this.c = ByteBuffer.allocateDirect(32768);
    L13:
        this.c.clear();
        this.a.t(this.c);
        IOException r1 = this.d;
        if (r1 != null) goto L18;
        ByteBuffer r2 = this.c;
        if (r2 == null) goto L20;
        r2.flip();
        return;
    L20:
        return;
    L18:
        throw r1;
    }

    private boolean b() {
        ByteBuffer r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.hasRemaining() == false) goto L7;
        return true;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        if (this.b == false) goto L9;
        IOException r0 = this.d;
        if (r0 != null) goto L7;
        return 0;
    L7:
        throw r0;
    L9:
        if (b() == true) goto L11;
        return 0;
    L11:
        return this.c.remaining();
    }

    void c(IOException r1) {
        this.d = r1;
        this.b = true;
        this.c = null;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        a();
        if (b() == true) goto L5;
        return -1;
    L5:
        return this.c.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) throws IOException {
        if (r4 < 0) goto L16;
        if (r5 < 0) goto L16;
        if ((r4 + r5) > r3.length) goto L16;
        if (r5 != 0) goto L9;
        return 0;
    L9:
        a();
        if (b() == false) goto L13;
        int r6 = Math.min(this.c.limit() - this.c.position(), r5);
        this.c.get(r3, r4, r6);
        return r6;
    L13:
        return -1;
    L16:
        throw new IndexOutOfBoundsException();
    }
}
