package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class h implements f {

    @Nullable
    private InputStream a;
    private final ZipEntry b;
    private final ZipFile c;
    private final long d;
    private boolean f;
    private long g;

    public h(ZipFile r3, ZipEntry r4) throws IOException {
        this.c = r3;
        this.b = r4;
        this.f = true;
        this.d = r4.getSize();
        InputStream r5 = r3.getInputStream(r4);
        this.a = r5;
        if (r5 == null) goto L6;
        return;
    L6:
        throw new IOException(r4.getName() + "'s InputStream is null");
    }

    public f a(long r8) throws IOException {
        InputStream r0 = this.a;
        if (r0 == null) goto L21;
        long r2 = this.g;
        if (r8 != r2) goto L7;
        return this;
    L7:
        long r4 = this.d;
        if (r8 <= r4) goto L11;
        r8 = r4;
    L11:
        if (r8 < r2) goto L13;
        r0.skip(r8 - r2);
    L16:
        this.g = r8;
        return this;
    L13:
        r0.close();
        InputStream r1 = this.c.getInputStream(this.b);
        this.a = r1;
        if (r1 == null) goto L19;
        r1.skip(r8);
        goto L16
    L19:
        throw new IOException(this.b.getName() + "'s InputStream is null");
    L21:
        throw new IOException(this.b.getName() + "'s InputStream is null");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream r0 = this.a;
        if (r0 == null) goto L6;
        r0.close();
        this.f = false;
        return;
    }

    @Override // com.facebook.soloader.f
    public int f(ByteBuffer r7, long r8) throws IOException {
        if (this.a == null) goto L18;
        int r0 = r7.remaining();
        long r1 = this.d - r8;
        if (r1 > 0) goto L8;
        return -1;
    L8:
        int r2 = (int) r1;
        if (r0 <= r2) goto L11;
        r0 = r2;
    L11:
        a(r8);
        if (r7.hasArray() == false) goto L14;
        this.a.read(r7.array(), 0, r0);
        r7.position(r7.position() + r0);
    L15:
        this.g += (long) r0;
        return r0;
    L14:
        byte[] r9 = new byte[r0];
        this.a.read(r9, 0, r0);
        r7.put(r9, 0, r0);
        goto L15
    L18:
        throw new IOException("InputStream is null");
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer r3) throws IOException {
        return f(r3, this.g);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer r2) throws IOException {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
