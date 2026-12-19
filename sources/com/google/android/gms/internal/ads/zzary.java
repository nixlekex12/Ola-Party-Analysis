package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzary extends FilterInputStream {
    private final long zza;
    private long zzb;

    zzary(InputStream r1, long r2) {
        super(r1);
        this.zza = r2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int r0 = super.read();
        if (r0 == (-1)) goto L5;
        this.zzb++;
    L5:
        return r0;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] r3, int r4, int r5) throws IOException {
        int r6 = super.read(r3, r4, r5);
        if (r6 == (-1)) goto L5;
        this.zzb += (long) r6;
    L5:
        return r6;
    }

    final long zza() {
        return this.zza - this.zzb;
    }
}
