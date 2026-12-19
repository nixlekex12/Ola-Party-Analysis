package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasi extends ByteArrayOutputStream {
    private final zzarv zza;

    public zzasi(zzarv r2, int r3) {
        this.zza = r2;
        ((ByteArrayOutputStream) this).buf = r2.zzb(Math.max(r3, 256));
    }

    private final void zza(int r4) {
        int r0 = ((ByteArrayOutputStream) this).count;
        if ((r0 + r4) > ((ByteArrayOutputStream) this).buf.length) goto L5;
        return;
    L5:
        int r1 = r0 + r4;
        byte[] r5 = this.zza.zzb(r1 + r1);
        System.arraycopy(((ByteArrayOutputStream) this).buf, 0, r5, 0, ((ByteArrayOutputStream) this).count);
        this.zza.zza(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = r5;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.zza(((ByteArrayOutputStream) this).buf);
        ((ByteArrayOutputStream) this).buf = null;
        super.close();
    }

    public final void finalize() {
        this.zza.zza(((ByteArrayOutputStream) this).buf);
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(int r2) {
        monitor-enter(this);
        zza(1);     // Catch: Throwable -> L7
        super.write(r2);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.io.ByteArrayOutputStream, java.io.OutputStream
    public final synchronized void write(byte[] r1, int r2, int r3) {
        monitor-enter(this);
        zza(r3);     // Catch: Throwable -> L6
        super.write(r1, r2, r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
