package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfwa extends zzfwt {
    private String zza;
    private String zzb;

    zzfwa() {
    }

    @Override // com.google.android.gms.internal.ads.zzfwt
    public final zzfwt zza(String r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwt
    public final zzfwt zzb(String r1) {
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfwt
    public final zzfwu zzc() {
        return new zzfwc(this.zza, this.zzb, null);
    }
}
