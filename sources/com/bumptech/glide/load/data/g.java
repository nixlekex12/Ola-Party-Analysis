package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g extends FilterInputStream {
    private static final byte[] c = null;
    private static final int d = 0;
    private static final int f = 0;
    private final byte a;
    private int b;

    static {
        byte[] r0 = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
        c = r0;
        int r1 = r0.length;
        d = r1;
        f = r1 + 2;
    }

    public g(InputStream r3, int r4) {
        super(r3);
        if (r4 < (-1)) goto L9;
        if (r4 > 8) goto L9;
        this.a = (byte) r4;
        return;
    L9:
        throw new IllegalArgumentException("Cannot add invalid orientation: " + r4);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void mark(int r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int r0 = this.b;
        if (r0 < 2) goto L10;
        int r2 = f;
        if (r0 > r2) goto L10;
        if (r0 != r2) goto L9;
        int r1 = this.a;
    L12:
        if (r1 == (-1)) goto L14;
        this.b++;
    L14:
        return r1;
    L9:
        r1 = c[r0 - 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L10:
        r1 = super.read();
        goto L12
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] r4, int r5, int r6) throws IOException {
        int r0 = this.b;
        int r1 = f;
        if (r0 <= r1) goto L5;
        int r7 = super.read(r4, r5, r6);
    L11:
        if (r7 <= 0) goto L13;
        this.b += r7;
    L13:
        return r7;
    L5:
        if (r0 != r1) goto L8;
        r4[r5] = this.a;
        r7 = 1;
        goto L11
    L8:
        if (r0 >= 2) goto L10;
        r7 = super.read(r4, r5, 2 - r0);
        goto L11
    L10:
        int r8 = Math.min(r1 - r0, r6);
        System.arraycopy(c, this.b - 2, r4, r5, r8);
        r7 = r8;
        goto L11
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long r4) throws IOException {
        long r5 = super.skip(r4);
        if (r5 <= 0) goto L5;
        this.b = (int) (((long) this.b) + r5);
    L5:
        return r5;
    }
}
