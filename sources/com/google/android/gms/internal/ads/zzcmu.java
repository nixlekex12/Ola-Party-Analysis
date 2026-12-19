package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzcmu implements zzfgm {
    private final zzcla zza;
    private Context zzb;
    private String zzc;

    /* synthetic */ zzcmu(zzcla r1, zzcmt r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfgm
    public final /* synthetic */ zzfgm zza(String r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfgm
    public final /* synthetic */ zzfgm zzb(Context r1) {
        r1.getClass();
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfgm
    public final zzfgn zzc() {
        zzhkx.zzc(this.zzb, Context.class);
        return new zzcmw(this.zza, this.zzb, this.zzc, null);
    }
}
