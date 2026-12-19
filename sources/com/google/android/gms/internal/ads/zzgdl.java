package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzgdl extends FilterInputStream {
    private long zza;
    private long zzb;

    zzgdl(InputStream r3, long r4) {
        super(r3);
        this.zzb = -1;
        r3.getClass();
        if (r4 < 0) goto L5;
        boolean r5 = true;
    L6:
        zzfyg.zzf(r5, "limit must be non-negative");
        this.zza = r4;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        return (int) Math.min(((FilterInputStream) this).in.available(), this.zza);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int r3) {
        monitor-enter(this);
        ((FilterInputStream) this).in.mark(r3);     // Catch: Throwable -> L6
        this.zzb = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.zza != 0) goto L5;
        return -1;
    L5:
        int r0 = ((FilterInputStream) this).in.read();
        if (r0 == (-1)) goto L8;
        this.zza--;
    L8:
        return r0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r7, int r8, int r9) throws IOException {
        long r0 = this.zza;
        if (r0 != 0) goto L5;
        return -1;
    L5:
        int r10 = ((FilterInputStream) this).in.read(r7, r8, (int) Math.min(r9, r0));
        if (r10 == (-1)) goto L8;
        this.zza -= (long) r10;
    L8:
        return r10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() throws IOException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (((FilterInputStream) this).in.markSupported() == false) goto L13;
        if (this.zzb == (-1)) goto L11;
        ((FilterInputStream) this).in.reset();     // Catch: Throwable -> L14
        this.zza = this.zzb;     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L11:
        throw new IOException("Mark not set");     // Catch: Throwable -> L14
    L13:
        throw new IOException("Mark not supported");     // Catch: Throwable -> L14
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long r3) throws IOException {
        long r4 = ((FilterInputStream) this).in.skip(Math.min(r3, this.zza));
        this.zza -= r4;
        return r4;
    }
}
