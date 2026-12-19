package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zzcez implements zzhkb {
    private final ByteBuffer zza;

    zzcez(ByteBuffer r1) {
        this.zza = r1.duplicate();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.zzhkb
    public final int zza(ByteBuffer r4) throws IOException {
        if (this.zza.remaining() == 0) goto L5;
    L8:
        int r0 = Math.min(r4.remaining(), this.zza.remaining());
        byte[] r1 = new byte[r0];
        this.zza.get(r1);
        r4.put(r1);
        return r0;
    L5:
        if (r4.remaining() <= 0) goto L8;
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzhkb
    public final long zzb() throws IOException {
        return this.zza.position();
    }

    @Override // com.google.android.gms.internal.ads.zzhkb
    public final long zzc() throws IOException {
        return this.zza.limit();
    }

    @Override // com.google.android.gms.internal.ads.zzhkb
    public final ByteBuffer zzd(long r2, long r4) throws IOException {
        ByteBuffer r0 = this.zza;
        int r3 = (int) r2;
        int r5 = r0.position();
        r0.position(r3);
        ByteBuffer r6 = this.zza.slice();
        r6.limit((int) r4);
        this.zza.position(r5);
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzhkb
    public final void zze(long r2) throws IOException {
        this.zza.position((int) r2);
    }
}
