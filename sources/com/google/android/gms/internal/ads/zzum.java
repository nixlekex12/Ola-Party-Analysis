package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.os.Bundle;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzum implements zztn {
    private final MediaCodec zza;

    public zzum(MediaCodec r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzd(int r8, int r9, int r10, long r11, int r13) {
        this.zza.queueInputBuffer(r8, 0, r10, r11, r13);
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zze(int r8, int r9, zzik r10, long r11, int r13) {
        MediaCodec.CryptoInfo r3 = r10.zza();
        this.zza.queueSecureInputBuffer(r8, 0, r3, r11, 0);
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzf(Bundle r2) {
        this.zza.setParameters(r2);
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzg() {
    }

    @Override // com.google.android.gms.internal.ads.zztn
    public final void zzh() {
    }
}
