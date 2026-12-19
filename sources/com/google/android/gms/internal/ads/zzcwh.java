package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcwh implements zzhkp {
    private final zzhlg zza;

    public zzcwh(zzhlg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcwu r0 = (zzcwu) this.zza.zzb();
        zzbeg r1 = zzbep.zzfK;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L5;
        zzgbh r2 = zzgbh.zzo(new zzdha(r0, zzcci.zzf));
    L6:
        zzhkx.zzb(r2);
        return r2;
    L5:
        r2 = zzgbh.zzn();
        goto L6
    }
}
