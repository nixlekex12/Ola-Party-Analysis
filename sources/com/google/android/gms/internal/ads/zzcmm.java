package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcmm implements zzdjg {
    private final zzcla zza;
    private zzfeo zzb;
    private zzfdr zzc;
    private zzdfc zzd;
    private zzcyv zze;
    private zzenl zzf;

    /* synthetic */ zzcmm(zzcla r1, zzcml r2) {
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

    @Override // com.google.android.gms.internal.ads.zzdjg
    public final /* synthetic */ zzdjg zzc(zzenl r1) {
        this.zzf = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdjg
    public final /* synthetic */ zzdjg zzd(zzdfc r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdjg
    public final /* synthetic */ zzdjg zze(zzcyv r1) {
        this.zze = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdjg
    public final zzdjh zzf() {
        zzhkx.zzc(this.zzd, zzdfc.class);
        zzhkx.zzc(this.zze, zzcyv.class);
        zzhkx.zzc(this.zzf, zzenl.class);
        zzcvz r5 = new zzcvz();
        zzfiu r6 = new zzfiu();
        zzcxy r7 = new zzcxy();
        zzdvq r8 = new zzdvq();
        zzdfc r9 = this.zzd;
        zzcyv r10 = this.zze;
        zzelo r11 = zzelq.zza();
        zzenl r12 = this.zzf;
        zzfeo r14 = this.zzb;
        zzfdr r15 = this.zzc;
        return new zzcmo(this.zza, r5, r6, r7, r8, r9, r10, r11, r12, null, r14, r15, null);
    }

    @Override // com.google.android.gms.internal.ads.zzcyr
    public final /* bridge */ /* synthetic */ Object zzh() {
        return zzf();
    }
}
