package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
final class zzbtw implements Runnable {
    final /* synthetic */ AdOverlayInfoParcel zza;
    final /* synthetic */ zzbtx zzb;

    zzbtw(zzbtx r1, AdOverlayInfoParcel r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzu.zzi();
        com.google.android.gms.ads.internal.overlay.zzn.zza(zzbtx.zza(this.zzb), this.zza, true);
    }
}
