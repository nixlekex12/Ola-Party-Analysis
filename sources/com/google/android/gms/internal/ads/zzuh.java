package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
final class zzuh implements zzue {
    private final int zza;

    @Nullable
    private MediaCodecInfo[] zzb;

    public zzuh(boolean r2, boolean r3) {
        int r0 = 1;
        if (r2 == true) goto L7;
        if (r3 == true) goto L7;
        r0 = 0;
    L7:
        this.zza = r0;
    }

    @EnsuresNonNull
    private final void zzf() {
        if (this.zzb != null) goto L6;
        this.zzb = new MediaCodecList(this.zza).getCodecInfos();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final int zza() {
        zzf();
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final MediaCodecInfo zzb(int r2) {
        zzf();
        return this.zzb[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final boolean zzc(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureRequired(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final boolean zzd(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
        return r3.isFeatureSupported(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final boolean zze() {
        return true;
    }
}
