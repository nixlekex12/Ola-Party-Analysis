package com.google.android.gms.internal.ads;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
final class zzdln implements zzgfp {
    final /* synthetic */ View zza;
    final /* synthetic */ zzdlo zzb;

    zzdln(zzdlo r1, View r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        zzbeg r0 = zzbep.zzfj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(r3, "omid native display exp");
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r3) {
        zzdlo.zzt(this.zzb, this.zza, (zzehg) r3);
    }
}
