package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcmc implements zzdwd {
    private final zzcla zza;
    private final zzcmi zzb;
    private Long zzc;
    private String zzd;

    /* synthetic */ zzcmc(zzcla r1, zzcmi r2, zzcmb r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzdwd
    public final /* synthetic */ zzdwd zza(String r1) {
        r1.getClass();
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdwd
    public final /* bridge */ /* synthetic */ zzdwd zzb(long r1) {
        this.zzc = Long.valueOf(r1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdwd
    public final zzdwe zzc() {
        zzhkx.zzc(this.zzc, Long.class);
        zzhkx.zzc(this.zzd, String.class);
        return new zzcme(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
