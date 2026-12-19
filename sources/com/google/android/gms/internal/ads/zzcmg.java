package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzcmg implements zzdwl {
    private final zzcla zza;
    private Context zzb;
    private zzbmo zzc;

    /* synthetic */ zzcmg(zzcla r1, zzcmf r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzdwl
    public final /* synthetic */ zzdwl zza(zzbmo r1) {
        r1.getClass();
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdwl
    public final /* synthetic */ zzdwl zzb(Context r1) {
        r1.getClass();
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdwl
    public final zzdwm zzc() {
        zzhkx.zzc(this.zzb, Context.class);
        zzhkx.zzc(this.zzc, zzbmo.class);
        return new zzcmi(this.zza, this.zzb, this.zzc, null);
    }
}
