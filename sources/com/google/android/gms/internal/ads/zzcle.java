package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcle implements zzcrs {
    private final zzcla zza;
    private zzfeo zzb;
    private zzfdr zzc;
    private zzdfc zzd;
    private zzcyv zze;

    /* synthetic */ zzcle(zzcla r1, zzcld r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcyr
    public final /* synthetic */ zzcyr zza(zzfdr r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcyr
    public final /* synthetic */ zzcyr zzb(zzfeo r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcrs
    public final /* synthetic */ zzcrs zzc(zzdfc r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcrs
    public final /* synthetic */ zzcrs zzd(zzcyv r1) {
        this.zze = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcrs
    public final zzcrt zze() {
        zzhkx.zzc(this.zzd, zzdfc.class);
        zzhkx.zzc(this.zze, zzcyv.class);
        zzcvz r4 = new zzcvz();
        zzfiu r5 = new zzfiu();
        zzcxy r6 = new zzcxy();
        zzdvq r7 = new zzdvq();
        zzdfc r8 = this.zzd;
        zzcyv r9 = this.zze;
        zzelo r10 = zzelq.zza();
        zzfeo r12 = this.zzb;
        zzfdr r13 = this.zzc;
        return new zzclg(this.zza, r4, r5, r6, r7, r8, r9, r10, null, r12, r13, null);
    }

    @Override // com.google.android.gms.internal.ads.zzcyr
    public final /* bridge */ /* synthetic */ Object zzh() {
        return zze();
    }
}
