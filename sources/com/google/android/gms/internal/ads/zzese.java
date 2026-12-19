package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzese implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;

    public zzese(zzhlg r1, zzhlg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final zzesc zza() {
        VersionInfoParcel r0 = ((zzcjv) this.zza).zza();
        zzgge r1 = zzcci.zza;
        zzhkx.zzb(r1);
        return new zzesc(r0, r1);
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
