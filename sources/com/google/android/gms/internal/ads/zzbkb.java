package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AdManagerAdView;

/* JADX INFO: loaded from: classes3.dex */
final class zzbkb implements Runnable {
    final /* synthetic */ AdManagerAdView zza;
    final /* synthetic */ com.google.android.gms.ads.internal.client.zzbu zzb;
    final /* synthetic */ zzbkc zzc;

    zzbkb(zzbkc r1, AdManagerAdView r2, com.google.android.gms.ads.internal.client.zzbu r3) {
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zzb(this.zzb) == false) goto L6;
        zzbkc r0 = this.zzc;
        AdManagerAdView r1 = this.zza;
        zzbkc.zzc(r0).onAdManagerAdViewLoaded(r1);
        return;
    L6:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not bind.");
    }
}
