package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcss implements zzhkp {
    private final zzcsm zza;
    private final zzhlg zzb;

    public zzcss(zzcsm r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzctr r0 = ((zzcts) this.zzb).zza();
        zzbeg r1 = zzbep.zzmA;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L5;
        zzgbh r2 = zzgbh.zzo(new zzdha(r0, zzcci.zza));
    L6:
        zzhkx.zzb(r2);
        return r2;
    L5:
        r2 = zzgbh.zzn();
        goto L6
    }
}
