package org.chromium.net;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class z implements Closeable {
    public z() {
    }

    public abstract long a() throws IOException;

    public abstract void b(c0 r1, ByteBuffer r2) throws IOException;

    public abstract void c(c0 r1) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
