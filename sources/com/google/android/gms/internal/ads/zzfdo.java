package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfdo implements zzfjw {
    private final zzfek zza;

    public zzfdo(zzfek r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfjw
    public final com.google.common.util.concurrent.m zza(zzfjx r4) {
        zzfdp r5 = (zzfdp) r4;
        zzfel r0 = r5.zzb;
        zzfej r6 = r5.zza;
        return ((zzfdl) this.zza).zzb(r0, r6, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfjw
    public final void zzb(zzfjl r2) {
        r2.zza = ((zzfdl) this.zza).zza();
    }
}
