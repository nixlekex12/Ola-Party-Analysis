package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zzenr implements com.google.android.gms.ads.internal.zzg {
    final /* synthetic */ zzdih zza;

    zzenr(zzens r1, zzdih r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zza(View r1) {
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzb() {
        this.zza.zzb().onAdClicked();
    }

    @Override // com.google.android.gms.ads.internal.zzg
    public final void zzc() {
        this.zza.zzc().zza();
        this.zza.zzf().zza();
    }
}
