package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcqh implements zzczo {
    private final zzfgw zza;
    private final zzfhf zzb;
    private final zzfoa zzc;
    private final zzfoe zzd;

    public zzcqh(zzfhf r1, zzfoe r2, zzfoa r3) {
        this.zzb = r1;
        this.zzd = r2;
        this.zzc = r3;
        this.zza = r1.zzb.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(com.google.android.gms.ads.internal.client.zze r5) {
        List r6 = this.zza.zza;
        zzfoa r0 = this.zzc;
        zzfhf r1 = this.zzb;
        this.zzd.zzd(r0.zzc(r1, null, r6));
    }
}
