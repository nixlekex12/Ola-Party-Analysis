package com.yy.base.diskcache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
class f implements Closeable {
    private final InputStream a;
    private final Charset b;
    private byte[] c;
    private int d;
    private int f;

    class a extends ByteArrayOutputStream {
        final /* synthetic */ f a;

        a(f r1, int r2) {
            this.a = r1;
            super(r2);
        }

        @Override // java.io.ByteArrayOutputStream
        public String toString() {
            int r0 = ((ByteArrayOutputStream) this).count;
            if (r0 > 0) goto L5;
        L12:
            return new String(((ByteArrayOutputStream) this).buf, 0, r0, f.a(this.a).name());
        L9:
            e = move-exception;
            throw new AssertionError(e);
        L5:
            if (((ByteArrayOutputStream) this).buf[r0 - 1] != 13) goto L12;
            r0 = r0 - 1;
            goto L12
        }
    }

    public f(InputStream r2, int r3, Charset r4) {
        if (r2 == null) goto L15;
        if (r4 == null) goto L15;
        if (r3 < 0) goto L13;
        if (r4.equals(g.a) == false) goto L11;
        this.a = r2;
        this.b = r4;
        this.c = new byte[r3];
        return;
    L11:
        throw new IllegalArgumentException("Unsupported encoding");
    L13:
        throw new IllegalArgumentException("capacity <= 0");
    L15:
        throw null;
    }

    public f(InputStream r2, Charset r3) {
        this(r2, Segment.SIZE, r3);
    }

    static /* bridge */ /* synthetic */ Charset a(f r0) {
        return r0.b;
    }

    private void b() throws IOException {
        InputStream r0 = this.a;
        byte[] r1 = this.c;
        int r2 = r0.read(r1, 0, r1.length);
        if (r2 == (-1)) goto L7;
        this.d = 0;
        this.f = r2;
        return;
    L7:
        throw new EOFException();
    }

    public boolean c() {
        if (this.f != (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream r0 = this.a;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.c == null) goto L7;
        this.c = null;     // Catch: Throwable -> L9
        this.a.close();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public String d() throws IOException {
        InputStream r0 = this.a;
        monitor-enter(r0);
    L39:
        th = move-exception;
        throw th;
    L5:
        if (this.c == null) goto L38;
        if (this.d < this.f) goto L9;
        b();     // Catch: Throwable -> L39
    L9:
        int r1 = this.d;     // Catch: Throwable -> L39
    L11:
        if (r1 == this.f) goto L24;
        byte[] r2 = this.c;     // Catch: Throwable -> L39
        if (r2[r1] == 10) goto L14;
        r1 = r1 + 1;     // Catch: Throwable -> L39
        goto L11
    L14:
        int r3 = this.d;     // Catch: Throwable -> L39
        if (r1 == r3) goto L19;
        int r4 = r1 - 1;     // Catch: Throwable -> L39
        if (r2[r4] != 13) goto L19;
    L20:
        String r5 = new String(r2, r3, r4 - r3, this.b.name());     // Catch: Throwable -> L39
        this.d = r1 + 1;     // Catch: Throwable -> L39
        monitor-exit(r0);     // Catch: Throwable -> L39
        return r5;
    L19:
        r4 = r1;
        goto L20
    L24:
        a r6 = new a(this, (this.f - this.d) + 80);     // Catch: Throwable -> L39
    L25:
        byte[] r7 = this.c;     // Catch: Throwable -> L39
        int r8 = this.d;     // Catch: Throwable -> L39
        r6.write(r7, r8, this.f - r8);     // Catch: Throwable -> L39
        this.f = -1;     // Catch: Throwable -> L39
        b();     // Catch: Throwable -> L39
        int r9 = this.d;     // Catch: Throwable -> L39
    L27:
        if (r9 == this.f) goto L25;
        byte[] r10 = this.c;     // Catch: Throwable -> L39
        if (r10[r9] == 10) goto L30;
        r9 = r9 + 1;     // Catch: Throwable -> L39
        goto L27
    L30:
        int r11 = this.d;     // Catch: Throwable -> L39
        if (r9 == r11) goto L33;
        r6.write(r10, r11, r9 - r11);     // Catch: Throwable -> L39
    L33:
        this.d = r9 + 1;     // Catch: Throwable -> L39
        String r12 = r6.toString();     // Catch: Throwable -> L39
        monitor-exit(r0);     // Catch: Throwable -> L39
        return r12;
    L38:
        throw new IOException("LineReader is closed");     // Catch: Throwable -> L39
    }
}
