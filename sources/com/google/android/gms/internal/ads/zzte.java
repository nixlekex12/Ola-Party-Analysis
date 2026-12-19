package com.google.android.gms.internal.ads;

import android.media.MediaCodec;

/* JADX INFO: loaded from: classes3.dex */
final class zzte {
    public int zza;
    public int zzb;
    public int zzc;
    public final MediaCodec.CryptoInfo zzd;
    public long zze;
    public int zzf;

    zzte() {
        this.zzd = new MediaCodec.CryptoInfo();
    }

    public final void zza(int r1, int r2, int r3, long r4, int r6) {
        this.zza = r1;
        this.zzb = 0;
        this.zzc = r3;
        this.zze = r4;
        this.zzf = r6;
    }
}
