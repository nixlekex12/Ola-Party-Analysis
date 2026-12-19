package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcxe implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzcxe(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = ((zzcjj) this.zza).zza();
        zzfmq r1 = (zzfmq) this.zzb.zzb();
        VersionInfoParcel r2 = ((zzcjv) this.zzc).zza();
        zzgge r3 = zzcci.zza;
        zzhkx.zzb(r3);
        return new zzcxd(r0, r1, r2, r3);
    }
}
