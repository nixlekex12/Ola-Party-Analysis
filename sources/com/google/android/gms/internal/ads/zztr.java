package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;

/* JADX INFO: loaded from: classes3.dex */
final class zztr {
    private static Boolean zza;

    public static int zza(MediaCodecInfo.VideoCapabilities r2, int r3, int r4, double r5) {
        if (zzgd.zza < 29) goto L11;
        Boolean r0 = zza;
        if (r0 == null) goto L10;
        if (r0.booleanValue() == false) goto L10;
        return 0;
    L10:
        return zztq.zza(r2, r3, r4, r5);
    L11:
        return 0;
    }

    static /* bridge */ /* synthetic */ Boolean zzb() {
        return zza;
    }

    static /* bridge */ /* synthetic */ void zzc(Boolean r0) {
        zza = r0;
    }
}
