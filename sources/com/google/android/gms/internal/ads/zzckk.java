package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzckk implements zzdkc {
    private final zzcla zza;
    private zzfeo zzb;
    private zzfdr zzc;
    private zzdfc zzd;
    private zzcyv zze;
    private zzdjy zzf;
    private zzcsc zzg;

    /* synthetic */ zzckk(zzcla r1, zzckj r2) {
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

    @Override // com.google.android.gms.internal.ads.zzdkc
    public final /* synthetic */ zzdkc zzc(zzcsc r1) {
        this.zzg = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdkc
    public final /* synthetic */ zzdkc zzd(zzdjy r1) {
        this.zzf = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdkc
    public final /* synthetic */ zzdkc zze(zzdfc r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdkc
    public final /* synthetic */ zzdkc zzf(zzcyv r1) {
        this.zze = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzdkc
    public final zzdkd zzg() {
        zzhkx.zzc(this.zzd, zzdfc.class);
        zzhkx.zzc(this.zze, zzcyv.class);
        zzhkx.zzc(this.zzf, zzdjy.class);
        zzhkx.zzc(this.zzg, zzcsc.class);
        zzcsc r5 = this.zzg;
        zzdjy r6 = this.zzf;
        zzcvz r7 = new zzcvz();
        zzfiu r8 = new zzfiu();
        zzcxy r9 = new zzcxy();
        zzdvq r10 = new zzdvq();
        zzdfc r11 = this.zzd;
        zzcyv r12 = this.zze;
        zzelo r13 = zzelq.zza();
        zzfeo r15 = this.zzb;
        zzfdr r2 = this.zzc;
        return new zzckm(this.zza, r5, r6, r7, r8, r9, r10, r11, r12, r13, null, r15, r2, null);
    }

    @Override // com.google.android.gms.internal.ads.zzcyr
    public final /* bridge */ /* synthetic */ Object zzh() {
        return zzg();
    }
}
