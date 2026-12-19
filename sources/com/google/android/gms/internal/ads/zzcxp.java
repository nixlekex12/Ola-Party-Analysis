package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcxp implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzcxp(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcws r0 = (zzcws) this.zza.zzb();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        zzbeg r2 = zzbep.zzfK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L5;
        zzgbh r3 = zzgbh.zzo(new zzdha(r0, r1));
    L6:
        zzhkx.zzb(r3);
        return r3;
    L5:
        r3 = zzgbh.zzn();
        goto L6
    }
}
