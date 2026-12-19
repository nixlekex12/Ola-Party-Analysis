package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdbc implements zzhkp {
    private final zzhlg zza;

    public zzdbc(zzhlg r1) {
        this.zza = r1;
    }

    public static zzdbb zzc(Set r1) {
        return new zzdbb(r1);
    }

    public final zzdbb zza() {
        return new zzdbb(((zzhld) this.zza).zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
