package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class i5 extends InputStream {
    private final g5 a;
    private final j5 b;
    private final byte[] c;
    private boolean d;
    private boolean e;
    private long f;

    public i5(g5 r2, j5 r3) {
        this.d = false;
        this.e = false;
        this.a = r2;
        this.b = r3;
        this.c = new byte[1];
    }

    private void a() {
        if (this.d == true) goto L6;
        this.a.a(this.b);
        this.d = true;
        return;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.e == true) goto L6;
        this.a.close();
        this.e = true;
        return;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.c) != (-1)) goto L6;
        return -1;
    L6:
        return this.c[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) {
        return read(r3, 0, r3.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] r3, int r4, int r5) {
        a1.b(!this.e);
        a();
        int r6 = this.a.a(r3, r4, r5);
        if (r6 != (-1)) goto L5;
        return -1;
    L5:
        this.f += (long) r6;
        return r6;
    }
}
