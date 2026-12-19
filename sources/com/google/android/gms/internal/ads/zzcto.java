package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcto implements zzhkp {
    private final zzhlg zza;

    public zzcto(zzhlg r1) {
        this.zza = r1;
    }

    public final Boolean zza() {
        boolean r1 = true;
        if (((zzczc) this.zza).zza().zza() != null) goto L9;
        zzbeg r0 = zzbep.zzfG;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L9;
        r1 = false;
    L9:
        return Boolean.valueOf(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
