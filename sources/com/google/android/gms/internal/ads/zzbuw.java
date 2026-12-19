package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nativead.NativeAd;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbuw extends zzbjo {
    private final NativeAd.UnconfirmedClickListener zza;

    public zzbuw(NativeAd.UnconfirmedClickListener r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzbjp
    public final void zze() {
        this.zza.onUnconfirmedClickCancelled();
    }

    @Override // com.google.android.gms.internal.ads.zzbjp
    public final void zzf(String r2) {
        this.zza.onUnconfirmedClickReceived(r2);
    }
}
