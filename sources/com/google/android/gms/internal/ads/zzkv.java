package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzkv implements zzlu {
    private final Object zza;
    private final zzvq zzb;
    private zzdc zzc;

    public zzkv(Object r1, zzvj r2) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r2.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public final zzdc zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public final Object zzb() {
        return this.zza;
    }

    public final void zzc(zzdc r1) {
        this.zzc = r1;
    }
}
