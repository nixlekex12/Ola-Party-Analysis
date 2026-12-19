package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class RecyclableBufferedInputStream extends FilterInputStream {
    private volatile byte[] a;
    private int b;
    private int c;
    private int d;
    private int f;
    private final com.bumptech.glide.load.engine.bitmap_recycle.b g;

    static class InvalidMarkException extends IOException {
        private static final long serialVersionUID = -4338378848813561757L;

        InvalidMarkException(String r1) {
            super(r1);
        }
    }

    public RecyclableBufferedInputStream(@NonNull InputStream r2, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r3) {
        this(r2, r3, 65536);
    }

    @VisibleForTesting
    RecyclableBufferedInputStream(@NonNull InputStream r1, @NonNull com.bumptech.glide.load.engine.bitmap_recycle.b r2, int r3) {
        super(r1);
        this.d = -1;
        this.g = r2;
        this.a = (byte[]) r2.d(r3, byte[].class);
    }

    private int a(InputStream r6, byte[] r7) throws IOException {
        int r0 = this.d;
        if (r0 == (-1)) goto L25;
        int r3 = this.f - r0;
        int r4 = this.c;
        if (r3 >= r4) goto L25;
        if (r0 == 0) goto L9;
    L17:
        if (r0 <= 0) goto L19;
        System.arraycopy(r7, r0, r7, 0, r7.length - r0);
    L19:
        int r1 = this.f - this.d;
        this.f = r1;
        this.d = 0;
        this.b = 0;
        int r8 = r6.read(r7, r1, r7.length - r1);
        int r9 = this.f;
        if (r8 <= 0) goto L23;
        r9 = r9 + r8;
    L23:
        this.b = r9;
        return r8;
    L9:
        if (r4 <= r7.length) goto L17;
        if (this.b != r7.length) goto L17;
        int r2 = r7.length * 2;
        if (r2 > r4) goto L16;
        r4 = r2;
    L16:
        byte[] r5 = (byte[]) this.g.d(r4, byte[].class);
        System.arraycopy(r7, 0, r5, 0, r7.length);
        this.a = r5;
        this.g.put(r7);
        r7 = r5;
    L25:
        int r10 = r6.read(r7);
        if (r10 <= 0) goto L28;
        this.d = -1;
        this.f = 0;
        this.b = r10;
    L28:
        return r10;
    }

    private static IOException c() throws IOException {
        throw new IOException("BufferedInputStream is closed");
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        monitor-enter(this);
        InputStream r0 = ((FilterInputStream) this).in;     // Catch: Throwable -> L12
        if (this.a == null) goto L11;
        if (r0 == null) goto L11;
        int r1 = (this.b - this.f) + r0.available();
        monitor-exit(this);
        return r1;
    L11:
        throw c();     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    public synchronized void b() {
        monitor-enter(this);
        this.c = this.a.length;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.a == null) goto L5;
        this.g.put(this.a);
        this.a = null;
    L5:
        InputStream r0 = ((FilterInputStream) this).in;
        ((FilterInputStream) this).in = null;
        if (r0 == null) goto L9;
        r0.close();
        return;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int r2) {
        monitor-enter(this);
        this.c = Math.max(this.c, r2);     // Catch: Throwable -> L6
        this.d = this.f;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        monitor-enter(this);
        byte[] r0 = this.a;     // Catch: Throwable -> L29
        InputStream r1 = ((FilterInputStream) this).in;     // Catch: Throwable -> L29
        if (r0 == null) goto L28;
        if (r1 == null) goto L28;
        if (this.f < this.b) goto L13;
        if (a(r1, r0) != (-1)) goto L13;
        monitor-exit(this);
        return -1;
    L13:
        if (r0 == this.a) goto L19;
        r0 = this.a;     // Catch: Throwable -> L29
        if (r0 != null) goto L19;
        throw c();     // Catch: Throwable -> L29
    L19:
        int r2 = this.b;     // Catch: Throwable -> L29
        int r3 = this.f;     // Catch: Throwable -> L29
        if ((r2 - r3) <= 0) goto L25;
        this.f = r3 + 1;     // Catch: Throwable -> L29
        int r4 = r0[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        monitor-exit(this);
        return r4;
    L25:
        monitor-exit(this);
        return -1;
    L28:
        throw c();     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(@NonNull byte[] r7, int r8, int r9) throws IOException {
        monitor-enter(this);
        byte[] r0 = this.a;     // Catch: Throwable -> L70
        if (r0 == null) goto L69;
        if (r9 == 0) goto L7;
        InputStream r1 = ((FilterInputStream) this).in;     // Catch: Throwable -> L70
        if (r1 == null) goto L67;
        int r2 = this.f;     // Catch: Throwable -> L70
        int r3 = this.b;     // Catch: Throwable -> L70
        if (r2 < r3) goto L14;
        int r4 = r9;
    L26:
        int r5 = -1;
        if (this.d != (-1)) goto L38;
        if (r4 < r0.length) goto L38;
        int r6 = r1.read(r7, r8, r4);     // Catch: Throwable -> L70
        if (r6 == (-1)) goto L32;
    L56:
        r4 = r4 - r6;
        if (r4 == 0) goto L58;
        if (r1.available() == 0) goto L62;
        r8 = r8 + r6;
        goto L26
    L62:
        int r10 = r9 - r4;
        monitor-exit(this);
        return r10;
    L58:
        monitor-exit(this);
        return r9;
    L32:
        if (r4 == r9) goto L35;
        r5 = r9 - r4;
    L35:
        monitor-exit(this);
        return r5;
    L38:
        if (a(r1, r0) == (-1)) goto L39;
        if (r0 == this.a) goto L51;
        r0 = this.a;     // Catch: Throwable -> L70
        if (r0 != null) goto L51;
        throw c();     // Catch: Throwable -> L70
    L51:
        int r11 = this.b;     // Catch: Throwable -> L70
        int r12 = this.f;     // Catch: Throwable -> L70
        if ((r11 - r12) < r4) goto L54;
        r6 = r4;
    L55:
        System.arraycopy(r0, r12, r7, r8, r6);     // Catch: Throwable -> L70
        this.f += r6;     // Catch: Throwable -> L70
        goto L56
    L54:
        r6 = r11 - r12;     // Catch: Throwable -> L70
        goto L55
    L39:
        if (r4 == r9) goto L42;
        r5 = r9 - r4;
    L42:
        monitor-exit(this);
        return r5;
    L14:
        if ((r3 - r2) < r9) goto L16;
        int r13 = r9;
    L17:
        System.arraycopy(r0, r2, r7, r8, r13);     // Catch: Throwable -> L70
        this.f += r13;     // Catch: Throwable -> L70
        if (r13 != r9) goto L20;
    L23:
        monitor-exit(this);
        return r13;
    L20:
        if (r1.available() == 0) goto L23;
        r8 = r8 + r13;
        r4 = r9 - r13;
        goto L26
    L16:
        r13 = r3 - r2;     // Catch: Throwable -> L70
        goto L17
    L67:
        throw c();     // Catch: Throwable -> L70
    L7:
        monitor-exit(this);
        return 0;
    L69:
        throw c();     // Catch: Throwable -> L70
    L70:
        th = move-exception;
        throw th;
    }

    public synchronized void release() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L6;
        this.g.put(this.a);     // Catch: Throwable -> L8
        this.a = null;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.a == null) goto L13;
        int r1 = this.d;     // Catch: Throwable -> L14
        if ((-1) == r1) goto L11;
        this.f = r1;     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L11:
        throw new InvalidMarkException("Mark has been invalidated, pos: " + this.f + " markLimit: " + this.c);     // Catch: Throwable -> L14
    L13:
        throw new IOException("Stream is closed");     // Catch: Throwable -> L14
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long r11) throws IOException {
        monitor-enter(this);
        if (r11 >= 1) goto L48;
        monitor-exit(this);
        return 0;
    L48:
        byte[] r0 = this.a;     // Catch: Throwable -> L45
        if (r0 == null) goto L44;
        InputStream r1 = ((FilterInputStream) this).in;     // Catch: Throwable -> L45
        if (r1 == null) goto L42;
        int r4 = this.b;     // Catch: Throwable -> L45
        int r5 = this.f;     // Catch: Throwable -> L45
        if ((r4 - r5) < r11) goto L16;
        this.f = (int) (((long) r5) + r11);     // Catch: Throwable -> L45
        monitor-exit(this);
        return r11;
    L16:
        long r6 = ((long) r4) - ((long) r5);
        this.f = r4;     // Catch: Throwable -> L45
        if (this.d == (-1)) goto L35;
        if (r11 > this.c) goto L35;
        if (a(r1, r0) != (-1)) goto L25;
        monitor-exit(this);
        return r6;
    L25:
        int r2 = this.b;     // Catch: Throwable -> L45
        int r3 = this.f;     // Catch: Throwable -> L45
        if ((r2 - r3) < (r11 - r6)) goto L30;
        this.f = (int) ((((long) r3) + r11) - r6);     // Catch: Throwable -> L45
        monitor-exit(this);
        return r11;
    L30:
        long r7 = (r6 + ((long) r2)) - ((long) r3);
        this.f = r2;     // Catch: Throwable -> L45
        monitor-exit(this);
        return r7;
    L35:
        long r12 = r1.skip(r11 - r6);     // Catch: Throwable -> L45
        if (r12 <= 0) goto L38;
        this.d = -1;     // Catch: Throwable -> L45
    L38:
        long r8 = r6 + r12;
        monitor-exit(this);
        return r8;
    L42:
        throw c();     // Catch: Throwable -> L45
    L44:
        throw c();     // Catch: Throwable -> L45
    L45:
        th = move-exception;
        throw th;
    }
}
