package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzhbl implements zzhbc {
    final zzhbt zza;
    final int zzb;
    final zzhfg zzc;
    final boolean zzd;
    final boolean zze;

    zzhbl(zzhbt r1, int r2, zzhfg r3, boolean r4, boolean r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object r2) {
        int r3 = ((zzhbl) r2).zzb;
        return this.zzb - r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final zzhdd zzb(zzhdd r2, zzhde r3) {
        zzhbi r0 = (zzhbi) r2;
        r0.zzbj((zzhbo) r3);
        return r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final zzhdj zzc(zzhdj r1, zzhdj r2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final zzhfg zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final zzhfh zze() {
        return this.zzc.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final boolean zzf() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzhbc
    public final boolean zzg() {
        return this.zzd;
    }
}
