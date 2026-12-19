package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzcli implements zzfbt {
    private final zzcla zza;
    private Context zzb;
    private String zzc;

    /* synthetic */ zzcli(zzcla r1, zzclh r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfbt
    public final /* synthetic */ zzfbt zza(String r1) {
        r1.getClass();
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfbt
    public final /* synthetic */ zzfbt zzb(Context r1) {
        r1.getClass();
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfbt
    public final zzfbu zzc() {
        zzhkx.zzc(this.zzb, Context.class);
        zzhkx.zzc(this.zzc, String.class);
        return new zzclk(this.zza, this.zzb, this.zzc, null);
    }
}
