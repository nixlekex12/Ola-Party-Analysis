package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzv implements zzhkp {
    private final zzhlg zza;

    public zzdzv(zzhlg r1) {
        this.zza = r1;
    }

    public final String zza() {
        String r0 = ((zzcjj) this.zza).zza().getPackageName();
        zzhkx.zzb(r0);
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
