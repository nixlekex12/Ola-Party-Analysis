package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdfd implements zzhkp {
    private final zzdfc zza;
    private final zzhlg zzb;

    public zzdfd(zzdfc r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set r0 = ((zzhld) this.zzb).zzc();
        zzczn r1 = this.zza.zza(r0);
        zzhkx.zzb(r1);
        return r1;
    }
}
