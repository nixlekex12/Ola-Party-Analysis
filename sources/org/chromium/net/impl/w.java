package org.chromium.net.impl;

import java.io.IOException;
import java.nio.ByteBuffer;
import org.chromium.net.c0;
import org.chromium.net.z;

/* JADX INFO: loaded from: classes10.dex */
public final class w extends z {
    private final z a;

    public w(z r1) {
        this.a = r1;
    }

    @Override // org.chromium.net.z
    public long a() throws IOException {
        return this.a.a();
    }

    @Override // org.chromium.net.z
    public void b(c0 r2, ByteBuffer r3) throws IOException {
        this.a.b(r2, r3);
    }

    @Override // org.chromium.net.z
    public void c(c0 r2) throws IOException {
        this.a.c(r2);
    }

    @Override // org.chromium.net.z, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }
}
