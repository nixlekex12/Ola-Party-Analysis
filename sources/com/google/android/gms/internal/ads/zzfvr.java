package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvr extends zzfwd {
    private String zza;
    private String zzb;

    zzfvr() {
    }

    @Override // com.google.android.gms.internal.ads.zzfwd
    public final zzfwd zza(String r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwd
    public final zzfwd zzb(String r1) {
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwd
    public final zzfwe zzc() {
        return new zzfvt(this.zza, this.zzb, null);
    }
}
