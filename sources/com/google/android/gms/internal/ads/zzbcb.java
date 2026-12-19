package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbcb extends zzbci {

    @Nullable
    private final AppOpenAd.AppOpenAdLoadCallback zza;
    private final String zzb;

    public zzbcb(AppOpenAd.AppOpenAdLoadCallback r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbcj
    public final void zzb(int r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzbcj
    public final void zzc(com.google.android.gms.ads.internal.client.zze r2) {
        if (this.zza == null) goto L6;
        LoadAdError r3 = r2.zzb();
        this.zza.onAdFailedToLoad(r3);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbcj
    public final void zzd(zzbcg r3) {
        if (this.zza == null) goto L6;
        zzbcc r1 = new zzbcc(r3, this.zzb);
        this.zza.onAdLoaded(r1);
        return;
    }
}
