package com.google.android.gms.internal.ads;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zztk {
    public final zztp zza;
    public final MediaFormat zzb;
    public final zzan zzc;

    @Nullable
    public final Surface zzd;

    @Nullable
    public final MediaCrypto zze;

    private zztk(zztp r1, MediaFormat r2, zzan r3, @Nullable Surface r4, @Nullable MediaCrypto r5, int r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public static zztk zza(zztp r7, MediaFormat r8, zzan r9, @Nullable MediaCrypto r10) {
        return new zztk(r7, r8, r9, null, null, 0);
    }

    public static zztk zzb(zztp r7, MediaFormat r8, zzan r9, @Nullable Surface r10, @Nullable MediaCrypto r11) {
        return new zztk(r7, r8, r9, r10, null, 0);
    }
}
