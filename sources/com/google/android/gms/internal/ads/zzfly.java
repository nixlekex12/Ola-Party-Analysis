package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfly implements zzhkp {
    private final zzflx zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;

    public zzfly(zzflx r1, zzhlg r2, zzhlg r3, zzhlg r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        Context r0 = ((zzcjj) this.zzb).zza();
        VersionInfoParcel r1 = ((zzcjv) this.zzc).zza();
        zzfmq r2 = (zzfmq) this.zzd.zzb();
        zzbqh r3 = new zzbpy().zza(r0, r1, r2);
        zzhkx.zzb(r3);
        return r3;
    }
}
