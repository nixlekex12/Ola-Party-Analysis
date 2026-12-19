package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacy implements zzaet {
    private final zzadb zza;
    private final long zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    private final long zzf;

    public zzacy(zzadb r1, long r2, long r4, long r6, long r8, long r10, long r12) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r6;
        this.zzd = r8;
        this.zze = r10;
        this.zzf = r12;
    }

    static /* bridge */ /* synthetic */ long zzb(zzacy r2) {
        return r2.zzf;
    }

    static /* bridge */ /* synthetic */ long zzc(zzacy r2) {
        return r2.zze;
    }

    static /* bridge */ /* synthetic */ long zzd(zzacy r2) {
        return r2.zzc;
    }

    static /* bridge */ /* synthetic */ long zze(zzacy r2) {
        return r2.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final long zza() {
        return this.zzb;
    }

    public final long zzf(long r2) {
        return this.zza.zza(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final zzaer zzg(long r14) {
        zzaeu r3 = new zzaeu(r14, zzada.zzf(this.zza.zza(r14), 0, this.zzc, this.zzd, this.zze, this.zzf));
        return new zzaer(r3, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzaet
    public final boolean zzh() {
        return true;
    }
}
