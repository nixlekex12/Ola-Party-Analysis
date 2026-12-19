package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbuv extends zzbji {
    private final NativeAd.OnNativeAdLoadedListener zza;

    public zzbuv(NativeAd.OnNativeAdLoadedListener r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zze(zzbjs r2) {
        zzbuo r0 = new zzbuo(r2);
        this.zza.onNativeAdLoaded(r0);
    }
}
