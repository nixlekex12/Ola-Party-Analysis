package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzafp implements zzafj {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    private zzafp(int r1, int r2, int r3, int r4, int r5, int r6) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
    }

    public static zzafp zzb(zzfu r7) {
        int r1 = r7.zzi();
        r7.zzL(12);
        int r2 = r7.zzi();
        int r3 = r7.zzi();
        int r4 = r7.zzi();
        r7.zzL(4);
        int r5 = r7.zzi();
        int r6 = r7.zzi();
        r7.zzL(8);
        return new zzafp(r1, r2, r3, r4, r5, r6);
    }

    @Override // com.google.android.gms.internal.ads.zzafj
    public final int zza() {
        return 1752331379;
    }
}
