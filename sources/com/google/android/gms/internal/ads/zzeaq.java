package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzeaq implements zzgfp {
    final /* synthetic */ Context zza;

    zzeaq(Context r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r2) {
        if (((Boolean) zzbgc.zzh.zze()).booleanValue() == true) goto L5;
        return;
    L5:
        if ((r2 instanceof com.google.android.gms.ads.internal.util.zzba) == false) goto L9;
        zzbdz.zze(this.zza);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r1) {
        zzebi r2 = (zzebi) r1;
        if (((Boolean) zzbgc.zzj.zze()).booleanValue() == false) goto L6;
        zzbdz.zze(this.zza);
        return;
    }
}
