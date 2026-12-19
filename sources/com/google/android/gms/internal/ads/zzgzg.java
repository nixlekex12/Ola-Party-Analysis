package com.google.android.gms.internal.ads;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
final class zzgzg extends FilterInputStream {
    private int zza;

    zzgzg(InputStream r1, int r2) {
        super(r1);
        this.zza = r2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        return Math.min(super.available(), this.zza);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        if (this.zza > 0) goto L5;
        return -1;
    L5:
        int r0 = super.read();
        if (r0 < 0) goto L8;
        this.zza--;
    L8:
        return r0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r2, int r3, int r4) throws IOException {
        int r0 = this.zza;
        if (r0 > 0) goto L6;
        return -1;
    L6:
        int r5 = super.read(r2, r3, Math.min(r4, r0));
        if (r5 < 0) goto L9;
        this.zza -= r5;
    L9:
        return r5;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long r3) throws IOException {
        int r4 = (int) super.skip(Math.min(r3, this.zza));
        if (r4 < 0) goto L6;
        this.zza -= r4;
    L6:
        return r4;
    }
}
