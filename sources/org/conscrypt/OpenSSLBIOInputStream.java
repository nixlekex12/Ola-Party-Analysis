package org.conscrypt;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes12.dex */
class OpenSSLBIOInputStream extends FilterInputStream {
    private long ctx;

    OpenSSLBIOInputStream(InputStream r1, boolean r2) {
        super(r1);
        this.ctx = NativeCrypto.create_BIO_InputStream(this, r2);
    }

    long getBioContext() {
        return this.ctx;
    }

    int gets(byte[] r4) throws IOException {
        int r0 = 0;
        if (r4 != null) goto L5;
    L17:
        return r0;
    L5:
        if (r4.length == 0) goto L17;
    L8:
        if (r0 >= r4.length) goto L17;
        int r1 = read();
        if (r1 == (-1)) goto L17;
        if (r1 == 10) goto L14;
        r4[r0] = (byte) r1;
        r0 = r0 + 1;
        goto L8
    L14:
        if (r0 != 0) goto L17;
        goto L17
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r3) throws IOException {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] r4, int r5, int r6) throws IOException {
        if (r5 < 0) goto L19;
        if (r6 < 0) goto L19;
        if (r6 > (r4.length - r5)) goto L19;
        int r0 = 0;
        if (r6 != 0) goto L9;
        return 0;
    L9:
        int r1 = super.read(r4, r5 + r0, (r6 - r0) - r5);
        if (r1 == (-1)) goto L14;
        r0 = r0 + r1;
        if ((r5 + r0) < r6) goto L9;
    L14:
        if (r0 != 0) goto L17;
        return -1;
    L17:
        return r0;
    L19:
        throw new IndexOutOfBoundsException("Invalid bounds");
    }

    void release() {
        NativeCrypto.BIO_free_all(this.ctx);
    }
}
