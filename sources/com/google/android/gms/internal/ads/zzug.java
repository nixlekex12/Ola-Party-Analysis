package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;

/* JADX INFO: loaded from: classes3.dex */
final class zzug implements zzue {
    private zzug() {
        throw null;
    }

    /* synthetic */ zzug(zzuf r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final int zza() {
        return MediaCodecList.getCodecCount();
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final MediaCodecInfo zzb(int r1) {
        return MediaCodecList.getCodecInfoAt(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final boolean zzc(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final boolean zzd(String r1, String r2, MediaCodecInfo.CodecCapabilities r3) {
        if ("secure-playback".equals(r1) == true) goto L5;
        return false;
    L5:
        if ("video/avc".equals(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzue
    public final boolean zze() {
        return false;
    }
}
