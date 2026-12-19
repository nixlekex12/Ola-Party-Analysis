package com.bytedance.sdk.component.NB.vG.pvs.pvs;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
class vG implements Closeable {
    private int Jd;
    private int NB;
    private final Charset icD;
    private final InputStream pvs;
    private byte[] vG;

    public vG(InputStream r2, int r3, Charset r4) {
        if (r2 == null) goto L15;
        if (r4 == null) goto L15;
        if (r3 < 0) goto L13;
        if (r4.equals(Jd.pvs) == false) goto L11;
        this.pvs = r2;
        this.icD = r4;
        this.vG = new byte[r3];
        return;
    L11:
        throw new IllegalArgumentException("Unsupported encoding");
    L13:
        throw new IllegalArgumentException("capacity <= 0");
    L15:
        throw null;
    }

    public vG(InputStream r2, Charset r3) {
        this(r2, Segment.SIZE, r3);
    }

    static /* synthetic */ Charset pvs(vG r0) {
        return r0.icD;
    }

    private void vG() throws IOException {
        InputStream r0 = this.pvs;
        byte[] r1 = this.vG;
        int r2 = r0.read(r1, 0, r1.length);
        if (r2 == (-1)) goto L7;
        this.Jd = 0;
        this.NB = r2;
        return;
    L7:
        throw new EOFException();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream r0 = this.pvs;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.vG == null) goto L7;
        this.vG = null;     // Catch: Throwable -> L9
        this.pvs.close();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public boolean icD() {
        if (this.NB != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public String pvs() throws IOException {
        InputStream r0 = this.pvs;
        monitor-enter(r0);
    L39:
        th = move-exception;
        throw th;
    L5:
        if (this.vG == null) goto L38;
        if (this.Jd < this.NB) goto L9;
        vG();     // Catch: Throwable -> L39
    L9:
        int r1 = this.Jd;     // Catch: Throwable -> L39
    L11:
        if (r1 == this.NB) goto L24;
        byte[] r2 = this.vG;     // Catch: Throwable -> L39
        if (r2[r1] == 10) goto L14;
        r1 = r1 + 1;     // Catch: Throwable -> L39
        goto L11
    L14:
        int r3 = this.Jd;     // Catch: Throwable -> L39
        if (r1 == r3) goto L19;
        int r4 = r1 - 1;     // Catch: Throwable -> L39
        if (r2[r4] != 13) goto L19;
    L20:
        String r5 = new String(r2, r3, r4 - r3, this.icD.name());     // Catch: Throwable -> L39
        this.Jd = r1 + 1;     // Catch: Throwable -> L39
        monitor-exit(r0);     // Catch: Throwable -> L39
        return r5;
    L19:
        r4 = r1;
        goto L20
    L24:
        final int r6 = (this.NB - this.Jd) + 80;     // Catch: Throwable -> L39
        ByteArrayOutputStream r7 = new AnonymousClass1(this, r6);     // Catch: Throwable -> L39
    L25:
        byte[] r8 = this.vG;     // Catch: Throwable -> L39
        int r9 = this.Jd;     // Catch: Throwable -> L39
        r7.write(r8, r9, this.NB - r9);     // Catch: Throwable -> L39
        this.NB = -1;     // Catch: Throwable -> L39
        vG();     // Catch: Throwable -> L39
        int r10 = this.Jd;     // Catch: Throwable -> L39
    L27:
        if (r10 == this.NB) goto L25;
        byte[] r11 = this.vG;     // Catch: Throwable -> L39
        if (r11[r10] == 10) goto L30;
        r10 = r10 + 1;     // Catch: Throwable -> L39
        goto L27
    L30:
        int r12 = this.Jd;     // Catch: Throwable -> L39
        if (r10 == r12) goto L33;
        r7.write(r11, r12, r10 - r12);     // Catch: Throwable -> L39
    L33:
        this.Jd = r10 + 1;     // Catch: Throwable -> L39
        String r13 = r7.toString();     // Catch: Throwable -> L39
        monitor-exit(r0);     // Catch: Throwable -> L39
        return r13;
    L38:
        throw new IOException("LineReader is closed");     // Catch: Throwable -> L39
    }
}
