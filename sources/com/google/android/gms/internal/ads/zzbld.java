package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzbld implements zzgfp {
    final /* synthetic */ zzchd zza;

    zzbld(zzchd r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        com.google.android.gms.ads.internal.zzu.zzo().zzw(r3, "DefaultGmsgHandlers.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzchd r0 = this.zza;
        Context r2 = r0.getContext();
        String r1 = r0.zzn().afmaVersion;
        new com.google.android.gms.ads.internal.util.zzca(r2, r1, (String) r4).zzb();
    }
}
