package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzckf implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzckf(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzbxo zza() {
        Context r0 = ((zzcjj) this.zza).zza();
        zzfmq r1 = (zzfmq) this.zzb.zzb();
        zzbqh r2 = com.google.android.gms.ads.internal.zzu.zzf().zzb(r0, VersionInfoParcel.forPackage(), r1);
        zzbqb r3 = zzbqe.zza;
        r2.zza("google.afma.request.getAdDictionary", r3, r3);
        return new zzbxq(r0, com.google.android.gms.ads.internal.zzu.zzf().zzb(r0, VersionInfoParcel.forPackage(), r1).zza("google.afma.sdkConstants.getSdkConstants", r3, r3), VersionInfoParcel.forPackage());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
