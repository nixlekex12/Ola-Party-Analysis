package com.inmobi.media;

import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public class ad implements Closeable {
    public final InputStream a;
    public final Charset b;
    public byte[] c;
    public int d;
    public int e;

    public class a extends ByteArrayOutputStream {
        public final /* synthetic */ ad a;

        public a(ad r1, int r2) {
            this.a = r1;
            super(r2);
        }

        @Override // java.io.ByteArrayOutputStream
        @NonNull
        public synchronized String toString() {
            monitor-enter(this);
            int r0 = ((ByteArrayOutputStream) this).count;     // Catch: Throwable -> L15
            if (r0 <= 0) goto L18;
            int r2 = r0 - 1;     // Catch: Throwable -> L15
            if (((ByteArrayOutputStream) this).buf[r2] != 13) goto L18;
            r0 = r2;
        L18:
            String r1 = new String(((ByteArrayOutputStream) this).buf, 0, r0, this.a.b.name());     // Catch: UnsupportedEncodingException -> L12 Throwable -> L15
            monitor-exit(this);
            return r1;
        L12:
            e = move-exception;
            throw new AssertionError(e);     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            throw th;
        }
    }

    public ad(InputStream r2, int r3, Charset r4) {
        if (r2 == null) goto L15;
        if (r4 == null) goto L15;
        if (r3 < 0) goto L13;
        if (r4.equals(le.a) == false) goto L11;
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

    public final void a() throws IOException {
        InputStream r0 = this.a;
        byte[] r1 = this.c;
        int r2 = r0.read(r1, 0, r1.length);
        if (r2 == (-1)) goto L7;
        this.d = 0;
        this.e = r2;
        return;
    L7:
        throw new EOFException();
    }

    public String b() throws IOException {
        InputStream r0 = this.a;
        monitor-enter(r0);
    L39:
        th = move-exception;
        throw th;
    L5:
        if (this.c == null) goto L38;
        if (this.d < this.e) goto L9;
        a();     // Catch: Throwable -> L39
    L9:
        int r1 = this.d;     // Catch: Throwable -> L39
    L11:
        if (r1 == this.e) goto L24;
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
        a r6 = new a(this, (this.e - this.d) + 80);     // Catch: Throwable -> L39
    L25:
        byte[] r7 = this.c;     // Catch: Throwable -> L39
        int r8 = this.d;     // Catch: Throwable -> L39
        r6.write(r7, r8, this.e - r8);     // Catch: Throwable -> L39
        this.e = -1;     // Catch: Throwable -> L39
        a();     // Catch: Throwable -> L39
        int r9 = this.d;     // Catch: Throwable -> L39
    L27:
        if (r9 == this.e) goto L25;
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
}
