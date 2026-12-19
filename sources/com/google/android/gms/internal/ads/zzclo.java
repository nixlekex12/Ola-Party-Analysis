package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzclo implements zzctf {
    private final zzcla zza;
    private zzfeo zzb;
    private zzfdr zzc;
    private zzdfc zzd;
    private zzcyv zze;
    private zzenl zzf;
    private zzcuh zzg;
    private zzelo zzh;
    private zzcsc zzi;
    private zzdjy zzj;

    /* synthetic */ zzclo(zzcla r1, zzcln r2) {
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

    @Override // com.google.android.gms.internal.ads.zzctf
    public final /* synthetic */ zzctf zzc(zzcsc r1) {
        this.zzi = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzctf
    public final /* synthetic */ zzctf zzd(zzdjy r1) {
        this.zzj = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzctf
    public final /* synthetic */ zzctf zze(zzenl r1) {
        this.zzf = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzctf
    public final /* synthetic */ zzctf zzf(zzdfc r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzctf
    public final /* synthetic */ zzctf zzg(zzcuh r1) {
        this.zzg = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzcyr
    public final /* bridge */ /* synthetic */ Object zzh() {
        return zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzctf
    public final /* synthetic */ zzctf zzi(zzcyv r1) {
        this.zze = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzctf
    public final /* synthetic */ zzctf zzj(zzelo r1) {
        this.zzh = r1;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzctf
    public final zzctg zzk() {
        zzhkx.zzc(this.zzd, zzdfc.class);
        zzhkx.zzc(this.zze, zzcyv.class);
        zzhkx.zzc(this.zzf, zzenl.class);
        zzhkx.zzc(this.zzg, zzcuh.class);
        if (this.zzh != null) goto L5;
        this.zzh = zzelq.zza();
    L5:
        zzhkx.zzc(this.zzi, zzcsc.class);
        zzhkx.zzc(this.zzj, zzdjy.class);
        return new zzclq(this.zza, this.zzi, this.zzj, new zzcvz(), new zzfiu(), new zzcxy(), new zzdvq(), this.zzd, this.zze, this.zzh, this.zzf, this.zzg, null, this.zzb, this.zzc, null);
    }
}
